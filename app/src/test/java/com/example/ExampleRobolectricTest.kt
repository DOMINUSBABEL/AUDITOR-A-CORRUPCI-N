package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.SafleRepository
import com.example.model.JurisdictionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("SAFLE-2026", appName)
  }

  @Test
  fun `verify forensic data integrity`() {
    assertEquals(9, SafleRepository.allBehaviors.size)
    assertEquals(59, SafleRepository.allCases.size)
    assertEquals(23, SafleRepository.eliteCases.size)
    assertEquals(20, SafleRepository.ministersReports.size)
    assertEquals(10, SafleRepository.top10Cases.size)

    val foundCases = SafleRepository.searchCases("UNGRD")
    assertTrue(foundCases.isNotEmpty())
  }
}

