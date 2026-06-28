package bsdex.management.navigator.di

import bsdex.management.navigator.data.datastore.ELABEOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { ELABEOnboardingPrefs(androidContext()) }
}