package com.example.ui.services

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.login.AllHrServicesCatalog
import com.example.ui.login.HrSectorId
import com.example.ui.login.HrServiceItem
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalLandingBackground
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary

private data class SectorMeta(
  val id: HrSectorId,
  val title: String,
  val subtitle: String,
  val icon: ImageVector,
)

private val HrSectors =
  listOf(
    SectorMeta(
      id = HrSectorId.CIVIL_AFFAIRS,
      title = "Civil Affairs (الأحوال المدنية)",
      subtitle = "National ID, newborn registry & family records",
      icon = Icons.Outlined.Badge,
    ),
    SectorMeta(
      id = HrSectorId.PASSPORTS,
      title = "Passports - Jawazat (الجوازات)",
      subtitle = "Iqama renewal, exit/re-entry visas & travel records",
      icon = Icons.Outlined.FlightTakeoff,
    ),
    SectorMeta(
      id = HrSectorId.TRAFFIC,
      title = "Traffic - Moroor (المرور)",
      subtitle = "Traffic violations, vehicle Istimara & driving license",
      icon = Icons.Outlined.DirectionsCar,
    ),
    SectorMeta(
      id = HrSectorId.FAMILY_WORKERS,
      title = "Family & Workers (الأسرة والعمالة)",
      subtitle = "Dependents, domestic worker visas & transfers",
      icon = Icons.Outlined.Groups,
    ),
    SectorMeta(
      id = HrSectorId.ABSHER_REPORTS,
      title = "Absher Reports & Authorizations",
      subtitle = "Official electronic reports & digital Tafweed",
      icon = Icons.Outlined.Description,
    ),
  )

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServicesScreen(
  searchQuery: String,
  expandedSector: HrSectorId,
  activeService: HrServiceItem?,
  requestNotes: String,
  onSearchChange: (String) -> Unit,
  onToggleSector: (HrSectorId) -> Unit,
  onOpenService: (HrServiceItem) -> Unit,
  onDismissService: () -> Unit,
  onRequestNotesChange: (String) -> Unit,
  onSubmitRequest: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()
  val trimmedQuery = searchQuery.trim().lowercase()

  Box(
    modifier = modifier.fillMaxSize().background(PortalLandingBackground),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize().verticalScroll(scrollState),
    ) {
      // Top white rounded-bottom header matching Absher portal style
      val headerShape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .shadow(
              elevation = 5.dp,
              shape = headerShape,
              ambientColor = Color.Black.copy(alpha = 0.08f),
              spotColor = Color.Black.copy(alpha = 0.08f),
            )
            .clip(headerShape)
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 20.dp, vertical = 18.dp),
      ) {
        Text(
          text = stringResource(R.string.services_header_title),
          style =
            MaterialTheme.typography.headlineMedium.copy(
              fontSize = 24.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = stringResource(R.string.services_header_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Clean search bar matching Absher input aesthetic
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(10.dp))
              .background(Color(0xFFF9FAF9))
              .border(1.dp, PortalFieldBorder, RoundedCornerShape(10.dp))
              .padding(horizontal = 14.dp, vertical = 11.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = stringResource(R.string.cd_search),
            tint = PortalEmerald,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (searchQuery.isEmpty()) {
              Text(
                text = stringResource(R.string.services_search_placeholder),
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                color = PortalTextMuted,
              )
            }
            BasicTextField(
              value = searchQuery,
              onValueChange = onSearchChange,
              singleLine = true,
              textStyle =
                MaterialTheme.typography.bodyLarge.copy(
                  fontSize = 15.sp,
                  color = PortalTextPrimary,
                ),
              cursorBrush = SolidColor(PortalEmerald),
              modifier = Modifier.fillMaxWidth().testTag("services_search_input"),
            )
          }
          if (searchQuery.isNotEmpty()) {
            IconButton(
              onClick = { onSearchChange("") },
              modifier = Modifier.size(28.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = stringResource(R.string.action_close),
                tint = PortalTextMuted,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      if (trimmedQuery.isNotEmpty()) {
        val filtered =
          AllHrServicesCatalog.filter {
            it.title.lowercase().contains(trimmedQuery) ||
              it.subtitle.lowercase().contains(trimmedQuery)
          }
        if (filtered.isEmpty()) {
          Box(
            modifier = Modifier.fillMaxWidth().padding(32.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = stringResource(R.string.services_empty_search),
              style = MaterialTheme.typography.bodyMedium,
              color = PortalTextSecondary,
            )
          }
        } else {
          Surface(
            modifier =
              Modifier.fillMaxWidth()
                .padding(horizontal = 20.dp)
                .shadow(2.dp, RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
          ) {
            Column {
              filtered.forEachIndexed { idx, service ->
                HrServiceRow(service = service, onClick = { onOpenService(service) })
                if (idx < filtered.lastIndex) {
                  HorizontalDivider(color = Color(0xFFF0F2F1))
                }
              }
            }
          }
        }
      } else {
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          HrSectors.forEach { sector ->
            val isExpanded = sector.id == expandedSector
            val sectorItems = AllHrServicesCatalog.filter { it.sector == sector.id }
            val cardShape = RoundedCornerShape(14.dp)

            Surface(
              modifier =
                Modifier.fillMaxWidth()
                  .shadow(
                    elevation = 2.dp,
                    shape = cardShape,
                    ambientColor = Color.Black.copy(alpha = 0.05f),
                    spotColor = Color.Black.copy(alpha = 0.05f),
                  ),
              shape = cardShape,
              color = Color.White,
            ) {
              Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                  modifier =
                    Modifier.fillMaxWidth()
                      .clickable { onToggleSector(sector.id) }
                      .padding(horizontal = 16.dp, vertical = 16.dp)
                      .testTag("sector_${sector.id.name.lowercase()}"),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Box(
                    modifier =
                      Modifier.size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEBF7F0)),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = sector.icon,
                      contentDescription = null,
                      tint = PortalEmerald,
                      modifier = Modifier.size(24.dp),
                    )
                  }
                  Spacer(modifier = Modifier.width(14.dp))
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = sector.title,
                      style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp),
                      color = PortalTextPrimary,
                    )
                    Text(
                      text = sector.subtitle,
                      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                      color = PortalTextSecondary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                  }
                  Icon(
                    imageVector =
                      if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = PortalEmerald,
                  )
                }

                AnimatedVisibility(visible = isExpanded) {
                  Column {
                    HorizontalDivider(color = Color(0xFFF0F2F1))
                    sectorItems.forEachIndexed { index, item ->
                      HrServiceRow(service = item, onClick = { onOpenService(item) })
                      if (index < sectorItems.lastIndex) {
                        HorizontalDivider(color = Color(0xFFF4F6F5))
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }

  if (activeService != null) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val confirmationMessage = stringResource(R.string.request_submitted_msg, activeService.title)
    ModalBottomSheet(
      onDismissRequest = onDismissService,
      sheetState = sheetState,
      containerColor = Color.White,
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
          text = activeService.title,
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = activeService.subtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
          value = requestNotes,
          onValueChange = onRequestNotesChange,
          label = { Text(stringResource(R.string.request_notes_label)) },
          placeholder = { Text(stringResource(R.string.request_notes_hint)) },
          maxLines = 3,
          modifier = Modifier.fillMaxWidth().testTag("service_request_notes_input"),
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
          onClick = { onSubmitRequest(confirmationMessage) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("submit_service_request_button"),
        ) {
          Text(
            text = stringResource(R.string.action_submit_request),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
          TextButton(
            onClick = onDismissService,
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Text(text = stringResource(R.string.action_cancel), color = PortalTextSecondary)
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}

@Composable
private fun HrServiceRow(service: HrServiceItem, onClick: () -> Unit) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .testTag("hr_service_${service.id}"),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = service.title,
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
          color = PortalTextPrimary,
        )
        if (service.badge != null) {
          Spacer(modifier = Modifier.width(8.dp))
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFEBF7F0))
                .padding(horizontal = 7.dp, vertical = 2.dp)
          ) {
            Text(
              text = service.badge,
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                ),
              color = PortalEmerald,
            )
          }
        }
      }
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = service.subtitle,
        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
        color = PortalTextSecondary,
      )
    }
    Spacer(modifier = Modifier.width(8.dp))
    Icon(
      imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
      contentDescription = null,
      tint = PortalTextMuted,
      modifier = Modifier.size(20.dp),
    )
  }
}
