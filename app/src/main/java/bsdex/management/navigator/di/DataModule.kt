package bsdex.management.navigator.di

import bsdex.management.navigator.data.repository.BookingRepository
import bsdex.management.navigator.data.repository.ELABEOnboardingRepo
import bsdex.management.navigator.data.repository.ServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        ELABEOnboardingRepo(
            elabeOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ServiceRepository() }

    single{
        BookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}