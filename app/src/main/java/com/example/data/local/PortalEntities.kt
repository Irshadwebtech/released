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
  val issueDate: String = "13/02/2024",
  val workPermitExpiry: String,
  val insuranceClass: String,
  val leaveBalanceDays: Int,
  val phoneNumber: String,
  val email: String,
  val arabicName: String = "",
  val birthDate: String = "2000/01/01",
  val birthPlace: String = "الرياض",
  val nationality: String = "باكستان",
  val religion: String = "الإسلام",
  val employerId: String = "7052420382",
  val issuePlace: String = "شركة العلم لأمن المعلومات",
  val workLocation: String = "المنطقة الشرقية",
  val employerName: String = "شركة حنين سعد الفطيحي للمقاولات العامة",
  val copyNumber: String = "1",
  val photoPath: String = "",
  val passportNumber: String = "",
  val passportType: String = "Normal",
  val passportIssueDate: String = "07/12/2023",
  val passportExpiryDate: String = "06/12/2033",
  val passportIssueCity: String = "باكستان",
  val passportDeposit: String = "SAR 0.00",
  val passportStatus: String = "-",
  val borderNumber: String = "",
  val vehicleDetails: String = "",
  val trafficViolationsCount: Int = 0,
  val trafficViolationsAmountSar: Int = 0,
  val familyMembersCount: Int = 0,
  val domesticWorkersCount: Int = 0,
  val absherReportCode: String = "",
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
