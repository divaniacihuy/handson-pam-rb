package com.itera.pam.p11.latihan

import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

// Hands-on 3: Koin DI Module
class KoinModuleTest : KoinTest {

    // Diambil dari Koin, bukan dibuat sendiri dengan Counter() / SessionLogger(...)
    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        startKoin { modules(appModule) }
    }

    // Tanpa stopKoin, test berikutnya gagal dengan KoinAppAlreadyStartedException
    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun semuaDependencyDiAppModuleBerhasilDiResolve() {
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }

    @Test
    fun counterDariKoinBisaDipakai() {
        // Memastikan yang diberikan Koin benar-benar Counter yang berfungsi
        counter.increment()
        assertEquals(1, counter.value.value)
    }
}