package su.nnedition.lrclib

import su.nnedition.lrclib.line.Line
import su.nnedition.lrclib.line.LyricLine
import su.nnedition.lrclib.line.MetaLine

open class Lyric(
    lines: List<Line>
) {
    var lyric: MutableList<LyricLine> = lines
        .filterIsInstance<LyricLine>()
        .sortedBy { it.timing }
        .toMutableList()

    var meta: LyricMeta = LyricMeta().also { meta ->
        lines.forEach { line ->
            when (line) {
                is MetaLine.Artists -> meta.artists = line.value.split(", ").toMutableList()
                is MetaLine.Title -> meta.title = line.value
                is MetaLine.Album -> meta.album = line.value
                is MetaLine.Writers -> meta.writers = line.value.split(", ").toMutableList()
                is MetaLine.Offset -> meta.offset = line.value.toLongOrNull()
                is MetaLine -> meta.other[line.key] = line.value
            }
        }
    }

    fun serialize(): String = buildString {
        meta.artists.takeIf { it.isNotEmpty() }?.let {
            appendLine("[ar:${it.joinToString(", ")}]")
        }
        meta.title?.let { appendLine("[ti:$it]") }
        meta.album?.let { appendLine("[al:$it]") }
        meta.writers.takeIf { it.isNotEmpty() }?.let {
            appendLine("[by:${it.joinToString(", ")}]")
        }
        meta.offset?.let { appendLine("[offset:$it]") }
        meta.other.forEach { appendLine("[${it.key}:${it.value}]") }

        appendLine()

        lyric.sortedBy { it.timing }.forEach { appendLine(it.serialize()) }
    }
}