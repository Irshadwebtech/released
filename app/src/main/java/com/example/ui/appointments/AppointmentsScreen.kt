package com.example.ui.appointments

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.login.HrAppointment
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextMuted
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalErrorRed

private val BookingDepartments =
  listOf(
    "Civil Affairs (الأحوال المدنية)",
    "Passports - Jawazat (الجوازات)",
    "Traffic Department (المرور)",
    "Driving School Training (مدرسة القيادة)",
    "Expatriate Affairs (شؤون الوافدين)",
  )

private val BookingSlots =
  listOf(
    "Tomorrow · 10:00 AM",
    "Tomorrow · 02:30 PM",
    "Next Mon · 11:00 AM",
  )

@Composable
fun ManageAppointmentsDialog(
  appointments: List<HrAppointment>,
  isBookOpen: Boolean,
  selectedDept: String,
  selectedSlot: String,
  onDismiss: () -> Unit,
  onOpenBook: () -> Unit,
  onDismissBook: () -> Unit,
  onSelectDept: (String) -> Unit,
  onSelectSlot: (String) -> Unit,
  onConfirmBook: (String) -> Unit,
  onCancelAppointment: (String, String) -> Unit,
) {
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    AppointmentsScreen(
      appointments = appointments,
      isBookOpen = isBookOpen,
      selectedDept = selectedDept,
      selectedSlot = selectedSlot,
      onBackClick = onDismiss,
      onOpenBook = onOpenBook,
      onDismissBook = onDismissBook,
      onSelectDept = onSelectDept,
      onSelectSlot = onSelectSlot,
      onConfirmBook = onConfirmBook,
      onCancelAppointment = onCancelAppointment,
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentsScreen(
  appointments: List<HrAppointment>,
  isBookOpen: Boolean,
  selectedDept: String,
  selectedSlot: String,
  onOpenBook: () -> Unit,
  onDismissBook: () -> Unit,
  onSelectDept: (String) -> Unit,
  onSelectSlot: (String) -> Unit,
  onConfirmBook: (String) -> Unit,
  onCancelAppointment: (String, String) -> Unit,
  onBackClick: (() -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()
  val cancelledMsg = stringResource(R.string.appointment_cancelled_msg)

  Box(
    modifier = modifier.fillMaxSize().background(AbsherDarkBg),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 640.dp)
          .fillMaxSize()
          .verticalScroll(scrollState)
          .windowInsetsPadding(WindowInsets.statusBars)
          .padding(horizontal = 20.dp),
    ) {
      if (onBackClick != null) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("appointments_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(R.string.cd_back_button),
              tint = AbsherMintAccent,
            )
          }
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = stringResource(R.string.appointments_header_title),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
            color = AbsherTextPrimary,
          )
        }
      } else {
        Spacer(modifier = Modifier.height(14.dp))
        Text(
          text = stringResource(R.string.appointments_header_title),
          style = MaterialTheme.typography.headlineMedium.copy(fontSize = 24.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      }

      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = stringResource(R.string.appointments_header_subtitle),
        style = MaterialTheme.typography.bodyMedium,
        color = AbsherTextSecondary,
      )
      Spacer(modifier = Modifier.height(16.dp))
      Button(
        onClick = onOpenBook,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("book_appointment_button"),
      ) {
        Text(
          text = stringResource(R.string.action_book_appointment),
          style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.5.sp),
        )
      }

      Spacer(modifier = Modifier.height(18.dp))

      if (appointments.isEmpty()) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 48.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Icon(
            imageVector = Icons.Outlined.CalendarMonth,
            contentDescription = null,
            tint = AbsherMintAccent.copy(alpha = 0.8f),
            modifier = Modifier.size(56.dp),
          )
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = stringResource(R.string.appointments_empty),
            style = MaterialTheme.typography.bodyLarge,
            color = AbsherTextSecondary,
            textAlign = TextAlign.Center,
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          appointments.forEach { apt ->
            val cardShape = RoundedCornerShape(14.dp)
            Surface(
              modifier = Modifier.fillMaxWidth().border(1.dp, AbsherDarkBorder.copy(alpha = 0.5f), cardShape),
              shape = cardShape,
              color = AbsherDarkCard,
            ) {
              Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Box(
                    modifier =
                      Modifier.clip(RoundedCornerShape(6.dp))
                        .background(AbsherHeaderGreen.copy(alpha = 0.35f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                  ) {
                    Text(
                      text = apt.department,
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp),
                      color = AbsherMintAccent,
                    )
                  }
                  Text(
                    text = apt.bookingCode,
                    style = MaterialTheme.typography.labelSmall,
                    color = AbsherTextMuted,
                  )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                  text = apt.purpose,
                  style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp),
                  color = AbsherTextPrimary,
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Outlined.CalendarMonth,
                    contentDescription = null,
                    tint = AbsherMintAccent,
                    modifier = Modifier.size(16.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = apt.dateLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AbsherTextSecondary,
                  )
                  Spacer(modifier = Modifier.width(14.dp))
                  Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = AbsherMintAccent,
                    modifier = Modifier.size(16.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = apt.timeSlot,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AbsherTextSecondary,
                  )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = AbsherTextMuted,
                    modifier = Modifier.size(16.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = apt.branch,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.5.sp),
                    color = AbsherTextMuted,
                  )
                }

                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                  OutlinedButton(
                    onClick = { onCancelAppointment(apt.id, cancelledMsg) },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("cancel_apt_${apt.id}"),
                  ) {
                    Text(
                      text = stringResource(R.string.action_cancel_appointment),
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                      color = PortalErrorRed.copy(alpha = 0.9f),
                    )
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

  if (isBookOpen) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val bookedMsg = stringResource(R.string.appointment_booked_msg, selectedDept)
    ModalBottomSheet(
      onDismissRequest = onDismissBook,
      sheetState = sheetState,
      containerColor = AbsherDarkCard,
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
          text = stringResource(R.string.action_book_appointment),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
          text = stringResource(R.string.label_department),
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
          color = AbsherTextSecondary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        BookingDepartments.forEach { dept ->
          val selected = dept == selectedDept
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(if (selected) AbsherHeaderGreen.copy(alpha = 0.35f) else AbsherDarkBg)
                .border(
                  width = if (selected) 1.5.dp else 1.dp,
                  color = if (selected) AbsherMintAccent else AbsherDarkBorder,
                  shape = RoundedCornerShape(10.dp),
                )
                .clickable { onSelectDept(dept) }
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = dept,
              style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.5.sp),
              color = if (selected) AbsherMintAccent else AbsherTextPrimary,
              fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(
          text = stringResource(R.string.label_time_slot),
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
          color = AbsherTextSecondary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        BookingSlots.forEach { slot ->
          val selected = slot == selectedSlot
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(if (selected) AbsherHeaderGreen.copy(alpha = 0.35f) else AbsherDarkBg)
                .border(
                  width = if (selected) 1.5.dp else 1.dp,
                  color = if (selected) AbsherMintAccent else AbsherDarkBorder,
                  shape = RoundedCornerShape(10.dp),
                )
                .clickable { onSelectSlot(slot) }
                .padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = slot,
              style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.5.sp),
              color = if (selected) AbsherMintAccent else AbsherTextPrimary,
              fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
          }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(
          onClick = { onConfirmBook(bookedMsg) },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("confirm_booking_button"),
        ) {
          Text(
            text = stringResource(R.string.label_confirm_booking),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
          TextButton(
            onClick = onDismissBook,
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Text(text = stringResource(R.string.action_cancel), color = AbsherTextSecondary)
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}
