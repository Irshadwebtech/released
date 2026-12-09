package com.example.ui.inquiries

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.login.HrRequestRecord
import com.example.ui.login.InquiryType
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherDarkDivider
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherInfoBadgeBlue
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextMuted
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald

@Composable
fun PublicInquiriesDialog(
  employeeId: String,
  employee: EmployeeEntity?,
  selectedInquiryType: InquiryType,
  verifyInput: String,
  verifyResult: String?,
  onSelectInquiryType: (InquiryType) -> Unit,
  onVerifyInputChange: (String) -> Unit,
  onVerifyClick: () -> Unit,
  onDismiss: () -> Unit,
) {
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier =
        Modifier.fillMaxSize()
          .background(AbsherDarkBg)
          .windowInsetsPadding(WindowInsets.statusBars),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("inquiries_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = AbsherMintAccent,
          )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = stringResource(R.string.inquiries_header_title),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.widthIn(max = 640.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 8.dp),
      ) {
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Outlined.VerifiedUser,
                contentDescription = null,
                tint = AbsherMintAccent,
                modifier = Modifier.size(22.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = stringResource(R.string.verify_cert_title),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, fontWeight = FontWeight.Bold),
                color = AbsherTextPrimary,
              )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
              modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              InquiryType.entries.forEach { type ->
                val selected = type == selectedInquiryType
                Box(
                  modifier =
                    Modifier.clip(RoundedCornerShape(8.dp))
                      .background(if (selected) AbsherHeaderGreen.copy(alpha = 0.45f) else AbsherDarkBg)
                      .border(
                        width = if (selected) 1.5.dp else 1.dp,
                        color = if (selected) AbsherMintAccent else AbsherDarkBorder,
                        shape = RoundedCornerShape(8.dp),
                      )
                      .clickable { onSelectInquiryType(type) }
                      .padding(horizontal = 12.dp, vertical = 8.dp)
                      .testTag("inquiry_type_${type.name.lowercase()}"),
                ) {
                  Text(
                    text = type.title,
                    style = MaterialTheme.typography.labelSmall.copy(
                      fontSize = 12.sp,
                      fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                    ),
                    color = if (selected) AbsherMintAccent else AbsherTextSecondary,
                  )
                }
              }
            }
            Spacer(modifier = Modifier.height(14.dp))
            OutlinedTextField(
              value = verifyInput,
              onValueChange = onVerifyInputChange,
              singleLine = true,
              placeholder = { Text(selectedInquiryType.hint, color = AbsherTextMuted) },
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedTextColor = AbsherTextPrimary,
                  unfocusedTextColor = AbsherTextPrimary,
                  focusedBorderColor = AbsherMintAccent,
                  unfocusedBorderColor = AbsherDarkBorder,
                  cursorColor = AbsherMintAccent,
                ),
              modifier = Modifier.fillMaxWidth().testTag("verify_cert_input"),
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
              onClick = onVerifyClick,
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("verify_cert_button"),
            ) {
              Text(
                text = stringResource(R.string.action_verify),
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp),
              )
            }

            if (verifyResult != null) {
              Spacer(modifier = Modifier.height(12.dp))
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(AbsherHeaderGreen.copy(alpha = 0.25f))
                    .border(1.dp, AbsherMintAccent.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Outlined.CheckCircle,
                  contentDescription = null,
                  tint = AbsherMintAccent,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                  text = verifyResult,
                  style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                  color = AbsherTextPrimary,
                )
              }
            }
          }
        }

        if (employee != null) {
          Spacer(modifier = Modifier.height(16.dp))
          Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = AbsherDarkCard,
          ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text(
                text = "Registered Record Summary",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Bold),
                color = AbsherTextPrimary,
              )
              HorizontalDivider(color = AbsherDarkDivider)
              DarkSummaryRow("Resident ID", employee.employeeId.ifBlank { employeeId })
              DarkSummaryRow("Border Number", employee.borderNumber.ifBlank { "Not assigned" })
              DarkSummaryRow("Passport Number", employee.passportNumber.ifBlank { "-" })
              DarkSummaryRow("Vehicle", employee.vehicleDetails.ifBlank { "None registered" })
              DarkSummaryRow(
                "Traffic Violations",
                "${employee.trafficViolationsCount} (${employee.trafficViolationsAmountSar} SAR)",
              )
              DarkSummaryRow("Report Code", employee.absherReportCode.ifBlank { "-" })
            }
          }
        }
      }
    }
  }
}

@Composable
fun ResidentRequestsDialog(
  requests: List<HrRequestRecord>,
  onDismiss: () -> Unit,
) {
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Column(
      modifier =
        Modifier.fillMaxSize()
          .background(AbsherDarkBg)
          .windowInsetsPadding(WindowInsets.statusBars),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("requests_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.cd_back_button),
            tint = AbsherMintAccent,
          )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = stringResource(R.string.section_my_requests),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      }

      Column(
        modifier =
          Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 10.dp),
      ) {
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(14.dp),
          color = AbsherDarkCard,
        ) {
          if (requests.isEmpty()) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(32.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              Icon(
                imageVector = Icons.Outlined.Inventory2,
                contentDescription = null,
                tint = AbsherMintAccent,
                modifier = Modifier.size(46.dp),
              )
              Spacer(modifier = Modifier.height(10.dp))
              Text(
                text = "No Resident ID or service requests submitted yet.",
                style = MaterialTheme.typography.bodyMedium,
                color = AbsherTextSecondary,
              )
            }
          } else {
            Column(modifier = Modifier.fillMaxWidth()) {
              requests.forEachIndexed { index, req ->
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = req.title,
                      style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                      color = AbsherTextPrimary,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                      text = "${req.id} · ${req.sectorLabel} · ${req.submittedDate}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                      color = AbsherTextMuted,
                    )
                  }
                  Spacer(modifier = Modifier.width(10.dp))
                  Box(
                    modifier =
                      Modifier.clip(RoundedCornerShape(8.dp))
                        .background(
                          if (req.status == "Approved" || req.status == "Ready") {
                            AbsherHeaderGreen.copy(alpha = 0.4f)
                          } else {
                            AbsherInfoBadgeBlue.copy(alpha = 0.2f)
                          }
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                  ) {
                    Text(
                      text = req.status,
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp),
                      color =
                        if (req.status == "Approved" || req.status == "Ready") AbsherMintAccent
                        else AbsherInfoBadgeBlue,
                    )
                  }
                }
                if (index < requests.lastIndex) {
                  HorizontalDivider(color = AbsherDarkDivider)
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
private fun DarkSummaryRow(label: String, value: String) {
  Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp), color = AbsherTextSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold),
      color = AbsherTextPrimary,
    )
  }
}
