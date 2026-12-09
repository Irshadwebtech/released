package com.example.ui.login

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ManageAccounts
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.admin.SuperAdminScreen
import com.example.ui.appointments.ManageAppointmentsDialog
import com.example.ui.inquiries.PublicInquiriesDialog
import com.example.ui.inquiries.ResidentRequestsDialog
import com.example.ui.landing.AbsherSettingsDialog
import com.example.ui.landing.LandingScreen
import com.example.ui.landing.NotificationsModalSheet
import com.example.ui.landing.SupportCenterSheet
import com.example.ui.services.FamilyTabScreen
import com.example.ui.services.OtherServicesScreen
import com.example.ui.services.ServiceRequestBottomSheet
import com.example.ui.services.ServicesScreen
import com.example.ui.services.WorkersTabScreen
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherDarkNavBar
import com.example.ui.theme.AbsherEmeraldBright
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherInfoBadgeBlue
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextMuted
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.HRPortalTheme
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalErrorRed

@Composable
fun HRPortalRoute(loginViewModel: LoginViewModel = viewModel()) {
  val uiState by loginViewModel.uiState.collectAsStateWithLifecycle()
  val allEmployees by loginViewModel.allEmployees.collectAsStateWithLifecycle()
  val allRequests by loginViewModel.allRequests.collectAsStateWithLifecycle()
  val currentEmployee by loginViewModel.currentEmployee.collectAsStateWithLifecycle()
  val employeeRequests by loginViewModel.employeeRequests.collectAsStateWithLifecycle()
  val employeeAppointments by loginViewModel.employeeAppointments.collectAsStateWithLifecycle()

  val snackbarHostState = remember { SnackbarHostState() }

  val emptyUsernameError = stringResource(R.string.error_empty_username)
  val emptyPasswordError = stringResource(R.string.error_empty_password)
  val invalidCredentialsError = stringResource(R.string.error_invalid_credentials)
  val invalidOtpError = stringResource(R.string.error_invalid_otp)
  val expiredOtpError = stringResource(R.string.error_expired_otp)
  val resetSentMessage = stringResource(R.string.reset_request_sent)

  LaunchedEffect(uiState.snackbarMessage) {
    val msg = uiState.snackbarMessage
    if (msg != null) {
      snackbarHostState.showSnackbar(msg)
      loginViewModel.onConsumeSnackbar()
    }
  }

  AnimatedContent(
    targetState = uiState.destination,
    transitionSpec = { fadeIn() togetherWith fadeOut() },
    label = "portal_navigation_transition",
    modifier = Modifier.fillMaxSize(),
  ) { destination ->
    when (destination) {
      PortalDestination.SPLASH -> {
        AbsherSplashScreen(subtitle = "ABSHER", showWordmarkBottom = true)
      }
      PortalDestination.PRE_LOGIN -> {
        Scaffold(
          containerColor = AbsherDarkBg,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          PreLoginScreen(
            isNafathDialogOpen = uiState.isNafathDialogOpen,
            onLoginClick = loginViewModel::onNavigateToLogin,
            onNafathClick = loginViewModel::onOpenNafathDialog,
            onDismissNafathDialog = loginViewModel::onDismissNafathDialog,
            onPublicServiceClick = {
              loginViewModel.onShowSnackbar("Please log in with your Absher ID to access $it")
              loginViewModel.onNavigateToLogin()
            },
            onSeeAllPublicClick = {
              loginViewModel.onOpenInquiriesModal(InquiryType.BORDER_NUMBER)
            },
            onSettingsClick = loginViewModel::onOpenSettings,
            onNotificationsClick = loginViewModel::onOpenNotificationsModal,
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
      PortalDestination.LOGIN -> {
        BackHandler { loginViewModel.onBackToPreLogin() }
        Scaffold(
          containerColor = AbsherDarkBg,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          LoginScreen(
            uiState = uiState,
            onBackClick = loginViewModel::onBackToPreLogin,
            onUsernameChange = loginViewModel::onUsernameChange,
            onPasswordChange = loginViewModel::onPasswordChange,
            onToggleDoNotLogout = loginViewModel::onToggleDoNotLogout,
            onTogglePasswordVisibility = loginViewModel::onTogglePasswordVisibility,
            onLoginClick = {
              loginViewModel.onLoginClick(
                emptyUsernameError,
                emptyPasswordError,
                invalidCredentialsError,
              )
            },
            onForgotPasswordClick = loginViewModel::onOpenForgotPassword,
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
      PortalDestination.OTP_VERIFY -> {
        Scaffold(
          containerColor = AbsherDarkBg,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          OtpVerificationScreen(
            employeeId = uiState.pendingAuthEmployeeId.orEmpty(),
            generatedOtp = uiState.generatedOtp,
            otpInput = uiState.otpInput,
            otpError = uiState.otpError,
            secondsRemaining = uiState.otpSecondsRemaining,
            onBackClick = loginViewModel::onCancelOtpToLogin,
            onOtpInputChange = loginViewModel::onOtpInputChange,
            onAutofillClick = loginViewModel::onAutofillLocalOtp,
            onVerifyClick = {
              loginViewModel.onVerifyOtpClick(invalidOtpError, expiredOtpError)
            },
            onResendClick = loginViewModel::onResendOtp,
            onNotificationPermissionGranted = loginViewModel::onRepostLocalOtpNotification,
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
      PortalDestination.LOADING -> {
        AbsherSplashScreen(subtitle = "Loading Information", showWordmarkBottom = false)
      }
      PortalDestination.HOME -> {
        PortalAuthenticatedWorkspace(
          uiState = uiState,
          currentEmployee = currentEmployee,
          requests = employeeRequests,
          appointments = employeeAppointments,
          snackbarHostState = snackbarHostState,
          loginViewModel = loginViewModel,
        )
      }
      PortalDestination.SUPER_ADMIN -> {
        Scaffold(
          containerColor = MaterialTheme.colorScheme.background,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          SuperAdminScreen(
            employees = allEmployees,
            requests = allRequests,
            activeTab = uiState.adminTab,
            searchQuery = uiState.adminSearchQuery,
            employeeForm = uiState.employeeForm,
            assignedCredentialsPopup = uiState.assignedCredentialsPopup,
            previewCardEmployee = uiState.previewCardEmployee,
            onSelectTab = loginViewModel::onSelectAdminTab,
            onSearchChange = loginViewModel::onAdminSearchChange,
            onOpenAddEmployee = loginViewModel::onOpenAddEmployee,
            onOpenEditEmployee = loginViewModel::onOpenEditEmployee,
            onDismissEmployeeForm = loginViewModel::onDismissEmployeeForm,
            onUpdateEmployeeForm = loginViewModel::onUpdateEmployeeForm,
            onGenerateEmployeeId = loginViewModel::onGenerateEmployeeId,
            onGenerateEmployeePassword = loginViewModel::onGenerateEmployeePassword,
            onPickEmployeePhoto = loginViewModel::onPickEmployeePhoto,
            onDismissAssignedCredentialsPopup = loginViewModel::onDismissAssignedCredentialsPopup,
            onSaveEmployeeForm = loginViewModel::onSaveEmployeeForm,
            onPreviewCard = loginViewModel::onPreviewEmployeeCard,
            onDeleteEmployee = loginViewModel::onDeleteEmployee,
            onUpdateRequestStatus = loginViewModel::onUpdateRequestStatus,
            onSignOutClick = loginViewModel::onSignOut,
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
    }
  }

  if (uiState.isStayLoggedInDialogOpen) {
    AlertDialog(
      onDismissRequest = loginViewModel::onDismissStayLoggedInDialog,
      containerColor = AbsherDarkCard,
      title = {
        Text(
          text = "Stay Logged In",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      },
      text = {
        Text(
          text = "By logging in now, you accept you'll stay logged in and won't need to enter credentials every time. You can log out in Settings at any time.",
          style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
          color = AbsherTextSecondary,
        )
      },
      confirmButton = {
        TextButton(
          onClick = loginViewModel::onConfirmStayLoggedIn,
          modifier = Modifier.testTag("confirm_stay_logged_in"),
        ) {
          Text(
            text = "Stay Logged In",
            color = AbsherMintAccent,
            style = MaterialTheme.typography.labelLarge,
          )
        }
      },
      dismissButton = {
        TextButton(onClick = loginViewModel::onDismissStayLoggedInDialog) {
          Text(
            text = stringResource(R.string.action_cancel),
            color = AbsherTextSecondary,
          )
        }
      },
    )
  }

  if (uiState.isForgotPasswordDialogOpen) {
    ForgotPasswordDialog(
      input = uiState.forgotPasswordInput,
      onInputChange = loginViewModel::onForgotPasswordInputChange,
      onDismiss = loginViewModel::onDismissForgotPassword,
      onSubmit = { loginViewModel.onSubmitForgotPassword(resetSentMessage) },
    )
  }

  if (uiState.isSettingsOpen && uiState.destination != PortalDestination.HOME) {
    AbsherSettingsDialog(
      employee = null,
      fallbackEmployeeId = "",
      isGuestMode = true,
      useBiometrics = uiState.useBiometrics,
      blurImages = uiState.blurImages,
      appLanguage = uiState.appLanguage,
      calendarType = uiState.calendarType,
      onDismiss = loginViewModel::onDismissSettings,
      onOpenProfile = {},
      onToggleBiometrics = loginViewModel::onToggleBiometrics,
      onToggleBlurImages = loginViewModel::onToggleBlurImages,
      onSelectLanguage = loginViewModel::onSelectLanguage,
      onSelectCalendarType = loginViewModel::onSelectCalendarType,
      onInfoMessage = loginViewModel::onShowSnackbar,
      onLogOutClick = loginViewModel::onDismissSettings,
    )
  }

  if (uiState.isNotificationsModalOpen && uiState.destination != PortalDestination.HOME) {
    NotificationsModalSheet(
      employee = null,
      onDismiss = loginViewModel::onDismissNotificationsModal,
    )
  }

  if (uiState.isInquiriesModalOpen && uiState.destination != PortalDestination.HOME) {
    PublicInquiriesDialog(
      employeeId = "",
      employee = null,
      selectedInquiryType = uiState.selectedInquiryType,
      verifyInput = uiState.certificateVerifyInput,
      verifyResult = uiState.certificateVerifyResult,
      onSelectInquiryType = loginViewModel::onSelectInquiryType,
      onVerifyInputChange = loginViewModel::onCertificateVerifyInputChange,
      onVerifyClick = loginViewModel::onVerifyCertificate,
      onDismiss = loginViewModel::onDismissInquiriesModal,
    )
  }
}

@Composable
private fun PortalAuthenticatedWorkspace(
  uiState: LoginUiState,
  currentEmployee: EmployeeEntity?,
  requests: List<HrRequestRecord>,
  appointments: List<HrAppointment>,
  snackbarHostState: SnackbarHostState,
  loginViewModel: LoginViewModel,
) {
  if (uiState.activeTab != PortalTab.HOME) {
    BackHandler { loginViewModel.onSelectTab(PortalTab.HOME) }
  }

  var isProfileModalOpen by remember { mutableStateOf(false) }

  val navItems =
    listOf(
      Triple(PortalTab.HOME, R.string.nav_home, Pair(Icons.Filled.Home, Icons.Outlined.Home)),
      Triple(PortalTab.SERVICES, R.string.nav_services, Pair(Icons.Filled.Person, Icons.Outlined.Person)),
      Triple(PortalTab.FAMILY, R.string.nav_family, Pair(Icons.Filled.Groups, Icons.Outlined.Groups)),
      Triple(
        PortalTab.WORKERS,
        R.string.nav_workers,
        Pair(Icons.Filled.ManageAccounts, Icons.Outlined.ManageAccounts),
      ),
      Triple(PortalTab.OTHER, R.string.nav_other, Pair(Icons.Filled.GridView, Icons.Outlined.GridView)),
    )

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      containerColor = AbsherDarkBg,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      floatingActionButton = {
        FloatingActionButton(
          onClick = loginViewModel::onOpenSupportSheet,
          shape = RoundedCornerShape(18.dp),
          containerColor = AbsherMintAccent,
          contentColor = Color(0xFF0E291A),
          elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
          modifier = Modifier.testTag("absher_support_fab"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Outlined.Chat,
            contentDescription = "Support Assistant",
            modifier = Modifier.size(24.dp),
          )
        }
      },
      bottomBar = {
        if (!useNavRail) {
          NavigationBar(
            containerColor = AbsherDarkNavBar,
            tonalElevation = 4.dp,
            windowInsets = WindowInsets.navigationBars,
          ) {
            navItems.forEach { (tab, labelRes, icons) ->
              val selected = uiState.activeTab == tab
              NavigationBarItem(
                selected = selected,
                onClick = { loginViewModel.onSelectTab(tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) icons.first else icons.second,
                    contentDescription = stringResource(labelRes),
                  )
                },
                label = {
                  Text(
                    text = stringResource(labelRes),
                    style =
                      MaterialTheme.typography.labelSmall.copy(
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                      ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = AbsherMintAccent,
                    selectedTextColor = AbsherMintAccent,
                    indicatorColor = AbsherHeaderGreen.copy(alpha = 0.45f),
                    unselectedIconColor = AbsherTextSecondary,
                    unselectedTextColor = AbsherTextSecondary,
                  ),
                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}"),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (useNavRail) {
          NavigationRail(
            containerColor = AbsherDarkNavBar,
            modifier = Modifier.fillMaxHeight(),
          ) {
            Spacer(modifier = Modifier.height(16.dp))
            navItems.forEach { (tab, labelRes, icons) ->
              val selected = uiState.activeTab == tab
              NavigationRailItem(
                selected = selected,
                onClick = { loginViewModel.onSelectTab(tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) icons.first else icons.second,
                    contentDescription = stringResource(labelRes),
                  )
                },
                label = {
                  Text(
                    text = stringResource(labelRes),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                  )
                },
                colors =
                  NavigationRailItemDefaults.colors(
                    selectedIconColor = AbsherMintAccent,
                    selectedTextColor = AbsherMintAccent,
                    indicatorColor = AbsherHeaderGreen.copy(alpha = 0.45f),
                    unselectedIconColor = AbsherTextSecondary,
                    unselectedTextColor = AbsherTextSecondary,
                  ),
              )
            }
          }
        }

        AnimatedContent(
          targetState = uiState.activeTab,
          transitionSpec = { fadeIn() togetherWith fadeOut() },
          label = "portal_tab_transition",
          modifier = Modifier.weight(1f).fillMaxHeight(),
        ) { tab ->
          when (tab) {
            PortalTab.HOME -> {
              LandingScreen(
                employeeId = uiState.signedInUser.orEmpty(),
                employee = currentEmployee,
                isImportantUpdatesDismissed = uiState.isImportantUpdatesDismissed,
                onDismissImportantUpdates = loginViewModel::onDismissImportantUpdates,
                onSearchClick = { loginViewModel.onSelectTab(PortalTab.SERVICES) },
                onSettingsClick = loginViewModel::onOpenSettings,
                onNotificationsClick = loginViewModel::onOpenNotificationsModal,
                onTurnOnNotificationsClick = {
                  loginViewModel.onDismissImportantUpdates()
                  loginViewModel.onShowSnackbar("Important Absher notifications enabled")
                },
                onQuickAccessServiceClick = { serviceId ->
                  loginViewModel.onOpenHrServiceById(serviceId)
                },
                onOpenVehiclesSheet = {},
                onSurveySubmitted = loginViewModel::onShowSnackbar,
                isProfileDialogOpen = isProfileModalOpen,
                onOpenProfileDialog = { isProfileModalOpen = true },
                onDismissProfileDialog = { isProfileModalOpen = false },
              )
            }
            PortalTab.SERVICES -> {
              ServicesScreen(
                searchQuery = uiState.serviceSearchQuery,
                expandedSector = uiState.expandedSector,
                activeService = uiState.activeHrService,
                requestNotes = uiState.requestNotes,
                onSearchChange = loginViewModel::onServiceSearchChange,
                onToggleSector = loginViewModel::onToggleSector,
                onOpenService = loginViewModel::onOpenHrService,
                onDismissService = loginViewModel::onDismissHrService,
                onRequestNotesChange = loginViewModel::onRequestNotesChange,
                onSubmitRequest = loginViewModel::onSubmitHrServiceRequest,
                onSettingsClick = loginViewModel::onOpenSettings,
                onNotificationsClick = loginViewModel::onOpenNotificationsModal,
              )
            }
            PortalTab.FAMILY -> {
              FamilyTabScreen(
                employee = currentEmployee,
                searchQuery = uiState.familySearchQuery,
                onSearchChange = loginViewModel::onFamilySearchChange,
                onOpenFamilyService = { loginViewModel.onOpenHrServiceById("family_dependents") },
                onSettingsClick = loginViewModel::onOpenSettings,
                onNotificationsClick = loginViewModel::onOpenNotificationsModal,
              )
            }
            PortalTab.WORKERS -> {
              WorkersTabScreen(
                employee = currentEmployee,
                searchQuery = uiState.workersSearchQuery,
                onSearchChange = loginViewModel::onWorkersSearchChange,
                onOpenWorkersService = { loginViewModel.onOpenHrServiceById("family_workers") },
                onSettingsClick = loginViewModel::onOpenSettings,
                onNotificationsClick = loginViewModel::onOpenNotificationsModal,
              )
            }
            PortalTab.OTHER -> {
              OtherServicesScreen(
                searchQuery = uiState.otherSearchQuery,
                isPersonaliseDismissed = uiState.isPersonaliseSpaceDismissed,
                onSearchChange = loginViewModel::onOtherSearchChange,
                onDismissPersonalise = loginViewModel::onDismissPersonaliseSpace,
                onOpenManageAppointments = loginViewModel::onOpenAppointmentsModal,
                onOpenDocumentDelivery = { loginViewModel.onOpenHrServiceById("doc_delivery") },
                onOpenInquiries = { loginViewModel.onOpenInquiriesModal(InquiryType.BORDER_NUMBER) },
                onOpenRequests = loginViewModel::onOpenRequestsModal,
                onOpenServiceById = loginViewModel::onOpenHrServiceById,
                onOpenCustomService = loginViewModel::onOpenCustomServiceSheet,
                onSettingsClick = loginViewModel::onOpenSettings,
                onNotificationsClick = loginViewModel::onOpenNotificationsModal,
              )
            }
          }
        }
      }
    }
  }

  // Service Sheet available from any tab (Home Quick Access, Other, Family, Workers)
  if (uiState.activeTab != PortalTab.SERVICES && uiState.activeHrService != null) {
    ServiceRequestBottomSheet(
      activeService = uiState.activeHrService,
      requestNotes = uiState.requestNotes,
      onDismissService = loginViewModel::onDismissHrService,
      onRequestNotesChange = loginViewModel::onRequestNotesChange,
      onSubmitRequest = loginViewModel::onSubmitHrServiceRequest,
    )
  }

  if (uiState.isSettingsOpen) {
    AbsherSettingsDialog(
      employee = currentEmployee,
      fallbackEmployeeId = uiState.signedInUser.orEmpty(),
      isGuestMode = false,
      useBiometrics = uiState.useBiometrics,
      blurImages = uiState.blurImages,
      appLanguage = uiState.appLanguage,
      calendarType = uiState.calendarType,
      onDismiss = loginViewModel::onDismissSettings,
      onOpenProfile = {
        loginViewModel.onDismissSettings()
        loginViewModel.onSelectTab(PortalTab.HOME)
        isProfileModalOpen = true
      },
      onToggleBiometrics = loginViewModel::onToggleBiometrics,
      onToggleBlurImages = loginViewModel::onToggleBlurImages,
      onSelectLanguage = loginViewModel::onSelectLanguage,
      onSelectCalendarType = loginViewModel::onSelectCalendarType,
      onInfoMessage = loginViewModel::onShowSnackbar,
      onLogOutClick = loginViewModel::onSignOut,
    )
  }

  if (uiState.isNotificationsModalOpen) {
    NotificationsModalSheet(
      employee = currentEmployee,
      onDismiss = loginViewModel::onDismissNotificationsModal,
    )
  }

  if (uiState.isSupportSheetOpen) {
    SupportCenterSheet(
      onDismiss = loginViewModel::onDismissSupportSheet,
      onOpenInquiries = { loginViewModel.onOpenInquiriesModal(InquiryType.IQAMA_VALIDITY) },
      onOpenAppointments = loginViewModel::onOpenAppointmentsModal,
    )
  }

  if (uiState.isAppointmentsModalOpen) {
    ManageAppointmentsDialog(
      appointments = appointments,
      isBookOpen = uiState.isBookAppointmentOpen,
      selectedDept = uiState.selectedBookingDept,
      selectedSlot = uiState.selectedBookingSlot,
      onDismiss = loginViewModel::onDismissAppointmentsModal,
      onOpenBook = loginViewModel::onOpenBookAppointment,
      onDismissBook = loginViewModel::onDismissBookAppointment,
      onSelectDept = loginViewModel::onSelectBookingDept,
      onSelectSlot = loginViewModel::onSelectBookingSlot,
      onConfirmBook = loginViewModel::onConfirmAppointmentBooking,
      onCancelAppointment = loginViewModel::onCancelAppointment,
    )
  }

  if (uiState.isInquiriesModalOpen) {
    PublicInquiriesDialog(
      employeeId = uiState.signedInUser.orEmpty(),
      employee = currentEmployee,
      selectedInquiryType = uiState.selectedInquiryType,
      verifyInput = uiState.certificateVerifyInput,
      verifyResult = uiState.certificateVerifyResult,
      onSelectInquiryType = loginViewModel::onSelectInquiryType,
      onVerifyInputChange = loginViewModel::onCertificateVerifyInputChange,
      onVerifyClick = loginViewModel::onVerifyCertificate,
      onDismiss = loginViewModel::onDismissInquiriesModal,
    )
  }

  if (uiState.isRequestsModalOpen) {
    ResidentRequestsDialog(
      requests = requests,
      onDismiss = loginViewModel::onDismissRequestsModal,
    )
  }
}

@Composable
fun LoginScreen(
  uiState: LoginUiState,
  onBackClick: () -> Unit,
  onUsernameChange: (String) -> Unit,
  onPasswordChange: (String) -> Unit,
  onToggleDoNotLogout: () -> Unit,
  onTogglePasswordVisibility: () -> Unit,
  onLoginClick: () -> Unit,
  onForgotPasswordClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val focusManager = LocalFocusManager.current
  val scrollState = rememberScrollState()

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(AbsherDarkBg)
        .windowInsetsPadding(WindowInsets.safeDrawing),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 520.dp)
          .fillMaxSize()
          .verticalScroll(scrollState)
          .imePadding()
          .padding(horizontal = 20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Spacer(modifier = Modifier.height(6.dp))

      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
        IconButton(
          onClick = onBackClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = Color.White,
            modifier = Modifier.size(24.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(4.dp))

      HrPortalBrandLogo(tintColor = Color.White, compact = false)

      Spacer(modifier = Modifier.height(28.dp))

      Text(
        text = stringResource(R.string.login_title),
        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 25.sp, fontWeight = FontWeight.Bold),
        color = AbsherTextPrimary,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(24.dp))

      PortalStackedInputField(
        label = stringResource(R.string.label_username_or_id),
        value = uiState.username,
        onValueChange = onUsernameChange,
        placeholder = stringResource(R.string.placeholder_username_or_id),
        errorMessage = uiState.usernameError,
        keyboardOptions =
          KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
        modifier = Modifier.fillMaxWidth().testTag("username_input"),
      )

      Spacer(modifier = Modifier.height(14.dp))

      PortalStackedInputField(
        label = stringResource(R.string.label_password),
        value = uiState.password,
        onValueChange = onPasswordChange,
        placeholder = stringResource(R.string.placeholder_password),
        errorMessage = uiState.passwordError,
        visualTransformation =
          if (uiState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions =
          KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
        keyboardActions =
          KeyboardActions(
            onDone = {
              focusManager.clearFocus()
              onLoginClick()
            }
          ),
        trailingContent = {
          if (uiState.password.isNotEmpty()) {
            IconButton(
              onClick = onTogglePasswordVisibility,
              modifier = Modifier.size(32.dp).testTag("toggle_password_visibility"),
            ) {
              Icon(
                imageVector =
                  if (uiState.isPasswordVisible) Icons.Filled.VisibilityOff
                  else Icons.Filled.Visibility,
                contentDescription = stringResource(R.string.cd_toggle_password_visibility),
                tint = AbsherTextMuted,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        },
        modifier = Modifier.fillMaxWidth().testTag("password_input"),
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Left-aligned "Keep me logged in" checkbox matching 00:48
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          modifier =
            Modifier.clip(RoundedCornerShape(8.dp))
              .clickable(
                role = Role.Checkbox,
                onClick = onToggleDoNotLogout,
              )
              .minimumInteractiveComponentSize()
              .padding(end = 8.dp)
              .testTag("do_not_logout_checkbox"),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          PortalGreenCheckbox(checked = uiState.doNotLogout)
          Spacer(modifier = Modifier.width(12.dp))
          Text(
            text = stringResource(R.string.label_do_not_logout),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
            color = AbsherTextPrimary,
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = stringResource(R.string.cd_info_icon),
          tint = AbsherInfoBadgeBlue,
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
          text = stringResource(R.string.info_app_lock_notice),
          style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp),
          color = AbsherTextSecondary,
          modifier = Modifier.weight(1f),
        )
      }

      Spacer(modifier = Modifier.height(34.dp))

      Button(
        onClick = {
          focusManager.clearFocus()
          onLoginClick()
        },
        shape = RoundedCornerShape(12.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = PortalEmerald,
            contentColor = Color.White,
          ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp, pressedElevation = 0.dp),
        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("login_button"),
      ) {
        Text(
          text = stringResource(R.string.action_login),
          style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      TextButton(
        onClick = onForgotPasswordClick,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("forgot_password_button"),
      ) {
        Text(
          text = stringResource(R.string.action_forgot_password),
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
          color = AbsherMintAccent,
        )
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}

@Composable
private fun PortalStackedInputField(
  label: String,
  value: String,
  onValueChange: (String) -> Unit,
  placeholder: String,
  errorMessage: String?,
  modifier: Modifier = Modifier,
  visualTransformation: VisualTransformation = VisualTransformation.None,
  keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
  keyboardActions: KeyboardActions = KeyboardActions.Default,
  trailingContent: (@Composable () -> Unit)? = null,
) {
  var isFocused by remember { mutableStateOf(false) }

  val borderColor =
    when {
      errorMessage != null -> PortalErrorRed
      isFocused -> AbsherEmeraldBright
      else -> AbsherDarkBorder
    }
  val borderWidth = if (isFocused || errorMessage != null) 1.5.dp else 1.dp
  val shape = RoundedCornerShape(10.dp)

  Column(modifier = modifier) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .clip(shape)
          .background(AbsherDarkCard)
          .border(width = borderWidth, color = borderColor, shape = shape)
          .padding(horizontal = 16.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall,
          color = if (errorMessage != null) PortalErrorRed else AbsherTextSecondary,
        )
        Spacer(modifier = Modifier.height(3.dp))
        Box(contentAlignment = Alignment.CenterStart) {
          if (value.isEmpty()) {
            Text(
              text = placeholder,
              style = MaterialTheme.typography.bodyLarge,
              color = AbsherTextMuted,
            )
          }
          BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = AbsherTextPrimary),
            cursorBrush = SolidColor(AbsherMintAccent),
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            modifier =
              Modifier.fillMaxWidth().onFocusChanged { focusState ->
                isFocused = focusState.isFocused
              },
          )
        }
      }
      if (trailingContent != null) {
        Spacer(modifier = Modifier.width(8.dp))
        trailingContent()
      }
    }

    if (errorMessage != null) {
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = errorMessage,
        style = MaterialTheme.typography.labelSmall,
        color = PortalErrorRed,
        modifier = Modifier.padding(start = 6.dp),
      )
    }
  }
}

@Composable
private fun PortalGreenCheckbox(checked: Boolean, modifier: Modifier = Modifier) {
  val shape = RoundedCornerShape(4.dp)
  Box(
    modifier =
      modifier
        .size(22.dp)
        .clip(shape)
        .background(if (checked) AbsherMintAccent else Color.Transparent)
        .border(
          width = if (checked) 0.dp else 1.8.dp,
          color = if (checked) AbsherMintAccent else AbsherTextMuted,
          shape = shape,
        ),
    contentAlignment = Alignment.Center,
  ) {
    if (checked) {
      Icon(
        imageVector = Icons.Filled.Check,
        contentDescription = null,
        tint = Color(0xFF0E291A),
        modifier = Modifier.size(16.dp),
      )
    }
  }
}

@Composable
private fun ForgotPasswordDialog(
  input: String,
  onInputChange: (String) -> Unit,
  onDismiss: () -> Unit,
  onSubmit: () -> Unit,
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = AbsherDarkCard,
    title = {
      Text(
        text = stringResource(R.string.forgot_password_title),
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp),
        color = AbsherTextPrimary,
      )
    },
    text = {
      Column {
        Text(
          text = stringResource(R.string.forgot_password_message),
          style = MaterialTheme.typography.bodyMedium,
          color = AbsherTextSecondary,
        )
        Spacer(modifier = Modifier.height(14.dp))
        OutlinedTextField(
          value = input,
          onValueChange = onInputChange,
          singleLine = true,
          label = { Text(stringResource(R.string.forgot_password_hint), color = AbsherTextSecondary) },
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedTextColor = AbsherTextPrimary,
              unfocusedTextColor = AbsherTextPrimary,
              focusedBorderColor = AbsherMintAccent,
              unfocusedBorderColor = AbsherDarkBorder,
            ),
          modifier = Modifier.fillMaxWidth().testTag("forgot_password_input"),
        )
      }
    },
    confirmButton = {
      Button(
        onClick = onSubmit,
        enabled = input.isNotBlank(),
        colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
        modifier = Modifier.testTag("submit_reset_button"),
      ) {
        Text(stringResource(R.string.action_send_reset))
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text(text = stringResource(R.string.action_cancel), color = AbsherTextSecondary)
      }
    },
  )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginScreenPreview() {
  HRPortalTheme {
    LoginScreen(
      uiState = LoginUiState(username = "2603937588"),
      onBackClick = {},
      onUsernameChange = {},
      onPasswordChange = {},
      onToggleDoNotLogout = {},
      onTogglePasswordVisibility = {},
      onLoginClick = {},
      onForgotPasswordClick = {},
    )
  }
}
