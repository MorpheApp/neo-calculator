package app.morphe.neocalculator.update

object Version {
    private val NUMBERS = Regex("""v?(\d+)\.(\d+)\.(\d+)""")

    /** Returns false when one of them is not a version number. Text after the numbers is ignored. */
    fun isNewer(version: String, installed: String): Boolean {
        val new = numbers(version) ?: return false
        val old = numbers(installed) ?: return false
        return compareValuesBy(new, old, { it[0] }, { it[1] }, { it[2] }) > 0
    }

    private fun numbers(version: String): List<Int>? {
        val groups = NUMBERS.matchAt(version, 0)?.groupValues ?: return null
        return groups.drop(1).map { it.toIntOrNull() ?: return null }
    }
}
