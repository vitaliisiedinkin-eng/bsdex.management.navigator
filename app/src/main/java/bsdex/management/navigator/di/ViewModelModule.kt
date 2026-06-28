package bsdex.management.navigator.di

import bsdex.management.navigator.ui.viewmodel.BookingViewModel
import bsdex.management.navigator.ui.viewmodel.CheckoutViewModel
import bsdex.management.navigator.ui.viewmodel.ELABEOnboardingVM
import bsdex.management.navigator.ui.viewmodel.ServiceDetailsViewModel
import bsdex.management.navigator.ui.viewmodel.ServiceViewModel
import bsdex.management.navigator.ui.viewmodel.ELABESplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        ELABESplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ELABEOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        BookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            bookingRepository = get(),
        )
    }
}