package bsdex.management.navigator

import android.app.Application
import bsdex.management.navigator.di.dataModule
import bsdex.management.navigator.di.dispatcherModule
import bsdex.management.navigator.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class ServiceApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@ServiceApplication)
            modules(appModules)
        }
    }
}