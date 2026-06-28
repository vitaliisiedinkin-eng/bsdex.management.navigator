package bsdex.management.navigator.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import bsdex.management.navigator.data.dao.BookingDao
import bsdex.management.navigator.data.database.converter.Converters
import bsdex.management.navigator.data.entity.BookingEntity

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ELABEDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

