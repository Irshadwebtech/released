package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class EmployeeEntity(
  @PrimaryKey val employeeId: String,
  val fullName: String,
  val passwordHash: String,
  val department: String,
  val jobTitle: String,
  val cardNumber: String,
  val cardValidity: String,
  val workPermitExpiry: String,
  val insuranceClass: String,
  val leaveBalanceDays: Int,
  val phoneNumber: String,
  val email: String,
  val isActive: Boolean = true,
  val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "hr_requests")
data class HrRequestEntity(
  @PrimaryKey val id: String,
  val employeeId: String,
  val title: String,
  val sectorLabel: String,
  val status: String,
  val submittedDate: String,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "hr_appointments")
data class HrAppointmentEntity(
  @PrimaryKey val id: String,
  val employeeId: String,
  val department: String,
  val purpose: String,
  val dateLabel: String,
  val timeSlot: String,
  val branch: String,
  val bookingCode: String,
  val createdAt: Long = System.currentTimeMillis(),
)
