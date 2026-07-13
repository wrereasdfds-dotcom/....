package ma.forevertechnology.missionflow.domain.usecase

import app.cash.turbine.test
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import ma.forevertechnology.missionflow.domain.model.Consultant
import ma.forevertechnology.missionflow.domain.model.Mission
import ma.forevertechnology.missionflow.domain.model.MissionStatus
import ma.forevertechnology.missionflow.domain.repository.MissionRepository
import org.junit.Assert.assertEquals
import org.junit.Test

class GetDashboardSummaryUseCaseTest {
    @Test
    fun `summary counts active, blocked and available consultants`() = runTest {
        val repository = FakeMissionRepository()
        val useCase = GetDashboardSummaryUseCase(repository)

        useCase().test {
            val summary = awaitItem()
            assertEquals(2, summary.activeMissions)
            assertEquals(1, summary.blockedMissions)
            assertEquals(1, summary.availableConsultants)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private class FakeMissionRepository : MissionRepository {
        private val missions = MutableStateFlow(
            listOf(
                mission("1", MissionStatus.IN_PROGRESS),
                mission("2", MissionStatus.BLOCKED),
                mission("3", MissionStatus.DELIVERED)
            )
        )
        private val consultants = MutableStateFlow(
            listOf(
                Consultant("c1", "Test Consultant", "Android", "Senior", "2026-08-01", 2000, listOf("Kotlin"))
            )
        )

        override fun observeMissions() = missions
        override fun observeConsultants() = consultants
        override fun observeMission(id: String) = MutableStateFlow(missions.value.firstOrNull { it.id == id })
        override suspend fun refreshMissions() = Unit
        override suspend fun refreshConsultants() = Unit
        override suspend fun updateMissionStatus(id: String, status: MissionStatus) = Unit
    }

    companion object {
        fun mission(id: String, status: MissionStatus) = Mission(
            id = id,
            title = "Mission $id",
            clientName = "Client",
            businessLine = "SI",
            status = status,
            stack = listOf("Kotlin"),
            monthlyOnsiteDate = "2026-08-01",
            nextAgileCeremony = "Daily",
            description = "Demo",
            riskLevel = 1
        )
    }
}
