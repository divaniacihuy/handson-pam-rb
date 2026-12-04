package com.itera.pam.p11.latihan

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// Hands-on 2: Test Double — Fake ClockProvider
// TestTimeSource adalah "jam palsu" yang hanya maju kalau kita suruh,
// jadi hasil test selalu sama (deterministik), tidak flaky.

// Semua fungsi TimeSource (termasuk markNow) didelegasikan ke `source`
class FakeClockProvider(
    val source: TestTimeSource = TestTimeSource()
) : ClockProvider, TimeSource by source

class SessionLoggerTest {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // Arrange
        val fakeClock = FakeClockProvider()
        val logger = SessionLogger(fakeClock)
        logger.startSession()

        // Act: majukan jam palsu 5 detik, tanpa benar-benar menunggu
        fakeClock.source += 5.seconds
        val durasi = logger.endSession()

        // Assert
        assertEquals(5.seconds, durasi)
    }

    @Test
    fun sesiPanjangTetapTepatTanpaMenunggu() {
        // Arrange
        val fakeClock = FakeClockProvider()
        val logger = SessionLogger(fakeClock)
        logger.startSession()

        // Act: 30 menit "berlalu" seketika
        fakeClock.source += 30.minutes
        val durasi = logger.endSession()

        // Assert
        assertEquals(30.minutes, durasi)
    }
}