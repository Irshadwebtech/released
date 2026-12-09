package com.example.ui.landing

import androidx.annotation.StringRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.BeachAccess
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.ManageAccounts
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.login.AllHrServicesCatalog
import com.example.ui.login.GeneralServiceId
import com.example.ui.login.HrPortalBrandLogo
import com.example.ui.login.HrSectorId
import com.example.ui.login.HrServiceItem
import com.example.ui.login.PortalTab
import com.example.ui.theme.HRPortalTheme
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalEmeraldBrand
import com.example.ui.theme.PortalEmeraldPressed
import com.example.ui.theme.PortalLandingBackground
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary
import kotlin.math.cos
import kotlin.math.sin

data class GeneralServiceUi(
  val id: GeneralServiceId,
  @StringRes val titleRes: Int,
  @StringRes val descriptionRes: Int,
)

private val PrimaryGeneralServices =
  listOf(
    GeneralServiceUi(
      id = GeneralServiceId.AUTHENTICATION,
      titleRes = R.string.service_auth_title,
      descriptionRes = R.string.service_auth_desc,
    ),
    GeneralServiceUi(
      id = GeneralServiceId.DIGITAL_DOCUMENTS,
      titleRes = R.string.service_docs_title,
      descriptionRes = R.string.service_docs_desc,
    ),
    GeneralServiceUi(
      id = GeneralServiceId.EMPLOYEE_CARD,
      titleRes = R.string.service_card_title,
      descriptionRes = R.string.service_card_desc,
    ),
    GeneralServiceUi(
      id = GeneralServiceId.DIGITAL_IDENTITY,
      titleRes = R.string.service_identity_title,
      descriptionRes = R.string.service_identity_desc,
    ),
  )

private val ExtendedGeneralServices =
  PrimaryGeneralServices +
    listOf(
      GeneralServiceUi(
        id = GeneralServiceId.LEAVE_ATTENDANCE,
        titleRes = R.string.service_leave_title,
        descriptionRes = R.string.service_leave_desc,
      ),
      GeneralServiceUi(
        id = GeneralServiceId.PAYSLIPS_BENEFITS,
        titleRes = R.string.service_payroll_title,
        descriptionRes = R.string.service_payroll_desc,
      ),
    )

private data class QuickAccessItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val sector: HrSectorId,
  val icon: ImageVector,
)

private val AbsherQuickAccessItems =
  listOf(
    QuickAccessItem(
      id = "my_vehicles",
      title = "My Vehicles",
      subtitle = "View details, renew documents, report accidents, and much more.",
      sector = HrSectorId.TRAFFIC,
      icon = Icons.Outlined.DirectionsCar,
    ),
    QuickAccessItem(
      id = "family_members",
      title = "Family Members",
      subtitle = "Manage family registry, newborn registration & dependents.",
      sector = HrSectorId.FAMILY_WORKERS,
      icon = Icons.Outlined.Groups,
    ),
    QuickAccessItem(
      id = "domestic_workers",
      title = "Domestic Workers",
      subtitle = "Renew worker Iqamas, exit/re-entry visas & transfers.",
      sector = HrSectorId.FAMILY_WORKERS,
      icon = Icons.Outlined.ManageAccounts,
    ),
    QuickAccessItem(
      id = "absher_reports",
      title = "Absher Reports",
      subtitle = "Issue verified official electronic reports & authorizations.",
      sector = HrSectorId.ABSHER_REPORTS,
      icon = Icons.Outlined.Description,
    ),
  )

private val MostUsedServiceIds =
  listOf("jawazat_iqama", "jawazat_exit", "traffic_violations", "absher_report")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingScreen(
  employeeId: String,
  employee: EmployeeEntity?,
  requestsCount: Int,
  appointmentsCount: Int,
  selectedServiceId: GeneralServiceId?,
  isViewAllOpen: Boolean,
  onSignOutClick: () -> Unit,
  onNavigateTab: (PortalTab) -> Unit,
  onOpenSector: (HrSectorId) -> Unit = {},
  onServiceClick: (GeneralServiceId) -> Unit,
  onMostUsedServiceClick: (HrServiceItem) -> Unit,
  onDismissServiceDetail: () -> Unit,
  onViewAllClick: () -> Unit,
  onDismissViewAll: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()
  val displayIdentity = employee?.let { "${it.fullName} (${it.employeeId})" } ?: employeeId
  val leaveDays = employee?.leaveBalanceDays ?: 18
  val mostUsedServices =
    AllHrServicesCatalog.filter { it.id in MostUsedServiceIds }

  var isFullCardOpen by remember { mutableStateOf(false) }
  var isQrModalOpen by remember { mutableStateOf(false) }
  var isMyProfileOpen by remember { mutableStateOf(false) }
  var isResidentIdDetailOpen by remember { mutableStateOf(false) }

  Box(
    modifier = modifier.fillMaxSize().background(PortalLandingBackground),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(scrollState),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Top white hero card with rounded bottom corners and subtle shadow
      val heroShape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .shadow(
              elevation = 5.dp,
              shape = heroShape,
              ambientColor = Color.Black.copy(alpha = 0.08f),
              spotColor = Color.Black.copy(alpha = 0.08f),
            )
            .clip(heroShape)
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Spacer(modifier = Modifier.height(10.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
          HrPortalBrandLogo(modifier = Modifier.align(Alignment.Center))
          IconButton(
            onClick = onSignOutClick,
            modifier =
              Modifier.align(Alignment.TopEnd)
                .minimumInteractiveComponentSize()
                .testTag("home_sign_out_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Logout,
              contentDescription = stringResource(R.string.cd_sign_out),
              tint = PortalEmerald,
              modifier = Modifier.size(22.dp),
            )
          }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
          text = stringResource(R.string.landing_hero_subtitle),
          style =
            MaterialTheme.typography.headlineMedium.copy(
              fontSize = 23.sp,
              lineHeight = 30.sp,
              fontWeight = FontWeight.Bold,
              letterSpacing = (-0.1).sp,
            ),
          color = PortalTextPrimary,
          textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Post-login active employee session pill (no repeat LOGIN button)
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(12.dp))
              .background(Color(0xFFEBF7F0))
              .border(
                width = 1.dp,
                color = PortalEmerald.copy(alpha = 0.25f),
                shape = RoundedCornerShape(12.dp),
              )
              .padding(horizontal = 16.dp, vertical = 13.dp)
              .testTag("signed_in_status_banner"),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.VerifiedUser,
              contentDescription = null,
              tint = PortalEmerald,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = stringResource(R.string.home_signed_in_badge, displayIdentity),
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp),
              color = PortalTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier.size(8.dp).clip(CircleShape).background(PortalEmeraldBrand)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = stringResource(R.string.home_status_active),
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.SemiBold,
                ),
              color = PortalEmerald,
            )
          }
        }

        Spacer(modifier = Modifier.height(22.dp))
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Absher User Header Banner (Photo + Name + Resident ID -> opens My Profile)
      UserProfileHeaderCard(
        employee = employee,
        fallbackEmployeeId = employeeId,
        onClick = { isMyProfileOpen = true },
        modifier = Modifier.padding(horizontal = 20.dp),
      )

      Spacer(modifier = Modifier.height(14.dp))

      // Absher-mirrored "My Dashboard" quick summary widgets
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        DashboardSummaryCard(
          label = stringResource(R.string.metric_leave_balance),
          value = stringResource(R.string.metric_leave_value, leaveDays),
          onClick = { onNavigateTab(PortalTab.SERVICES) },
          modifier = Modifier.weight(1f).testTag("metric_leave_card"),
        )
        DashboardSummaryCard(
          label = stringResource(R.string.metric_pending_requests),
          value = requestsCount.toString(),
          onClick = { onNavigateTab(PortalTab.INQUIRIES) },
          modifier = Modifier.weight(1f).testTag("metric_requests_card"),
        )
        DashboardSummaryCard(
          label = stringResource(R.string.metric_appointments),
          value = appointmentsCount.toString(),
          onClick = { onNavigateTab(PortalTab.APPOINTMENTS) },
          modifier = Modifier.weight(1f).testTag("metric_appointments_card"),
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      // "My Digital Documents" matching Absher Home layout (Resident ID tile + Issuing/Expiry + Full Card)
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.section_my_digital_documents),
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 19.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        TextButton(
          onClick = { isResidentIdDetailOpen = true },
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
          modifier = Modifier.minimumInteractiveComponentSize().testTag("digital_docs_see_all"),
        ) {
          Text(
            text = "See All",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
            color = PortalEmerald,
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Thumbnail strip matching video (Resident ID mini card + My Resident ID Expiry & QR actions)
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        ResidentIdMiniThumbnail(
          employee = employee,
          onClick = { isFullCardOpen = true },
        )
        Surface(
          modifier =
            Modifier.size(width = 174.dp, height = 104.dp)
              .shadow(3.dp, RoundedCornerShape(14.dp))
              .clip(RoundedCornerShape(14.dp))
              .clickable { isResidentIdDetailOpen = true }
              .testTag("digital_doc_expiry_tile"),
          shape = RoundedCornerShape(14.dp),
          color = Color(0xFF0E6C3E),
        ) {
          Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "My Resident ID",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 13.5.sp, fontWeight = FontWeight.Bold),
                color = Color.White,
              )
              Icon(
                imageVector = Icons.Filled.QrCode2,
                contentDescription = "Open Dynamic QR",
                tint = Color.White,
                modifier =
                  Modifier.size(22.dp)
                    .clickable { isQrModalOpen = true }
                    .testTag("home_quick_qr_icon"),
              )
            }
            Column {
              Text(
                text = "Issuing: ${employee?.issueDate ?: "13/02/2024"}",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                color = Color.White.copy(alpha = 0.88f),
              )
              Text(
                text = "Expiry: ${employee?.cardValidity ?: "2027/01/17"}",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold),
                color = Color.White,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      ArabicResidentIdCard(
        employee = employee,
        fallbackEmployeeId = employeeId,
        onQrClick = { isQrModalOpen = true },
        modifier =
          Modifier.padding(horizontal = 20.dp)
            .clickable { isFullCardOpen = true }
            .testTag("home_arabic_resident_card"),
      )

      Spacer(modifier = Modifier.height(20.dp))

      // Absher-styled "Quick Access" emerald container (My Vehicles, Family Members, Workers, Reports)
      AbsherQuickAccessSection(
        employee = employee,
        onItemClick = { item -> onOpenSector(item.sector) },
        modifier = Modifier.fillMaxWidth(),
      )

      Spacer(modifier = Modifier.height(20.dp))

      // Section header row: "General Services" + "View All"
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.section_general_services),
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 19.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )

        TextButton(
          onClick = onViewAllClick,
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
          modifier =
            Modifier.minimumInteractiveComponentSize().testTag("view_all_services_button"),
        ) {
          Text(
            text = stringResource(R.string.action_view_all),
            style =
              MaterialTheme.typography.titleMedium.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
              ),
            color = PortalEmerald,
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // 2x2 Grid of General Service cards matching reference proportions
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          GeneralServiceCard(
            item = PrimaryGeneralServices[0],
            onClick = { onServiceClick(PrimaryGeneralServices[0].id) },
            modifier = Modifier.weight(1f),
          )
          GeneralServiceCard(
            item = PrimaryGeneralServices[1],
            onClick = { onServiceClick(PrimaryGeneralServices[1].id) },
            modifier = Modifier.weight(1f),
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          GeneralServiceCard(
            item = PrimaryGeneralServices[2],
            onClick = { onServiceClick(PrimaryGeneralServices[2].id) },
            modifier = Modifier.weight(1f),
          )
          GeneralServiceCard(
            item = PrimaryGeneralServices[3],
            onClick = { onServiceClick(PrimaryGeneralServices[3].id) },
            modifier = Modifier.weight(1f),
          )
        }
      }

      Spacer(modifier = Modifier.height(22.dp))

      // Absher-mirrored "Most Used Services" section
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.section_most_used),
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 19.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        TextButton(
          onClick = { onNavigateTab(PortalTab.SERVICES) },
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Text(
            text = stringResource(R.string.nav_services),
            style =
              MaterialTheme.typography.titleMedium.copy(
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
              ),
            color = PortalEmerald,
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(
              elevation = 2.dp,
              shape = RoundedCornerShape(14.dp),
              ambientColor = Color.Black.copy(alpha = 0.05f),
              spotColor = Color.Black.copy(alpha = 0.05f),
            ),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
      ) {
        Column(modifier = Modifier.fillMaxWidth()) {
          mostUsedServices.forEachIndexed { index, service ->
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clickable { onMostUsedServiceClick(service) }
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("most_used_${service.id}"),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = mostUsedIconFor(service.id),
                contentDescription = null,
                tint = PortalEmerald,
                modifier = Modifier.size(22.dp),
              )
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = service.title,
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                  color = PortalTextPrimary,
                )
                Text(
                  text = service.subtitle,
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
                modifier = Modifier.size(20.dp),
              )
            }
            if (index < mostUsedServices.lastIndex) {
              HorizontalDivider(color = Color(0xFFF0F2F1))
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Subtle enterprise footer matching the bottom badge layout of the reference
      Row(
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
      ) {
        FooterStarburstMark(modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = stringResource(R.string.footer_powered_by),
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.5.sp, lineHeight = 16.sp),
          color = PortalTextMuted,
          textAlign = TextAlign.Center,
        )
      }

      Spacer(modifier = Modifier.height(12.dp))
    }
  }

  // Service detail bottom sheet (authenticated employee view — includes Digital ID Card preview)
  val activeService =
    selectedServiceId?.let { id -> ExtendedGeneralServices.firstOrNull { it.id == id } }
  if (activeService != null) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = onDismissServiceDetail,
      sheetState = sheetState,
      containerColor = Color.White,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        if (activeService.id == GeneralServiceId.EMPLOYEE_CARD || activeService.id == GeneralServiceId.DIGITAL_DOCUMENTS) {
          DigitalEmployeeCardPreview(
            employeeId = employee?.employeeId ?: employeeId,
            fullName = employee?.fullName ?: employeeId,
            department = employee?.department ?: "Corporate Operations",
            jobTitle = employee?.jobTitle ?: "عامل إنشاءات",
            cardNumber = employee?.cardNumber ?: "ID-2026-$employeeId",
            validThru = employee?.cardValidity ?: "2027/03/05",
            isActive = employee?.isActive ?: true,
            employee = employee,
          )
          Spacer(modifier = Modifier.height(18.dp))
        } else {
          GeneralServiceIcon(serviceId = activeService.id, modifier = Modifier.size(48.dp))
          Spacer(modifier = Modifier.height(14.dp))
        }
        Text(
          text = stringResource(activeService.titleRes).replace("\n", " "),
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = stringResource(R.string.home_signed_in_badge, employeeId),
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
          color = PortalEmerald,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = stringResource(activeService.descriptionRes),
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.5.sp, lineHeight = 21.sp),
          color = PortalTextSecondary,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
          onClick = onDismissServiceDetail,
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("sheet_done_button"),
        ) {
          Text(
            text = stringResource(R.string.action_done),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
          )
        }
        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }

  // "View All" directory bottom sheet
  if (isViewAllOpen) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = onDismissViewAll,
      sheetState = sheetState,
      containerColor = Color.White,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp)
      ) {
        Text(
          text = stringResource(R.string.all_services_sheet_title),
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
          modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
        )
        Spacer(modifier = Modifier.height(4.dp))
        ExtendedGeneralServices.forEachIndexed { index, service ->
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { onServiceClick(service.id) }
                .padding(horizontal = 8.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            GeneralServiceIcon(serviceId = service.id, modifier = Modifier.size(34.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = stringResource(service.titleRes).replace("\n", " "),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
                color = PortalTextPrimary,
              )
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = stringResource(service.descriptionRes),
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp, lineHeight = 18.sp),
                color = PortalTextSecondary,
              )
            }
          }
          if (index < ExtendedGeneralServices.lastIndex) {
            HorizontalDivider(color = Color(0xFFECEFEF))
          }
        }
        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }

  if (isMyProfileOpen) {
    MyProfileDialog(
      employee = employee,
      fallbackEmployeeId = employeeId,
      onDismiss = { isMyProfileOpen = false },
      onOpenResidentIdDetail = {
        isMyProfileOpen = false
        isResidentIdDetailOpen = true
      },
      onOpenFullResidentCard = {
        isMyProfileOpen = false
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
}

@Composable
private fun DashboardSummaryCard(
  label: String,
  value: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val shape = RoundedCornerShape(12.dp)
  Surface(
    modifier =
      modifier
        .shadow(
          elevation = 2.dp,
          shape = shape,
          ambientColor = Color.Black.copy(alpha = 0.05f),
          spotColor = Color.Black.copy(alpha = 0.05f),
        )
        .clip(shape)
        .clickable(onClick = onClick),
    shape = shape,
    color = Color.White,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
        color = PortalEmerald,
        maxLines = 1,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.5.sp),
        color = PortalTextSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center,
      )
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

@Composable
private fun AbsherQuickAccessSection(
  employee: EmployeeEntity?,
  onItemClick: (QuickAccessItem) -> Unit,
  modifier: Modifier = Modifier,
) {
  val items =
    AbsherQuickAccessItems.map { item ->
      val dynamicSubtitle =
        when (item.id) {
          "my_vehicles" -> {
            val vehicle = employee?.vehicleDetails.orEmpty()
            val count = employee?.trafficViolationsCount ?: 0
            val fine = employee?.trafficViolationsAmountSar ?: 0
            if (vehicle.isNotBlank()) "$vehicle · Violations: $count ($fine SAR)"
            else if (count > 0) "$count traffic violation(s) ($fine SAR) · View & pay fines."
            else item.subtitle
          }
          "family_members" -> {
            val count = employee?.familyMembersCount ?: 0
            if (count > 0) "$count registered family member(s) · Manage Iqamas & visas."
            else item.subtitle
          }
          "domestic_workers" -> {
            val count = employee?.domesticWorkersCount ?: 0
            if (count > 0) "$count registered domestic worker(s) · Renewals & visas."
            else item.subtitle
          }
          "absher_reports" -> {
            val code = employee?.absherReportCode.orEmpty()
            if (code.isNotBlank()) "Assigned Report Ref: $code · Tap to issue or verify."
            else item.subtitle
          }
          else -> item.subtitle
        }
      item.copy(subtitle = dynamicSubtitle)
    }

  Box(
    modifier =
      modifier
        .background(
          Brush.linearGradient(
            colors = listOf(Color(0xFF0A6E3C), Color(0xFF0E7D45)),
          )
        )
  ) {
    Canvas(modifier = Modifier.matchParentSize()) {
      val step = 28.dp.toPx()
      var x = 0f
      while (x < size.width) {
        drawLine(
          color = Color.White.copy(alpha = 0.06f),
          start = Offset(x, 0f),
          end = Offset(x, size.height),
          strokeWidth = 1.5f,
        )
        drawLine(
          color = Color.White.copy(alpha = 0.05f),
          start = Offset(x, size.height * 0.2f),
          end = Offset(x + step * 0.8f, size.height * 0.2f),
          strokeWidth = 1.5f,
        )
        x += step
      }
    }

    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp)) {
      Text(
        text = stringResource(R.string.section_quick_access),
        style =
          MaterialTheme.typography.titleMedium.copy(
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
          ),
        color = Color.White,
        modifier = Modifier.padding(horizontal = 20.dp),
      )

      Spacer(modifier = Modifier.height(14.dp))

      Row(
        modifier =
          Modifier.fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        items.forEach { item ->
          val cardShape = RoundedCornerShape(14.dp)
          Surface(
            modifier =
              Modifier.width(268.dp)
                .shadow(
                  elevation = 3.dp,
                  shape = cardShape,
                  ambientColor = Color.Black.copy(alpha = 0.14f),
                  spotColor = Color.Black.copy(alpha = 0.14f),
                )
                .clip(cardShape)
                .clickable { onItemClick(item) }
                .testTag("quick_access_${item.id}"),
            shape = cardShape,
            color = Color.White,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier.size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEBF7F0)),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = item.icon,
                  contentDescription = item.title,
                  tint = PortalEmerald,
                  modifier = Modifier.size(26.dp),
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.title,
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
                  color = PortalTextPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = item.subtitle,
                  style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp, lineHeight = 16.sp),
                  color = PortalTextSecondary,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                )
              }
            }
          }
        }
      }
    }
  }
}

private fun mostUsedIconFor(serviceId: String): ImageVector =
  when (serviceId) {
    "jawazat_iqama" -> Icons.Outlined.Badge
    "jawazat_exit" -> Icons.Outlined.FlightTakeoff
    "traffic_violations" -> Icons.Outlined.DirectionsCar
    "absher_report" -> Icons.Outlined.Description
    else -> Icons.Outlined.BeachAccess
  }

@Composable
private fun GeneralServiceCard(
  item: GeneralServiceUi,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val cardShape = RoundedCornerShape(14.dp)
  Surface(
    modifier =
      modifier
        .height(148.dp)
        .shadow(
          elevation = 3.dp,
          shape = cardShape,
          ambientColor = Color.Black.copy(alpha = 0.06f),
          spotColor = Color.Black.copy(alpha = 0.06f),
        )
        .clip(cardShape)
        .clickable(onClick = onClick)
        .testTag("service_card_${item.id.name.lowercase()}"),
    shape = cardShape,
    color = Color.White,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      GeneralServiceIcon(serviceId = item.id, modifier = Modifier.size(46.dp))
      Spacer(modifier = Modifier.height(14.dp))
      Text(
        text = stringResource(item.titleRes),
        style =
          MaterialTheme.typography.titleMedium.copy(
            fontSize = 15.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.Medium,
          ),
        color = PortalTextPrimary,
        textAlign = TextAlign.Center,
      )
    }
  }
}

@Composable
private fun GeneralServiceIcon(serviceId: GeneralServiceId, modifier: Modifier = Modifier) {
  when (serviceId) {
    GeneralServiceId.AUTHENTICATION -> {
      Icon(
        imageVector = Icons.Outlined.Fingerprint,
        contentDescription = null,
        tint = PortalEmerald,
        modifier = modifier,
      )
    }
    GeneralServiceId.DIGITAL_DOCUMENTS -> {
      Canvas(modifier = modifier) {
        val stroke = 2.6.dp.toPx()
        val w = size.width
        val h = size.height
        val pad = w * 0.09f
        val cornerLen = w * 0.22f

        val brackets = Path().apply {
          moveTo(pad, pad + cornerLen)
          lineTo(pad, pad)
          lineTo(pad + cornerLen, pad)
          moveTo(w - pad - cornerLen, pad)
          lineTo(w - pad, pad)
          lineTo(w - pad, pad + cornerLen)
          moveTo(pad, h - pad - cornerLen)
          lineTo(pad, h - pad)
          lineTo(pad + cornerLen, h - pad)
          moveTo(w - pad - cornerLen, h - pad)
          lineTo(w - pad, h - pad)
          lineTo(w - pad, h - pad - cornerLen)
        }
        drawPath(
          path = brackets,
          color = PortalEmerald,
          style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        val sqSize = w * 0.22f
        val sqRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        val leftX = w * 0.23f
        val rightX = w * 0.55f
        val topY = h * 0.23f
        val botY = h * 0.55f

        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(leftX, topY),
          size = Size(sqSize, sqSize),
          cornerRadius = sqRadius,
          style = Stroke(width = stroke),
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(rightX, topY),
          size = Size(sqSize, sqSize),
          cornerRadius = sqRadius,
          style = Stroke(width = stroke),
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(leftX, botY),
          size = Size(sqSize, sqSize),
          cornerRadius = sqRadius,
          style = Stroke(width = stroke),
        )

        val dotSize = w * 0.095f
        val dotCorner = CornerRadius(1.2.dp.toPx(), 1.2.dp.toPx())
        val dotOffset = w * 0.135f
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(rightX, botY),
          size = Size(dotSize, dotSize),
          cornerRadius = dotCorner,
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(rightX + dotOffset, botY),
          size = Size(dotSize, dotSize),
          cornerRadius = dotCorner,
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(rightX, botY + dotOffset),
          size = Size(dotSize, dotSize),
          cornerRadius = dotCorner,
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(rightX + dotOffset, botY + dotOffset),
          size = Size(dotSize, dotSize),
          cornerRadius = dotCorner,
        )
      }
    }
    GeneralServiceId.EMPLOYEE_CARD -> {
      Canvas(modifier = modifier) {
        val stroke = 2.6.dp.toPx()
        val w = size.width
        val h = size.height
        val cardLeft = w * 0.08f
        val cardTop = h * 0.22f
        val cardW = w * 0.84f
        val cardH = h * 0.56f

        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(cardLeft, cardTop),
          size = Size(cardW, cardH),
          cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
          style = Stroke(width = stroke),
        )
        drawRoundRect(
          color = PortalEmerald,
          topLeft = Offset(cardLeft + cardW * 0.12f, cardTop + cardH * 0.25f),
          size = Size(cardW * 0.23f, cardH * 0.50f),
          cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
          style = Stroke(width = stroke * 0.9f),
        )
        val lineStartX = cardLeft + cardW * 0.48f
        val lineEndX = cardLeft + cardW * 0.86f
        val line1Y = cardTop + cardH * 0.37f
        val line2Y = cardTop + cardH * 0.63f
        drawLine(
          color = PortalEmerald,
          start = Offset(lineStartX, line1Y),
          end = Offset(lineEndX, line1Y),
          strokeWidth = stroke,
          cap = StrokeCap.Round,
        )
        drawLine(
          color = PortalEmerald,
          start = Offset(lineStartX, line2Y),
          end = Offset(cardLeft + cardW * 0.74f, line2Y),
          strokeWidth = stroke,
          cap = StrokeCap.Round,
        )
      }
    }
    GeneralServiceId.DIGITAL_IDENTITY -> {
      Canvas(modifier = modifier) {
        val stroke = 2.6.dp.toPx()
        val w = size.width
        val h = size.height
        val cx = w / 2f

        drawCircle(
          color = PortalEmerald,
          radius = w * 0.145f,
          center = Offset(cx, h * 0.30f),
          style = Stroke(width = stroke),
        )
        val bodyPath = Path().apply {
          moveTo(w * 0.22f, h * 0.82f)
          lineTo(w * 0.22f, h * 0.70f)
          quadraticTo(w * 0.22f, h * 0.54f, w * 0.38f, h * 0.54f)
          lineTo(w * 0.62f, h * 0.54f)
          quadraticTo(w * 0.78f, h * 0.54f, w * 0.78f, h * 0.70f)
          lineTo(w * 0.78f, h * 0.82f)
        }
        drawPath(
          path = bodyPath,
          color = PortalEmerald,
          style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
      }
    }
    GeneralServiceId.LEAVE_ATTENDANCE -> {
      Icon(
        imageVector = Icons.Outlined.BeachAccess,
        contentDescription = null,
        tint = PortalEmerald,
        modifier = modifier,
      )
    }
    GeneralServiceId.PAYSLIPS_BENEFITS -> {
      Icon(
        imageVector = Icons.AutoMirrored.Outlined.ReceiptLong,
        contentDescription = null,
        tint = PortalEmerald,
        modifier = modifier,
      )
    }
  }
}

@Composable
private fun FooterStarburstMark(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val rOuter = size.minDimension * 0.44f
    val rInner = size.minDimension * 0.22f
    val dotRadius = size.minDimension * 0.065f

    for (i in 0 until 8) {
      val angle = Math.toRadians(i * 45.0)
      drawCircle(
        color = PortalEmeraldBrand,
        radius = dotRadius,
        center =
          Offset(
            x = cx + (rOuter * cos(angle)).toFloat(),
            y = cy + (rOuter * sin(angle)).toFloat(),
          ),
      )
      val innerAngle = Math.toRadians(i * 45.0 + 22.5)
      drawCircle(
        color = PortalEmeraldBrand.copy(alpha = 0.65f),
        radius = dotRadius * 0.8f,
        center =
          Offset(
            x = cx + (rInner * cos(innerAngle)).toFloat(),
            y = cy + (rInner * sin(innerAngle)).toFloat(),
          ),
      )
    }
    drawCircle(
      color = PortalEmeraldBrand,
      radius = dotRadius * 0.9f,
      center = Offset(cx, cy),
    )
  }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LandingScreenPreview() {
  HRPortalTheme {
    LandingScreen(
      employeeId = "2603937588",
      employee = null,
      requestsCount = 2,
      appointmentsCount = 2,
      selectedServiceId = null,
      isViewAllOpen = false,
      onSignOutClick = {},
      onNavigateTab = {},
      onServiceClick = {},
      onMostUsedServiceClick = {},
      onDismissServiceDetail = {},
      onViewAllClick = {},
      onDismissViewAll = {},
    )
  }
}
