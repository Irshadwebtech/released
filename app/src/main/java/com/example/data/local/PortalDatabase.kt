package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [EmployeeEntity::class, HrRequestEntity::class, HrAppointmentEntity::class],
  version = 2,
  exportSchema = false,
)
abstract class PortalDatabase : RoomDatabase() {
  abstract fun employeeDao(): EmployeeDao
  abstract fun hrRequestDao(): HrRequestDao
  abstract fun hrAppointmentDao(): HrAppointmentDao

  companion object {
    @Volatile
    private var INSTANCE: PortalDatabase? = null

    fun getInstance(context: Context): PortalDatabase {
      return INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          PortalDatabase::class.java,
          "hr_portal_database",
        )
          .fallbackToDestructiveMigration(dropAllTables = true)
          .build()
          .also { INSTANCE = it }
      }
    }
  }
}
