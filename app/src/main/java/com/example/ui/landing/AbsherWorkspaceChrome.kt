package com.example.ui.landing

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.login.HrPortalBrandLogo
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherDarkDivider
import com.example.ui.theme.AbsherEmeraldBright
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherHeaderGreenDeep
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextMuted
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalErrorRed
import java.io.File

@Composable
fun AbsherTopHeaderBar(
  isGreenHeader: Boolean,
  showSearchIcon: Boolean = true,
  onSearchClick: () -> Unit = {},
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .fillMaxWidth()
        .then(
          if (isGreenHeader) {
            Modifier.background(
              Brush.verticalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen))
            )
          } else {
            Modifier.background(AbsherDarkBg)
          }
        )
        .windowInsetsPadding(WindowInsets.statusBars),
  ) {
    if (isGreenHeader) {
      Canvas(modifier = Modifier.matchParentSize()) {
        val step = 36.dp.toPx()
        var x = 0f
        while (x < size.width) {
          drawLine(
            color = Color.White.copy(alpha = 0.045f),
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            strokeWidth = 2.dp.toPx(),
          )
          x += step
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      HrPortalBrandLogo(tintColor = Color.White, compact = true)

      Row(verticalAlignment = Alignment.CenterVertically) {
        if (showSearchIcon) {
          IconButton(
            onClick = onSearchClick,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("topbar_search_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Search,
              contentDescription = stringResource(R.string.cd_search),
              tint = Color.White,
              modifier = Modifier.size(23.dp),
            )
          }
        }
        IconButton(
          onClick = onSettingsClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("topbar_settings_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Settings,
            contentDescription = stringResource(R.string.cd_settings),
            tint = Color.White,
            modifier = Modifier.size(23.dp),
          )
        }
        IconButton(
          onClick = onNotificationsClick,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("topbar_notifications_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Notifications,
            contentDescription = stringResource(R.string.cd_notifications),
            tint = Color.White,
            modifier = Modifier.size(23.dp),
          )
        }
      }
    }
  }
}

@Composable
fun AbsherDarkSearchBar(
  query: String,
  placeholder: String,
  onQueryChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = "dark_search_input",
) {
  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .background(AbsherDarkCard)
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
        .padding(horizontal = 14.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Icon(
      imageVector = Icons.Filled.Search,
      contentDescription = stringResource(R.string.cd_search),
      tint = AbsherTextSecondary,
      modifier = Modifier.size(20.dp),
    )
    Spacer(modifier = Modifier.width(10.dp))
    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
      if (query.isEmpty()) {
        Text(
          text = placeholder,
          style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
          color = AbsherTextMuted,
        )
      }
      BasicTextField(
        value = query,
        onValueChange = onQueryChange,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp, color = AbsherTextPrimary),
        cursorBrush = SolidColor(AbsherMintAccent),
        modifier = Modifier.fillMaxWidth().testTag(testTag),
      )
    }
    if (query.isNotEmpty()) {
      IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(24.dp)) {
        Icon(
          imageVector = Icons.Filled.Close,
          contentDescription = stringResource(R.string.action_close),
          tint = AbsherTextSecondary,
          modifier = Modifier.size(18.dp),
        )
      }
    }
  }
}

@Composable
fun AbsherSettingsDialog(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  isGuestMode: Boolean,
  useBiometrics: Boolean,
  blurImages: Boolean,
  appLanguage: String,
  calendarType: String,
  onDismiss: () -> Unit,
  onOpenProfile: () -> Unit,
  onToggleBiometrics: (Boolean) -> Unit,
  onToggleBlurImages: (Boolean) -> Unit,
  onSelectLanguage: (String) -> Unit,
  onSelectCalendarType: (String) -> Unit,
  onInfoMessage: (String) -> Unit,
  onLogOutClick: () -> Unit,
) {
  val fullName = employee?.fullName?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
  val idNumber = employee?.employeeId?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
  val photoPath = employee?.photoPath.orEmpty()
  val photoBitmap: ImageBitmap? =
    remember(photoPath) {
      if (photoPath.isNotBlank() && File(photoPath).exists()) {
        runCatching { BitmapFactory.decodeFile(photoPath)?.asImageBitmap() }.getOrNull()
      } else {
        null
      }
    }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(modifier = Modifier.fillMaxSize().background(AbsherDarkBg)) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("settings_close_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = stringResource(R.string.action_close),
            tint = Color.White,
          )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Settings",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
          color = AbsherTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
      ) {
        if (!isGuestMode) {
          SettingsSectionLabel("ACCOUNT DETAILS")
          Spacer(modifier = Modifier.height(8.dp))
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = AbsherDarkCard,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column {
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clickable(onClick = onOpenProfile)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Box(
                  modifier =
                    Modifier.size(width = 46.dp, height = 52.dp)
                      .clip(RoundedCornerShape(8.dp))
                      .background(AbsherDarkBg),
                  contentAlignment = Alignment.Center,
                ) {
                  if (photoBitmap != null) {
                    Image(
                      bitmap = photoBitmap,
                      contentDescription = fullName,
                      contentScale = ContentScale.Crop,
                      modifier = Modifier.fillMaxSize(),
                    )
                  } else {
                    Icon(
                      imageVector = Icons.Filled.Person,
                      contentDescription = fullName,
                      tint = AbsherMintAccent,
                      modifier = Modifier.size(26.dp),
                    )
                  }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = fullName.uppercase(),
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.Bold),
                    color = AbsherTextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = "ID No.: $idNumber",
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                    color = AbsherTextSecondary,
                  )
                }
              }
              HorizontalDivider(color = AbsherDarkDivider)
              SettingsNavRow(
                title = "Absher Authenticator",
                onClick = { onInfoMessage("Absher Authenticator token active locally") },
              )
            }
          }
          Spacer(modifier = Modifier.height(18.dp))
        }

        SettingsSectionLabel("PRIVACY AND SECURITY")
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column {
            SettingsNavRow(
              title = "Notification Management",
              onClick = { onInfoMessage("Local notifications enabled for OTP & updates") },
            )
            HorizontalDivider(color = AbsherDarkDivider)
            SettingsNavRow(
              title = "Parental Consent",
              onClick = { onInfoMessage("No pending parental consent requests") },
            )
            HorizontalDivider(color = AbsherDarkDivider)
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Use Biometrics",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "Biometrics are required to access your Digital Documents and Absher Authenticator while logged out.",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 17.sp),
                  color = AbsherTextSecondary,
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Switch(
                checked = useBiometrics,
                onCheckedChange = onToggleBiometrics,
                colors =
                  SwitchDefaults.colors(
                    checkedThumbColor = AbsherDarkBg,
                    checkedTrackColor = AbsherMintAccent,
                  ),
              )
            }
            HorizontalDivider(color = AbsherDarkDivider)
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Blur images",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "All images for dependents can be blurred when previewed in lists.",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 17.sp),
                  color = AbsherTextSecondary,
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Switch(
                checked = blurImages,
                onCheckedChange = onToggleBlurImages,
                colors =
                  SwitchDefaults.colors(
                    checkedThumbColor = AbsherDarkBg,
                    checkedTrackColor = AbsherMintAccent,
                  ),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(18.dp))
        SettingsSectionLabel("PREFERENCES")
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(vertical = 8.dp)) {
            Text(
              text = "Language",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
              color = AbsherTextPrimary,
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
            listOf("عربي", "English").forEach { lang ->
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clickable { onSelectLanguage(lang) }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = lang,
                  style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                  color = AbsherTextPrimary,
                )
                RadioButton(
                  selected = appLanguage == lang,
                  onClick = { onSelectLanguage(lang) },
                  colors =
                    RadioButtonDefaults.colors(
                      selectedColor = AbsherMintAccent,
                      unselectedColor = AbsherTextMuted,
                    ),
                )
              }
            }
            HorizontalDivider(color = AbsherDarkDivider, modifier = Modifier.padding(vertical = 6.dp))
            Text(
              text = "Calendar",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
              color = AbsherTextPrimary,
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            )
            Text(
              text = "Where possible, all dates will be displayed as $calendarType",
              style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp),
              color = AbsherTextSecondary,
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
            )
            listOf("Gregorian", "Hijri").forEach { cal ->
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clickable { onSelectCalendarType(cal) }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = cal,
                  style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                  color = AbsherTextPrimary,
                )
                RadioButton(
                  selected = calendarType == cal,
                  onClick = { onSelectCalendarType(cal) },
                  colors =
                    RadioButtonDefaults.colors(
                      selectedColor = AbsherMintAccent,
                      unselectedColor = AbsherTextMuted,
                    ),
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier =
            Modifier.fillMaxWidth().clickable {
              onInfoMessage("Digital identity is managed by your Super Admin")
            },
        ) {
          Text(
            text = "Delete Your Digital Identity",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
            color = PortalErrorRed.copy(alpha = 0.9f),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
          )
        }

        Spacer(modifier = Modifier.height(18.dp))
        SettingsSectionLabel("SUPPORT")
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column {
            listOf(
              "Support Center",
              "App Services Guide",
              "Accessibility Guide",
              "Live Chat",
              "FAQs",
              "Privacy Policy",
            ).forEachIndexed { idx, label ->
              SettingsNavRow(
                title = label,
                onClick = { onInfoMessage("Absher $label · Toll-free 9200-20-405") },
              )
              if (idx < 5) {
                HorizontalDivider(color = AbsherDarkDivider)
              }
            }
          }
        }

        if (!isGuestMode) {
          Spacer(modifier = Modifier.height(20.dp))
          OutlinedButton(
            onClick = onLogOutClick,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("settings_log_out_button"),
          ) {
            Text(
              text = stringResource(R.string.action_sign_out),
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.SemiBold),
              color = AbsherMintAccent,
            )
          }
        }

        Spacer(modifier = Modifier.height(28.dp))
      }
    }
  }
}

@Composable
private fun SettingsSectionLabel(title: String) {
  Text(
    text = title,
    style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.7.sp),
    color = AbsherTextSecondary,
    modifier = Modifier.padding(horizontal = 4.dp),
  )
}

@Composable
private fun SettingsNavRow(title: String, onClick: () -> Unit) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 15.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.5.sp),
      color = AbsherTextPrimary,
    )
    Icon(
      imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
      contentDescription = null,
      tint = AbsherTextSecondary,
      modifier = Modifier.size(20.dp),
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsModalSheet(
  employee: EmployeeEntity?,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = AbsherDarkCard,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Filled.Notifications,
          contentDescription = null,
          tint = AbsherMintAccent,
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
          text = "Notifications & Alerts",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      }
      Spacer(modifier = Modifier.height(14.dp))
      Surface(shape = RoundedCornerShape(12.dp), color = AbsherDarkBg, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Digital Resident ID Active",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
            color = AbsherEmeraldBright,
          )
          Text(
            text =
              if (employee != null) "Your Resident ID (${employee.employeeId}) is valid until ${employee.cardValidity}. Dynamic 3s QR & barcode active."
              else "Local OTP security and digital document updates are active.",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
            color = AbsherTextSecondary,
          )
        }
      }
      Spacer(modifier = Modifier.height(22.dp))
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportCenterSheet(
  onDismiss: () -> Unit,
  onOpenInquiries: () -> Unit,
  onOpenAppointments: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = AbsherDarkCard,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier = Modifier.size(40.dp).clip(CircleShape).background(AbsherMintAccent),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Outlined.SupportAgent,
            contentDescription = null,
            tint = Color(0xFF0E291A),
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
          Text(
            text = "Absher Virtual Assistant",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = AbsherTextPrimary,
          )
          Text(
            text = "24/7 Support Center · 9200-20-405",
            style = MaterialTheme.typography.bodySmall,
            color = AbsherTextSecondary,
          )
        }
      }
      Spacer(modifier = Modifier.height(16.dp))
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = AbsherDarkBg,
        modifier = Modifier.fillMaxWidth().clickable {
          onDismiss()
          onOpenInquiries()
        },
      ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Outlined.QrCode2, contentDescription = null, tint = AbsherMintAccent)
          Spacer(modifier = Modifier.width(12.dp))
          Text("Check Iqama, Border No & Violations", color = AbsherTextPrimary, modifier = Modifier.weight(1f))
          Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = AbsherTextMuted)
        }
      }
      Spacer(modifier = Modifier.height(10.dp))
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = AbsherDarkBg,
        modifier = Modifier.fillMaxWidth().clickable {
          onDismiss()
          onOpenAppointments()
        },
      ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Outlined.Settings, contentDescription = null, tint = AbsherMintAccent)
          Spacer(modifier = Modifier.width(12.dp))
          Text("Manage Sector Appointments", color = AbsherTextPrimary, modifier = Modifier.weight(1f))
          Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = AbsherTextMuted)
        }
      }
      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}
