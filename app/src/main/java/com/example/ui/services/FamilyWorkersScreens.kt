package com.example.ui.services

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.BabyChangingStation
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.automirrored.outlined.FactCheck
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.HowToReg
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.PersonSearch
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.EmployeeEntity
import com.example.ui.landing.AbsherDarkSearchBar
import com.example.ui.landing.AbsherTopHeaderBar
import com.example.ui.login.HrSectorId
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherHeaderGreenDeep
import com.example.ui.theme.AbsherInfoBadgeBlue
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald

@Composable
fun FamilyTabScreen(
  employee: EmployeeEntity?,
  searchQuery: String,
  onSearchChange: (String) -> Unit,
  onOpenFamilyService: () -> Unit,
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val familyCount = employee?.familyMembersCount ?: 0
  Column(modifier = modifier.fillMaxSize().background(AbsherDarkBg)) {
    AbsherTopHeaderBar(
      isGreenHeader = false,
      showSearchIcon = false,
      onSettingsClick = onSettingsClick,
      onNotificationsClick = onNotificationsClick,
    )

    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp),
    ) {
      Text(
        text = "Family",
        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold),
        color = AbsherTextPrimary,
      )
      Spacer(modifier = Modifier.height(14.dp))
      AbsherDarkSearchBar(
        query = searchQuery,
        placeholder = "Search by name, ID",
        onQueryChange = onSearchChange,
        testTag = "family_search_input",
      )

      if (familyCount <= 0) {
        Spacer(modifier = Modifier.height(130.dp))
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Icon(
            imageVector = Icons.Outlined.Groups,
            contentDescription = null,
            tint = AbsherMintAccent,
            modifier = Modifier.size(64.dp),
          )
          Spacer(modifier = Modifier.height(14.dp))
          Text(
            text = "No Family Members",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = AbsherTextPrimary,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Once you have family members, they will display here.",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
            color = AbsherTextSecondary,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        Spacer(modifier = Modifier.height(20.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Outlined.Groups,
                contentDescription = null,
                tint = AbsherMintAccent,
                modifier = Modifier.size(30.dp),
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = "$familyCount Registered Dependent(s)",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
                  color = AbsherTextPrimary,
                )
                Text(
                  text = "Sponsor ID: ${employee?.employeeId ?: "-"}",
                  style = MaterialTheme.typography.bodySmall,
                  color = AbsherTextSecondary,
                )
              }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Button(
              onClick = onOpenFamilyService,
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
              modifier = Modifier.fillMaxWidth().height(46.dp),
            ) {
              Text("Manage Family Members & Visas")
            }
          }
        }
      }
    }
  }
}

@Composable
fun WorkersTabScreen(
  employee: EmployeeEntity?,
  searchQuery: String,
  onSearchChange: (String) -> Unit,
  onOpenWorkersService: () -> Unit,
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val workersCount = employee?.domesticWorkersCount ?: 0
  Column(modifier = modifier.fillMaxSize().background(AbsherDarkBg)) {
    AbsherTopHeaderBar(
      isGreenHeader = false,
      showSearchIcon = false,
      onSettingsClick = onSettingsClick,
      onNotificationsClick = onNotificationsClick,
    )

    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp),
    ) {
      Text(
        text = "Workers",
        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold),
        color = AbsherTextPrimary,
      )
      Spacer(modifier = Modifier.height(14.dp))
      AbsherDarkSearchBar(
        query = searchQuery,
        placeholder = "Search by name, ID",
        onQueryChange = onSearchChange,
        testTag = "workers_search_input",
      )

      if (workersCount <= 0) {
        Spacer(modifier = Modifier.height(130.dp))
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Icon(
            imageVector = Icons.Outlined.ManageAccounts,
            contentDescription = null,
            tint = AbsherMintAccent,
            modifier = Modifier.size(64.dp),
          )
          Spacer(modifier = Modifier.height(14.dp))
          Text(
            text = "No Workers",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = AbsherTextPrimary,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Once you have workers under your sponsorship they will display here.",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
            color = AbsherTextSecondary,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        Spacer(modifier = Modifier.height(20.dp))
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Outlined.ManageAccounts,
                contentDescription = null,
                tint = AbsherMintAccent,
                modifier = Modifier.size(30.dp),
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = "$workersCount Sponsored Domestic Worker(s)",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
                  color = AbsherTextPrimary,
                )
                Text(
                  text = "Manage Iqama renewals, visas & transfers",
                  style = MaterialTheme.typography.bodySmall,
                  color = AbsherTextSecondary,
                )
              }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Button(
              onClick = onOpenWorkersService,
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
              modifier = Modifier.fillMaxWidth().height(46.dp),
            ) {
              Text("Manage Domestic Workers")
            }
          }
        }
      }
    }
  }
}

private data class OtherServiceTile(
  val id: String,
  val title: String,
  val icon: ImageVector,
  val action: String,
)

private val OtherServicesCatalog =
  listOf(
    OtherServiceTile("absher_travel", "Absher Travel", Icons.Outlined.FlightTakeoff, "service:absher_travel"),
    OtherServiceTile("manage_auth", "Manage Authorizations", Icons.AutoMirrored.Outlined.FactCheck, "service:absher_tafweed"),
    OtherServiceTile("furijat", "Donate with Furijat", Icons.Outlined.VolunteerActivism, "custom:Donate with Furijat"),
    OtherServiceTile("ehsan", "Donate with Ehsan", Icons.Outlined.VolunteerActivism, "custom:Donate with Ehsan"),
    OtherServiceTile("visit_visa", "Manage Visit Visa", Icons.Outlined.Badge, "service:visit_visa"),
    OtherServiceTile("activation_sites", "Absher Activation Sites", Icons.Outlined.LocationOn, "service:activation_sites"),
    OtherServiceTile("qabul", "Manage Qabul Requests", Icons.Outlined.HowToReg, "service:qabul_requests"),
    OtherServiceTile("birth_cert", "Birth Certificates Services", Icons.Outlined.BabyChangingStation, "service:birth_cert"),
    OtherServiceTile("death_cert", "Death Certificates Services", Icons.Outlined.Description, "service:death_cert"),
    OtherServiceTile("gov_pay", "Government Payments", Icons.Outlined.Payments, "service:gov_payments"),
    OtherServiceTile("resident_requests", "Resident ID Requests", Icons.Outlined.Inventory2, "requests"),
    OtherServiceTile("border_inquiry", "Border Number Inquiry", Icons.Outlined.PersonSearch, "inquiries"),
  )

@Composable
fun OtherServicesScreen(
  searchQuery: String,
  isPersonaliseDismissed: Boolean,
  onSearchChange: (String) -> Unit,
  onDismissPersonalise: () -> Unit,
  onOpenManageAppointments: () -> Unit,
  onOpenDocumentDelivery: () -> Unit,
  onOpenInquiries: () -> Unit,
  onOpenRequests: () -> Unit,
  onOpenServiceById: (String) -> Unit,
  onOpenCustomService: (String, String, HrSectorId) -> Unit,
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val trimmedQuery = searchQuery.trim().lowercase()
  val filtered =
    if (trimmedQuery.isEmpty()) OtherServicesCatalog
    else OtherServicesCatalog.filter { it.title.lowercase().contains(trimmedQuery) }

  Column(modifier = modifier.fillMaxSize().background(AbsherDarkBg)) {
    AbsherTopHeaderBar(
      isGreenHeader = false,
      showSearchIcon = false,
      onSettingsClick = onSettingsClick,
      onNotificationsClick = onNotificationsClick,
    )

    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState()),
    ) {
      Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
          text = "Other Services",
          style = MaterialTheme.typography.headlineMedium.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))
        AbsherDarkSearchBar(
          query = searchQuery,
          placeholder = "Search by Service",
          onQueryChange = onSearchChange,
          testTag = "other_search_input",
        )

        if (!isPersonaliseDismissed && trimmedQuery.isEmpty()) {
          Spacer(modifier = Modifier.height(16.dp))
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = AbsherDarkCard,
            modifier =
              Modifier.fillMaxWidth()
                .border(1.dp, AbsherInfoBadgeBlue.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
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
                  text = "Personalise your Space",
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "Take control of your service lineup by selecting the order that suits you best.",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
                  color = AbsherTextSecondary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                  text = "Personalise Space",
                  style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.5.sp),
                  color = AbsherMintAccent,
                )
              }
              IconButton(onClick = onDismissPersonalise, modifier = Modifier.size(28.dp)) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = "Dismiss",
                  tint = AbsherTextSecondary,
                  modifier = Modifier.size(18.dp),
                )
              }
            }
          }
        }
      }

      if (trimmedQuery.isEmpty()) {
        Spacer(modifier = Modifier.height(18.dp))
        // Preferred Services Emerald Band (01:44)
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
          Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp)) {
            Text(
              text = "Preferred Services",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
              color = Color.White,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              AbsherSquareTile(
                icon = Icons.Outlined.EventAvailable,
                title = "Manage\nAppointments",
                onClick = onOpenManageAppointments,
                modifier = Modifier.weight(1f).testTag("other_manage_appointments"),
              )
              AbsherSquareTile(
                icon = Icons.Outlined.LocalShipping,
                title = "Document\nDelivery",
                onClick = onOpenDocumentDelivery,
                modifier = Modifier.weight(1f).testTag("other_document_delivery"),
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // 2-Column Grid of Other Services
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        filtered.chunked(2).forEach { pair ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            pair.forEach { tile ->
              AbsherSquareTile(
                icon = tile.icon,
                title = tile.title,
                onClick = {
                  when {
                    tile.action == "inquiries" -> onOpenInquiries()
                    tile.action == "requests" -> onOpenRequests()
                    tile.action.startsWith("service:") ->
                      onOpenServiceById(tile.action.removePrefix("service:"))
                    tile.action.startsWith("custom:") -> {
                      val name = tile.action.removePrefix("custom:")
                      onOpenCustomService(name, "Submit or check $name via Absher", HrSectorId.ABSHER_REPORTS)
                    }
                  }
                },
                modifier = Modifier.weight(1f).testTag("other_tile_${tile.id}"),
              )
            }
            if (pair.size == 1) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(88.dp))
    }
  }
}

@Composable
fun AbsherSquareTile(
  icon: ImageVector,
  title: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val shape = RoundedCornerShape(14.dp)
  Surface(
    modifier =
      modifier
        .height(126.dp)
        .clip(shape)
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), shape)
        .clickable(onClick = onClick),
    shape = shape,
    color = AbsherDarkCard,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(15.dp),
      verticalArrangement = Arrangement.SpaceBetween,
      horizontalAlignment = Alignment.Start,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = AbsherMintAccent,
        modifier = Modifier.size(30.dp),
      )
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, lineHeight = 19.sp, fontWeight = FontWeight.Medium),
        color = AbsherTextPrimary,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
