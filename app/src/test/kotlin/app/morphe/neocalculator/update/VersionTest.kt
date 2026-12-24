package app.morphe.neocalculator.update

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VersionTest {
    @Test
    fun comparesNumbersAndNotText() {
        assertTrue(Version.isNewer("1.10.0", "1.9.0"))
        assertTrue(Version.isNewer("1.0.0", "0.1.0"))
        assertTrue(Version.isNewer("v1.0.1", "1.0.0"))
        assertFalse(Version.isNewer("1.9.0", "1.10.0"))
    }

    @Test
    fun sameVersionIsNotNewer() {
        assertFalse(Version.isNewer("1.0.0", "1.0.0"))
        assertFalse(Version.isNewer("1.1.0", "1.1.0-dev.2"))
    }

    @Test
    fun unknownVersionsAreNeverNewer() {
        assertFalse(Version.isNewer("latest", "1.0.0"))
        assertFalse(Version.isNewer("2.0.0", ""))
        assertFalse(Version.isNewer("99999999999.0.0", "1.0.0"))
    }
}
