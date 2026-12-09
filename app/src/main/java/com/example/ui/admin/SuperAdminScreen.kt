package com.example.ui.admin

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.runtime.remember
import java.io.File
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.data.local.HrRequestEntity
import com.example.ui.landing.DigitalEmployeeCardPreview
import com.example.ui.login.AdminTab
import com.example.ui.login.AssignedCredentialsInfo
import com.example.ui.login.EmployeeFormState
import com.example.ui.login.HrPortalBrandLogo
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalErrorRed
import com.example.ui.theme.PortalFieldBorder
import com.example.ui.theme.PortalInfoBlue
import com.example.ui.theme.PortalLandingBackground
import com.example.ui.theme.PortalTextMuted
import com.example.ui.theme.PortalTextPrimary
import com.example.ui.theme.PortalTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuperAdminScreen(
  employees: List<EmployeeEntity>,
  requests: List<HrRequestEntity>,
  activeTab: AdminTab,
  searchQuery: String,
  employeeForm: EmployeeFormState,
  assignedCredentialsPopup: AssignedCredentialsInfo?,
  previewCardEmployee: EmployeeEntity?,
  onSelectTab: (AdminTab) -> Unit,
  onSearchChange: (String) -> Unit,
  onOpenAddEmployee: () -> Unit,
  onOpenEditEmployee: (EmployeeEntity) -> Unit,
  onDismissEmployeeForm: () -> Unit,
  onUpdateEmployeeForm: ((EmployeeFormState) -> EmployeeFormState) -> Unit,
  onGenerateEmployeeId: () -> Unit,
  onGenerateEmployeePassword: () -> Unit,
  onPickEmployeePhoto: (Uri) -> Unit,
  onDismissAssignedCredentialsPopup: () -> Unit,
  onSaveEmployeeForm: (String) -> Unit,
  onPreviewCard: (EmployeeEntity?) -> Unit,
  onDeleteEmployee: (String, String) -> Unit,
  onUpdateRequestStatus: (String, String, String) -> Unit,
  onSignOutClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()
  val trimmedQuery = searchQuery.trim().lowercase()
  val filteredEmployees =
    if (trimmedQuery.isEmpty()) employees
    else
      employees.filter {
        it.fullName.lowercase().contains(trimmedQuery) ||
          it.employeeId.lowercase().contains(trimmedQuery) ||
          it.cardNumber.lowercase().contains(trimmedQuery) ||
          it.department.lowercase().contains(trimmedQuery)
      }

  val savedTemplate = stringResource(R.string.admin_employee_saved)
  val deletedMsg = stringResource(R.string.admin_employee_deleted)

  Box(
    modifier = modifier.fillMaxSize().background(PortalLandingBackground),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(scrollState)
          .windowInsetsPadding(WindowInsets.navigationBars),
    ) {
      // Rounded-bottom white hero header matching HR Portal Absher style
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
            .padding(horizontal = 20.dp, vertical = 16.dp),
      ) {
        Box(modifier = Modifier.fillMaxWidth()) {
          HrPortalBrandLogo(modifier = Modifier.align(Alignment.Center))
          IconButton(
            onClick = onSignOutClick,
            modifier =
              Modifier.align(Alignment.TopEnd)
                .minimumInteractiveComponentSize()
                .testTag("admin_sign_out_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Logout,
              contentDescription = stringResource(R.string.cd_sign_out),
              tint = PortalEmerald,
              modifier = Modifier.size(22.dp),
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = stringResource(R.string.admin_title),
          style =
            MaterialTheme.typography.headlineMedium.copy(
              fontSize = 23.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = stringResource(R.string.admin_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = PortalTextSecondary,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Summary chips
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          AdminStatChip(
            label = "Employees",
            value = employees.size.toString(),
            modifier = Modifier.weight(1f),
          )
          AdminStatChip(
            label = "Active IDs",
            value = employees.count { it.isActive }.toString(),
            modifier = Modifier.weight(1f),
          )
          AdminStatChip(
            label = "Requests",
            value = requests.size.toString(),
            modifier = Modifier.weight(1f),
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = onOpenAddEmployee,
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("admin_add_employee_button"),
        ) {
          Text(
            text = stringResource(R.string.admin_add_employee),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.5.sp),
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Segment tabs: Employees | Requests
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        AdminSegmentTab(
          title = "${stringResource(R.string.admin_tab_employees)} (${employees.size})",
          selected = activeTab == AdminTab.EMPLOYEES,
          onClick = { onSelectTab(AdminTab.EMPLOYEES) },
          modifier = Modifier.weight(1f).testTag("admin_tab_employees"),
        )
        AdminSegmentTab(
          title = "${stringResource(R.string.admin_tab_requests)} (${requests.size})",
          selected = activeTab == AdminTab.REQUESTS,
          onClick = { onSelectTab(AdminTab.REQUESTS) },
          modifier = Modifier.weight(1f).testTag("admin_tab_requests"),
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      if (activeTab == AdminTab.EMPLOYEES) {
        // Search box
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .padding(horizontal = 20.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(Color.White)
              .border(1.dp, PortalFieldBorder, RoundedCornerShape(10.dp))
              .padding(horizontal = 14.dp, vertical = 11.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = null,
            tint = PortalEmerald,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (searchQuery.isEmpty()) {
              Text(
                text = stringResource(R.string.admin_search_hint),
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.5.sp),
                color = PortalTextMuted,
              )
            }
            BasicTextField(
              value = searchQuery,
              onValueChange = onSearchChange,
              singleLine = true,
              textStyle =
                MaterialTheme.typography.bodyLarge.copy(
                  fontSize = 14.5.sp,
                  color = PortalTextPrimary,
                ),
              cursorBrush = SolidColor(PortalEmerald),
              modifier = Modifier.fillMaxWidth().testTag("admin_search_input"),
            )
          }
          if (searchQuery.isNotEmpty()) {
            IconButton(onClick = { onSearchChange("") }, modifier = Modifier.size(26.dp)) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = stringResource(R.string.action_close),
                tint = PortalTextMuted,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (filteredEmployees.isEmpty()) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Icon(
              imageVector = Icons.Outlined.PersonAdd,
              contentDescription = null,
              tint = PortalEmerald.copy(alpha = 0.7f),
              modifier = Modifier.size(54.dp),
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
              text = stringResource(R.string.admin_empty_employees),
              style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
              color = PortalTextSecondary,
              textAlign = TextAlign.Center,
            )
          }
        } else {
          Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            filteredEmployees.forEach { emp ->
              AdminEmployeeCard(
                employee = emp,
                onPreviewCard = { onPreviewCard(emp) },
                onEdit = { onOpenEditEmployee(emp) },
                onDelete = { onDeleteEmployee(emp.employeeId, deletedMsg) },
              )
            }
          }
        }
      } else {
        if (requests.isEmpty()) {
          Box(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 28.dp, vertical = 48.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = stringResource(R.string.admin_empty_requests),
              style = MaterialTheme.typography.bodyMedium,
              color = PortalTextSecondary,
              textAlign = TextAlign.Center,
            )
          }
        } else {
          Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            requests.forEach { req ->
              val approvedMsg = stringResource(R.string.admin_request_updated, "Approved")
              val reviewMsg = stringResource(R.string.admin_request_updated, "In Review")
              Surface(
                modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp),
                color = Color.White,
              ) {
                Column(modifier = Modifier.padding(16.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Text(
                      text = "Employee #${req.employeeId}",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                      color = PortalEmerald,
                    )
                    Text(
                      text = "${req.id} · ${req.status}",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (req.status == "Approved") PortalEmerald else PortalInfoBlue,
                    )
                  }
                  Spacer(modifier = Modifier.height(6.dp))
                  Text(
                    text = req.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp),
                    color = PortalTextPrimary,
                  )
                  Text(
                    text = "${req.sectorLabel} · ${req.submittedDate}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                    color = PortalTextSecondary,
                  )
                  if (req.notes.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                      text = "Notes: ${req.notes}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                      color = PortalTextMuted,
                    )
                  }
                  Spacer(modifier = Modifier.height(10.dp))
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    OutlinedButton(
                      onClick = { onUpdateRequestStatus(req.id, "In Review", reviewMsg) },
                      shape = RoundedCornerShape(10.dp),
                      modifier = Modifier.weight(1f),
                    ) {
                      Text("In Review", color = PortalInfoBlue, fontSize = 13.sp)
                    }
                    Button(
                      onClick = { onUpdateRequestStatus(req.id, "Approved", approvedMsg) },
                      shape = RoundedCornerShape(10.dp),
                      colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
                      modifier = Modifier.weight(1f),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                      )
                      Spacer(modifier = Modifier.width(6.dp))
                      Text("Approve", fontSize = 13.sp)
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

  // Add / Edit Employee & ID Card Bottom Sheet
  if (employeeForm.isOpen) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = onDismissEmployeeForm,
      sheetState = sheetState,
      containerColor = Color.White,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp)
      ) {
        val photoPickerLauncher =
          rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            if (uri != null) {
              onPickEmployeePhoto(uri)
            }
          }
        val previewPhotoBitmap =
          remember(employeeForm.photoPath) {
            if (employeeForm.photoPath.isNotBlank() && File(employeeForm.photoPath).exists()) {
              runCatching { BitmapFactory.decodeFile(employeeForm.photoPath)?.asImageBitmap() }.getOrNull()
            } else {
              null
            }
          }

        Text(
          text =
            if (employeeForm.isEditing) "Edit User & Absher Profile"
            else "Add User & Absher Profile",
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
            ),
          color = PortalTextPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        AdminFormSectionHeader(title = "1. Login Credentials & ID Photo")
        Spacer(modifier = Modifier.height(8.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier.size(width = 64.dp, height = 76.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFEDF1EF))
                .border(1.dp, PortalFieldBorder, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center,
          ) {
            if (previewPhotoBitmap != null) {
              Image(
                bitmap = previewPhotoBitmap,
                contentDescription = "User photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
              )
            } else {
              Icon(
                imageVector = Icons.Outlined.PersonAdd,
                contentDescription = "No photo",
                tint = PortalEmerald,
                modifier = Modifier.size(28.dp),
              )
            }
          }
          OutlinedButton(
            onClick = {
              photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f).testTag("admin_pick_photo_button"),
          ) {
            Text(
              text = if (previewPhotoBitmap == null) "Select ID Photo" else "Change ID Photo",
              color = PortalEmerald,
            )
          }
        }
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
          value = employeeForm.employeeId,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(employeeId = value) } },
          enabled = !employeeForm.isEditing,
          singleLine = true,
          label = { Text("Assign ID Number *") },
          placeholder = { Text("e.g. 2603937588") },
          trailingIcon =
            if (!employeeForm.isEditing) {
              {
                TextButton(
                  onClick = onGenerateEmployeeId,
                  modifier = Modifier.testTag("admin_generate_id_button"),
                ) {
                  Text(
                    text = "Auto ID",
                    color = PortalEmerald,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  )
                }
              }
            } else {
              null
            },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_employee_id"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.password,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(password = value) } },
          singleLine = true,
          label = {
            Text(
              if (employeeForm.isEditing) "Assign New Password (leave blank to keep)"
              else "Assign Login Password *"
            )
          },
          placeholder = { Text("Enter password for user login") },
          trailingIcon = {
            TextButton(
              onClick = onGenerateEmployeePassword,
              modifier = Modifier.testTag("admin_generate_password_button"),
            ) {
              Text(
                text = "Generate",
                color = PortalEmerald,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
              )
            }
          },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_password"),
        )
        Spacer(modifier = Modifier.height(14.dp))
        AdminFormSectionHeader(title = "2. Arabic Resident ID Card (هوية مقيم)")
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
          value = employeeForm.fullName,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(fullName = value) } },
          singleLine = true,
          label = { Text("English Full Name *") },
          placeholder = { Text("e.g. TARIQ SALMAN ALHARBI") },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_full_name"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.arabicName,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(arabicName = value) } },
          singleLine = true,
          label = { Text("Arabic Name (الاسم بالعربية)") },
          placeholder = { Text("مثال: طارق سلمان الحربي") },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_arabic_name"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.birthDate,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(birthDate = value) } },
            singleLine = true,
            label = { Text("DOB (تاريخ الميلاد)") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.birthPlace,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(birthPlace = value) } },
            singleLine = true,
            label = { Text("Birth Place (مكان الميلاد)") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.nationality,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(nationality = value) } },
            singleLine = true,
            label = { Text("Nationality (الجنسية)") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.religion,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(religion = value) } },
            singleLine = true,
            label = { Text("Religion (الديانة)") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.employerId,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(employerId = value) } },
            singleLine = true,
            label = { Text("Employer ID (هوية صاحب العمل)") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.copyNumber,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(copyNumber = value) } },
            singleLine = true,
            label = { Text("Copy No (رقم النسخة)") },
            modifier = Modifier.weight(0.7f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.issuePlace,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(issuePlace = value) } },
            singleLine = true,
            label = { Text("Issue Place (مكان الإصدار)") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.workLocation,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(workLocation = value) } },
            singleLine = true,
            label = { Text("Work Area (مكان العمل)") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.employerName,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(employerName = value) } },
          singleLine = true,
          label = { Text("Employer Name (اسم صاحب العمل)") },
          modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.department,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(department = value) } },
            singleLine = true,
            label = { Text("Department") },
            modifier = Modifier.weight(1f).testTag("admin_form_department"),
          )
          OutlinedTextField(
            value = employeeForm.jobTitle,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(jobTitle = value) } },
            singleLine = true,
            label = { Text("Occupation (المهنة)") },
            modifier = Modifier.weight(1f).testTag("admin_form_job_title"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.issueDate,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(issueDate = value) } },
            singleLine = true,
            label = { Text("Issuing Date") },
            placeholder = { Text("e.g. 13/02/2024") },
            modifier = Modifier.weight(1f).testTag("admin_form_issue_date"),
          )
          OutlinedTextField(
            value = employeeForm.cardValidity,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(cardValidity = value) } },
            singleLine = true,
            label = { Text("Expiry Date (تاريخ الانتهاء)") },
            placeholder = { Text("e.g. 2027/01/17") },
            modifier = Modifier.weight(1f).testTag("admin_form_card_validity"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
          value = employeeForm.cardNumber,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(cardNumber = value) } },
          singleLine = true,
          label = { Text("ID Card Number") },
          placeholder = { Text("Auto if blank") },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_card_number"),
        )
        Spacer(modifier = Modifier.height(14.dp))
        AdminFormSectionHeader(title = "3. Absher Portal Data (Passports, Traffic & Family)")
        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.passportNumber,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportNumber = value) } },
            singleLine = true,
            label = { Text("Passport No (رقم الجواز)") },
            placeholder = { Text("e.g. BG1524761") },
            modifier = Modifier.weight(1f).testTag("admin_form_passport"),
          )
          OutlinedTextField(
            value = employeeForm.passportType,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportType = value) } },
            singleLine = true,
            label = { Text("Passport Type") },
            placeholder = { Text("Normal") },
            modifier = Modifier.weight(0.8f).testTag("admin_form_passport_type"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.passportIssueDate,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportIssueDate = value) } },
            singleLine = true,
            label = { Text("Passport Issue Date") },
            placeholder = { Text("07/12/2023") },
            modifier = Modifier.weight(1f).testTag("admin_form_passport_issue_date"),
          )
          OutlinedTextField(
            value = employeeForm.passportExpiryDate,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportExpiryDate = value) } },
            singleLine = true,
            label = { Text("Passport Expiry Date") },
            placeholder = { Text("06/12/2033") },
            modifier = Modifier.weight(1f).testTag("admin_form_passport_expiry_date"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.passportIssueCity,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportIssueCity = value) } },
            singleLine = true,
            label = { Text("Issuing City") },
            placeholder = { Text("باكستان") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.passportDeposit,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportDeposit = value) } },
            singleLine = true,
            label = { Text("Amount Deposit") },
            placeholder = { Text("SAR 0.00") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.passportStatus,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(passportStatus = value) } },
            singleLine = true,
            label = { Text("Passport Status") },
            placeholder = { Text("-") },
            modifier = Modifier.weight(0.8f),
          )
          OutlinedTextField(
            value = employeeForm.borderNumber,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(borderNumber = value) } },
            singleLine = true,
            label = { Text("Border No (رقم الحدود)") },
            placeholder = { Text("e.g. 3045123456") },
            modifier = Modifier.weight(1.2f).testTag("admin_form_border_number"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.vehicleDetails,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(vehicleDetails = value) } },
          singleLine = true,
          label = { Text("Registered Vehicle(s)") },
          placeholder = { Text("e.g. Toyota Camry · Plate ABC 1234") },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_vehicle"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.trafficViolationsCount,
            onValueChange = { value ->
              onUpdateEmployeeForm { it.copy(trafficViolationsCount = value.filter { c -> c.isDigit() }) }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Traffic Violations") },
            modifier = Modifier.weight(1f).testTag("admin_form_violations_count"),
          )
          OutlinedTextField(
            value = employeeForm.trafficViolationsAmountSar,
            onValueChange = { value ->
              onUpdateEmployeeForm { it.copy(trafficViolationsAmountSar = value.filter { c -> c.isDigit() }) }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Total Fine (SAR)") },
            modifier = Modifier.weight(1f).testTag("admin_form_violations_sar"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.familyMembersCount,
            onValueChange = { value ->
              onUpdateEmployeeForm { it.copy(familyMembersCount = value.filter { c -> c.isDigit() }) }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Family Members") },
            modifier = Modifier.weight(1f).testTag("admin_form_family_count"),
          )
          OutlinedTextField(
            value = employeeForm.domesticWorkersCount,
            onValueChange = { value ->
              onUpdateEmployeeForm { it.copy(domesticWorkersCount = value.filter { c -> c.isDigit() }) }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Domestic Workers") },
            modifier = Modifier.weight(1f).testTag("admin_form_workers_count"),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.absherReportCode,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(absherReportCode = value) } },
          singleLine = true,
          label = { Text("Absher Report / Hajj Permit Code") },
          placeholder = { Text("e.g. ABS-REP-2026") },
          modifier = Modifier.fillMaxWidth().testTag("admin_form_report_code"),
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.workPermitExpiry,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(workPermitExpiry = value) } },
            singleLine = true,
            label = { Text("Work Permit Expiry") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.leaveBalanceDays,
            onValueChange = { value ->
              onUpdateEmployeeForm { it.copy(leaveBalanceDays = value.filter { c -> c.isDigit() }) }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Leave Days") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
          value = employeeForm.insuranceClass,
          onValueChange = { value -> onUpdateEmployeeForm { it.copy(insuranceClass = value) } },
          singleLine = true,
          label = { Text("Medical Insurance") },
          modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = employeeForm.phoneNumber,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(phoneNumber = value) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            label = { Text("Phone Number") },
            modifier = Modifier.weight(1f),
          )
          OutlinedTextField(
            value = employeeForm.email,
            onValueChange = { value -> onUpdateEmployeeForm { it.copy(email = value) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            label = { Text("Email") },
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Account Active",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
            color = PortalTextPrimary,
          )
          Switch(
            checked = employeeForm.isActive,
            onCheckedChange = { checked -> onUpdateEmployeeForm { it.copy(isActive = checked) } },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = PortalEmerald),
          )
        }

        if (employeeForm.errorMessage != null) {
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = employeeForm.errorMessage,
            style = MaterialTheme.typography.labelSmall,
            color = PortalErrorRed,
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = { onSaveEmployeeForm(savedTemplate) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("admin_save_employee_button"),
        ) {
          Text(
            text = stringResource(R.string.admin_save_employee),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
          TextButton(onClick = onDismissEmployeeForm) {
            Text(stringResource(R.string.action_cancel), color = PortalTextSecondary)
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }

  // Digital ID Card Preview Sheet for Super Admin
  if (previewCardEmployee != null) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { onPreviewCard(null) },
      sheetState = sheetState,
      containerColor = Color.White,
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        DigitalEmployeeCardPreview(
          employeeId = previewCardEmployee.employeeId,
          fullName = previewCardEmployee.fullName,
          department = previewCardEmployee.department,
          jobTitle = previewCardEmployee.jobTitle,
          cardNumber = previewCardEmployee.cardNumber,
          validThru = previewCardEmployee.cardValidity,
          isActive = previewCardEmployee.isActive,
          employee = previewCardEmployee,
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
          onClick = { onPreviewCard(null) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(48.dp),
        ) {
          Text(stringResource(R.string.action_done))
        }
        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }

  // Assigned Credentials Confirmation Dialog
  if (assignedCredentialsPopup != null) {
    val clipboard = LocalClipboardManager.current
    AlertDialog(
      onDismissRequest = onDismissAssignedCredentialsPopup,
      containerColor = Color.White,
      title = {
        Text(
          text = "User Login Credentials Assigned",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 19.sp),
          color = PortalTextPrimary,
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Share these credentials with ${assignedCredentialsPopup.fullName}. On login, a local OTP verification code will be sent automatically.",
            style = MaterialTheme.typography.bodyMedium,
            color = PortalTextSecondary,
          )
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFEBF7F0),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = "ID Number: ${assignedCredentialsPopup.idNumber}",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = PortalTextPrimary,
              )
              Text(
                text = "Password: ${assignedCredentialsPopup.password}",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = PortalTextPrimary,
              )
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = onDismissAssignedCredentialsPopup,
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
        ) {
          Text(stringResource(R.string.action_done))
        }
      },
      dismissButton = {
        TextButton(
          onClick = {
            clipboard.setText(
              AnnotatedString(
                "ID Number: ${assignedCredentialsPopup.idNumber}\nPassword: ${assignedCredentialsPopup.password}"
              )
            )
          }
        ) {
          Text("Copy", color = PortalEmerald)
        }
      },
    )
  }
}

@Composable
private fun AdminFormSectionHeader(title: String) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Text(
      text = title,
      style =
        MaterialTheme.typography.titleMedium.copy(
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
        ),
      color = PortalEmerald,
    )
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider(color = PortalEmerald.copy(alpha = 0.25f))
  }
}

@Composable
private fun AdminStatChip(label: String, value: String, modifier: Modifier = Modifier) {
  Column(
    modifier =
      modifier
        .clip(RoundedCornerShape(10.dp))
        .background(Color(0xFFEBF7F0))
        .padding(vertical = 10.dp, horizontal = 8.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Text(
      text = value,
      style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
      color = PortalEmerald,
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.5.sp),
      color = PortalTextSecondary,
      maxLines = 1,
    )
  }
}

@Composable
private fun AdminSegmentTab(
  title: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .clip(RoundedCornerShape(10.dp))
        .background(if (selected) PortalEmerald else Color.White)
        .border(
          width = 1.dp,
          color = if (selected) PortalEmerald else PortalFieldBorder,
          shape = RoundedCornerShape(10.dp),
        )
        .clickable(onClick = onClick)
        .padding(vertical = 11.dp),
    contentAlignment = Alignment.Center,
  ) {
    Text(
      text = title,
      style =
        MaterialTheme.typography.titleMedium.copy(
          fontSize = 14.sp,
          fontWeight = FontWeight.SemiBold,
        ),
      color = if (selected) Color.White else PortalTextPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
private fun AdminEmployeeCard(
  employee: EmployeeEntity,
  onPreviewCard: () -> Unit,
  onEdit: () -> Unit,
  onDelete: () -> Unit,
) {
  val cardShape = RoundedCornerShape(14.dp)
  Surface(
    modifier = Modifier.fillMaxWidth().shadow(2.dp, cardShape),
    shape = cardShape,
    color = Color.White,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = employee.fullName,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.5.sp),
            color = PortalTextPrimary,
          )
          Text(
            text = "ID: ${employee.employeeId} · ${employee.department}",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
            color = PortalTextSecondary,
          )
        }
        Box(
          modifier =
            Modifier.clip(RoundedCornerShape(8.dp))
              .background(if (employee.isActive) Color(0xFFEBF7F0) else Color(0xFFFDECEC))
              .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
          Text(
            text = if (employee.isActive) "Active" else "Inactive",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = if (employee.isActive) PortalEmerald else PortalErrorRed,
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      HorizontalDivider(color = Color(0xFFF0F2F1))
      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = "Card: ${employee.cardNumber} (Exp: ${employee.cardValidity}) · Violations: ${employee.trafficViolationsCount} · Family: ${employee.familyMembersCount} · Workers: ${employee.domesticWorkersCount}",
        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
        color = PortalTextMuted,
      )

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedButton(
          onClick = onPreviewCard,
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Outlined.Badge,
            contentDescription = null,
            tint = PortalEmerald,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text("ID Card", color = PortalEmerald, fontSize = 12.5.sp)
        }
        OutlinedButton(
          onClick = onEdit,
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.weight(1f).testTag("edit_emp_${employee.employeeId}"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Edit,
            contentDescription = null,
            tint = PortalEmerald,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text("Edit", color = PortalEmerald, fontSize = 12.5.sp)
        }
        IconButton(
          onClick = onDelete,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("delete_emp_${employee.employeeId}"),
        ) {
          Icon(
            imageVector = Icons.Outlined.DeleteOutline,
            contentDescription = "Delete employee",
            tint = PortalErrorRed,
          )
        }
      }
    }
  }
}
