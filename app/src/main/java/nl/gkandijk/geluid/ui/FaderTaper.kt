package nl.gkandijk.geluid.ui

/**
 * Mengtafel-schaal voor faders: veel ruimte rond 0 dB, ingedrukt richting -100 dB.
 * Zet dB om naar een schuifpositie (0..1) en terug, via lineaire interpolatie tussen vaste punten.
 */
object FaderTaper {
    private val db = floatArrayOf(-100f, -60f, -40f, -20f, -10f, 0f, 12f)
    private val pos = floatArrayOf(0f, 0.08f, 0.2f, 0.42f, 0.6f, 0.8f, 1f)

    fun toPos(value: Float): Float = interpolate(value, db, pos)

    fun toDb(position: Float): Float = interpolate(position, pos, db)

    private fun interpolate(x: Float, xs: FloatArray, ys: FloatArray): Float {
        val last = xs.size - 1
        // Buiten de tabel: doortrekken met de helling van het laatste/eerste stuk.
        val i = when {
            x <= xs[0] -> 0
            x >= xs[last] -> last - 1
            else -> (0 until last).first { x < xs[it + 1] }
        }
        val t = (x - xs[i]) / (xs[i + 1] - xs[i])
        return ys[i] + t * (ys[i + 1] - ys[i])
    }
}
