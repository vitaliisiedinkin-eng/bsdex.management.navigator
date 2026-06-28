package bsdex.management.navigator.di

import androidx.room.Room
import bsdex.management.navigator.data.database.ELABEDatabase
import org.koin.dsl.module

private const val DB_NAME = "elabe_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = ELABEDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<ELABEDatabase>().bookingDao()}

}