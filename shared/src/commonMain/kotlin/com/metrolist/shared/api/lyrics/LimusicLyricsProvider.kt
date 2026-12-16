/*
 * Versa integration for the community lyrics service used by LiMusic.
 * The LiMusic project is GPL-3.0: https://github.com/SimoHypers/limusic
 */

package com.metrolist.shared.api.lyrics

import com.metrolist.shared.model.AgentType
import io.ktor.client.HttpClient
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.prepareGet
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** Fetches LiMusic's community timing by YouTube video id and converts it to Versa's MLX format. */
class LimusicLyricsProvider(private val httpClient: HttpClient) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun getLyrics(
        videoId: String,
        title: String,
        artist: String,
        duration: Long?,
    ): String? {
        if (!YOUTUBE_ID.matches(videoId)) return null
        val body =
            withTimeoutOrNull(REQUEST_TIMEOUT_MS) {
                httpClient.prepareGet("$BASE_URL/v1/lyrics/$videoId") {
                    expectMissingLyrics()
                    header("Accept", "application/json")
                    header("User-Agent", USER_AGENT)
                    parameter("title", title.trim())
                    parameter("artist", artist.trim())
                    duration?.takeIf { it > 0 }?.let { parameter("duration", ((it + 500) / 1000).toString()) }
                }.readLyricsText(MAX_RESPONSE_BYTES)
            } ?: return null

        val answer = json.decodeFromString<LimusicLyricsAnswer>(body)
        if (answer.instrumental || answer.lines.isEmpty()) return null
        val builder =
            MlxBuilder()
                .meta(
                    source = "LiMusic",
                    sourceId = videoId,
                    lyricsCurator = answer.authors.take(5).filter(String::isNotBlank).joinToString(", ").ifBlank { null },
                ).song(title = title, artist = artist, youtubeId = videoId)

        answer.singers.forEach { (id, name) -> builder.agent(id, AgentType.PERSON, name) }
        answer.lines.forEach { line ->
            val start = line.timeMs
            val words = line.words.orEmpty()
            if (start == null) {
                builder.unsyncedLine(line.text)
            } else if (words.isNotEmpty()) {
                val lead = words.filterNot { it.background }.map { MlxWord(it.text, it.startMs, it.endMs) }
                val background = words.filter { it.background }.map { MlxWord(it.text, it.startMs, it.endMs) }
                if (lead.isNotEmpty()) {
                    val end = (line.endTimeMs ?: words.maxOf { it.endMs }).coerceAtLeast(start)
                    builder.line(start, end, line.agent, lead, background.takeIf { it.isNotEmpty() })
                } else {
                    // Keep background-only lines visible as a distinct background vocal.
                    val end = (line.endTimeMs ?: words.maxOf { it.endMs }).coerceAtLeast(start)
                    builder.line(start, end, line.agent, background, isBackground = true)
                }
            } else {
                val end = line.endTimeMs?.coerceAtLeast(start)
                if (end != null) builder.line(start, end, line.text, agentId = line.agent)
                else builder.line(start, line.text)
            }
            start?.let { time ->
                line.translation?.takeIf(String::isNotBlank)?.let { builder.translatedLine(time, it) }
                line.romanized?.takeIf(String::isNotBlank)?.let { builder.romanLine(time, it) }
            }
        }
        return builder.build()
    }

    @Serializable
    private data class LimusicLyricsAnswer(
        val lines: List<LimusicLine> = emptyList(),
        val authors: List<String> = emptyList(),
        val singers: Map<String, String> = emptyMap(),
        val instrumental: Boolean = false,
    )

    @Serializable
    private data class LimusicLine(
        @SerialName("time_ms") val timeMs: Long? = null,
        @SerialName("end_time_ms") val endTimeMs: Long? = null,
        val text: String = "",
        val words: List<LimusicWord>? = null,
        val translation: String? = null,
        val romanized: String? = null,
        val agent: String? = null,
    )

    @Serializable
    private data class LimusicWord(
        val text: String,
        @SerialName("start_ms") val startMs: Long,
        @SerialName("end_ms") val endMs: Long,
        val bg: Boolean = false,
        @SerialName("is_background") val isBackground: Boolean = false,
    ) {
        val background: Boolean get() = bg || isBackground
    }

    private companion object {
        const val BASE_URL = "https://lyrics.limusic.app"
        const val USER_AGENT = "Versa/lyrics (LiMusic compatible)"
        const val MAX_RESPONSE_BYTES = 2 * 1024 * 1024
        const val REQUEST_TIMEOUT_MS = 2_000L
        val YOUTUBE_ID = Regex("^[A-Za-z0-9_-]{11}$")
    }
}
