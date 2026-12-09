package com.example.ui.landing

import android.graphics.BitmapFactory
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalLandingBackground
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary
import java.io.File

@Composable
fun UserProfileHeaderCard(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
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

  val cardShape = RoundedCornerShape(14.dp)
  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(
          elevation = 2.dp,
          shape = cardShape,
          ambientColor = Color.Black.copy(alpha = 0.05f),
          spotColor = Color.Black.copy(alpha = 0.05f),
        )
        .clip(cardShape)
        .clickable(onClick = onClick)
        .testTag("home_user_profile_banner"),
    shape = cardShape,
    color = Color.White,
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier.size(width = 48.dp, height = 56.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFEDF1EF))
            .border(1.dp, PortalFieldBorder, RoundedCornerShape(8.dp)),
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
            tint = PortalEmerald,
            modifier = Modifier.size(28.dp),
          )
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = fullName.uppercase(),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
          color = PortalTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = "Resident ID Number: $idNumber",
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
          color = PortalTextSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }

      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = "Open My Profile",
        tint = PortalTextMuted,
        modifier = Modifier.size(22.dp),
      )
    }
  }
}

@Composable
fun MyProfileDialog(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  onDismiss: () -> Unit,
  onOpenResidentIdDetail: () -> Unit,
  onOpenFullResidentCard: () -> Unit,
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
  val clipboard = LocalClipboardManager.current
  var copiedIdBanner by remember { mutableStateOf(false) }
  var expandedSection by remember { mutableStateOf<String?>(null) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().background(PortalLandingBackground),
    ) {
      // Top Absher Header ("< Back   My Profile")
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("my_profile_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = PortalEmerald,
          )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "My Profile",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = PortalTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Box(
          modifier =
            Modifier.size(width = 76.dp, height = 90.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(Color.White)
              .border(1.dp, PortalFieldBorder, RoundedCornerShape(12.dp)),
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
              tint = PortalEmerald,
              modifier = Modifier.size(44.dp),
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = fullName.uppercase(),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier =
            Modifier.clip(RoundedCornerShape(8.dp))
              .clickable {
                clipboard.setText(AnnotatedString(idNumber))
                copiedIdBanner = true
              }
              .padding(horizontal = 8.dp, vertical = 4.dp),
        ) {
          Text(
            text = "Resident ID Number: $idNumber",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp),
            color = PortalTextSecondary,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.Filled.ContentCopy,
            contentDescription = "Copy Resident ID",
            tint = PortalEmerald,
            modifier = Modifier.size(16.dp),
          )
        }
        if (copiedIdBanner) {
          Text(
            text = "Copied ID to clipboard",
            style = MaterialTheme.typography.labelSmall,
            color = PortalEmerald,
          )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // My Resident ID (matches 00:21 -> 00:23 in video)
        ProfileDocumentTile(
          icon = Icons.Outlined.Badge,
          title = "My Resident ID",
          subtitle = "ID Version ${employee?.copyNumber ?: "1"} · Exp ${employee?.cardValidity ?: "2027/01/17"}",
          onClick = onOpenResidentIdDetail,
          modifier = Modifier.testTag("profile_my_resident_id_tile"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        ProfileDocumentTile(
          icon = Icons.Outlined.MenuBook,
          title = "My Passport",
          subtitle =
            if (!employee?.passportNumber.isNullOrBlank()) "Passport: ${employee?.passportNumber}"
            else "View passport & border number details",
          onClick = {
            expandedSection = if (expandedSection == "passport") null else "passport"
          },
          detailContent =
            if (expandedSection == "passport") {
              "Passport No: ${employee?.passportNumber?.ifBlank { "Not assigned" } ?: "Not assigned"}\n" +
                "Border No: ${employee?.borderNumber?.ifBlank { "Not assigned" } ?: "Not assigned"}\n" +
                "Nationality: ${employee?.nationality ?: "باكستان"}"
            } else {
              null
            },
        )
        Spacer(modifier = Modifier.height(10.dp))

        ProfileDocumentTile(
          icon = Icons.Outlined.FlightTakeoff,
          title = "My Visa",
          subtitle = "Work Permit & Residency (${employee?.workPermitExpiry ?: "Dec 2027"})",
          onClick = {
            expandedSection = if (expandedSection == "visa") null else "visa"
          },
          detailContent =
            if (expandedSection == "visa") {
              "Work Area: ${employee?.workLocation ?: "جدة"}\n" +
                "Employer ID: ${employee?.employerId ?: "7052420382"}\n" +
                "Sponsor: ${employee?.employerName ?: "-"}"
            } else {
              null
            },
        )
        Spacer(modifier = Modifier.height(10.dp))

        ProfileDocumentTile(
          icon = Icons.Outlined.DirectionsCar,
          title = "My Driving License & Vehicles",
          subtitle =
            employee?.vehicleDetails?.ifBlank { "Violations: ${employee.trafficViolationsCount}" }
              ?: "View vehicles & traffic records",
          onClick = {
            expandedSection = if (expandedSection == "traffic") null else "traffic"
          },
          detailContent =
            if (expandedSection == "traffic") {
              "Vehicle: ${employee?.vehicleDetails?.ifBlank { "None registered" } ?: "None registered"}\n" +
                "Traffic Violations: ${employee?.trafficViolationsCount ?: 0} (${employee?.trafficViolationsAmountSar ?: 0} SAR)"
            } else {
              null
            },
        )

        Spacer(modifier = Modifier.height(18.dp))
        Button(
          onClick = onOpenFullResidentCard,
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp),
        ) {
          Text(
            text = "Show Digital Resident Card (هوية مقيم)",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp),
          )
        }
      }
    }
  }
}

@Composable
fun MyResidentIdDetailDialog(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  onDismiss: () -> Unit,
  onOpenFullResidentCard: () -> Unit,
) {
  val idNumber = employee?.employeeId?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
  val copyNumber = employee?.copyNumber?.ifBlank { "1" } ?: "1"
  val issueDate = employee?.issueDate?.ifBlank { "13/02/2024" } ?: "13/02/2024"
  val expiryDate = employee?.cardValidity?.ifBlank { "2027/01/17" } ?: "2027/01/17"
  val clipboard = LocalClipboardManager.current
  var copied by remember { mutableStateOf(false) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().background(PortalLandingBackground),
    ) {
      // Top bar matching video 00:23-00:27
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("resident_id_detail_back"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = PortalEmerald,
          )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "My Resident ID",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = PortalTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp),
      ) {
        val cardShape = RoundedCornerShape(16.dp)
        Surface(
          modifier = Modifier.fillMaxWidth().shadow(2.dp, cardShape),
          shape = cardShape,
          color = Color.White,
        ) {
          Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Outlined.Badge,
                contentDescription = null,
                tint = PortalEmerald,
                modifier = Modifier.size(22.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = "My Resident ID",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
                color = PortalTextPrimary,
              )
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFF0F2F1))
            Spacer(modifier = Modifier.height(14.dp))

            // Resident ID Number with copy icon
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column {
                Text(
                  text = "Resident ID Number",
                  style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
                  color = PortalTextPrimary,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = idNumber,
                  style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
                  color = PortalTextSecondary,
                  modifier = Modifier.testTag("resident_detail_id_number"),
                )
              }
              IconButton(
                onClick = {
                  clipboard.setText(AnnotatedString(idNumber))
                  copied = true
                },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(
                  imageVector = Icons.Filled.ContentCopy,
                  contentDescription = "Copy Resident ID",
                  tint = PortalEmerald,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
            if (copied) {
              Text(
                text = "Resident ID copied",
                style = MaterialTheme.typography.labelSmall,
                color = PortalEmerald,
              )
            }

            Spacer(modifier = Modifier.height(14.dp))
            ResidentIdDetailField(label = "ID Version", value = copyNumber)
            Spacer(modifier = Modifier.height(14.dp))
            ResidentIdDetailField(label = "Issuing Date", value = issueDate)
            Spacer(modifier = Modifier.height(14.dp))
            ResidentIdDetailField(label = "Expiry Date", value = expiryDate)
          }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(
          onClick = onOpenFullResidentCard,
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("open_full_card_from_detail"),
        ) {
          Text(
            text = "Open Resident ID Card & QR Code",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp),
          )
        }
      }
    }
  }
}

@Composable
private fun ResidentIdDetailField(label: String, value: String) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
      color = PortalTextPrimary,
    )
    Spacer(modifier = Modifier.height(3.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
      color = PortalTextSecondary,
    )
  }
}

@Composable
private fun ProfileDocumentTile(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  detailContent: String? = null,
) {
  val shape = RoundedCornerShape(14.dp)
  Surface(
    modifier = modifier.fillMaxWidth().shadow(2.dp, shape).clip(shape).clickable(onClick = onClick),
    shape = shape,
    color = Color.White,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier =
            Modifier.size(42.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(Color(0xFFEBF7F0)),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = PortalEmerald,
            modifier = Modifier.size(22.dp),
          )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
            color = PortalTextPrimary,
          )
          Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
            color = PortalTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        Icon(
          imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
          contentDescription = null,
          tint = PortalTextMuted,
        )
      }
      if (detailContent != null) {
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(color = Color(0xFFF0F2F1))
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = detailContent,
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp, lineHeight = 20.sp),
          color = PortalTextPrimary,
        )
      }
    }
  }
}
