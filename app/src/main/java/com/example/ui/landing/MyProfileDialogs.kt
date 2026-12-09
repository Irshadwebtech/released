package com.example.ui.landing

import android.graphics.BitmapFactory
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Public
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
import androidx.compose.ui.graphics.Brush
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
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCardAlt
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherHeaderGreenDeep
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.PortalEmerald
import java.io.File

private val AbsherDarkBg = Color(0xFF141816)
private val AbsherDarkCard = Color(0xFF252A28)
private val AbsherDarkHeader = Color(0xFF2D3330)
private val AbsherDarkDivider = Color(0xFF3A413E)
private val AbsherDarkTextPrimary = Color(0xFFF3F6F4)
private val AbsherDarkTextSecondary = Color(0xFFC4CBC7)
private val AbsherDarkGreen = Color(0xFF3CB371)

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
          elevation = 4.dp,
          shape = cardShape,
          ambientColor = Color.Black.copy(alpha = 0.25f),
          spotColor = Color.Black.copy(alpha = 0.25f),
        )
        .clip(cardShape)
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.6f), cardShape)
        .clickable(onClick = onClick)
        .testTag("home_user_profile_banner"),
    shape = cardShape,
    color = AbsherDarkCard,
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier.size(width = 50.dp, height = 58.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(AbsherDarkBg)
            .border(1.dp, AbsherDarkBorder, RoundedCornerShape(8.dp)),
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
            modifier = Modifier.size(30.dp),
          )
        }
      }

      Spacer(modifier = Modifier.width(14.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = fullName.uppercase(),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
          color = AbsherDarkTextPrimary,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "ID No.: $idNumber",
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp),
          color = AbsherDarkTextSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }

      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = "Open My Profile",
        tint = AbsherDarkTextSecondary,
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
  onOpenPassportDetail: () -> Unit,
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
      modifier = Modifier.fillMaxSize().background(AbsherDarkBg),
    ) {
      // Top Emerald Header matching 00:21 ("< Back   My Profile")
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .background(Brush.verticalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen)))
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 14.dp, vertical = 14.dp),
      ) {
        Row(
          modifier =
            Modifier.align(Alignment.CenterStart)
              .clip(RoundedCornerShape(10.dp))
              .background(Color.White.copy(alpha = 0.14f))
              .clickable(onClick = onDismiss)
              .padding(horizontal = 10.dp, vertical = 6.dp)
              .testTag("my_profile_back_button"),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = Color.White,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = "Back",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.5.sp),
            color = Color.White,
          )
        }
        Text(
          text = "My Profile",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.5.sp, fontWeight = FontWeight.SemiBold),
          color = Color.White,
          modifier = Modifier.align(Alignment.Center),
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Box(
          modifier =
            Modifier.size(width = 76.dp, height = 88.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(AbsherDarkCard)
              .border(1.dp, AbsherDarkBorder, RoundedCornerShape(12.dp)),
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
              modifier = Modifier.size(44.dp),
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = fullName.uppercase(),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = AbsherDarkTextPrimary,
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
            color = AbsherDarkTextSecondary,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.Filled.ContentCopy,
            contentDescription = "Copy Resident ID",
            tint = AbsherMintAccent,
            modifier = Modifier.size(16.dp),
          )
        }
        if (copiedIdBanner) {
          Text(
            text = "Copied ID to clipboard",
            style = MaterialTheme.typography.labelSmall,
            color = AbsherMintAccent,
          )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Row(
          modifier =
            Modifier.clip(RoundedCornerShape(8.dp))
              .clickable {
                expandedSection = if (expandedSection == "personal") null else "personal"
              }
              .padding(horizontal = 10.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "My Personal Details",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
            color = AbsherMintAccent,
          )
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = AbsherMintAccent,
            modifier = Modifier.size(18.dp),
          )
        }

        AnimatedVisibility(visible = expandedSection == "personal") {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = AbsherDarkCard,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
          ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Text(
                text = "Nationality: ${employee?.nationality ?: "-"} · DOB: ${employee?.birthDate ?: "-"}",
                style = MaterialTheme.typography.bodySmall,
                color = AbsherDarkTextSecondary,
              )
              Text(
                text = "Occupation: ${employee?.jobTitle ?: "-"} · Work Area: ${employee?.workLocation ?: "-"}",
                style = MaterialTheme.typography.bodySmall,
                color = AbsherDarkTextSecondary,
              )
              Text(
                text = "Sponsor: ${employee?.employerName ?: "-"}",
                style = MaterialTheme.typography.bodySmall,
                color = AbsherDarkTextSecondary,
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 2-Column Passport & Resident ID Cards matching 00:21
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          ProfileSquareDocCard(
            icon = Icons.AutoMirrored.Outlined.MenuBook,
            title = "My Passport",
            onClick = onOpenPassportDetail,
            modifier = Modifier.weight(1f).testTag("profile_my_passport_tile"),
          )
          ProfileSquareDocCard(
            icon = Icons.Outlined.Badge,
            title = "My Resident ID",
            onClick = onOpenResidentIdDetail,
            modifier = Modifier.weight(1f).testTag("profile_my_resident_id_tile"),
          )
        }

        Spacer(modifier = Modifier.height(12.dp))

        ProfileDarkRowTile(
          icon = Icons.Outlined.FlightTakeoff,
          title = "My Visa",
          subtitle = "Work Permit & Residency (${employee?.workPermitExpiry ?: "Dec 2027"})",
          onClick = {
            expandedSection = if (expandedSection == "visa") null else "visa"
          },
          detailContent =
            if (expandedSection == "visa") {
              "Border No: ${employee?.borderNumber?.ifBlank { "Not assigned" } ?: "Not assigned"}\n" +
                "Work Area: ${employee?.workLocation ?: "جدة"}\n" +
                "Employer ID: ${employee?.employerId ?: "7052420382"}\n" +
                "Sponsor: ${employee?.employerName ?: "-"}"
            } else {
              null
            },
        )
        Spacer(modifier = Modifier.height(10.dp))

        ProfileDarkRowTile(
          icon = Icons.Outlined.CreditCard,
          title = "My Driving License",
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

        Spacer(modifier = Modifier.height(12.dp))

        // Green Travel Records Banner matching 00:21
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = Color.Transparent,
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(14.dp))
              .background(Brush.horizontalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen)))
              .clickable {
                expandedSection = if (expandedSection == "travel") null else "travel"
              },
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "My Travel Records",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
              color = Color.White,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = "Find your last trips details",
              style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
              color = Color.White.copy(alpha = 0.88f),
            )
            if (expandedSection == "travel") {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "Passport: ${employee?.passportNumber?.ifBlank { "-" } ?: "-"} · Border No: ${employee?.borderNumber?.ifBlank { "-" } ?: "-"}",
                style = MaterialTheme.typography.bodySmall,
                color = AbsherMintAccent,
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ProfileDarkRowTile(
          icon = Icons.Outlined.Groups,
          title = "Labor Importations",
          subtitle = "Family: ${employee?.familyMembersCount ?: 0} · Workers: ${employee?.domesticWorkersCount ?: 0}",
          onClick = {
            expandedSection = if (expandedSection == "labor") null else "labor"
          },
          detailContent =
            if (expandedSection == "labor") {
              "Registered Dependents: ${employee?.familyMembersCount ?: 0}\nSponsored Workers: ${employee?.domesticWorkersCount ?: 0}"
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
private fun ProfileSquareDocCard(
  icon: ImageVector,
  title: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val shape = RoundedCornerShape(14.dp)
  Surface(
    modifier =
      modifier
        .height(108.dp)
        .clip(shape)
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), shape)
        .clickable(onClick = onClick),
    shape = shape,
    color = AbsherDarkCard,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(14.dp),
      verticalArrangement = Arrangement.SpaceBetween,
      horizontalAlignment = Alignment.Start,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = title,
        tint = AbsherDarkTextSecondary,
        modifier = Modifier.size(28.dp),
      )
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.Medium),
        color = AbsherDarkTextPrimary,
      )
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
  val issueDate = employee?.issueDate?.ifBlank { "13/03/2026" } ?: "13/03/2026"
  val expiryDate = employee?.cardValidity?.ifBlank { "05/03/2027" } ?: "05/03/2027"
  val clipboard = LocalClipboardManager.current
  var copied by remember { mutableStateOf(false) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().background(AbsherDarkBg),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("resident_id_detail_back"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = AbsherDarkGreen,
          )
        }
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
      ) {
        val cardShape = RoundedCornerShape(14.dp)
        Surface(
          modifier = Modifier.fillMaxWidth().shadow(3.dp, cardShape),
          shape = cardShape,
          color = AbsherDarkCard,
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .background(AbsherDarkHeader)
                  .padding(horizontal = 16.dp, vertical = 15.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Outlined.Badge,
                contentDescription = null,
                tint = AbsherDarkTextSecondary,
                modifier = Modifier.size(24.dp),
              )
              Spacer(modifier = Modifier.width(12.dp))
              Text(
                text = "My Resident ID",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = AbsherDarkTextPrimary,
              )
            }

            HorizontalDivider(color = AbsherDarkDivider)

            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 18.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column {
                  Text(
                    text = "Resident ID Number",
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
                    color = AbsherDarkTextPrimary,
                  )
                  Spacer(modifier = Modifier.height(6.dp))
                  Text(
                    text = idNumber,
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.5.sp),
                    color = AbsherDarkTextSecondary,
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
                    tint = AbsherDarkGreen,
                    modifier = Modifier.size(22.dp),
                  )
                }
              }
              if (copied) {
                Text(
                  text = "Copied",
                  style = MaterialTheme.typography.labelSmall,
                  color = AbsherDarkGreen,
                )
              }

              Spacer(modifier = Modifier.height(22.dp))
              DarkCardField(label = "ID Version", value = copyNumber)
              Spacer(modifier = Modifier.height(22.dp))
              DarkCardField(label = "Issuing Date", value = issueDate)
              Spacer(modifier = Modifier.height(22.dp))
              DarkCardField(label = "Expiry Date", value = expiryDate)
            }
          }
        }

        Spacer(modifier = Modifier.height(22.dp))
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
fun MyPassportDetailDialog(
  employee: EmployeeEntity?,
  onDismiss: () -> Unit,
) {
  val deposit = employee?.passportDeposit?.ifBlank { "SAR 0.00" } ?: "SAR 0.00"
  val passportType = employee?.passportType?.ifBlank { "Normal" } ?: "Normal"
  val passportNumber = employee?.passportNumber?.ifBlank { "-" } ?: "-"
  val issueDate = employee?.passportIssueDate?.ifBlank { "07/12/2023" } ?: "07/12/2023"
  val expiryDate = employee?.passportExpiryDate?.ifBlank { "06/12/2033" } ?: "06/12/2033"
  val issueCity =
    employee?.passportIssueCity?.ifBlank { employee.nationality.ifBlank { "باكستان" } } ?: "باكستان"
  val status = employee?.passportStatus?.ifBlank { "-" } ?: "-"
  val clipboard = LocalClipboardManager.current
  var copied by remember { mutableStateOf(false) }
  var isExpanded by remember { mutableStateOf(true) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().background(AbsherDarkBg),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("passport_detail_back"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = AbsherDarkGreen,
          )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "My Passport",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.Medium),
          color = AbsherDarkTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
      ) {
        val cardShape = RoundedCornerShape(14.dp)
        Surface(
          modifier = Modifier.fillMaxWidth().shadow(2.dp, cardShape),
          shape = cardShape,
          color = AbsherDarkCard,
        ) {
          Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp)) {
            Text(
              text = "Amount deposit",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
              color = AbsherDarkTextPrimary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = deposit,
              style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.5.sp),
              color = AbsherDarkTextSecondary,
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
          modifier = Modifier.fillMaxWidth().shadow(3.dp, cardShape),
          shape = cardShape,
          color = AbsherDarkCard,
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .background(AbsherDarkHeader)
                  .clickable { isExpanded = !isExpanded }
                  .padding(horizontal = 16.dp, vertical = 15.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Outlined.Public,
                contentDescription = null,
                tint = AbsherDarkTextSecondary,
                modifier = Modifier.size(24.dp),
              )
              Spacer(modifier = Modifier.width(12.dp))
              Text(
                text = "$passportType Passport",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = AbsherDarkTextPrimary,
                modifier = Modifier.weight(1f),
              )
              Icon(
                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = null,
                tint = AbsherDarkTextSecondary,
              )
            }

            AnimatedVisibility(visible = isExpanded) {
              Column(modifier = Modifier.fillMaxWidth()) {
                HorizontalDivider(color = AbsherDarkDivider)
                Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 18.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Column {
                      Text(
                        text = "Passport Number",
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
                        color = AbsherDarkTextPrimary,
                      )
                      Spacer(modifier = Modifier.height(6.dp))
                      Text(
                        text = passportNumber,
                        style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.5.sp),
                        color = AbsherDarkTextSecondary,
                        modifier = Modifier.testTag("passport_detail_number"),
                      )
                    }
                    if (passportNumber != "-") {
                      IconButton(
                        onClick = {
                          clipboard.setText(AnnotatedString(passportNumber))
                          copied = true
                        },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.ContentCopy,
                          contentDescription = "Copy Passport Number",
                          tint = AbsherDarkGreen,
                          modifier = Modifier.size(22.dp),
                        )
                      }
                    }
                  }
                  if (copied) {
                    Text(
                      text = "Copied",
                      style = MaterialTheme.typography.labelSmall,
                      color = AbsherDarkGreen,
                    )
                  }

                  Spacer(modifier = Modifier.height(22.dp))
                  DarkCardField(label = "Type", value = passportType)
                  Spacer(modifier = Modifier.height(22.dp))
                  DarkCardField(label = "Issuing Date", value = issueDate)
                  Spacer(modifier = Modifier.height(22.dp))
                  DarkCardField(label = "Expiry Date", value = expiryDate)
                  Spacer(modifier = Modifier.height(22.dp))
                  DarkCardField(label = "Issuing City", value = issueCity)
                  Spacer(modifier = Modifier.height(22.dp))
                  DarkCardField(label = "Status", value = status)
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun DarkCardField(label: String, value: String) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Text(
      text = label,
      style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
      color = AbsherDarkTextPrimary,
    )
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.5.sp),
      color = AbsherDarkTextSecondary,
    )
  }
}

@Composable
private fun ProfileDarkRowTile(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  detailContent: String? = null,
) {
  val shape = RoundedCornerShape(14.dp)
  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(shape)
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), shape)
        .clickable(onClick = onClick),
    shape = shape,
    color = AbsherDarkCard,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(15.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier =
            Modifier.size(40.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(AbsherDarkCardAlt),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = AbsherMintAccent,
            modifier = Modifier.size(22.dp),
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
            color = AbsherDarkTextPrimary,
          )
          Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
            color = AbsherDarkTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        Icon(
          imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
          contentDescription = null,
          tint = AbsherDarkTextSecondary,
        )
      }
      if (detailContent != null) {
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(color = AbsherDarkDivider)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = detailContent,
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp, lineHeight = 20.sp),
          color = AbsherDarkTextPrimary,
        )
      }
    }
  }
}
