package com.example.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.BabyChangingStation
import androidx.compose.material.icons.outlined.CarCrash
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.automirrored.outlined.FactCheck
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Portrait
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.landing.AbsherDarkSearchBar
import com.example.ui.landing.AbsherTopHeaderBar
import com.example.ui.login.AllHrServicesCatalog
import com.example.ui.login.HrSectorId
import com.example.ui.login.HrServiceItem
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald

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
  onSettingsClick: () -> Unit = {},
  onNotificationsClick: () -> Unit = {},
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()
  val trimmedQuery = searchQuery.trim().lowercase()
  val filteredServices =
    if (trimmedQuery.isEmpty()) AllHrServicesCatalog
    else
      AllHrServicesCatalog.filter {
        it.title.lowercase().contains(trimmedQuery) ||
          it.subtitle.lowercase().contains(trimmedQuery)
      }

  Box(
    modifier = modifier.fillMaxSize().background(AbsherDarkBg),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.widthIn(max = 640.dp).fillMaxSize()) {
      AbsherTopHeaderBar(
        isGreenHeader = false,
        showSearchIcon = false,
        onSettingsClick = onSettingsClick,
        onNotificationsClick = onNotificationsClick,
      )

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp),
      ) {
        Text(
          text = stringResource(R.string.services_header_title),
          style =
            MaterialTheme.typography.headlineMedium.copy(
              fontSize = 28.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = AbsherTextPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        AbsherDarkSearchBar(
          query = searchQuery,
          placeholder = stringResource(R.string.services_search_placeholder),
          onQueryChange = onSearchChange,
          testTag = "services_search_input",
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredServices.isEmpty()) {
          Box(
            modifier = Modifier.fillMaxWidth().padding(32.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = stringResource(R.string.services_empty_search),
              style = MaterialTheme.typography.bodyMedium,
              color = AbsherTextSecondary,
            )
          }
        } else {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            filteredServices.chunked(2).forEach { pair ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                pair.forEach { service ->
                  AbsherSquareTile(
                    icon = serviceTileIcon(service.id),
                    title = service.title,
                    onClick = { onOpenService(service) },
                    modifier = Modifier.weight(1f).testTag("hr_service_${service.id}"),
                  )
                }
                if (pair.size == 1) {
                  Spacer(modifier = Modifier.weight(1f))
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(88.dp))
      }
    }
  }

  if (activeService != null) {
    ServiceRequestBottomSheet(
      activeService = activeService,
      requestNotes = requestNotes,
      onDismissService = onDismissService,
      onRequestNotesChange = onRequestNotesChange,
      onSubmitRequest = onSubmitRequest,
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceRequestBottomSheet(
  activeService: HrServiceItem,
  requestNotes: String,
  onDismissService: () -> Unit,
  onRequestNotesChange: (String) -> Unit,
  onSubmitRequest: (String) -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  val confirmationMessage = stringResource(R.string.request_submitted_msg, activeService.title)
  ModalBottomSheet(
    onDismissRequest = onDismissService,
    sheetState = sheetState,
    containerColor = AbsherDarkCard,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
      Text(
        text = activeService.title,
        style =
          MaterialTheme.typography.titleMedium.copy(
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          ),
        color = AbsherTextPrimary,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = activeService.subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = AbsherTextSecondary,
      )
      Spacer(modifier = Modifier.height(16.dp))
      OutlinedTextField(
        value = requestNotes,
        onValueChange = onRequestNotesChange,
        label = { Text(stringResource(R.string.request_notes_label), color = AbsherTextSecondary) },
        placeholder = { Text(stringResource(R.string.request_notes_hint), color = AbsherTextSecondary) },
        maxLines = 3,
        colors =
          OutlinedTextFieldDefaults.colors(
            focusedTextColor = AbsherTextPrimary,
            unfocusedTextColor = AbsherTextPrimary,
            focusedBorderColor = AbsherMintAccent,
            unfocusedBorderColor = AbsherDarkBorder,
            cursorColor = AbsherMintAccent,
          ),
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
          Text(text = stringResource(R.string.action_cancel), color = AbsherTextSecondary)
        }
      }
      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

private fun serviceTileIcon(serviceId: String): ImageVector =
  when (serviceId) {
    "absher_travel", "jawazat_exit", "visit_visa" -> Icons.Outlined.FlightTakeoff
    "civil_newborn", "birth_cert" -> Icons.Outlined.BabyChangingStation
    "traffic_license" -> Icons.Outlined.CreditCard
    "jawazat_iqama" -> Icons.Outlined.Badge
    "auth_services" -> Icons.Outlined.Fingerprint
    "update_photo" -> Icons.Outlined.Portrait
    "minor_accident" -> Icons.Outlined.CarCrash
    "jawazat_passport" -> Icons.Outlined.Public
    "traffic_violations", "traffic_istimara" -> Icons.Outlined.DirectionsCar
    "absher_tafweed" -> Icons.AutoMirrored.Outlined.FactCheck
    "family_dependents" -> Icons.Outlined.Groups
    "family_workers" -> Icons.Outlined.ManageAccounts
    else -> Icons.Outlined.Description
  }
