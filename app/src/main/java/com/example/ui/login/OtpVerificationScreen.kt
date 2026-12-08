package com.example.ui.login

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.core.content.ContextCompat
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalErrorRed
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary

@Composable
fun OtpVerificationScreen(
  employeeId: String,
  generatedOtp: String,
  otpInput: String,
  otpError: String?,
  secondsRemaining: Int,
  onBackClick: () -> Unit,
  onOtpInputChange: (String) -> Unit,
  onAutofillClick: () -> Unit,
  onVerifyClick: () -> Unit,
  onResendClick: () -> Unit,
  onNotificationPermissionGranted: () -> Unit = {},
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBackClick)

  val context = LocalContext.current
  val focusRequester = remember { FocusRequester() }
  val scrollState = rememberScrollState()
  val notificationPermissionLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
      if (granted) {
        onNotificationPermissionGranted()
      }
    }

  LaunchedEffect(Unit) {
    focusRequester.requestFocus()
    if (
      Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
          PackageManager.PERMISSION_GRANTED
    ) {
      notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }
  }

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(Color.White)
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
          modifier = Modifier.minimumInteractiveComponentSize().testTag("otp_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = PortalEmerald,
            modifier = Modifier.size(26.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      HrPortalBrandLogo()

      Spacer(modifier = Modifier.height(28.dp))

      Text(
        text = stringResource(R.string.otp_title),
        style = MaterialTheme.typography.headlineMedium,
        color = PortalTextPrimary,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = stringResource(R.string.otp_subtitle, employeeId),
        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.5.sp),
        color = PortalTextSecondary,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(18.dp))

      // Local in-app OTP notification banner
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFEBF7F0))
            .border(1.dp, PortalEmerald.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .testTag("local_otp_banner"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.NotificationsActive,
            contentDescription = null,
            tint = PortalEmerald,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.otp_local_banner, generatedOtp),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
            color = PortalTextPrimary,
          )
        }
        TextButton(
          onClick = onAutofillClick,
          modifier = Modifier.testTag("otp_autofill_button"),
        ) {
          Text(
            text = stringResource(R.string.otp_autofill),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = PortalEmerald,
          )
        }
      }

      Spacer(modifier = Modifier.height(26.dp))

      // 4-digit OTP box input
      Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
      ) {
        BasicTextField(
          value = otpInput,
          onValueChange = onOtpInputChange,
          keyboardOptions =
            KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
          keyboardActions = KeyboardActions(onDone = { onVerifyClick() }),
          modifier =
            Modifier.focusRequester(focusRequester)
              .size(width = 240.dp, height = 58.dp)
              .alpha(0.01f)
              .testTag("otp_hidden_input"),
        )

        Row(
          horizontalArrangement = Arrangement.spacedBy(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.clickable { focusRequester.requestFocus() },
        ) {
          for (i in 0 until 4) {
            val digit = otpInput.getOrNull(i)?.toString().orEmpty()
            val isFocusedSlot = otpInput.length == i
            val borderColor =
              when {
                otpError != null -> PortalErrorRed
                isFocusedSlot || digit.isNotEmpty() -> PortalEmerald
                else -> PortalFieldBorder
              }
            Box(
              modifier =
                Modifier.size(width = 54.dp, height = 58.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(Color.White)
                  .border(
                    width = if (isFocusedSlot || otpError != null) 1.8.dp else 1.dp,
                    color = borderColor,
                    shape = RoundedCornerShape(12.dp),
                  ),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = digit,
                style =
                  MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                  ),
                color = PortalTextPrimary,
              )
            }
          }
        }
      }

      if (otpError != null) {
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = otpError,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 13.sp),
          color = PortalErrorRed,
          textAlign = TextAlign.Center,
        )
      }

      Spacer(modifier = Modifier.height(28.dp))

      Button(
        onClick = onVerifyClick,
        shape = RoundedCornerShape(12.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = PortalEmerald,
            contentColor = Color.White,
          ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp, pressedElevation = 0.dp),
        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("verify_otp_button"),
      ) {
        Text(
          text = stringResource(R.string.action_verify_otp),
          style = MaterialTheme.typography.labelLarge,
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      if (secondsRemaining > 0) {
        Text(
          text = stringResource(R.string.otp_resend_in, secondsRemaining),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )
      } else {
        TextButton(
          onClick = onResendClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("resend_otp_button"),
        ) {
          Text(
            text = stringResource(R.string.otp_resend_now),
            style = MaterialTheme.typography.titleMedium,
            color = PortalEmerald,
          )
        }
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}
