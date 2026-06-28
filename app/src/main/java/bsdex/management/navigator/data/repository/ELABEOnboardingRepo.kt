package bsdex.management.navigator.data.repository

import bsdex.management.navigator.data.datastore.ELABEOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ELABEOnboardingRepo(
    private val elabeOnboardingStoreManager: ELABEOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return elabeOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            elabeOnboardingStoreManager.setOnboardedState(state)
        }
    }
}