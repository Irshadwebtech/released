package com.example.ui.landing

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalTextPrimary
import java.io.File
import kotlin.math.cos
import kotlin.math.sin

private val CardIvoryTop = Color(0xFFFCFBF4)
private val CardIvoryBottom = Color(0xFFF3EFE0)
private val CardBorderGold = Color(0xFFDDD5B8)
private val CardHeaderGold = Color(0xFFB59633)
private val CardLabelOlive = Color(0xFF7D7448)
private val CardWatermarkGold = Color(0xFFD6CEAD)
private val CardInkPrimary = Color(0xFF1A1E1B)
private val CardInkSecondary = Color(0xFF2D332E)

@Composable
fun ArabicResidentIdCard(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  modifier: Modifier = Modifier,
) {
  val idNumber = employee?.employeeId?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
  val englishName = employee?.fullName?.ifBlank { "RESIDENT USER" } ?: fallbackEmployeeId
  val arabicName = employee?.arabicName?.ifBlank { englishName } ?: englishName
  val copyNumber = employee?.copyNumber?.ifBlank { "1" } ?: "1"
  val validThru = employee?.cardValidity?.ifBlank { "2027/03/05" } ?: "2027/03/05"
  val birthDate = employee?.birthDate?.ifBlank { "2003/03/15" } ?: "2003/03/15"
  val birthPlace = employee?.birthPlace?.ifBlank { "باكستان" } ?: "باكستان"
  val nationality = employee?.nationality?.ifBlank { "باكستان" } ?: "باكستان"
  val religion = employee?.religion?.ifBlank { "الإسلام" } ?: "الإسلام"
  val occupation = employee?.jobTitle?.ifBlank { "عامل إنشاءات" } ?: "عامل إنشاءات"
  val employerId = employee?.employerId?.ifBlank { "7052420382" } ?: "7052420382"
  val issuePlace = employee?.issuePlace?.ifBlank { "شركة العلم لأمن المعلومات" } ?: "شركة العلم لأمن المعلومات"
  val workLocation = employee?.workLocation?.ifBlank { "المنطقة الشرقية" } ?: "المنطقة الشرقية"
  val employerName =
    employee?.employerName?.ifBlank { "شركة حنين سعد الفطيحي للمقاولات العامة" }
      ?: "شركة حنين سعد الفطيحي للمقاولات العامة"
  val photoPath = employee?.photoPath.orEmpty()
  val isActive = employee?.isActive ?: true

  val cardShape = RoundedCornerShape(16.dp)
  val qrDescription = stringResource(R.string.cd_qr_code)

  val photoBitmap: ImageBitmap? =
    remember(photoPath) {
      if (photoPath.isNotBlank() && File(photoPath).exists()) {
        runCatching { BitmapFactory.decodeFile(photoPath)?.asImageBitmap() }.getOrNull()
      } else {
        null
      }
    }

  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    Box(
      modifier =
        modifier
          .fillMaxWidth()
          .shadow(
            elevation = 4.dp,
            shape = cardShape,
            ambientColor = Color.Black.copy(alpha = 0.12f),
            spotColor = Color.Black.copy(alpha = 0.12f),
          )
          .clip(cardShape)
          .background(Brush.verticalGradient(listOf(CardIvoryTop, CardIvoryBottom)))
          .border(1.dp, CardBorderGold, cardShape)
    ) {
      // Security guilloche + central crest watermark
      Canvas(modifier = Modifier.matchParentSize()) {
        val w = size.width
        val h = size.height

        // Subtle diagonal security micro-lines
        var x = -h
        while (x < w + h) {
          drawLine(
            color = CardWatermarkGold.copy(alpha = 0.14f),
            start = Offset(x, 0f),
            end = Offset(x + h * 0.55f, h),
            strokeWidth = 1f,
          )
          x += 12.dp.toPx()
        }

        // Centered concentric watermark rings
        val center = Offset(w * 0.54f, h * 0.55f)
        val baseRadius = h * 0.34f
        listOf(0.55f, 0.78f, 1.0f).forEach { factor ->
          drawCircle(
            color = CardWatermarkGold.copy(alpha = 0.25f),
            radius = baseRadius * factor,
            center = center,
            style = Stroke(width = 1.6f),
          )
        }
        // Radiating watermark emblem strokes
        for (i in 0 until 12) {
          val angle = (i * 30.0) * Math.PI / 180.0
          val start = Offset(
            center.x + (baseRadius * 0.25f * cos(angle)).toFloat(),
            center.y + (baseRadius * 0.25f * sin(angle)).toFloat(),
          )
          val end = Offset(
            center.x + (baseRadius * 0.92f * cos(angle)).toFloat(),
            center.y + (baseRadius * 0.92f * sin(angle)).toFloat(),
          )
          drawLine(
            color = CardWatermarkGold.copy(alpha = 0.22f),
            start = start,
            end = end,
            strokeWidth = 1.1f,
          )
        }
      }

      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp)) {
        // Top Header: Left = هوية مقيم + رقم النسخة | Right = المملكة العربية السعودية / وزارة الداخلية + Emblem
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Column(horizontalAlignment = Alignment.Start) {
            Text(
              text = "هوية مقيم",
              style =
                MaterialTheme.typography.titleMedium.copy(
                  fontSize = 14.5.sp,
                  fontWeight = FontWeight.Bold,
                  textDirection = TextDirection.Rtl,
                ),
              color = CardHeaderGold,
            )
            Text(
              text = "رقم النسخة $copyNumber",
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  textDirection = TextDirection.Rtl,
                ),
              color = CardHeaderGold,
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            Column(horizontalAlignment = Alignment.End) {
              Text(
                text = "المملكة العربية السعودية",
                style =
                  MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    textDirection = TextDirection.Rtl,
                  ),
                color = CardHeaderGold,
              )
              Text(
                text = "وزارة الداخلية",
                style =
                  MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    textDirection = TextDirection.Rtl,
                  ),
                color = CardHeaderGold,
              )
            }
            Spacer(modifier = Modifier.width(6.dp))
            CardOfficialCrest(modifier = Modifier.size(30.dp))
          }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Main Body: Left = Photo + QR + Barcode | Right = Arabic & English Details
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Top,
        ) {
          // Left Column: Portrait + QR + Barcode
          Column(
            modifier = Modifier.width(96.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Box(
              modifier =
                Modifier.size(width = 88.dp, height = 104.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(Color(0xFFE7E9E6))
                  .border(0.8.dp, CardBorderGold, RoundedCornerShape(6.dp)),
              contentAlignment = Alignment.Center,
            ) {
              if (photoBitmap != null) {
                Image(
                  bitmap = photoBitmap,
                  contentDescription = englishName,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.fillMaxSize(),
                )
              } else {
                Icon(
                  imageVector = Icons.Filled.Person,
                  contentDescription = englishName,
                  tint = Color(0xFF7A857F),
                  modifier = Modifier.size(52.dp),
                )
              }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier.size(32.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color.White)
                    .border(0.5.dp, Color(0xFFD0D4CF), RoundedCornerShape(3.dp))
                    .padding(3.dp)
                    .semantics { contentDescription = qrDescription }
              ) {
                CardMiniQrCode(modifier = Modifier.fillMaxSize())
              }
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "يجب التحقق\nمن الرمز السريع\nقبل اعتماد\nالتعامل مع الهوية",
                style =
                  MaterialTheme.typography.labelSmall.copy(
                    fontSize = 6.2.sp,
                    lineHeight = 7.8.sp,
                    fontWeight = FontWeight.Medium,
                    textDirection = TextDirection.Rtl,
                  ),
                color = CardInkPrimary,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
              )
            }

            Spacer(modifier = Modifier.height(5.dp))

            CardBarcodeStrip(
              seed = idNumber,
              modifier = Modifier.fillMaxWidth().height(13.dp),
            )
          }

          Spacer(modifier = Modifier.width(10.dp))

          // Right Column: Arabic Name, English Name, and RTL fields matching the card layout
          Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.End,
          ) {
            Text(
              text = arabicName,
              style =
                MaterialTheme.typography.titleMedium.copy(
                  fontSize = 13.5.sp,
                  lineHeight = 17.sp,
                  fontWeight = FontWeight.Bold,
                  textDirection = TextDirection.Rtl,
                ),
              color = CardInkPrimary,
              textAlign = TextAlign.End,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = englishName.uppercase(),
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = 8.8.sp,
                  lineHeight = 11.sp,
                  fontWeight = FontWeight.Medium,
                  letterSpacing = 0.2.sp,
                ),
              color = CardInkSecondary,
              textAlign = TextAlign.End,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(5.dp))

            // 2-Column Metadata Grid (matching screenshot: Expiry/BirthPlace/Religion on left, ID/DOB/Nationality on right)
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                ArabicFieldLine(label = "تاريخ الانتهاء:", value = validThru)
                ArabicFieldLine(label = "مكان الميلاد:", value = birthPlace)
                ArabicFieldLine(label = "الديانة:", value = religion)
              }
              Column(modifier = Modifier.weight(1.1f), horizontalAlignment = Alignment.End) {
                ArabicFieldLine(label = "رقم الهوية:", value = idNumber)
                ArabicFieldLine(label = "تاريخ الميلاد:", value = birthDate)
                ArabicFieldLine(label = "الجنسية:", value = nationality)
              }
            }

            Spacer(modifier = Modifier.height(2.dp))

            ArabicFieldLine(label = "المهنة:", value = occupation)
            ArabicFieldLine(label = "هوية صاحب العمل:", value = employerId)
            ArabicFieldLine(label = "مكان الإصدار:", value = issuePlace)
            ArabicFieldLine(label = "مكان العمل:", value = workLocation)
            ArabicFieldLine(label = "اسم صاحب العمل:", value = employerName)

            if (!isActive) {
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = "الحالة: موقوفة",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
                color = Color(0xFFB3261E),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ArabicFieldLine(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth().padding(vertical = 1.dp),
    horizontalArrangement = Arrangement.End,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = value,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontSize = 9.3.sp,
          lineHeight = 12.sp,
          fontWeight = FontWeight.SemiBold,
          textDirection = TextDirection.Rtl,
        ),
      color = CardInkPrimary,
      textAlign = TextAlign.End,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f, fill = false),
    )
    Spacer(modifier = Modifier.width(3.dp))
    Text(
      text = label,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontSize = 8.8.sp,
          lineHeight = 12.sp,
          fontWeight = FontWeight.Medium,
          textDirection = TextDirection.Rtl,
        ),
      color = CardLabelOlive,
      textAlign = TextAlign.End,
      maxLines = 1,
    )
  }
}

@Composable
private fun CardOfficialCrest(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val r = size.minDimension * 0.46f

    drawCircle(color = CardHeaderGold, radius = r, center = Offset(cx, cy), style = Stroke(width = 1.8.dp.toPx()))
    drawCircle(color = PortalEmerald, radius = r * 0.80f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))

    // Crossed swords motif + palm trunk
    drawLine(
      color = PortalEmerald,
      start = Offset(cx - r * 0.48f, cy + r * 0.35f),
      end = Offset(cx + r * 0.48f, cy - r * 0.35f),
      strokeWidth = 1.6.dp.toPx(),
      cap = StrokeCap.Round,
    )
    drawLine(
      color = PortalEmerald,
      start = Offset(cx + r * 0.48f, cy + r * 0.35f),
      end = Offset(cx - r * 0.48f, cy - r * 0.35f),
      strokeWidth = 1.6.dp.toPx(),
      cap = StrokeCap.Round,
    )
    val palmPath =
      Path().apply {
        moveTo(cx, cy - r * 0.55f)
        lineTo(cx, cy + r * 0.25f)
      }
    drawPath(palmPath, color = CardHeaderGold, style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round))
  }
}

@Composable
private fun CardMiniQrCode(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val cell = size.minDimension / 7f
    val pattern =
      listOf(
        listOf(1, 1, 1, 0, 1, 1, 1),
        listOf(1, 0, 1, 1, 1, 0, 1),
        listOf(1, 1, 1, 0, 1, 1, 1),
        listOf(0, 1, 0, 2, 0, 1, 0),
        listOf(1, 1, 1, 2, 1, 0, 1),
        listOf(1, 0, 1, 0, 1, 1, 0),
        listOf(1, 1, 1, 0, 1, 0, 1),
      )
    for (r in 0..6) {
      for (c in 0..6) {
        val v = pattern[r][c]
        if (v != 0) {
          drawRect(
            color = if (v == 2) PortalEmerald else PortalTextPrimary,
            topLeft = Offset(c * cell, r * cell),
            size = Size(cell * 0.92f, cell * 0.92f),
          )
        }
      }
    }
  }
}

@Composable
private fun CardBarcodeStrip(seed: String, modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val bars = 28
    val step = size.width / bars
    val hash = seed.hashCode()
    for (i in 0 until bars) {
      val bit = ((hash ushr (i % 16)) + i) % 3
      val barWidth =
        when (bit) {
          0 -> step * 0.68f
          1 -> step * 0.42f
          else -> step * 0.28f
        }
      if (i % 2 == 0 || bit == 0) {
        drawRect(
          color = CardInkPrimary,
          topLeft = Offset(i * step, 0f),
          size = Size(barWidth, size.height),
        )
      }
    }
  }
}
