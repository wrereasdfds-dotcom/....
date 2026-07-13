package ma.forevertechnology.missionflow.domain.usecase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import ma.forevertechnology.missionflow.domain.model.Consultant
import ma.forevertechnology.missionflow.domain.model.Mission
import ma.forevertechnology.missionflow.domain.model.MissionStatus
import ma.forevertechnology.missionflow.domain.repository.MissionRepository
import org.junit.Assert.assertEquals
import org.junit.Test

class UpdateMissionStatusUseCaseTest {
    @Test
    fun `updates mission status through repository`() = runTest {
        val repository = RecordingRepository()
        val useCase = UpdateMissionStatusUseCase(repository)

        useCase("MIS-001", MissionStatus.DELIVERED)

        assertEquals("MIS-001", repository.lastId)
        assertEquals(MissionStatus.DELIVERED, repository.lastStatus)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `throws when mission id is blank`() = runTest {
        UpdateMissionStatusUseCase(RecordingRepository())("", MissionStatus.DELIVERED)
    }

    private class RecordingRepository : MissionRepository {
        var lastId: String? = null
        var lastStatus: MissionStatus? = null
        override fun observeMissions() = MutableStateFlow(emptyList<Mission>())
        override fun observeConsultants() = MutableStateFlow(emptyList<Consultant>())
        override fun observeMission(id: String) = MutableStateFlow<Mission?>(null)
        override suspend fun refreshMissions() = Unit
        override suspend fun refreshConsultants() = Unit
        override suspend fun updateMissionStatus(id: String, status: MissionStatus) {
            lastId = id
            lastStatus = status
        }
    }
}
