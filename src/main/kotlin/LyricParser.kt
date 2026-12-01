package su.nnedition.lrclib

import su.nnedition.lrclib.line.BlankLine
import su.nnedition.lrclib.line.Line
import su.nnedition.lrclib.line.LyricLine
import su.nnedition.lrclib.line.MetaLine
import su.nnedition.lrclib.line.TextLine
import java.util.regex.Pattern

object LyricParser {
    private val metaPattern = Pattern.compile("^\\[(\\w+):(.*)]$")
    private val lyricPattern = Pattern.compile("\\[(\\d{2}):(\\d{2})(\\.\\d{2,3})?]")
    private val lyricRegex = this.lyricPattern.toRegex()

    fun parse(lines: List<String>): List<Line> = lines.mapIndexed { _, line -> readLine(line) }

    fun readLine(line: String): Line {
        if (line.isBlank()) return BlankLine()

        val lyricMatcher = lyricPattern.matcher(line)
        if (lyricMatcher.find()) {
            val minutes = lyricMatcher.group(1).toInt()
            lyricMatcher.group(2).toInt().takeIf { it < 60 }?.let { seconds ->
                val milliSeconds = lyricMatcher.group(3)?.substring(1)?.toIntOrNull() ?: 0

                val text = line.replace(lyricRegex, "").trim()

                val timing = (minutes * 60 + seconds) * 1000L + milliSeconds

                return LyricLine(timing, text)
            }
        }

        val metaMatcher = metaPattern.matcher(line)
        if (metaMatcher.matches()) {
            val key = metaMatcher.group(1)
            val value = metaMatcher.group(2)
            return MetaLine.fromKey(key, value) ?: MetaLine(key, value)
        }

        return TextLine(line)
    }
}