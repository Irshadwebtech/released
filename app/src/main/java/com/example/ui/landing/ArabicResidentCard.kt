package com.example.ui.landing

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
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
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.theme.PortalEmerald
import com.example.ui.theme.PortalEmeraldBrand
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.io.File
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.coroutines.delay

private val CardIvoryTop = Color(0xFFFCFBF4)
private val CardIvoryBottom = Color(0xFFF3EFE0)
private val CardBorderGold = Color(0xFFDDD5B8)
private val CardHeaderGold = Color(0xFFB59633)
private val CardLabelOlive = Color(0xFF7D7448)
private val CardWatermarkGold = Color(0xFFD6CEAD)
private val CardInkPrimary = Color(0xFF1A1E1B)
private val CardInkSecondary = Color(0xFF2D332E)

@Composable
fun rememberThreeSecondRotationState(): Pair<Long, Int> {
  var rotationStep by remember { mutableLongStateOf(System.currentTimeMillis() / 3000L) }
  var secondsRemaining by remember { mutableIntStateOf(3) }

  LaunchedEffect(Unit) {
    while (true) {
      delay(1000L)
      if (secondsRemaining <= 1) {
        rotationStep += 1L
        secondsRemaining = 3
      } else {
        secondsRemaining -= 1
      }
    }
  }
  return rotationStep to secondsRemaining
}

@Composable
fun ArabicResidentIdCard(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  modifier: Modifier = Modifier,
  onQrClick: (() -> Unit)? = null,
) {
  val (rotationStep, secondsRemaining) = rememberThreeSecondRotationState()
  ArabicResidentIdCardContent(
    employee = employee,
    fallbackEmployeeId = fallbackEmployeeId,
    rotationStep = rotationStep,
    secondsRemaining = secondsRemaining,
    onQrClick = onQrClick,
    modifier = modifier,
  )
}

@Composable
fun ArabicResidentIdCardContent(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  rotationStep: Long,
  secondsRemaining: Int,
  modifier: Modifier = Modifier,
  onQrClick: (() -> Unit)? = null,
) {
  val idNumber = employee?.employeeId?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
  val englishName = employee?.fullName?.ifBlank { "RESIDENT USER" } ?: fallbackEmployeeId
  val arabicName = employee?.arabicName?.ifBlank { englishName } ?: englishName
  val copyNumber = employee?.copyNumber?.ifBlank { "1" } ?: "1"
  val validThru = employee?.cardValidity?.ifBlank { "2027/01/17" } ?: "2027/01/17"
  val birthDate = employee?.birthDate?.ifBlank { "2003/08/02" } ?: "2003/08/02"
  val birthPlace = employee?.birthPlace?.ifBlank { "باكستان" } ?: "باكستان"
  val nationality = employee?.nationality?.ifBlank { "باكستان" } ?: "باكستان"
  val religion = employee?.religion?.ifBlank { "الإسلام" } ?: "الإسلام"
  val occupation = employee?.jobTitle?.ifBlank { "عامل إنشاءات" } ?: "عامل إنشاءات"
  val employerId = employee?.employerId?.ifBlank { "7052420382" } ?: "7052420382"
  val issuePlace =
    employee?.issuePlace?.ifBlank { "البوابة الإلكترونية" } ?: "البوابة الإلكترونية"
  val workLocation = employee?.workLocation?.ifBlank { "جدة" } ?: "جدة"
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

  val qrPayload =
    remember(employee, fallbackEmployeeId, rotationStep) {
      QrBarcodeGenerator.buildResidentQrPayload(employee, fallbackEmployeeId, rotationStep)
    }
  val qrBitmap =
    remember(qrPayload) {
      QrBarcodeGenerator.generateQrBitmap(
        content = qrPayload,
        sizePx = 240,
        errorLevel = ErrorCorrectionLevel.M,
      )
    }
  val barcodePayload =
    remember(idNumber, rotationStep) {
      QrBarcodeGenerator.buildResidentBarcodePayload(idNumber, rotationStep)
    }
  val barcodeBitmap =
    remember(barcodePayload) {
      QrBarcodeGenerator.generateCode128Bitmap(content = barcodePayload, widthPx = 360, heightPx = 56)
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
        for (i in 0 until 12) {
          val angle = (i * 30.0) * Math.PI / 180.0
          val start =
            Offset(
              center.x + (baseRadius * 0.25f * cos(angle)).toFloat(),
              center.y + (baseRadius * 0.25f * sin(angle)).toFloat(),
            )
          val end =
            Offset(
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

        // Main Body: Left = Photo + Real Dynamic QR + Real Dynamic Barcode | Right = Arabic & English Details
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Top,
        ) {
          // Left Column: Portrait + Dynamic QR (3s) + Dynamic Code-128 Barcode (3s)
          Column(
            modifier = Modifier.width(98.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Box(
              modifier =
                Modifier.size(width = 88.dp, height = 102.dp)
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
                  modifier = Modifier.size(50.dp),
                )
              }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(4.dp))
                  .then(
                    if (onQrClick != null) Modifier.clickable(onClick = onQrClick) else Modifier
                  ),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier.size(38.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color.White)
                    .border(0.6.dp, Color(0xFFD0D4CF), RoundedCornerShape(3.dp))
                    .padding(2.dp)
                    .semantics { contentDescription = qrDescription }
                    .testTag("card_mini_qr"),
                contentAlignment = Alignment.Center,
              ) {
                if (qrBitmap != null) {
                  Image(
                    bitmap = qrBitmap,
                    contentDescription = qrDescription,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize(),
                  )
                }
              }
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "يجب التحقق\nمن الرمز السريع\nقبل اعتماد\nالتعامل (${secondsRemaining}s)",
                style =
                  MaterialTheme.typography.labelSmall.copy(
                    fontSize = 6.sp,
                    lineHeight = 7.5.sp,
                    fontWeight = FontWeight.Medium,
                    textDirection = TextDirection.Rtl,
                  ),
                color = CardInkPrimary,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
              )
            }

            Spacer(modifier = Modifier.height(5.dp))

            if (barcodeBitmap != null) {
              Image(
                bitmap = barcodeBitmap,
                contentDescription = "Dynamic resident barcode",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxWidth().height(15.dp).testTag("card_dynamic_barcode"),
              )
            }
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
                  fontWeight = FontWeight.Bold,
                  letterSpacing = 0.2.sp,
                ),
              color = CardInkSecondary,
              textAlign = TextAlign.End,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(5.dp))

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
fun ResidentIdMiniThumbnail(
  employee: EmployeeEntity?,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val cardShape = RoundedCornerShape(14.dp)
  Box(
    modifier =
      modifier
        .size(width = 166.dp, height = 104.dp)
        .shadow(3.dp, cardShape)
        .clip(cardShape)
        .background(
          Brush.linearGradient(
            colors = listOf(Color(0xFFFAF7EA), Color(0xFFE7DFBC), Color(0xFFD6CAA0)),
          )
        )
        .border(1.dp, CardBorderGold, cardShape)
        .clickable(onClick = onClick)
        .padding(12.dp)
        .testTag("digital_doc_resident_id_tile"),
  ) {
    CardOfficialCrest(modifier = Modifier.size(44.dp).align(Alignment.TopEnd))
    Column(modifier = Modifier.align(Alignment.BottomStart)) {
      Text(
        text = "Resident ID",
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
        color = CardInkPrimary,
      )
      if (employee != null) {
        Text(
          text = "Exp: ${employee.cardValidity}",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
          color = CardLabelOlive,
        )
      }
    }
  }
}

@Composable
fun ResidentIdFullScreenDialog(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  onDismiss: () -> Unit,
  onOpenQrCode: () -> Unit,
) {
  val (rotationStep, secondsRemaining) = rememberThreeSecondRotationState()

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    BoxWithConstraints(
      modifier = Modifier.fillMaxSize().background(Color(0xEB0E1311)).padding(16.dp),
    ) {
      val rotatedCardWidth = (maxHeight * 0.72f).coerceIn(320.dp, 500.dp)
      val rotatedCardHeight = (maxWidth * 0.84f).coerceIn(220.dp, 320.dp)

      IconButton(
        onClick = onDismiss,
        modifier =
          Modifier.align(Alignment.TopEnd)
            .padding(top = 8.dp, end = 4.dp)
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.14f))
            .testTag("fullscreen_card_close"),
      ) {
        Icon(
          imageVector = Icons.Filled.Close,
          contentDescription = stringResource(R.string.action_close),
          tint = Color.White,
        )
      }

      // Rotated 90-degree Resident ID Card matching Absher full-screen viewer
      Box(
        modifier =
          Modifier.align(Alignment.Center)
            .requiredSize(width = rotatedCardWidth, height = rotatedCardHeight)
            .graphicsLayer { rotationZ = 90f },
        contentAlignment = Alignment.Center,
      ) {
        ArabicResidentIdCardContent(
          employee = employee,
          fallbackEmployeeId = fallbackEmployeeId,
          rotationStep = rotationStep,
          secondsRemaining = secondsRemaining,
          onQrClick = onOpenQrCode,
        )
      }

      // Bottom "QR Code" pill matching Absher full-screen card action bar
      Column(
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = Color(0xFF1F2823),
          modifier =
            Modifier.border(1.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(14.dp))
              .clip(RoundedCornerShape(14.dp))
              .clickable(onClick = onOpenQrCode)
              .testTag("fullscreen_open_qr_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.QrCode2,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = "QR Code",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
              color = Color.White,
            )
            Box(
              modifier =
                Modifier.clip(RoundedCornerShape(6.dp))
                  .background(PortalEmerald)
                  .padding(horizontal = 8.dp, vertical = 2.dp),
            ) {
              Text(
                text = "00:0$secondsRemaining",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = Color.White,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun DynamicQrCodeDialog(
  employee: EmployeeEntity?,
  fallbackEmployeeId: String,
  onDismiss: () -> Unit,
) {
  val (rotationStep, secondsRemaining) = rememberThreeSecondRotationState()
  var showDecodedPreview by remember { mutableStateOf(false) }

  val qrPayload =
    remember(employee, fallbackEmployeeId, rotationStep) {
      QrBarcodeGenerator.buildResidentQrPayload(employee, fallbackEmployeeId, rotationStep)
    }
  val qrBitmap =
    remember(qrPayload) {
      QrBarcodeGenerator.generateQrBitmap(
        content = qrPayload,
        sizePx = 640,
        errorLevel = ErrorCorrectionLevel.H,
      )
    }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(Color(0xD90E1311))
          .padding(20.dp),
      contentAlignment = Alignment.Center,
    ) {
      Surface(
        shape = RoundedCornerShape(22.dp),
        color = Color(0xFF232926),
        modifier = Modifier.fillMaxWidth().testTag("dynamic_qr_modal"),
      ) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .verticalScroll(rememberScrollState())
              .padding(horizontal = 22.dp, vertical = 20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Resident ID QR Code",
              style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
              color = Color.White,
            )
            IconButton(
              onClick = onDismiss,
              modifier = Modifier.minimumInteractiveComponentSize().testTag("qr_modal_close"),
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = stringResource(R.string.action_close),
                tint = Color.White,
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // Real Scannable QR Code with Absher green center mark
          Box(
            modifier =
              Modifier.size(258.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(14.dp),
            contentAlignment = Alignment.Center,
          ) {
            if (qrBitmap != null) {
              Image(
                bitmap = qrBitmap,
                contentDescription = stringResource(R.string.cd_qr_code),
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().testTag("dynamic_qr_bitmap"),
              )
            }
            // Centered Absher emerald emblem (fits within H-level error correction)
            Box(
              modifier =
                Modifier.size(44.dp)
                  .clip(RoundedCornerShape(8.dp))
                  .background(Color.White)
                  .padding(5.dp),
              contentAlignment = Alignment.Center,
            ) {
              AbsherCenterEmblem(modifier = Modifier.fillMaxSize())
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Countdown matching Absher ("QR code updates every 3 seconds  00:03")
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "QR code updates every 3 seconds",
              style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
              color = Color(0xFFDCE3DF),
            )
            Box(
              modifier =
                Modifier.clip(RoundedCornerShape(6.dp))
                  .background(Color(0xFF343E39))
                  .padding(horizontal = 8.dp, vertical = 3.dp),
            ) {
              Text(
                text = "00:0$secondsRemaining",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 13.sp, fontWeight = FontWeight.Bold),
                color = Color(0xFF5CE092),
                modifier = Modifier.testTag("qr_countdown_timer"),
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          TextButton(
            onClick = { showDecodedPreview = !showDecodedPreview },
            modifier = Modifier.testTag("toggle_qr_data_preview"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Visibility,
              contentDescription = null,
              tint = Color(0xFF5CE092),
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (showDecodedPreview) "Hide Scanned QR Data" else "Preview Scanned QR Data",
              color = Color(0xFF5CE092),
              style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.5.sp),
            )
          }

          if (showDecodedPreview) {
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFF171B19),
              modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
            ) {
              Text(
                text = qrPayload,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 18.sp),
                color = Color(0xFFE6ECE8),
                modifier = Modifier.padding(12.dp).testTag("qr_decoded_data_text"),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun AbsherCenterEmblem(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val barCount = 5
    val barWidth = w / (barCount * 2f - 1f)
    val green = PortalEmeraldBrand
    for (i in 0 until barCount) {
      val topFrac = if (i % 2 == 0) 0.08f else 0.24f
      val botFrac = if (i == 2) 0.96f else 0.84f
      drawRoundRect(
        color = green,
        topLeft = Offset(i * barWidth * 2f, h * topFrac),
        size = Size(barWidth, h * (botFrac - topFrac)),
        cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f),
      )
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
