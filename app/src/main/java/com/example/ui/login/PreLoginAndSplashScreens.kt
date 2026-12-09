package com.example.ui.login

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBars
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
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AbsherDarkBg
import com.example.ui.theme.AbsherDarkBorder
import com.example.ui.theme.AbsherDarkCard
import com.example.ui.theme.AbsherHeaderGreen
import com.example.ui.theme.AbsherHeaderGreenDeep
import com.example.ui.theme.AbsherMintAccent
import com.example.ui.theme.AbsherTextPrimary
import com.example.ui.theme.AbsherTextSecondary
import com.example.ui.theme.PortalEmerald
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AbsherSplashScreen(
  subtitle: String = "ABSHER",
  showWordmarkBottom: Boolean = true,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier.fillMaxSize().background(AbsherDarkBg).windowInsetsPadding(WindowInsets.statusBars),
  ) {
    Column(
      modifier = Modifier.align(Alignment.Center),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      AbsherCalligraphyMark(
        color = Color.White,
        width = 58.dp,
        height = 70.dp,
      )
      if (!showWordmarkBottom) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
          text = subtitle,
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Medium),
          color = AbsherTextPrimary,
        )
      }
    }

    if (showWordmarkBottom) {
      Text(
        text = subtitle,
        style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp, letterSpacing = 1.6.sp),
        color = AbsherTextSecondary,
        modifier =
          Modifier.align(Alignment.BottomCenter)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(bottom = 36.dp),
      )
    }
  }
}

@Composable
fun PreLoginScreen(
  isNafathDialogOpen: Boolean,
  onLoginClick: () -> Unit,
  onNafathClick: () -> Unit,
  onDismissNafathDialog: () -> Unit,
  onPublicServiceClick: (String) -> Unit,
  onSeeAllPublicClick: () -> Unit,
  onSettingsClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scrollState = rememberScrollState()

  Box(
    modifier = modifier.fillMaxSize().background(AbsherDarkBg),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 600.dp)
          .fillMaxSize()
          .verticalScroll(scrollState)
          .windowInsetsPadding(WindowInsets.navigationBars),
    ) {
      // Top Emerald Hero Section (00:45)
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .background(Brush.verticalGradient(listOf(AbsherHeaderGreenDeep, AbsherHeaderGreen)))
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 20.dp, vertical = 14.dp),
      ) {
        // Subtle Absher vertical bar watermark pattern
        Canvas(modifier = Modifier.matchParentSize()) {
          val step = 44.dp.toPx()
          var x = 0f
          while (x < size.width) {
            drawLine(
              color = Color.White.copy(alpha = 0.045f),
              start = Offset(x, 0f),
              end = Offset(x, size.height),
              strokeWidth = 2.dp.toPx(),
            )
            x += step
          }
        }

        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            IconButton(
              onClick = onSettingsClick,
              modifier = Modifier.minimumInteractiveComponentSize().testTag("prelogin_settings_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = stringResource(R.string.cd_settings),
                tint = Color.White,
                modifier = Modifier.size(23.dp),
              )
            }
            IconButton(
              onClick = onNotificationsClick,
              modifier = Modifier.minimumInteractiveComponentSize().testTag("prelogin_notifications_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = stringResource(R.string.cd_notifications),
                tint = Color.White,
                modifier = Modifier.size(23.dp),
              )
            }
          }

          Spacer(modifier = Modifier.height(6.dp))

          HrPortalBrandLogo(tintColor = Color.White, compact = false)

          Spacer(modifier = Modifier.height(18.dp))

          Text(
            text = stringResource(R.string.prelogin_hero_title),
            style =
              MaterialTheme.typography.headlineMedium.copy(
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
              ),
            color = Color.White,
            textAlign = TextAlign.Center,
          )

          Spacer(modifier = Modifier.height(22.dp))

          // Primary White "Log In" Button
          Button(
            onClick = onLoginClick,
            shape = RoundedCornerShape(12.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color(0xFF141816),
              ),
            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("prelogin_login_button"),
          ) {
            AbsherCalligraphyMark(color = AbsherHeaderGreen, width = 20.dp, height = 24.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = stringResource(R.string.action_login_cta),
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          // Secondary Dark "Log In with Nafath" Button
          Button(
            onClick = onNafathClick,
            shape = RoundedCornerShape(12.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1C201E),
                contentColor = Color.White,
              ),
            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("prelogin_nafath_button"),
          ) {
            Text(
              text = "نفاذ",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
              color = AbsherMintAccent,
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = stringResource(R.string.action_login_nafath),
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.5.sp, fontWeight = FontWeight.Medium),
              color = Color.White,
            )
          }

          Spacer(modifier = Modifier.height(8.dp))
        }
      }

      Spacer(modifier = Modifier.height(22.dp))

      // Public Services header + "See All"
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.section_public_services),
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
        TextButton(
          onClick = onSeeAllPublicClick,
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
        ) {
          Text(
            text = stringResource(R.string.action_see_all),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.5.sp, fontWeight = FontWeight.SemiBold),
            color = AbsherMintAccent,
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // 2x2 Dark Square Tiles matching 00:45
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          PublicServiceTile(
            icon = Icons.Outlined.PersonOutline,
            title = "Manage Digital\nIdentity",
            onClick = { onPublicServiceClick("Manage Digital Identity") },
            modifier = Modifier.weight(1f),
          )
          PublicServiceTile(
            icon = Icons.Outlined.FlightTakeoff,
            title = "Absher Travel for\nVisitors",
            onClick = { onPublicServiceClick("Absher Travel for Visitors") },
            modifier = Modifier.weight(1f),
          )
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          PublicServiceTile(
            icon = Icons.Outlined.Fingerprint,
            title = "Authentication\nServices",
            onClick = { onPublicServiceClick("Authentication Services") },
            modifier = Modifier.weight(1f),
          )
          PublicServiceTile(
            icon = Icons.Outlined.QrCode2,
            title = "View Digital\nDocuments",
            onClick = { onPublicServiceClick("View Digital Documents") },
            modifier = Modifier.weight(1f),
          )
        }
      }

      Spacer(modifier = Modifier.height(28.dp))

      // Footer matching 00:45
      Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Text(
          text = stringResource(R.string.footer_nic),
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp),
          color = AbsherTextSecondary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Canvas(modifier = Modifier.size(22.dp)) {
          val cx = size.width / 2f
          val cy = size.height / 2f
          val inner = size.minDimension * 0.14f
          val outer = size.minDimension * 0.45f
          for (i in 0 until 8) {
            val angle = (i * 45.0) * Math.PI / 180.0
            drawLine(
              color = AbsherTextSecondary,
              start = Offset(cx + (inner * cos(angle)).toFloat(), cy + (inner * sin(angle)).toFloat()),
              end = Offset(cx + (outer * cos(angle)).toFloat(), cy + (outer * sin(angle)).toFloat()),
              strokeWidth = 1.6.dp.toPx(),
              cap = StrokeCap.Round,
            )
          }
        }
      }
    }
  }

  if (isNafathDialogOpen) {
    AlertDialog(
      onDismissRequest = onDismissNafathDialog,
      containerColor = AbsherDarkCard,
      title = {
        Text(
          text = "Log In with Nafath",
          style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
          color = AbsherTextPrimary,
        )
      },
      text = {
        Text(
          text = "Use your Super Admin assigned Resident ID Number and Password to log in securely with local OTP verification.",
          style = MaterialTheme.typography.bodyMedium,
          color = AbsherTextSecondary,
        )
      },
      confirmButton = {
        Button(
          onClick = {
            onDismissNafathDialog()
            onLoginClick()
          },
          colors = ButtonDefaults.buttonColors(containerColor = PortalEmerald),
        ) {
          Text("Continue to Log In")
        }
      },
      dismissButton = {
        TextButton(onClick = onDismissNafathDialog) {
          Text(stringResource(R.string.action_cancel), color = AbsherTextSecondary)
        }
      },
    )
  }
}

@Composable
private fun PublicServiceTile(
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
        .border(1.dp, AbsherDarkBorder.copy(alpha = 0.55f), shape)
        .clickable(onClick = onClick),
    shape = shape,
    color = AbsherDarkCard,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(16.dp),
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
      )
    }
  }
}
