package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {
  @Query("SELECT * FROM employees ORDER BY createdAt DESC")
  fun observeAllEmployees(): Flow<List<EmployeeEntity>>

  @Query("SELECT * FROM employees WHERE employeeId = :employeeId LIMIT 1")
  suspend fun getEmployeeById(employeeId: String): EmployeeEntity?

  @Query("SELECT * FROM employees WHERE employeeId = :loginId OR cardNumber = :loginId LIMIT 1")
  suspend fun getEmployeeByLoginId(loginId: String): EmployeeEntity?

  @Query("SELECT * FROM employees WHERE employeeId = :employeeId LIMIT 1")
  fun observeEmployeeById(employeeId: String): Flow<EmployeeEntity?>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertEmployee(employee: EmployeeEntity)

  @Query("DELETE FROM employees WHERE employeeId = :employeeId")
  suspend fun deleteEmployeeById(employeeId: String)
}

@Dao
interface HrRequestDao {
  @Query("SELECT * FROM hr_requests ORDER BY createdAt DESC")
  fun observeAllRequests(): Flow<List<HrRequestEntity>>

  @Query("SELECT * FROM hr_requests WHERE employeeId = :employeeId ORDER BY createdAt DESC")
  fun observeRequestsForEmployee(employeeId: String): Flow<List<HrRequestEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertRequest(request: HrRequestEntity)

  @Query("UPDATE hr_requests SET status = :status WHERE id = :id")
  suspend fun updateRequestStatus(id: String, status: String)
}

@Dao
interface HrAppointmentDao {
  @Query("SELECT * FROM hr_appointments WHERE employeeId = :employeeId ORDER BY createdAt DESC")
  fun observeAppointmentsForEmployee(employeeId: String): Flow<List<HrAppointmentEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertAppointment(appointment: HrAppointmentEntity)

  @Query("DELETE FROM hr_appointments WHERE id = :id")
  suspend fun deleteAppointmentById(id: String)
}
