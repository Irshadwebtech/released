package com.example.data.local

import kotlinx.coroutines.flow.Flow

class PortalRepository(
  private val employeeDao: EmployeeDao,
  private val hrRequestDao: HrRequestDao,
  private val hrAppointmentDao: HrAppointmentDao,
) {
  val allEmployees: Flow<List<EmployeeEntity>> = employeeDao.observeAllEmployees()
  val allRequests: Flow<List<HrRequestEntity>> = hrRequestDao.observeAllRequests()

  fun observeEmployee(employeeId: String): Flow<EmployeeEntity?> =
    employeeDao.observeEmployeeById(employeeId)

  fun observeEmployeeRequests(employeeId: String): Flow<List<HrRequestEntity>> =
    hrRequestDao.observeRequestsForEmployee(employeeId)

  fun observeEmployeeAppointments(employeeId: String): Flow<List<HrAppointmentEntity>> =
    hrAppointmentDao.observeAppointmentsForEmployee(employeeId)

  suspend fun authenticateEmployee(employeeId: String, rawPassword: String): EmployeeEntity? {
    val employee = employeeDao.getEmployeeById(employeeId.trim()) ?: return null
    if (!employee.isActive) return null
    return if (PasswordHasher.verify(rawPassword, employee.passwordHash)) employee else null
  }

  suspend fun getEmployee(employeeId: String): EmployeeEntity? =
    employeeDao.getEmployeeById(employeeId.trim())

  suspend fun saveEmployee(employee: EmployeeEntity) = employeeDao.upsertEmployee(employee)

  suspend fun deleteEmployee(employeeId: String) = employeeDao.deleteEmployeeById(employeeId)

  suspend fun submitRequest(request: HrRequestEntity) = hrRequestDao.upsertRequest(request)

  suspend fun updateRequestStatus(requestId: String, status: String) =
    hrRequestDao.updateRequestStatus(requestId, status)

  suspend fun bookAppointment(appointment: HrAppointmentEntity) =
    hrAppointmentDao.insertAppointment(appointment)

  suspend fun cancelAppointment(id: String) = hrAppointmentDao.deleteAppointmentById(id)
}
