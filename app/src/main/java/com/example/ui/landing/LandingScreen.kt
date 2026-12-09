package com.example.ui.landing

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.CarCrash
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Portrait
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.services.AbsherSquareTile
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherDarkDivider
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherHeaderGreenDeep
import com.example.ui.theme.AbsherInfoBadgeBlue
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingScreen(
  employeeId: String,
  employee: EmployeeEntity?,
  isImportantUpdatesDismissed: Boolean,
  onDismissImportantUpdates: () -> Unit,
  onSearchClick: () -> Unit,
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  onTurnOnNotificationsClick: () -> Unit,
  onQuickAccessServiceClick: (String) -> Unit,
  onOpenVehiclesSheet: () -> Unit,
  onSurveySubmitted: (String) -> Unit,
  isProfileDialogOpen: Boolean,
  onOpenProfileDialog: () -> Unit,
  onDismissProfileDialog: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()

  var isFullCardOpen by remember { mutableStateOf(false) }
  var isQrModalOpen by remember { mutableStateOf(false) }
  var isResidentIdDetailOpen by remember { mutableStateOf(false) }
  var isPassportDetailOpen by remember { mutableStateOf(false) }
  var isSurveyDialogOpen by remember { mutableStateOf(false) }
  var isVehiclesSheetOpen by remember { mutableStateOf(false) }

  Box(
    modifier = modifier.fillMaxSize().background(AbsherDarkBg),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize().verticalScroll(scrollState),
    ) {
      // Top Green Brand Header + Overlapping Profile Card (matching 00:05, 01:31)
      Box(modifier = Modifier.fillMaxWidth()) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .background(Brush.verticalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen))),
        ) {
          AbsherTopHeaderBar(
            isGreenHeader = true,
            showSearchIcon = true,
            onSearchClick = onSearchClick,
            onSettingsClick = onSettingsClick,
            onNotificationsClick = onNotificationsClick,
          )
          Spacer(modifier = Modifier.height(48.dp))
        }

        UserProfileHeaderCard(
          employee = employee,
          fallbackEmployeeId = employeeId,
          onClick = onOpenProfileDialog,
          modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 16.dp),
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Dismissible "Get Important Updates" Card (00:05)
      if (!isImportantUpdatesDismissed) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier =
            Modifier.fillMaxWidth()
              .padding(horizontal = 16.dp)
              .border(1.dp, AbsherDarkBorder.copy(alpha = 0.55f), RoundedCornerShape(14.dp)),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Outlined.Info,
              contentDescription = null,
              tint = AbsherInfoBadgeBlue,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Get Important Updates",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
                color = AbsherTextPrimary,
              )
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = "Allow notifications to never miss crucial information.",
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
                color = AbsherTextSecondary,
              )
              Spacer(modifier = Modifier.height(8.dp))
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier =
                  Modifier.clip(RoundedCornerShape(6.dp))
                    .clickable(onClick = onTurnOnNotificationsClick)
                    .padding(vertical = 2.dp),
              ) {
                Text(
                  text = "Turn On Notifications",
                  style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.5.sp),
                  color = AbsherMintAccent,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                  contentDescription = null,
                  tint = AbsherMintAccent,
                  modifier = Modifier.size(16.dp),
                )
              }
            }
            IconButton(
              onClick = onDismissImportantUpdates,
              modifier = Modifier.size(28.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = "Dismiss",
                tint = AbsherTextSecondary,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(12.dp))
      }

      // "Take a Quick Survey" Emerald Banner (00:05)
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AbsherHeaderGreen,
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable { isSurveyDialogOpen = true },
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Box(
            modifier =
              Modifier.size(34.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Outlined.TaskAlt,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(20.dp),
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Take a Quick Survey",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
              color = Color.White,
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
              text = "Share your experience with Absher to help us improve.",
              style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
              color = Color.White.copy(alpha = 0.88f),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "Start Survey",
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.5.sp),
                color = AbsherMintAccent,
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = AbsherMintAccent,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      // "My Digital Documents" + "See All" (00:34, 01:25)
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.section_my_digital_documents),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
        TextButton(
          onClick = { isResidentIdDetailOpen = true },
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
          modifier = Modifier.minimumInteractiveComponentSize().testTag("digital_docs_see_all"),
        ) {
          Text(
            text = stringResource(R.string.action_view_all),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
            color = AbsherMintAccent,
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Live 3-Second Dynamic Arabic Resident ID Card (هوية مقيم) matching 00:34 & 01:25
      ArabicResidentIdCard(
        employee = employee,
        fallbackEmployeeId = employeeId,
        onQrClick = { isQrModalOpen = true },
        modifier =
          Modifier.padding(horizontal = 16.dp)
            .clickable { isFullCardOpen = true }
            .testTag("home_arabic_resident_card"),
      )

      Spacer(modifier = Modifier.height(20.dp))

      // Genuine "Quick Access" Patterned Emerald Section (00:03, 00:04, 01:27)
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .background(Brush.verticalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen))),
      ) {
        Canvas(modifier = Modifier.matchParentSize()) {
          val step = 34.dp.toPx()
          var x = 0f
          while (x < size.width) {
            drawLine(
              color = Color.White.copy(alpha = 0.05f),
              start = Offset(x, 0f),
              end = Offset(x, size.height),
              strokeWidth = 2.dp.toPx(),
            )
            x += step
          }
        }

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp)) {
          Text(
            text = stringResource(R.string.section_quick_access),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = Color.White,
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Full-width "My Vehicles" Dark Card (00:03)
          val vehicleSummary =
            employee?.let {
              if (it.vehicleDetails.isNotBlank()) {
                "${it.vehicleDetails} · Violations: ${it.trafficViolationsCount} (${it.trafficViolationsAmountSar} SAR)"
              } else if (it.trafficViolationsCount > 0) {
                "${it.trafficViolationsCount} traffic violation(s) (${it.trafficViolationsAmountSar} SAR) · View & pay fines."
              } else {
                "View details, renew documents, report accidents, and much more."
              }
            } ?: "View details, renew documents, report accidents, and much more."

          val vehiclesShape = RoundedCornerShape(14.dp)
          Surface(
            modifier =
              Modifier.fillMaxWidth()
                .clip(vehiclesShape)
                .border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), vehiclesShape)
                .clickable {
                  isVehiclesSheetOpen = true
                  onOpenVehiclesSheet()
                }
                .testTag("quick_access_my_vehicles"),
            shape = vehiclesShape,
            color = AbsherDarkCard,
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Outlined.DirectionsCar,
                contentDescription = "My Vehicles",
                tint = AbsherMintAccent,
                modifier = Modifier.size(30.dp),
              )
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "My Vehicles",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.SemiBold),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = vehicleSummary,
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 17.sp),
                  color = AbsherTextSecondary,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          // 2-Column Quick Access Tiles matching 00:04 & 01:27
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            AbsherSquareTile(
              icon = Icons.Outlined.Fingerprint,
              title = "Authentication\nServices",
              onClick = { onQuickAccessServiceClick("auth_services") },
              modifier = Modifier.weight(1f).testTag("quick_access_auth_services"),
            )
            AbsherSquareTile(
              icon = Icons.Outlined.FlightTakeoff,
              title = "Absher Travel",
              onClick = { onQuickAccessServiceClick("absher_travel") },
              modifier = Modifier.weight(1f).testTag("quick_access_absher_travel"),
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            AbsherSquareTile(
              icon = Icons.Outlined.CarCrash,
              title = "Report Minor\nAccident",
              onClick = { onQuickAccessServiceClick("minor_accident") },
              modifier = Modifier.weight(1f).testTag("quick_access_minor_accident"),
            )
            AbsherSquareTile(
              icon = Icons.Outlined.Portrait,
              title = "Update Resident\nPhoto",
              onClick = { onQuickAccessServiceClick("update_photo") },
              modifier = Modifier.weight(1f).testTag("quick_access_update_photo"),
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          // Full-width "My Weapons" Dark Card matching 00:04
          Surface(
            modifier =
              Modifier.fillMaxWidth()
                .clip(vehiclesShape)
                .border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), vehiclesShape)
                .clickable { onQuickAccessServiceClick("absher_tafweed") }
                .testTag("quick_access_my_weapons"),
            shape = vehiclesShape,
            color = AbsherDarkCard,
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Outlined.Security,
                contentDescription = "My Weapons",
                tint = AbsherMintAccent,
                modifier = Modifier.size(28.dp),
              )
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "My Weapons",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.SemiBold),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = "View weapons details, issue and view carry permits.",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 17.sp),
                  color = AbsherTextSecondary,
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(84.dp))
    }
  }

  if (isProfileDialogOpen) {
    MyProfileDialog(
      employee = employee,
      fallbackEmployeeId = employeeId,
      onDismiss = onDismissProfileDialog,
      onOpenResidentIdDetail = {
        onDismissProfileDialog()
        isResidentIdDetailOpen = true
      },
      onOpenPassportDetail = {
        onDismissProfileDialog()
        isPassportDetailOpen = true
      },
      onOpenFullResidentCard = {
        onDismissProfileDialog()
        isFullCardOpen = true
      },
    )
  }

  if (isResidentIdDetailOpen) {
    MyResidentIdDetailDialog(
      employee = employee,
      fallbackEmployeeId = employeeId,
      onDismiss = { isResidentIdDetailOpen = false },
      onOpenFullResidentCard = {
        isResidentIdDetailOpen = false
        isFullCardOpen = true
      },
    )
  }

  if (isPassportDetailOpen) {
    MyPassportDetailDialog(
      employee = employee,
      onDismiss = { isPassportDetailOpen = false },
    )
  }

  if (isFullCardOpen) {
    ResidentIdFullScreenDialog(
      employee = employee,
      fallbackEmployeeId = employeeId,
      onDismiss = { isFullCardOpen = false },
      onOpenQrCode = { isQrModalOpen = true },
    )
  }

  if (isQrModalOpen) {
    DynamicQrCodeDialog(
      employee = employee,
      fallbackEmployeeId = employeeId,
      onDismiss = { isQrModalOpen = false },
    )
  }

  if (isSurveyDialogOpen) {
    AlertDialog(
      onDismissRequest = { isSurveyDialogOpen = false },
      containerColor = AbsherDarkCard,
      title = {
        Text(
          text = "Absher Experience Survey",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      },
      text = {
        Text(
          text = "How satisfied are you with Absher Digital Documents and e-services today?",
          style = MaterialTheme.typography.bodyMedium,
          color = AbsherTextSecondary,
        )
      },
      confirmButton = {
        Button(
          onClick = {
            isSurveyDialogOpen = false
            onSurveySubmitted("Thank you for rating Absher 5/5!")
          },
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
        ) {
          Text("Very Satisfied")
        }
      },
      dismissButton = {
        TextButton(onClick = { isSurveyDialogOpen = false }) {
          Text(stringResource(R.string.action_cancel), color = AbsherTextSecondary)
        }
      },
    )
  }

  if (isVehiclesSheetOpen) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { isVehiclesSheetOpen = false },
      sheetState = sheetState,
      containerColor = AbsherDarkCard,
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp)) {
        Text(
          text = "My Vehicles & Traffic",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Surface(shape = RoundedCornerShape(12.dp), color = AbsherDarkBg, modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "Registered Vehicle: ${employee?.vehicleDetails?.ifBlank { "No vehicles registered" } ?: "No vehicles registered"}",
              style = MaterialTheme.typography.bodyMedium,
              color = AbsherTextPrimary,
            )
            HorizontalDivider(color = AbsherDarkDivider)
            Text(
              text = "Traffic Violations: ${employee?.trafficViolationsCount ?: 0} (${employee?.trafficViolationsAmountSar ?: 0} SAR)",
              style = MaterialTheme.typography.bodyMedium,
              color = AbsherMintAccent,
            )
          }
        }
        Spacer(modifier = Modifier.height(14.dp))
        Button(
          onClick = {
            isVehiclesSheetOpen = false
            onQuickAccessServiceClick("traffic_istimara")
          },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(48.dp),
        ) {
          Text("Renew Istimara / Check Violations")
        }
        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }
}

@Composable
fun DigitalEmployeeCardPreview(
  employeeId: String,
  fullName: String,
  department: String,
  jobTitle: String,
  cardNumber: String,
  validThru: String,
  isActive: Boolean = true,
  employee: EmployeeEntity? = null,
) {
  var showQrModal by remember { mutableStateOf(false) }
  val resolvedEmployee =
    employee
      ?: EmployeeEntity(
        employeeId = employeeId,
        fullName = fullName,
        passwordHash = "",
        department = department,
        jobTitle = jobTitle,
        cardNumber = cardNumber,
        cardValidity = validThru,
        workPermitExpiry = validThru,
        insuranceClass = "Class A · Active",
        leaveBalanceDays = 18,
        phoneNumber = "",
        email = "",
        isActive = isActive,
      )
  ArabicResidentIdCard(
    employee = resolvedEmployee,
    fallbackEmployeeId = employeeId,
    onQrClick = { showQrModal = true },
  )
  if (showQrModal) {
    DynamicQrCodeDialog(
      employee = resolvedEmployee,
      fallbackEmployeeId = employeeId,
      onDismiss = { showQrModal = false },
    )
  }
}
