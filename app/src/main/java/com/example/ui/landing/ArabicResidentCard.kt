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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.EmployeeEntity
import com.example.ui.theme.PortalEmerald
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.io.File
import kotlin.math.PI
import kotlin.math.min
import kotlin.math.sin
import kotlinx.coroutines.delay

private val CardIvoryTop = Color(0xFFFDFBF4)
private val CardPeachBand = Color(0xFFF7EAE0)
private val CardIvoryBottom = Color(0xFFF5F1E3)
private val CardBorderGold = Color(0xFFD6CEAE)
private val CardHeaderGold = Color(0xFFA2963E)
private val CardLabelOlive = Color(0xFF726F5A)
private val CardWaveGold = Color(0xFFCFC79E)
private val CardWavePeach = Color(0xFFD8BA9F)
private val CardInkPrimary = Color(0xFF1E201D)
private val CardInkSecondary = Color(0xFF333632)

private fun toArabicIndicDigits(input: String): String =
  buildString(input.length) {
    for (ch in input) {
      when (ch) {
        in '0'..'9' -> append(('٠'.code + (ch.code - '0'.code)).toChar())
        else -> append(ch)
      }
    }
  }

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
        sizePx = 280,
        errorLevel = ErrorCorrectionLevel.H,
      )
    }
  val barcodePayload =
    remember(idNumber, rotationStep) {
      QrBarcodeGenerator.buildResidentBarcodePayload(idNumber, rotationStep)
    }
  val barcodeBitmap =
    remember(barcodePayload) {
      QrBarcodeGenerator.generateCode128Bitmap(content = barcodePayload, widthPx = 420, heightPx = 56)
    }

  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    BoxWithConstraints(
      modifier =
        modifier
          .fillMaxWidth()
          .aspectRatio(996f / 660f)
          .shadow(
            elevation = 5.dp,
            shape = cardShape,
            ambientColor = Color.Black.copy(alpha = 0.16f),
            spotColor = Color.Black.copy(alpha = 0.16f),
          )
          .clip(cardShape)
          .background(CardIvoryTop)
          .border(0.7.dp, CardBorderGold, cardShape)
    ) {
      val s = (maxWidth.value / 360f).coerceIn(0.8f, 1.8f)

      // 1. Genuine Security Guilloche Sinusoidal Lines + Peach/Ivory Bands
      Canvas(modifier = Modifier.matchParentSize()) {
        val w = size.width
        val h = size.height
        val splitY = h * 0.262f

        // Base background zones (top ivory, upper-body peach security tint, lower ivory)
        drawRect(
          color = CardIvoryTop,
          topLeft = Offset.Zero,
          size = androidx.compose.ui.geometry.Size(w, splitY),
        )
        drawRect(
          brush =
            Brush.verticalGradient(
              colorStops =
                arrayOf(
                  0.0f to CardPeachBand,
                  0.26f to CardPeachBand.copy(alpha = 0.85f),
                  0.48f to CardIvoryTop,
                  1.0f to CardIvoryBottom,
                ),
              startY = splitY,
              endY = h,
            ),
          topLeft = Offset(0f, splitY),
          size = androidx.compose.ui.geometry.Size(w, h - splitY),
        )

        // Fine sinusoidal horizontal guilloche waves across full card width
        val rowCount = 74
        val stepY = h / rowCount.toFloat()
        val waveCycles = 15.5f
        val samples = 96
        val waveAmp = 1.65.dp.toPx() * s
        val waveStroke = 0.65.dp.toPx() * s
        val path = Path()

        for (row in 0..rowCount) {
          val baseY = row * stepY
          val phase = if (row % 2 == 0) 0f else PI.toFloat() * 0.52f
          path.reset()
          for (step in 0..samples) {
            val t = step / samples.toFloat()
            val px = t * w
            val py = baseY + sin(t * waveCycles * 2f * PI.toFloat() + phase) * waveAmp
            if (step == 0) path.moveTo(px, py) else path.lineTo(px, py)
          }
          val lineColor =
            when {
              baseY < splitY -> CardWaveGold.copy(alpha = 0.42f)
              baseY < h * 0.44f -> CardWavePeach.copy(alpha = 0.46f)
              else -> CardWaveGold.copy(alpha = 0.42f)
            }
          drawPath(
            path = path,
            color = lineColor,
            style = Stroke(width = waveStroke),
          )
        }

        // Crisp hairline divider beneath header section
        drawLine(
          color = CardWaveGold.copy(alpha = 0.85f),
          start = Offset(0f, splitY),
          end = Offset(w, splitY),
          strokeWidth = 0.8.dp.toPx(),
        )
      }

      // 2. Centered Faint Saudi Ministry of Interior Watermark Seal behind data block
      Image(
        painter = painterResource(id = R.drawable.resident_card_moi_crest),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        colorFilter = ColorFilter.tint(CardWaveGold),
        alpha = 0.25f,
        modifier =
          Modifier.align(Alignment.BottomEnd)
            .offset(x = (-66f * s).dp, y = (-6f * s).dp)
            .size((134f * s).dp),
      )

      // 3. Foreground Card Content
      Column(modifier = Modifier.fillMaxSize()) {
        // Top Header Zone (0%..26%)
        Box(
          modifier =
            Modifier.fillMaxWidth()
              .weight(0.262f)
              .padding(horizontal = (12f * s).dp),
        ) {
          // Top-Left: هوية مقيم + رقم النسخة (centered above photo column)
          Column(
            modifier =
              Modifier.align(Alignment.CenterStart)
                .padding(start = (24f * s).dp),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Text(
              text = "هوية مقيم",
              style =
                MaterialTheme.typography.titleMedium.copy(
                  fontSize = (16f * s).sp,
                  lineHeight = (19f * s).sp,
                  fontWeight = FontWeight.Bold,
                  textDirection = TextDirection.Rtl,
                ),
              color = CardHeaderGold,
            )
            Text(
              text = "رقم النسخة ${toArabicIndicDigits(copyNumber)}",
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = (11f * s).sp,
                  lineHeight = (14f * s).sp,
                  fontWeight = FontWeight.SemiBold,
                  textDirection = TextDirection.Rtl,
                ),
              color = CardHeaderGold,
            )
          }

          // Top-Right: Authentic Saudi Calligraphy + Two-Tone Ministry of Interior Emblem
          Image(
            painter = painterResource(id = R.drawable.resident_card_moi_header),
            contentDescription = "المملكة العربية السعودية - وزارة الداخلية",
            contentScale = ContentScale.Fit,
            modifier =
              Modifier.align(Alignment.CenterEnd)
                .height((46f * s).dp)
                .aspectRatio(653f / 205f),
          )
        }

        // Main Body Zone (26.2%..100%)
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .weight(0.738f)
              .padding(
                start = (12f * s).dp,
                end = (12f * s).dp,
                top = (4f * s).dp,
                bottom = (6f * s).dp,
              ),
          verticalAlignment = Alignment.Top,
        ) {
          // Left Column: Portrait + QR (with centered Absher logo) + Notice + Code-128 Barcode
          Column(
            modifier = Modifier.width((106f * s).dp),
            horizontalAlignment = Alignment.Start,
          ) {
            Box(
              modifier =
                Modifier.size(width = (86f * s).dp, height = (96f * s).dp)
                  .clip(RoundedCornerShape((2f * s).dp))
                  .background(Color(0xFFE7E9E6))
                  .border(0.6.dp, CardBorderGold, RoundedCornerShape((2f * s).dp)),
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
                  modifier = Modifier.size((46f * s).dp),
                )
              }
            }

            Spacer(modifier = Modifier.height((4.5f * s).dp))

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
                  Modifier.size((43f * s).dp)
                    .background(Color.White)
                    .padding((1.5f * s).dp)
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
                // Centered Absher Green Emblem inside card QR (matching reference card)
                Box(
                  modifier =
                    Modifier.size(width = (10f * s).dp, height = (13f * s).dp)
                      .clip(RoundedCornerShape((2f * s).dp))
                      .background(Color.White)
                      .padding((1.2f * s).dp),
                  contentAlignment = Alignment.Center,
                ) {
                  AbsherCenterEmblem(modifier = Modifier.fillMaxSize())
                }
              }

              Spacer(modifier = Modifier.width((4f * s).dp))

              Text(
                text = "يجب التحقق\nمن الرمز السريع\nقبل اعتماد\nالتعامل مع الهوية",
                style =
                  MaterialTheme.typography.labelSmall.copy(
                    fontSize = (5.5f * s).sp,
                    lineHeight = (7.2f * s).sp,
                    fontWeight = FontWeight.Bold,
                    textDirection = TextDirection.Rtl,
                  ),
                color = CardInkPrimary,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
              )
            }

            Spacer(modifier = Modifier.height((3.5f * s).dp))

            if (barcodeBitmap != null) {
              Image(
                bitmap = barcodeBitmap,
                contentDescription = "Dynamic resident barcode",
                contentScale = ContentScale.FillBounds,
                modifier =
                  Modifier.fillMaxWidth()
                    .height((13f * s).dp)
                    .testTag("card_dynamic_barcode"),
              )
            }
          }

          Spacer(modifier = Modifier.width((6f * s).dp))

          // Right Column: Arabic Name, English Name, and RTL fields matching reference card
          Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.End,
          ) {
            Text(
              text = arabicName,
              style =
                MaterialTheme.typography.titleMedium.copy(
                  fontSize = (13.2f * s).sp,
                  lineHeight = (16f * s).sp,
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
                  fontSize = (8.7f * s).sp,
                  lineHeight = (10.8f * s).sp,
                  fontWeight = FontWeight.Medium,
                  letterSpacing = (0.15f * s).sp,
                ),
              color = CardInkSecondary,
              textAlign = TextAlign.End,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height((4.5f * s).dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy((4f * s).dp),
            ) {
              Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                ArabicFieldLine(label = "تاريخ الانتهاء:", value = toArabicIndicDigits(validThru), scale = s)
                ArabicFieldLine(label = "مكان الميلاد:", value = birthPlace, scale = s)
                ArabicFieldLine(label = "الديانة:", value = religion, scale = s)
              }
              Column(modifier = Modifier.weight(1.08f), horizontalAlignment = Alignment.End) {
                ArabicFieldLine(label = "رقم الهوية:", value = toArabicIndicDigits(idNumber), scale = s)
                ArabicFieldLine(label = "تاريخ الميلاد:", value = toArabicIndicDigits(birthDate), scale = s)
                ArabicFieldLine(label = "الجنسية:", value = nationality, scale = s)
              }
            }

            Spacer(modifier = Modifier.height((1.5f * s).dp))

            ArabicFieldLine(label = "المهنة:", value = occupation, scale = s)
            ArabicFieldLine(label = "هوية صاحب العمل:", value = toArabicIndicDigits(employerId), scale = s)
            ArabicFieldLine(label = "مكان الإصدار:", value = issuePlace, scale = s)
            ArabicFieldLine(label = "مكان العمل:", value = workLocation, scale = s)
            ArabicFieldLine(label = "اسم صاحب العمل:", value = employerName, scale = s)

            if (!isActive) {
              Spacer(modifier = Modifier.height((2f * s).dp))
              Text(
                text = "الحالة: موقوفة",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = (8.5f * s).sp, fontWeight = FontWeight.Bold),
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
      val aspect = 996f / 660f
      val availW = maxHeight * 0.78f
      val availH = maxWidth * 0.90f
      val fitWidthValue = min(availW.value, availH.value * aspect).coerceIn(300f, 560f)
      val rotatedCardWidth: Dp = fitWidthValue.dp
      val rotatedCardHeight: Dp = (fitWidthValue / aspect).dp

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
  Image(
    painter = painterResource(id = R.drawable.absher_mark_logo),
    contentDescription = null,
    contentScale = ContentScale.Fit,
    modifier = modifier,
  )
}

@Composable
private fun ArabicFieldLine(label: String, value: String, scale: Float = 1f) {
  Row(
    modifier = Modifier.fillMaxWidth().padding(vertical = (0.8f * scale).dp),
    horizontalArrangement = Arrangement.End,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = value,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontSize = (8.8f * scale).sp,
          lineHeight = (11.2f * scale).sp,
          fontWeight = FontWeight.Bold,
          textDirection = TextDirection.Rtl,
        ),
      color = CardInkPrimary,
      textAlign = TextAlign.End,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f, fill = false),
    )
    Spacer(modifier = Modifier.width((4f * scale).dp))
    Text(
      text = label,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontSize = (8.4f * scale).sp,
          lineHeight = (11.2f * scale).sp,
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
  Image(
    painter = painterResource(id = R.drawable.resident_card_moi_crest),
    contentDescription = null,
    contentScale = ContentScale.Fit,
    modifier = modifier,
  )
}
