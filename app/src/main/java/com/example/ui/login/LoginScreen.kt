package com.example.ui.login

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PersonSearch
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonSearch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.admin.SuperAdminScreen
import com.example.ui.appointments.AppointmentsScreen
import com.example.ui.inquiries.InquiriesScreen
import com.example.ui.landing.LandingScreen
import com.example.ui.services.ServicesScreen
import com.example.ui.theme.HRPortalTheme
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalErrorRed
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalInfoBlue
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary

@Composable
fun HRPortalRoute(loginViewModel: LoginViewModel = viewModel()) {
  val uiState by loginViewModel.uiState.collectAsStateWithLifecycle()
  val allEmployees by loginViewModel.allEmployees.collectAsStateWithLifecycle()
  val allRequests by loginViewModel.allRequests.collectAsStateWithLifecycle()
  val currentEmployee by loginViewModel.currentEmployee.collectAsStateWithLifecycle()
  val employeeRequests by loginViewModel.employeeRequests.collectAsStateWithLifecycle()
  val employeeAppointments by loginViewModel.employeeAppointments.collectAsStateWithLifecycle()

  val snackbarHostState = remember { SnackbarHostState() }
  val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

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
      PortalDestination.LOGIN -> {
        Scaffold(
          containerColor = MaterialTheme.colorScheme.background,
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          LoginScreen(
            uiState = uiState,
            onBackClick = { backDispatcher?.onBackPressed() },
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
          containerColor = MaterialTheme.colorScheme.background,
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

  if (uiState.isForgotPasswordDialogOpen) {
    ForgotPasswordDialog(
      input = uiState.forgotPasswordInput,
      onInputChange = loginViewModel::onForgotPasswordInputChange,
      onDismiss = loginViewModel::onDismissForgotPassword,
      onSubmit = { loginViewModel.onSubmitForgotPassword(resetSentMessage) },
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

  val navItems =
    listOf(
      Triple(PortalTab.HOME, R.string.nav_home, Pair(Icons.Filled.Home, Icons.Outlined.Home)),
      Triple(
        PortalTab.SERVICES,
        R.string.nav_services,
        Pair(Icons.Filled.GridView, Icons.Outlined.GridView),
      ),
      Triple(
        PortalTab.APPOINTMENTS,
        R.string.nav_appointments,
        Pair(Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
      ),
      Triple(
        PortalTab.INQUIRIES,
        R.string.nav_inquiries,
        Pair(Icons.Filled.PersonSearch, Icons.Outlined.PersonSearch),
      ),
    )

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      bottomBar = {
        if (!useNavRail) {
          NavigationBar(
            containerColor = Color.White,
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
                        fontSize = 11.5.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                      ),
                    maxLines = 1,
                  )
                },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = PortalEmerald,
                    selectedTextColor = PortalEmerald,
                    indicatorColor = Color(0xFFEBF7F0),
                    unselectedIconColor = PortalTextMuted,
                    unselectedTextColor = PortalTextMuted,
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
            containerColor = Color.White,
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
                    selectedIconColor = PortalEmerald,
                    selectedTextColor = PortalEmerald,
                    indicatorColor = Color(0xFFEBF7F0),
                    unselectedIconColor = PortalTextMuted,
                    unselectedTextColor = PortalTextMuted,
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
                requestsCount = requests.size,
                appointmentsCount = appointments.size,
                selectedServiceId = uiState.selectedServiceId,
                isViewAllOpen = uiState.isViewAllOpen,
                onSignOutClick = loginViewModel::onSignOut,
                onNavigateTab = loginViewModel::onSelectTab,
                onOpenSector = { sector ->
                  loginViewModel.onSelectTab(PortalTab.SERVICES)
                  loginViewModel.onToggleSector(sector)
                },
                onServiceClick = loginViewModel::onSelectService,
                onMostUsedServiceClick = { service ->
                  loginViewModel.onSelectTab(PortalTab.SERVICES)
                  loginViewModel.onOpenHrService(service)
                },
                onDismissServiceDetail = loginViewModel::onDismissServiceDetail,
                onViewAllClick = loginViewModel::onOpenViewAll,
                onDismissViewAll = loginViewModel::onDismissViewAll,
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
              )
            }
            PortalTab.APPOINTMENTS -> {
              AppointmentsScreen(
                appointments = appointments,
                isBookOpen = uiState.isBookAppointmentOpen,
                selectedDept = uiState.selectedBookingDept,
                selectedSlot = uiState.selectedBookingSlot,
                onOpenBook = loginViewModel::onOpenBookAppointment,
                onDismissBook = loginViewModel::onDismissBookAppointment,
                onSelectDept = loginViewModel::onSelectBookingDept,
                onSelectSlot = loginViewModel::onSelectBookingSlot,
                onConfirmBook = loginViewModel::onConfirmAppointmentBooking,
                onCancelAppointment = loginViewModel::onCancelAppointment,
              )
            }
            PortalTab.INQUIRIES -> {
              InquiriesScreen(
                employeeId = uiState.signedInUser.orEmpty(),
                employee = currentEmployee,
                doNotLogout = uiState.doNotLogout,
                requests = requests,
                selectedInquiryType = uiState.selectedInquiryType,
                onSelectInquiryType = loginViewModel::onSelectInquiryType,
                verifyInput = uiState.certificateVerifyInput,
                verifyResult = uiState.certificateVerifyResult,
                onVerifyInputChange = loginViewModel::onCertificateVerifyInputChange,
                onVerifyClick = loginViewModel::onVerifyCertificate,
                onSignOutClick = loginViewModel::onSignOut,
              )
            }
          }
        }
      }
    }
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
        .background(MaterialTheme.colorScheme.background)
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

      // Top-left green back arrow matching the screenshot
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
        IconButton(
          onClick = onBackClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = PortalEmerald,
            modifier = Modifier.size(26.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(4.dp))

      // Centered dual green HR Portal mark
      HrPortalBrandLogo()

      Spacer(modifier = Modifier.height(34.dp))

      // Main title: "Login to HR Portal"
      Text(
        text = stringResource(R.string.login_title),
        style = MaterialTheme.typography.headlineMedium,
        color = PortalTextPrimary,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(24.dp))

      // Username or ID number input box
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

      // Password input box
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
                tint = PortalTextMuted,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        },
        modifier = Modifier.fillMaxWidth().testTag("password_input"),
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Right-aligned "Do not logout" row with green checkbox
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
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
              .padding(start = 8.dp, end = 4.dp)
              .testTag("do_not_logout_checkbox"),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = stringResource(R.string.label_do_not_logout),
            style = MaterialTheme.typography.titleMedium,
            color = PortalTextPrimary,
          )
          Spacer(modifier = Modifier.width(14.dp))
          PortalGreenCheckbox(checked = uiState.doNotLogout)
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Info notice row with blue circular "i" icon
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = stringResource(R.string.cd_info_icon),
          tint = PortalInfoBlue,
          modifier = Modifier.size(24.dp),
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
          text = stringResource(R.string.info_app_lock_notice),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
          modifier = Modifier.weight(1f),
        )
      }

      Spacer(modifier = Modifier.height(34.dp))

      // Full-width primary emerald LOGIN button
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
          style = MaterialTheme.typography.labelLarge,
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      // Centered "Forgot password" link
      TextButton(
        onClick = onForgotPasswordClick,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("forgot_password_button"),
      ) {
        Text(
          text = stringResource(R.string.action_forgot_password),
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
          color = PortalEmerald,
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
      isFocused -> PortalEmerald
      else -> PortalFieldBorder
    }
  val borderWidth = if (isFocused || errorMessage != null) 1.5.dp else 1.dp
  val shape = RoundedCornerShape(10.dp)

  Column(modifier = modifier) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .clip(shape)
          .background(Color.White)
          .border(width = borderWidth, color = borderColor, shape = shape)
          .padding(horizontal = 16.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall,
          color = if (errorMessage != null) PortalErrorRed else PortalTextSecondary,
        )
        Spacer(modifier = Modifier.height(3.dp))
        Box(contentAlignment = Alignment.CenterStart) {
          if (value.isEmpty()) {
            Text(
              text = placeholder,
              style = MaterialTheme.typography.bodyLarge,
              color = PortalTextMuted,
            )
          }
          BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = PortalTextPrimary),
            cursorBrush = SolidColor(PortalEmerald),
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
        .background(if (checked) PortalEmerald else Color.Transparent)
        .border(
          width = if (checked) 0.dp else 1.8.dp,
          color = if (checked) PortalEmerald else PortalTextMuted,
          shape = shape,
        ),
    contentAlignment = Alignment.Center,
  ) {
    if (checked) {
      Icon(
        imageVector = Icons.Filled.Check,
        contentDescription = null,
        tint = Color.White,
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
    containerColor = Color.White,
    title = {
      Text(
        text = stringResource(R.string.forgot_password_title),
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp),
        color = PortalTextPrimary,
      )
    },
    text = {
      Column {
        Text(
          text = stringResource(R.string.forgot_password_message),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )
        Spacer(modifier = Modifier.height(14.dp))
        OutlinedTextField(
          value = input,
          onValueChange = onInputChange,
          singleLine = true,
          label = { Text(stringResource(R.string.forgot_password_hint)) },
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
        Text(text = stringResource(R.string.action_cancel), color = PortalTextSecondary)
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
