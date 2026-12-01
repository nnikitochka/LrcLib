package su.nnedition.lrclib.line

data class LyricLine(
    var timing: Long,
    var text: String,
) : Line {
    fun serialize(): String {
        val minutes = (timing / 60000).toInt()
        val seconds = ((timing / 1000) % 60).toInt()
        val milliseconds = timing % 1000
        val fraction = when {
            milliseconds == 0L -> ""
            milliseconds % 10 == 0L -> "." + (milliseconds / 10).toString().padStart(2, '0')
            else -> "." + milliseconds.toString().padStart(3, '0')
        }
        val minuteText = minutes.toString().padStart(2, '0')
        val secondText = seconds.toString().padStart(2, '0')
        return "[$minuteText:$secondText$fraction] $text"
    }
}