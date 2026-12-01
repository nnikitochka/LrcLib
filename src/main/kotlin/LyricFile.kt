package su.nnedition.lrclib

import su.nnedition.lrclib.line.Line
import java.io.File

class LyricFile(
    lines: List<Line>
) : Lyric(lines) {
    fun save(file: File) {
        file.writeText(serialize())
    }

    companion object {
        @JvmStatic
        fun load(file: File): LyricFile {
            require(file.exists()) { "File ${file.absolutePath} does not exist." }

            val lines = file.readLines()

            return LyricFile(LyricParser.parse(lines))
        }
    }
}