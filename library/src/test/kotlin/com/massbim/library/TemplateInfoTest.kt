package com.massbim.library

import org.junit.Assert.assertEquals
import org.junit.Test

class TemplateInfoTest {
    @Test
    fun greeting_returnsExpectedMessage() {
        assertEquals("Halo, Android dari Massbim Dev!", TemplateInfo.greeting("Android"))
    }
}
