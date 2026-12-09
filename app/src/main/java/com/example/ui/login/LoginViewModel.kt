package com.example.ui.login

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.EmployeeEntity
import com.example.data.local.HrAppointmentEntity
import com.example.data.local.HrRequestEntity
import com.example.data.local.PasswordHasher
import com.example.data.local.PortalDatabase
import com.example.data.local.PortalRepository
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class PortalDestination {
  SPLASH,
  PRE_LOGIN,
  LOGIN,
  OTP_VERIFY,
  LOADING,
  HOME,
  SUPER_ADMIN,
}

enum class PortalTab {
  HOME,
  SERVICES,
  FAMILY,
  WORKERS,
  OTHER,
}

enum class AdminTab {
  EMPLOYEES,
  REQUESTS,
}

enum class GeneralServiceId {
  AUTHENTICATION,
  DIGITAL_DOCUMENTS,
  EMPLOYEE_CARD,
  DIGITAL_IDENTITY,
  LEAVE_ATTENDANCE,
  PAYSLIPS_BENEFITS,
}

enum class HrSectorId {
  CIVIL_AFFAIRS,
  PASSPORTS,
  TRAFFIC,
  FAMILY_WORKERS,
  ABSHER_REPORTS,
}

enum class InquiryType(val title: String, val hint: String) {
  TRAFFIC_VIOLATIONS("Traffic Violations", "Enter ID / Iqama or Violation number"),
  IQAMA_VALIDITY("Iqama & ID Validity", "Enter Resident ID / Iqama number"),
  BORDER_NUMBER("Border Number", "Enter Passport number or Border ref"),
  REPORT_VERIFY("Absher Report / Hajj", "Enter Absher Report or Permit code"),
}

data class HrServiceItem(
  val id: String,
  val sector: HrSectorId,
  val title: String,
  val subtitle: String,
  val badge: String? = null,
)

data class HrRequestRecord(
  val id: String,
  val employeeId: String,
  val title: String,
  val sectorLabel: String,
  val status: String,
  val submittedDate: String,
  val notes: String = "",
)

data class HrAppointment(
  val id: String,
  val department: String,
  val purpose: String,
  val dateLabel: String,
  val timeSlot: String,
  val branch: String,
  val bookingCode: String,
)

data class EmployeeFormState(
  val isOpen: Boolean = false,
  val isEditing: Boolean = false,
  val employeeId: String = "",
  val password: String = "",
  val fullName: String = "",
  val arabicName: String = "",
  val department: String = "Corporate Operations",
  val jobTitle: String = "عامل إنشاءات",
  val cardNumber: String = "",
  val cardValidity: String = "2027/01/17",
  val issueDate: String = "13/02/2024",
  val birthDate: String = "2003/03/15",
  val birthPlace: String = "باكستان",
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
  val trafficViolationsCount: String = "0",
  val trafficViolationsAmountSar: String = "0",
  val familyMembersCount: String = "0",
  val domesticWorkersCount: String = "0",
  val absherReportCode: String = "",
  val workPermitExpiry: String = "Dec 2027",
  val insuranceClass: String = "Class A · Active",
  val leaveBalanceDays: String = "18",
  val phoneNumber: String = "",
  val email: String = "",
  val isActive: Boolean = true,
  val errorMessage: String? = null,
)

data class AssignedCredentialsInfo(
  val fullName: String,
  val idNumber: String,
  val password: String,
)

data class LoginUiState(
  val destination: PortalDestination = PortalDestination.SPLASH,
  val activeTab: PortalTab = PortalTab.HOME,
  val adminTab: AdminTab = AdminTab.EMPLOYEES,
  val adminSearchQuery: String = "",
  val employeeForm: EmployeeFormState = EmployeeFormState(),
  val assignedCredentialsPopup: AssignedCredentialsInfo? = null,
  val previewCardEmployee: EmployeeEntity? = null,
  val username: String = "",
  val password: String = "",
  val doNotLogout: Boolean = true,
  val isStayLoggedInDialogOpen: Boolean = false,
  val pendingStayLoginEmpId: String? = null,
  val isPasswordVisible: Boolean = false,
  val usernameError: String? = null,
  val passwordError: String? = null,
  val pendingAuthEmployeeId: String? = null,
  val generatedOtp: String = "",
  val otpInput: String = "",
  val otpError: String? = null,
  val otpSecondsRemaining: Int = 60,
  val isForgotPasswordDialogOpen: Boolean = false,
  val forgotPasswordInput: String = "",
  val isNafathDialogOpen: Boolean = false,
  val signedInUser: String? = null,
  val selectedServiceId: GeneralServiceId? = null,
  val isViewAllOpen: Boolean = false,
  val serviceSearchQuery: String = "",
  val familySearchQuery: String = "",
  val workersSearchQuery: String = "",
  val otherSearchQuery: String = "",
  val expandedSector: HrSectorId = HrSectorId.PASSPORTS,
  val activeHrService: HrServiceItem? = null,
  val requestNotes: String = "",
  val isBookAppointmentOpen: Boolean = false,
  val isAppointmentsModalOpen: Boolean = false,
  val isInquiriesModalOpen: Boolean = false,
  val isRequestsModalOpen: Boolean = false,
  val isSettingsOpen: Boolean = false,
  val isNotificationsModalOpen: Boolean = false,
  val isSupportSheetOpen: Boolean = false,
  val isImportantUpdatesDismissed: Boolean = false,
  val isPersonaliseSpaceDismissed: Boolean = false,
  val useBiometrics: Boolean = true,
  val blurImages: Boolean = false,
  val appLanguage: String = "English",
  val calendarType: String = "Gregorian",
  val selectedBookingDept: String = "Civil Affairs (الأحوال المدنية)",
  val selectedBookingSlot: String = "Tomorrow · 10:00 AM",
  val selectedInquiryType: InquiryType = InquiryType.IQAMA_VALIDITY,
  val certificateVerifyInput: String = "",
  val certificateVerifyResult: String? = null,
  val snackbarMessage: String? = null,
)

val AllHrServicesCatalog: List<HrServiceItem> =
  listOf(
    HrServiceItem(
      id = "absher_travel",
      sector = HrSectorId.PASSPORTS,
      title = "Absher Travel",
      subtitle = "Fast-track border & airport digital travel declaration (أبشر سفر)",
      badge = "Active",
    ),
    HrServiceItem(
      id = "civil_newborn",
      sector = HrSectorId.CIVIL_AFFAIRS,
      title = "Register Newborn",
      subtitle = "Register birth certificate and update household family registry",
    ),
    HrServiceItem(
      id = "traffic_license",
      sector = HrSectorId.TRAFFIC,
      title = "Renew Driving License",
      subtitle = "Renew driving license or manage authorized vehicle drivers (المرور)",
    ),
    HrServiceItem(
      id = "jawazat_iqama",
      sector = HrSectorId.PASSPORTS,
      title = "Renew Resident ID",
      subtitle = "Renew Iqama validity and update residency card electronically (الجوازات)",
      badge = "Popular",
    ),
    HrServiceItem(
      id = "auth_services",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Authentication Services",
      subtitle = "Approve digital signatures, electronic requests & SIM verification",
      badge = "Instant",
    ),
    HrServiceItem(
      id = "update_photo",
      sector = HrSectorId.CIVIL_AFFAIRS,
      title = "Update Resident Photo",
      subtitle = "Submit updated biometric portrait for Resident ID (هوية مقيم)",
    ),
    HrServiceItem(
      id = "minor_accident",
      sector = HrSectorId.TRAFFIC,
      title = "Report Minor Accident",
      subtitle = "Report minor vehicle collision without injuries directly via Absher",
    ),
    HrServiceItem(
      id = "jawazat_passport",
      sector = HrSectorId.PASSPORTS,
      title = "Update Passport Information",
      subtitle = "Update passport number, issuing/expiry dates & travel records",
    ),
    HrServiceItem(
      id = "jawazat_exit",
      sector = HrSectorId.PASSPORTS,
      title = "Exit / Re-Entry & Visit Visa",
      subtitle = "Issue, extend, or cancel exit/re-entry and visit travel visas",
      badge = "Popular",
    ),
    HrServiceItem(
      id = "traffic_violations",
      sector = HrSectorId.TRAFFIC,
      title = "Traffic Violations & Objections",
      subtitle = "Check registered traffic fines, payment status, or submit an objection",
      badge = "Instant",
    ),
    HrServiceItem(
      id = "traffic_istimara",
      sector = HrSectorId.TRAFFIC,
      title = "Vehicle Registration (Istimara)",
      subtitle = "Renew vehicle registration, inspection status, and insurance link",
    ),
    HrServiceItem(
      id = "absher_tafweed",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Manage Authorizations",
      subtitle = "Authorize trusted representatives for documents, vehicles & offices",
    ),
    HrServiceItem(
      id = "doc_delivery",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Document Delivery",
      subtitle = "Request postal delivery for issued passports & resident cards",
    ),
    HrServiceItem(
      id = "visit_visa",
      sector = HrSectorId.PASSPORTS,
      title = "Manage Visit Visa",
      subtitle = "Extend family or business visit visas and view entry status",
    ),
    HrServiceItem(
      id = "activation_sites",
      sector = HrSectorId.CIVIL_AFFAIRS,
      title = "Absher Activation Sites",
      subtitle = "Locate nearest self-service kiosk or Civil Affairs activation point",
    ),
    HrServiceItem(
      id = "qabul_requests",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Manage Qabul Requests",
      subtitle = "Review and confirm pending unified admissions (قبول) requests",
    ),
    HrServiceItem(
      id = "birth_cert",
      sector = HrSectorId.CIVIL_AFFAIRS,
      title = "Birth Certificates Services",
      subtitle = "Request printed or digital verified birth certificate copy",
    ),
    HrServiceItem(
      id = "death_cert",
      sector = HrSectorId.CIVIL_AFFAIRS,
      title = "Death Certificates Services",
      subtitle = "Request official electronic death certificate documentation",
    ),
    HrServiceItem(
      id = "gov_payments",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Government Payments",
      subtitle = "View SADAD payment fees, refunds & official receipt history",
    ),
    HrServiceItem(
      id = "family_dependents",
      sector = HrSectorId.FAMILY_WORKERS,
      title = "Family Members & Dependents",
      subtitle = "Manage spouse/children Iqamas, visitor visa extensions & passports",
    ),
    HrServiceItem(
      id = "family_workers",
      sector = HrSectorId.FAMILY_WORKERS,
      title = "Domestic Workers Management",
      subtitle = "Renew domestic worker Iqama, issue travel visas & sponsorship transfer",
    ),
    HrServiceItem(
      id = "absher_report",
      sector = HrSectorId.ABSHER_REPORTS,
      title = "Issue Official Absher Report",
      subtitle = "Generate verified electronic Absher report with reference QR code",
      badge = "Instant",
    ),
  )

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModel(application: Application) : AndroidViewModel(application) {

  companion object {
    private const val SUPER_ADMIN_USERNAME = "AD"
    private val SUPER_ADMIN_PASSWORD_HASH = PasswordHasher.hash("02107513")
  }

  private val repository: PortalRepository =
    PortalDatabase.getInstance(application).let { db ->
      PortalRepository(db.employeeDao(), db.hrRequestDao(), db.hrAppointmentDao())
    }

  private val _uiState = MutableStateFlow(LoginUiState())
  val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

  private val signedInIdFlow = MutableStateFlow<String?>(null)
  private var otpTimerJob: Job? = null

  init {
    viewModelScope.launch {
      delay(900L)
      if (_uiState.value.destination == PortalDestination.SPLASH) {
        _uiState.update { it.copy(destination = PortalDestination.PRE_LOGIN) }
      }
    }
  }

  val allEmployees: StateFlow<List<EmployeeEntity>> =
    repository.allEmployees.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val allRequests: StateFlow<List<HrRequestEntity>> =
    repository.allRequests.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val currentEmployee: StateFlow<EmployeeEntity?> =
    signedInIdFlow
      .flatMapLatest { id -> if (id == null) flowOf(null) else repository.observeEmployee(id) }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

  val employeeRequests: StateFlow<List<HrRequestRecord>> =
    signedInIdFlow
      .flatMapLatest { id ->
        if (id == null) flowOf(emptyList()) else repository.observeEmployeeRequests(id)
      }
      .flatMapLatest { list ->
        flowOf(
          list.map {
            HrRequestRecord(
              id = it.id,
              employeeId = it.employeeId,
              title = it.title,
              sectorLabel = it.sectorLabel,
              status = it.status,
              submittedDate = it.submittedDate,
              notes = it.notes,
            )
          }
        )
      }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val employeeAppointments: StateFlow<List<HrAppointment>> =
    signedInIdFlow
      .flatMapLatest { id ->
        if (id == null) flowOf(emptyList()) else repository.observeEmployeeAppointments(id)
      }
      .flatMapLatest { list ->
        flowOf(
          list.map {
            HrAppointment(
              id = it.id,
              department = it.department,
              purpose = it.purpose,
              dateLabel = it.dateLabel,
              timeSlot = it.timeSlot,
              branch = it.branch,
              bookingCode = it.bookingCode,
            )
          }
        )
      }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // --- Pre-Login Navigation ---

  fun onNavigateToLogin() {
    _uiState.update {
      it.copy(
        destination = PortalDestination.LOGIN,
        usernameError = null,
        passwordError = null,
      )
    }
  }

  fun onBackToPreLogin() {
    _uiState.update {
      it.copy(
        destination = PortalDestination.PRE_LOGIN,
        usernameError = null,
        passwordError = null,
        isStayLoggedInDialogOpen = false,
        pendingStayLoginEmpId = null,
      )
    }
  }

  fun onOpenNafathDialog() {
    _uiState.update { it.copy(isNafathDialogOpen = true) }
  }

  fun onDismissNafathDialog() {
    _uiState.update { it.copy(isNafathDialogOpen = false) }
  }

  // --- Authentication & Local OTP ---

  fun onUsernameChange(value: String) {
    _uiState.update { it.copy(username = value, usernameError = null) }
  }

  fun onPasswordChange(value: String) {
    _uiState.update { it.copy(password = value, passwordError = null) }
  }

  fun onToggleDoNotLogout() {
    _uiState.update { it.copy(doNotLogout = !it.doNotLogout) }
  }

  fun onTogglePasswordVisibility() {
    _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
  }

  fun onLoginClick(
    emptyUsernameMsg: String,
    emptyPasswordMsg: String,
    invalidCredentialsMsg: String,
  ) {
    val current = _uiState.value
    val trimmedUser = current.username.trim()
    val userErr = if (trimmedUser.isEmpty()) emptyUsernameMsg else null
    val passErr = if (current.password.isEmpty()) emptyPasswordMsg else null

    if (userErr != null || passErr != null) {
      _uiState.update { it.copy(usernameError = userErr, passwordError = passErr) }
      return
    }

    // Super Admin credentials fixed in app (hidden from all user-facing UI)
    if (
      trimmedUser == SUPER_ADMIN_USERNAME &&
        PasswordHasher.verify(current.password, SUPER_ADMIN_PASSWORD_HASH)
    ) {
      otpTimerJob?.cancel()
      _uiState.update {
        it.copy(
          destination = PortalDestination.SUPER_ADMIN,
          adminTab = AdminTab.EMPLOYEES,
          password = "",
          isPasswordVisible = false,
          usernameError = null,
          passwordError = null,
          isStayLoggedInDialogOpen = false,
          pendingStayLoginEmpId = null,
        )
      }
      return
    }

    // Employee authentication against Room database -> triggers Stay Logged In confirm or Local OTP
    viewModelScope.launch {
      val employee = repository.authenticateEmployee(trimmedUser, current.password)
      if (employee == null) {
        _uiState.update { it.copy(passwordError = invalidCredentialsMsg) }
      } else if (_uiState.value.doNotLogout) {
        _uiState.update {
          it.copy(
            isStayLoggedInDialogOpen = true,
            pendingStayLoginEmpId = employee.employeeId,
            usernameError = null,
            passwordError = null,
          )
        }
      } else {
        startLocalOtpChallenge(employee.employeeId)
      }
    }
  }

  fun onDismissStayLoggedInDialog() {
    _uiState.update {
      it.copy(
        isStayLoggedInDialogOpen = false,
        pendingStayLoginEmpId = null,
      )
    }
  }

  fun onConfirmStayLoggedIn() {
    val empId = _uiState.value.pendingStayLoginEmpId ?: return
    _uiState.update {
      it.copy(
        isStayLoggedInDialogOpen = false,
        pendingStayLoginEmpId = null,
      )
    }
    startLocalOtpChallenge(empId)
  }

  private fun startLocalOtpChallenge(employeeId: String) {
    val otp = (1000..9999).random().toString()
    _uiState.update {
      it.copy(
        destination = PortalDestination.OTP_VERIFY,
        pendingAuthEmployeeId = employeeId,
        generatedOtp = otp,
        otpInput = "",
        otpError = null,
        otpSecondsRemaining = 60,
        password = "",
        isPasswordVisible = false,
        usernameError = null,
        passwordError = null,
      )
    }
    LocalOtpNotifier.showLocalOtpNotification(getApplication(), employeeId, otp)
    startOtpCountdown()
  }

  private fun startOtpCountdown() {
    otpTimerJob?.cancel()
    otpTimerJob =
      viewModelScope.launch {
        while (_uiState.value.otpSecondsRemaining > 0) {
          delay(1000L)
          _uiState.update { state ->
            state.copy(otpSecondsRemaining = (state.otpSecondsRemaining - 1).coerceAtLeast(0))
          }
        }
      }
  }

  fun onOtpInputChange(value: String) {
    val digitsOnly = value.filter { it.isDigit() }.take(4)
    _uiState.update { it.copy(otpInput = digitsOnly, otpError = null) }
  }

  fun onAutofillLocalOtp() {
    _uiState.update { it.copy(otpInput = it.generatedOtp, otpError = null) }
  }

  fun onResendOtp() {
    val otp = (1000..9999).random().toString()
    val empId = _uiState.value.pendingAuthEmployeeId.orEmpty()
    _uiState.update {
      it.copy(
        generatedOtp = otp,
        otpInput = "",
        otpError = null,
        otpSecondsRemaining = 60,
      )
    }
    if (empId.isNotEmpty()) {
      LocalOtpNotifier.showLocalOtpNotification(getApplication(), empId, otp)
    }
    startOtpCountdown()
  }

  fun onRepostLocalOtpNotification() {
    val current = _uiState.value
    val empId = current.pendingAuthEmployeeId ?: return
    if (current.generatedOtp.isNotEmpty()) {
      LocalOtpNotifier.showLocalOtpNotification(getApplication(), empId, current.generatedOtp)
    }
  }

  fun onVerifyOtpClick(invalidOtpMsg: String, expiredOtpMsg: String) {
    val current = _uiState.value
    if (current.otpSecondsRemaining <= 0) {
      _uiState.update { it.copy(otpError = expiredOtpMsg) }
      return
    }
    if (current.otpInput != current.generatedOtp) {
      _uiState.update { it.copy(otpError = invalidOtpMsg) }
      return
    }

    val empId = current.pendingAuthEmployeeId ?: return
    otpTimerJob?.cancel()
    signedInIdFlow.value = empId
    _uiState.update {
      it.copy(
        destination = PortalDestination.LOADING,
        pendingAuthEmployeeId = null,
        generatedOtp = "",
        otpInput = "",
        otpError = null,
        selectedServiceId = null,
        isViewAllOpen = false,
      )
    }
    viewModelScope.launch {
      delay(650L)
      _uiState.update {
        it.copy(
          destination = PortalDestination.HOME,
          activeTab = PortalTab.HOME,
          signedInUser = empId,
        )
      }
    }
  }

  fun onCancelOtpToLogin() {
    otpTimerJob?.cancel()
    _uiState.update {
      it.copy(
        destination = PortalDestination.LOGIN,
        pendingAuthEmployeeId = null,
        generatedOtp = "",
        otpInput = "",
        otpError = null,
      )
    }
  }

  // --- Super Admin Management ---

  fun onSelectAdminTab(tab: AdminTab) {
    _uiState.update { it.copy(adminTab = tab) }
  }

  fun onAdminSearchChange(query: String) {
    _uiState.update { it.copy(adminSearchQuery = query) }
  }

  fun onOpenAddEmployee() {
    _uiState.update {
      it.copy(
        employeeForm =
          EmployeeFormState(
            isOpen = true,
            isEditing = false,
          )
      )
    }
  }

  fun onOpenEditEmployee(employee: EmployeeEntity) {
    _uiState.update {
      it.copy(
        employeeForm =
          EmployeeFormState(
            isOpen = true,
            isEditing = true,
            employeeId = employee.employeeId,
            password = "",
            fullName = employee.fullName,
            arabicName = employee.arabicName,
            department = employee.department,
            jobTitle = employee.jobTitle,
            cardNumber = employee.cardNumber,
            cardValidity = employee.cardValidity,
            issueDate = employee.issueDate,
            birthDate = employee.birthDate,
            birthPlace = employee.birthPlace,
            nationality = employee.nationality,
            religion = employee.religion,
            employerId = employee.employerId,
            issuePlace = employee.issuePlace,
            workLocation = employee.workLocation,
            employerName = employee.employerName,
            copyNumber = employee.copyNumber,
            photoPath = employee.photoPath,
            passportNumber = employee.passportNumber,
            passportType = employee.passportType,
            passportIssueDate = employee.passportIssueDate,
            passportExpiryDate = employee.passportExpiryDate,
            passportIssueCity = employee.passportIssueCity,
            passportDeposit = employee.passportDeposit,
            passportStatus = employee.passportStatus,
            borderNumber = employee.borderNumber,
            vehicleDetails = employee.vehicleDetails,
            trafficViolationsCount = employee.trafficViolationsCount.toString(),
            trafficViolationsAmountSar = employee.trafficViolationsAmountSar.toString(),
            familyMembersCount = employee.familyMembersCount.toString(),
            domesticWorkersCount = employee.domesticWorkersCount.toString(),
            absherReportCode = employee.absherReportCode,
            workPermitExpiry = employee.workPermitExpiry,
            insuranceClass = employee.insuranceClass,
            leaveBalanceDays = employee.leaveBalanceDays.toString(),
            phoneNumber = employee.phoneNumber,
            email = employee.email,
            isActive = employee.isActive,
          )
      )
    }
  }

  fun onDismissEmployeeForm() {
    _uiState.update { it.copy(employeeForm = EmployeeFormState()) }
  }

  fun onUpdateEmployeeForm(transform: (EmployeeFormState) -> EmployeeFormState) {
    _uiState.update { it.copy(employeeForm = transform(it.employeeForm).copy(errorMessage = null)) }
  }

  fun onGenerateEmployeeId() {
    val generatedId = "260" + (1000000..9999999).random().toString()
    _uiState.update {
      it.copy(employeeForm = it.employeeForm.copy(employeeId = generatedId, errorMessage = null))
    }
  }

  fun onGenerateEmployeePassword() {
    val generatedPassword = (100000..999999).random().toString()
    _uiState.update {
      it.copy(employeeForm = it.employeeForm.copy(password = generatedPassword, errorMessage = null))
    }
  }

  fun onDismissAssignedCredentialsPopup() {
    _uiState.update { it.copy(assignedCredentialsPopup = null) }
  }

  fun onPickEmployeePhoto(uri: Uri) {
    viewModelScope.launch(Dispatchers.IO) {
      val app = getApplication<Application>()
      val photosDir = File(app.filesDir, "employee_photos").apply { mkdirs() }
      val destFile = File(photosDir, "emp_${System.currentTimeMillis()}.jpg")
      val savedPath =
        runCatching {
          app.contentResolver.openInputStream(uri)?.use { input ->
            destFile.outputStream().use { output -> input.copyTo(output) }
          }
          destFile.absolutePath
        }.getOrNull()
      if (!savedPath.isNullOrEmpty()) {
        _uiState.update {
          it.copy(employeeForm = it.employeeForm.copy(photoPath = savedPath))
        }
      }
    }
  }

  fun onSaveEmployeeForm(savedMessageTemplate: String) {
    val form = _uiState.value.employeeForm
    val empId = form.employeeId.trim()
    val name = form.fullName.trim()
    val rawPass = form.password

    when {
      empId.isEmpty() -> {
        _uiState.update {
          it.copy(employeeForm = form.copy(errorMessage = "Employee ID / Username is required"))
        }
        return
      }
      empId == SUPER_ADMIN_USERNAME -> {
        _uiState.update {
          it.copy(employeeForm = form.copy(errorMessage = "This ID is reserved. Choose another ID."))
        }
        return
      }
      name.isEmpty() -> {
        _uiState.update {
          it.copy(employeeForm = form.copy(errorMessage = "Full Name is required"))
        }
        return
      }
      !form.isEditing && rawPass.isEmpty() -> {
        _uiState.update {
          it.copy(employeeForm = form.copy(errorMessage = "Assign a password for this user"))
        }
        return
      }
    }

    viewModelScope.launch {
      val existing = repository.getEmployee(empId)
      if (!form.isEditing && existing != null) {
        _uiState.update {
          it.copy(employeeForm = form.copy(errorMessage = "A user with this ID already exists"))
        }
        return@launch
      }

      val resolvedHash =
        if (rawPass.isNotEmpty()) PasswordHasher.hash(rawPass)
        else existing?.passwordHash ?: PasswordHasher.hash("123456")

      val leaveDays = form.leaveBalanceDays.trim().toIntOrNull()?.coerceIn(0, 365) ?: 18
      val resolvedCardNo =
        form.cardNumber.trim().ifEmpty { "ID-2026-${empId.takeLast(6)}" }

      val entity =
        EmployeeEntity(
          employeeId = empId,
          fullName = name,
          passwordHash = resolvedHash,
          department = form.department.trim().ifEmpty { "Corporate Operations" },
          jobTitle = form.jobTitle.trim().ifEmpty { "عامل إنشاءات" },
          cardNumber = resolvedCardNo,
          cardValidity = form.cardValidity.trim().ifEmpty { "2027/01/17" },
          issueDate = form.issueDate.trim().ifEmpty { "13/02/2024" },
          workPermitExpiry = form.workPermitExpiry.trim().ifEmpty { "Dec 2027" },
          insuranceClass = form.insuranceClass.trim().ifEmpty { "Class A · Active" },
          leaveBalanceDays = leaveDays,
          phoneNumber = form.phoneNumber.trim(),
          email = form.email.trim(),
          arabicName = form.arabicName.trim(),
          birthDate = form.birthDate.trim().ifEmpty { "2003/03/15" },
          birthPlace = form.birthPlace.trim().ifEmpty { "باكستان" },
          nationality = form.nationality.trim().ifEmpty { "باكستان" },
          religion = form.religion.trim().ifEmpty { "الإسلام" },
          employerId = form.employerId.trim().ifEmpty { "7052420382" },
          issuePlace = form.issuePlace.trim().ifEmpty { "شركة العلم لأمن المعلومات" },
          workLocation = form.workLocation.trim().ifEmpty { "المنطقة الشرقية" },
          employerName = form.employerName.trim().ifEmpty { "شركة حنين سعد الفطيحي للمقاولات العامة" },
          copyNumber = form.copyNumber.trim().ifEmpty { "1" },
          photoPath = form.photoPath.trim(),
          passportNumber = form.passportNumber.trim(),
          passportType = form.passportType.trim().ifEmpty { "Normal" },
          passportIssueDate = form.passportIssueDate.trim().ifEmpty { "07/12/2023" },
          passportExpiryDate = form.passportExpiryDate.trim().ifEmpty { "06/12/2033" },
          passportIssueCity = form.passportIssueCity.trim().ifEmpty { form.nationality.trim().ifEmpty { "باكستان" } },
          passportDeposit = form.passportDeposit.trim().ifEmpty { "SAR 0.00" },
          passportStatus = form.passportStatus.trim().ifEmpty { "-" },
          borderNumber = form.borderNumber.trim(),
          vehicleDetails = form.vehicleDetails.trim(),
          trafficViolationsCount = form.trafficViolationsCount.trim().toIntOrNull()?.coerceAtLeast(0) ?: 0,
          trafficViolationsAmountSar = form.trafficViolationsAmountSar.trim().toIntOrNull()?.coerceAtLeast(0) ?: 0,
          familyMembersCount = form.familyMembersCount.trim().toIntOrNull()?.coerceAtLeast(0) ?: 0,
          domesticWorkersCount = form.domesticWorkersCount.trim().toIntOrNull()?.coerceAtLeast(0) ?: 0,
          absherReportCode = form.absherReportCode.trim(),
          isActive = form.isActive,
          createdAt = existing?.createdAt ?: System.currentTimeMillis(),
        )
      repository.saveEmployee(entity)
      _uiState.update {
        it.copy(
          employeeForm = EmployeeFormState(),
          assignedCredentialsPopup =
            if (rawPass.isNotEmpty()) {
              AssignedCredentialsInfo(
                fullName = name,
                idNumber = empId,
                password = rawPass,
              )
            } else {
              null
            },
          snackbarMessage = String.format(savedMessageTemplate, name),
        )
      }
    }
  }

  fun onPreviewEmployeeCard(employee: EmployeeEntity?) {
    _uiState.update { it.copy(previewCardEmployee = employee) }
  }

  fun onDeleteEmployee(employeeId: String, deletedMsg: String) {
    viewModelScope.launch {
      repository.deleteEmployee(employeeId)
      _uiState.update { it.copy(snackbarMessage = deletedMsg) }
    }
  }

  fun onUpdateRequestStatus(requestId: String, status: String, message: String) {
    viewModelScope.launch {
      repository.updateRequestStatus(requestId, status)
      _uiState.update { it.copy(snackbarMessage = message) }
    }
  }

  // --- Absher Portal Navigation, Search & Modals ---

  fun onSelectTab(tab: PortalTab) {
    _uiState.update {
      it.copy(
        activeTab = tab,
        selectedServiceId = null,
        isViewAllOpen = false,
      )
    }
  }

  fun onSelectService(serviceId: GeneralServiceId) {
    _uiState.update {
      it.copy(
        selectedServiceId = serviceId,
        isViewAllOpen = false,
      )
    }
  }

  fun onDismissServiceDetail() {
    _uiState.update { it.copy(selectedServiceId = null) }
  }

  fun onOpenViewAll() {
    _uiState.update { it.copy(isViewAllOpen = true) }
  }

  fun onDismissViewAll() {
    _uiState.update { it.copy(isViewAllOpen = false) }
  }

  fun onServiceSearchChange(query: String) {
    _uiState.update { it.copy(serviceSearchQuery = query) }
  }

  fun onFamilySearchChange(query: String) {
    _uiState.update { it.copy(familySearchQuery = query) }
  }

  fun onWorkersSearchChange(query: String) {
    _uiState.update { it.copy(workersSearchQuery = query) }
  }

  fun onOtherSearchChange(query: String) {
    _uiState.update { it.copy(otherSearchQuery = query) }
  }

  fun onToggleSector(sector: HrSectorId) {
    _uiState.update { it.copy(expandedSector = sector) }
  }

  fun onOpenHrService(service: HrServiceItem) {
    _uiState.update { it.copy(activeHrService = service, requestNotes = "") }
  }

  fun onOpenHrServiceById(serviceId: String) {
    val item = AllHrServicesCatalog.firstOrNull { it.id == serviceId } ?: return
    _uiState.update { it.copy(activeHrService = item, requestNotes = "") }
  }

  fun onOpenCustomServiceSheet(title: String, subtitle: String, sector: HrSectorId = HrSectorId.ABSHER_REPORTS) {
    val item =
      AllHrServicesCatalog.firstOrNull { it.title.equals(title, ignoreCase = true) }
        ?: HrServiceItem(
          id = title.lowercase().replace(" ", "_"),
          sector = sector,
          title = title,
          subtitle = subtitle,
        )
    _uiState.update { it.copy(activeHrService = item, requestNotes = "") }
  }

  fun onDismissHrService() {
    _uiState.update { it.copy(activeHrService = null, requestNotes = "") }
  }

  fun onRequestNotesChange(notes: String) {
    _uiState.update { it.copy(requestNotes = notes) }
  }

  fun onSubmitHrServiceRequest(message: String) {
    val current = _uiState.value
    val service = current.activeHrService ?: return
    val empId = current.signedInUser ?: return
    val sectorName =
      when (service.sector) {
        HrSectorId.CIVIL_AFFAIRS -> "Civil Affairs"
        HrSectorId.PASSPORTS -> "Passports (Jawazat)"
        HrSectorId.TRAFFIC -> "Traffic (Moroor)"
        HrSectorId.FAMILY_WORKERS -> "Family & Workers"
        HrSectorId.ABSHER_REPORTS -> "Absher Reports"
      }
    val newRecord =
      HrRequestEntity(
        id = "REQ-${(1000..9999).random()}",
        employeeId = empId,
        title = service.title,
        sectorLabel = sectorName,
        status = if (service.badge == "Instant") "Ready" else "Submitted",
        submittedDate = "Just now",
        notes = current.requestNotes.trim(),
      )
    viewModelScope.launch {
      repository.submitRequest(newRecord)
      _uiState.update {
        it.copy(
          activeHrService = null,
          requestNotes = "",
          snackbarMessage = message,
        )
      }
    }
  }

  fun onOpenAppointmentsModal() {
    _uiState.update { it.copy(isAppointmentsModalOpen = true) }
  }

  fun onDismissAppointmentsModal() {
    _uiState.update { it.copy(isAppointmentsModalOpen = false, isBookAppointmentOpen = false) }
  }

  fun onOpenInquiriesModal(type: InquiryType = InquiryType.BORDER_NUMBER) {
    _uiState.update {
      it.copy(
        isInquiriesModalOpen = true,
        selectedInquiryType = type,
        certificateVerifyResult = null,
      )
    }
  }

  fun onDismissInquiriesModal() {
    _uiState.update { it.copy(isInquiriesModalOpen = false) }
  }

  fun onOpenRequestsModal() {
    _uiState.update { it.copy(isRequestsModalOpen = true) }
  }

  fun onDismissRequestsModal() {
    _uiState.update { it.copy(isRequestsModalOpen = false) }
  }

  fun onOpenSettings() {
    _uiState.update { it.copy(isSettingsOpen = true) }
  }

  fun onDismissSettings() {
    _uiState.update { it.copy(isSettingsOpen = false) }
  }

  fun onOpenNotificationsModal() {
    _uiState.update { it.copy(isNotificationsModalOpen = true) }
  }

  fun onDismissNotificationsModal() {
    _uiState.update { it.copy(isNotificationsModalOpen = false) }
  }

  fun onOpenSupportSheet() {
    _uiState.update { it.copy(isSupportSheetOpen = true) }
  }

  fun onDismissSupportSheet() {
    _uiState.update { it.copy(isSupportSheetOpen = false) }
  }

  fun onDismissImportantUpdates() {
    _uiState.update { it.copy(isImportantUpdatesDismissed = true) }
  }

  fun onDismissPersonaliseSpace() {
    _uiState.update { it.copy(isPersonaliseSpaceDismissed = true) }
  }

  fun onToggleBiometrics(enabled: Boolean) {
    _uiState.update { it.copy(useBiometrics = enabled) }
  }

  fun onToggleBlurImages(enabled: Boolean) {
    _uiState.update { it.copy(blurImages = enabled) }
  }

  fun onSelectLanguage(lang: String) {
    _uiState.update {
      it.copy(
        appLanguage = lang,
        snackbarMessage = "Language preference set to $lang",
      )
    }
  }

  fun onSelectCalendarType(cal: String) {
    _uiState.update {
      it.copy(
        calendarType = cal,
        snackbarMessage = "Calendar format set to $cal",
      )
    }
  }

  fun onShowSnackbar(message: String) {
    _uiState.update { it.copy(snackbarMessage = message) }
  }

  fun onOpenBookAppointment() {
    _uiState.update { it.copy(isBookAppointmentOpen = true) }
  }

  fun onDismissBookAppointment() {
    _uiState.update { it.copy(isBookAppointmentOpen = false) }
  }

  fun onSelectBookingDept(dept: String) {
    _uiState.update { it.copy(selectedBookingDept = dept) }
  }

  fun onSelectBookingSlot(slot: String) {
    _uiState.update { it.copy(selectedBookingSlot = slot) }
  }

  fun onConfirmAppointmentBooking(message: String) {
    val current = _uiState.value
    val empId = current.signedInUser ?: return
    val newApt =
      HrAppointmentEntity(
        id = "APT-${(1000..9999).random()}",
        employeeId = empId,
        department = current.selectedBookingDept,
        purpose = "${current.selectedBookingDept} Appointment",
        dateLabel = current.selectedBookingSlot.substringBefore(" · "),
        timeSlot = current.selectedBookingSlot.substringAfter(" · ", "10:00 AM"),
        branch = "Ministry Service Center · Counter 4",
        bookingCode = "ABS-APT-${(1000..9999).random()}",
      )
    viewModelScope.launch {
      repository.bookAppointment(newApt)
      _uiState.update {
        it.copy(
          isBookAppointmentOpen = false,
          snackbarMessage = message,
        )
      }
    }
  }

  fun onCancelAppointment(id: String, message: String) {
    viewModelScope.launch {
      repository.cancelAppointment(id)
      _uiState.update { it.copy(snackbarMessage = message) }
    }
  }

  fun onSelectInquiryType(type: InquiryType) {
    _uiState.update {
      it.copy(
        selectedInquiryType = type,
        certificateVerifyResult = null,
      )
    }
  }

  fun onCertificateVerifyInputChange(value: String) {
    _uiState.update { it.copy(certificateVerifyInput = value, certificateVerifyResult = null) }
  }

  fun onVerifyCertificate() {
    val state = _uiState.value
    val code = state.certificateVerifyInput.trim()
    val emp = currentEmployee.value
    val empLabel = emp?.let { "${it.fullName} (${it.employeeId})" } ?: state.signedInUser.orEmpty()

    if (code.isBlank()) {
      _uiState.update {
        it.copy(certificateVerifyResult = "Please enter an ID, violation, or reference number to check.")
      }
      return
    }

    viewModelScope.launch {
      val matchedEmp = repository.getEmployee(code) ?: emp
      val result =
        when (state.selectedInquiryType) {
          InquiryType.TRAFFIC_VIOLATIONS -> {
            val target = matchedEmp ?: emp
            if (target != null) {
              val vehicleNote =
                if (target.vehicleDetails.isNotBlank()) " · Vehicle: ${target.vehicleDetails}" else ""
              "Traffic Inquiry ($code): ${target.trafficViolationsCount} violation(s) · Total Fine: ${target.trafficViolationsAmountSar} SAR$vehicleNote."
            } else {
              "Traffic Inquiry ($code): 0 unpaid violations · Driving status clear for $empLabel."
            }
          }
          InquiryType.IQAMA_VALIDITY -> {
            if (matchedEmp != null && (matchedEmp.employeeId == code || matchedEmp.cardNumber == code)) {
              "Iqama / ID Valid (${matchedEmp.employeeId}): ${if (matchedEmp.isActive) "Active" else "Inactive"} · Expires ${matchedEmp.cardValidity} · Work Area: ${matchedEmp.workLocation}."
            } else {
              "Document ($code) is valid and verified in Absher registry for $empLabel."
            }
          }
          InquiryType.BORDER_NUMBER -> {
            val target = matchedEmp ?: emp
            val assignedBorder = target?.borderNumber.orEmpty()
            val assignedPassport = target?.passportNumber.orEmpty()
            if (assignedBorder.isNotBlank()) {
              val passportInfo = if (assignedPassport.isNotBlank()) " · Passport: $assignedPassport" else ""
              "Border Number Inquiry ($code): Assigned Border #$assignedBorder$passportInfo · Status: Active."
            } else {
              "No Border Number assigned yet by Super Admin for $empLabel."
            }
          }
          InquiryType.REPORT_VERIFY -> {
            val target = matchedEmp ?: emp
            val assignedReport = target?.absherReportCode.orEmpty()
            if (assignedReport.isNotBlank() && assignedReport.equals(code, ignoreCase = true)) {
              "Verified: Official Absher Report / Hajj Permit ($assignedReport) is valid for ${target?.fullName ?: empLabel}."
            } else if (assignedReport.isNotBlank()) {
              "Active Absher Report on file: $assignedReport for ${target?.fullName ?: empLabel}."
            } else {
              "Verified: Absher Report / Reference ($code) recorded for $empLabel."
            }
          }
        }
      _uiState.update { it.copy(certificateVerifyResult = result) }
    }
  }

  fun onOpenForgotPassword() {
    _uiState.update {
      it.copy(
        isForgotPasswordDialogOpen = true,
        forgotPasswordInput = it.username,
      )
    }
  }

  fun onDismissForgotPassword() {
    _uiState.update { it.copy(isForgotPasswordDialogOpen = false) }
  }

  fun onForgotPasswordInputChange(value: String) {
    _uiState.update { it.copy(forgotPasswordInput = value) }
  }

  fun onSubmitForgotPassword(confirmationMessage: String) {
    _uiState.update {
      it.copy(
        isForgotPasswordDialogOpen = false,
        snackbarMessage = confirmationMessage,
      )
    }
  }

  fun onSignOut() {
    otpTimerJob?.cancel()
    signedInIdFlow.value = null
    _uiState.update {
      it.copy(
        destination = PortalDestination.PRE_LOGIN,
        activeTab = PortalTab.HOME,
        signedInUser = null,
        pendingAuthEmployeeId = null,
        generatedOtp = "",
        otpInput = "",
        username = "",
        password = "",
        isPasswordVisible = false,
        isStayLoggedInDialogOpen = false,
        pendingStayLoginEmpId = null,
        selectedServiceId = null,
        isViewAllOpen = false,
        activeHrService = null,
        isBookAppointmentOpen = false,
        isAppointmentsModalOpen = false,
        isInquiriesModalOpen = false,
        isRequestsModalOpen = false,
        isSettingsOpen = false,
        isNotificationsModalOpen = false,
        isSupportSheetOpen = false,
        employeeForm = EmployeeFormState(),
        previewCardEmployee = null,
      )
    }
  }

  fun onConsumeSnackbar() {
    _uiState.update { it.copy(snackbarMessage = null) }
  }
}
