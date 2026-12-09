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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.login.HrRequestRecord
import com.example.ui.login.InquiryType
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalInfoBlue
import com.example.ui.theme.PortalLandingBackground
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary

@Composable
fun InquiriesScreen(
  employeeId: String,
  employee: EmployeeEntity?,
  doNotLogout: Boolean,
  requests: List<HrRequestRecord>,
  selectedInquiryType: InquiryType = InquiryType.IQAMA_VALIDITY,
  onSelectInquiryType: (InquiryType) -> Unit = {},
  verifyInput: String,
  verifyResult: String?,
  onVerifyInputChange: (String) -> Unit,
  onVerifyClick: () -> Unit,
  onSignOutClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()

  Box(
    modifier = modifier.fillMaxSize().background(PortalLandingBackground),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 640.dp).fillMaxSize().verticalScroll(scrollState),
    ) {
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
          text = stringResource(R.string.inquiries_header_title),
          style =
            MaterialTheme.typography.headlineMedium.copy(
              fontSize = 24.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = stringResource(R.string.inquiries_header_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      // Section 1: Employee Digital Profile (populated from HR records)
      SectionHeading(title = stringResource(R.string.section_my_profile))
      Spacer(modifier = Modifier.height(8.dp))
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(2.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier =
                Modifier.size(46.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(Color(0xFFEBF7F0)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Outlined.PersonOutline,
                contentDescription = null,
                tint = PortalEmerald,
                modifier = Modifier.size(26.dp),
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
              Text(
                text = employee?.fullName ?: "Employee #$employeeId",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.5.sp),
                color = PortalTextPrimary,
              )
              Text(
                text =
                  "ID: ${employee?.employeeId ?: employeeId} · ${employee?.department ?: "Corporate Operations"}",
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                color = PortalTextSecondary,
              )
            }
          }
          Spacer(modifier = Modifier.height(14.dp))
          HorizontalDivider(color = Color(0xFFF0F2F1))
          Spacer(modifier = Modifier.height(12.dp))
          ProfileDetailRow(label = "Occupation (المهنة)", value = employee?.jobTitle ?: "عامل إنشاءات")
          if (!employee?.arabicName.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Arabic Name", value = employee.arabicName)
          }
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Iqama / ID Number",
            value = employee?.employeeId ?: employeeId,
          )
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "ID Version & Dates",
            value = "v${employee?.copyNumber ?: "1"} · Issued ${employee?.issueDate ?: "13/02/2024"} · Exp ${employee?.cardValidity ?: "2027/01/17"}",
          )
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Nationality & Birth Date",
            value = "${employee?.nationality ?: "باكستان"} · ${employee?.birthDate ?: "2003/03/15"}",
          )
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Employer ID (صاحب العمل)",
            value = employee?.employerId ?: "7052420382",
          )
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Work Location",
            value = employee?.workLocation ?: "المنطقة الشرقية",
          )
          if (!employee?.passportNumber.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Passport No (رقم الجواز)", value = employee.passportNumber)
          }
          if (!employee?.borderNumber.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Border No (رقم الحدود)", value = employee.borderNumber)
          }
          if (!employee?.vehicleDetails.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Registered Vehicle", value = employee.vehicleDetails)
          }
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Traffic Violations",
            value = "${employee?.trafficViolationsCount ?: 0} (${employee?.trafficViolationsAmountSar ?: 0} SAR)",
          )
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Family / Workers",
            value = "${employee?.familyMembersCount ?: 0} Family · ${employee?.domesticWorkersCount ?: 0} Workers",
          )
          if (!employee?.absherReportCode.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Absher Report Ref", value = employee.absherReportCode)
          }
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Medical Insurance",
            value = employee?.insuranceClass ?: "Class A · Active",
          )
          if (!employee?.phoneNumber.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Phone", value = employee.phoneNumber)
          }
          if (!employee?.email.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            ProfileDetailRow(label = "Email", value = employee.email)
          }
          Spacer(modifier = Modifier.height(8.dp))
          ProfileDetailRow(
            label = "Session Preference",
            value = if (doNotLogout) "Do not logout enabled" else "Standard session",
          )
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Section 2: Inquiries & Certificate Verification
      SectionHeading(title = stringResource(R.string.section_quick_inquiries))
      Spacer(modifier = Modifier.height(8.dp))
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(2.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Outlined.VerifiedUser,
              contentDescription = null,
              tint = PortalEmerald,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = stringResource(R.string.verify_cert_title),
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
              color = PortalTextPrimary,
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
                    .background(if (selected) Color(0xFFEBF7F0) else Color.White)
                    .border(
                      width = if (selected) 1.5.dp else 1.dp,
                      color = if (selected) PortalEmerald else PortalFieldBorder,
                      shape = RoundedCornerShape(8.dp),
                    )
                    .clickable { onSelectInquiryType(type) }
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .testTag("inquiry_type_${type.name.lowercase()}"),
              ) {
                Text(
                  text = type.title,
                  style =
                    MaterialTheme.typography.labelSmall.copy(
                      fontSize = 12.sp,
                      fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                    ),
                  color = if (selected) PortalEmerald else PortalTextSecondary,
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(12.dp))
          OutlinedTextField(
            value = verifyInput,
            onValueChange = onVerifyInputChange,
            singleLine = true,
            placeholder = { Text(selectedInquiryType.hint) },
            modifier = Modifier.fillMaxWidth().testTag("verify_cert_input"),
          )
          Spacer(modifier = Modifier.height(12.dp))
          Button(
            onClick = onVerifyClick,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
            modifier = Modifier.fillMaxWidth().height(46.dp).testTag("verify_cert_button"),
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
                  .background(Color(0xFFEBF7F0))
                  .padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = PortalEmerald,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = verifyResult,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                color = PortalTextPrimary,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Section 3: Submitted Requests Tracker
      SectionHeading(title = stringResource(R.string.section_my_requests))
      Spacer(modifier = Modifier.height(8.dp))
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(2.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
      ) {
        if (requests.isEmpty()) {
          Box(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = "No service requests submitted yet.",
              style = MaterialTheme.typography.bodyMedium,
              color = PortalTextSecondary,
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
                    color = PortalTextPrimary,
                  )
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = "${req.id} · ${req.sectorLabel} · ${req.submittedDate}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                    color = PortalTextMuted,
                  )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Box(
                  modifier =
                    Modifier.clip(RoundedCornerShape(8.dp))
                      .background(
                        if (req.status == "Approved" || req.status == "Ready") Color(0xFFEBF7F0)
                        else Color(0xFFEAF2FD)
                      )
                      .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                  Text(
                    text = req.status,
                    style =
                      MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.5.sp,
                      ),
                    color =
                      if (req.status == "Approved" || req.status == "Ready") PortalEmerald
                      else PortalInfoBlue,
                  )
                }
              }
              if (index < requests.lastIndex) {
                HorizontalDivider(color = Color(0xFFF0F2F1))
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Section 4: Help & Policies + Sign Out
      SectionHeading(title = stringResource(R.string.section_support))
      Spacer(modifier = Modifier.height(8.dp))
      Surface(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(2.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Outlined.SupportAgent,
              contentDescription = null,
              tint = PortalEmerald,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = "Absher Support Center · 9200-20-405",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp),
                color = PortalTextPrimary,
              )
              Text(
                text = "Available 24/7 · SLA & Privacy Policy Protected",
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                color = PortalTextSecondary,
              )
            }
          }
          Spacer(modifier = Modifier.height(16.dp))
          OutlinedButton(
            onClick = onSignOutClick,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("profile_sign_out_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Logout,
              contentDescription = null,
              tint = PortalEmerald,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.action_sign_out),
              style = MaterialTheme.typography.titleMedium,
              color = PortalEmerald,
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}

@Composable
private fun SectionHeading(title: String) {
  Text(
    text = title,
    style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
    color = PortalTextPrimary,
    modifier = Modifier.padding(horizontal = 20.dp),
  )
}

@Composable
private fun ProfileDetailRow(label: String, value: String) {
  Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp),
      color = PortalTextSecondary,
    )
    Text(
      text = value,
      style =
        MaterialTheme.typography.bodyMedium.copy(
          fontSize = 13.5.sp,
          fontWeight = FontWeight.SemiBold,
        ),
      color = PortalTextPrimary,
    )
  }
}
