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
    assertTrue(SafleRepository.top10Cases.isNotEmpty())

    val foundCases = SafleRepository.searchCases("UNGRD")
    assertTrue(foundCases.isNotEmpty())

    val guajiraCases = SafleRepository.searchCases(query = "", departmentFilter = "La Guajira")
    assertTrue(guajiraCases.isNotEmpty())
    assertTrue(guajiraCases.any { it.department == "La Guajira" })

    val breakdown = SafleRepository.getDepartmentBreakdown()
    assertTrue(breakdown.isNotEmpty())
  }

  @Test
  fun `verify room persistence initialization`() = kotlinx.coroutines.test.runTest {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val roomRepo = com.example.data.local.RoomSafleRepository.getInstance(context)
    roomRepo.synchronizeLocalData(simulateNetworkDelay = false)
    val casesCount = com.example.data.local.SafleRoomDatabase.getDatabase(context).forensicDao().getCasesCount()
    assertEquals(59, casesCount)
  }
}

