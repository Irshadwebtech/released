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
import androidx.compose.ui.geometry.Size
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
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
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

private val CardIvoryHeader = Color(0xFFFAF9F7)
private val CardPeachTint = Color(0xFFF3E4DE)
private val CardCreamBody = Color(0xFFF6F2DE)
private val CardBorderEdge = Color(0xFFD7D2BD)
private val CardHeaderGold = Color(0xFF9F9438)
private val CardLabelTaupe = Color(0xFF706D61)
private val CardWaveHeaderGray = Color(0xFFCFCBC2)
private val CardWavePeachRose = Color(0xFFD6BCB4)
private val CardWaveGoldOlive = Color(0xFFD9D0A2)
private val CardRibbonTaupe = Color(0xFFC4BEB0)
private val CardWatermarkGold = Color(0xFFC6BA78)
private val CardInkPrimary = Color(0xFF1D1F1C)
private val CardInkSecondary = Color(0xFF2B2E2A)

private val CairoFontFamily =
  FontFamily(
    Font(R.font.cairo, FontWeight.Normal),
    Font(R.font.cairo, FontWeight.Medium),
    Font(R.font.cairo, FontWeight.SemiBold),
    Font(R.font.cairo, FontWeight.Bold),
  )

private fun toArabicIndicDigits(input: String): String =
  buildString(input.length) {
    for (ch in input) {
      when (ch) {
        in '0'..'9' -> append(('٠'.code + (ch.code - '0'.code)).toChar())
        else -> append(ch)
      }
    }
  }

private fun formatCardDateArabic(raw: String): String {
  val trimmed = raw.trim()
  val parts = trimmed.split('/')
  val normalized =
    if (parts.size == 3 && parts[0].length <= 2 && parts[2].length == 4) {
      "${parts[2]}/${parts[1]}/${parts[0]}"
    } else {
      trimmed
    }
  return toArabicIndicDigits(normalized)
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

@Suppress("UNUSED_PARAMETER")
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
  val religion = employee?.religion?.ifBlank { "الاسلام" } ?: "الاسلام"
  val occupation = employee?.jobTitle?.ifBlank { "عامل انشاءات" } ?: "عامل انشاءات"
  val employerId = employee?.employerId?.ifBlank { "7052420382" } ?: "7052420382"
  val issuePlace =
    employee?.issuePlace?.ifBlank { "شركة العلم لامن المعلومات" } ?: "شركة العلم لامن المعلومات"
  val workLocation = employee?.workLocation?.ifBlank { "المنطقة الشرقية" } ?: "المنطقة الشرقية"
  val employerName =
    employee?.employerName?.ifBlank { "شركة حنين سعد الفطيحي للمقاولات العامة" }
      ?: "شركة حنين سعد الفطيحي للمقاولات العامة"
  val photoPath = employee?.photoPath.orEmpty()
  val isActive = employee?.isActive ?: true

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
      QrBarcodeGenerator.generateCode128Bitmap(content = barcodePayload, widthPx = 420, heightPx = 64)
    }

  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    BoxWithConstraints(
      modifier =
        modifier
          .fillMaxWidth()
          .aspectRatio(958f / 603f)
    ) {
      val cardW = maxWidth
      val cardH = maxHeight
      val s = (cardW.value / 360f).coerceIn(0.8f, 1.8f)
      val cardShape = RoundedCornerShape((13f * s).dp)

      Box(
        modifier =
          Modifier.fillMaxSize()
            .shadow(
              elevation = 5.dp,
              shape = cardShape,
              ambientColor = Color.Black.copy(alpha = 0.18f),
              spotColor = Color.Black.copy(alpha = 0.18f),
            )
            .clip(cardShape)
            .background(CardIvoryHeader)
            .border(0.6.dp, CardBorderEdge, cardShape)
      ) {
        // 1. Multi-layer Guilloche Security Lines, Peach/Cream Bands & Woven Ribbons
        Canvas(modifier = Modifier.matchParentSize()) {
          val w = size.width
          val h = size.height
          val splitY = h * 0.244f

          // Top clean ivory zone
          drawRect(
            color = CardIvoryHeader,
            topLeft = Offset.Zero,
            size = Size(w, splitY),
          )
          // Body cream vertical tint
          drawRect(
            brush =
              Brush.verticalGradient(
                colorStops =
                  arrayOf(
                    0.0f to Color(0xFFF6EFE9),
                    0.22f to Color(0xFFF7F4E6),
                    1.0f to CardCreamBody,
                  ),
                startY = splitY,
                endY = h,
              ),
            topLeft = Offset(0f, splitY),
            size = Size(w, h - splitY),
          )
          // Warm rose-peach security wash across upper portrait/name zone (left 78% fading cleanly)
          drawRect(
            brush =
              Brush.horizontalGradient(
                colorStops =
                  arrayOf(
                    0.0f to CardPeachTint.copy(alpha = 0.85f),
                    0.66f to CardPeachTint.copy(alpha = 0.72f),
                    0.86f to CardPeachTint.copy(alpha = 0.12f),
                    1.0f to Color.Transparent,
                  ),
                startX = 0f,
                endX = w,
              ),
            topLeft = Offset(0f, splitY),
            size = Size(w, h * 0.22f),
          )
          // Soft bottom fade back into crisp ivory near woven bottom ribbon
          drawRect(
            brush =
              Brush.verticalGradient(
                colorStops =
                  arrayOf(
                    0.0f to Color.Transparent,
                    0.60f to Color(0xFFF9F7EE).copy(alpha = 0.75f),
                    1.0f to CardIvoryHeader.copy(alpha = 0.92f),
                  ),
                startY = h * 0.86f,
                endY = h,
              ),
            topLeft = Offset(0f, h * 0.86f),
            size = Size(w, h * 0.14f),
          )

          // Layer A: 82 In-phase continuous horizontal sine waves (zoomable hairline guilloche)
          val rowCount = 82
          val stepY = h / rowCount.toFloat()
          val waveCycles = 17.5f
          val samples = 112
          val waveAmp = h * 0.0066f
          val waveStroke = h * 0.0019f
          val path = Path()

          for (row in 0..rowCount) {
            val baseY = row * stepY
            path.reset()
            for (step in 0..samples) {
              val t = step / samples.toFloat()
              val px = t * w
              val py = baseY + sin(t * waveCycles * 2f * PI.toFloat()) * waveAmp
              if (step == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            val lineColor =
              when {
                baseY < h * 0.228f -> CardWaveHeaderGray.copy(alpha = 0.62f)
                baseY < h * 0.435f -> CardWavePeachRose.copy(alpha = 0.56f)
                baseY < h * 0.900f -> CardWaveGoldOlive.copy(alpha = 0.60f)
                else -> CardWaveHeaderGray.copy(alpha = 0.54f)
              }
            drawPath(path = path, color = lineColor, style = Stroke(width = waveStroke))
          }

          // Layer B: Woven crisscross security ribbon at header split AND bottom border
          fun drawWovenRibbon(centerY: Float, halfHeight: Float, ribbonColor: Color) {
            val strandCount = 8
            val ribbonCycles = 6.2f
            val ribbonStroke = h * 0.0017f
            for (i in 0 until strandCount) {
              val phase = (i.toFloat() / strandCount) * PI.toFloat()
              // Forward strand
              path.reset()
              for (step in 0..samples) {
                val t = step / samples.toFloat()
                val px = t * w
                val py = centerY + sin(t * ribbonCycles * 2f * PI.toFloat() + phase) * halfHeight
                if (step == 0) path.moveTo(px, py) else path.lineTo(px, py)
              }
              drawPath(path = path, color = ribbonColor, style = Stroke(width = ribbonStroke))
              // Counter-phase strand creating authentic diamond weave
              path.reset()
              for (step in 0..samples) {
                val t = step / samples.toFloat()
                val px = t * w
                val py = centerY - sin(t * ribbonCycles * 2f * PI.toFloat() + phase * 1.15f) * halfHeight
                if (step == 0) path.moveTo(px, py) else path.lineTo(px, py)
              }
              drawPath(path = path, color = ribbonColor, style = Stroke(width = ribbonStroke))
            }
          }

          drawWovenRibbon(
            centerY = h * 0.238f,
            halfHeight = h * 0.028f,
            ribbonColor = CardRibbonTaupe.copy(alpha = 0.46f),
          )
          drawWovenRibbon(
            centerY = h * 0.948f,
            halfHeight = h * 0.050f,
            ribbonColor = CardRibbonTaupe.copy(alpha = 0.44f),
          )
        }

        // 2. Giant Centered Faint Ministry of Interior Seal Watermark behind data fields
        Image(
          painter = painterResource(id = R.drawable.resident_card_moi_crest),
          contentDescription = null,
          contentScale = ContentScale.Fit,
          colorFilter = ColorFilter.tint(CardWatermarkGold),
          alpha = 0.25f,
          modifier =
            Modifier.offset(x = cardW * 0.422f, y = cardH * 0.392f)
              .size(cardH * 0.595f),
        )

        // 3. Top-Left Header: Authentic "هوية مقيم" calligraphy + "رقم النسخة ١" centered above photo column
        Column(
          modifier =
            Modifier.offset(x = cardW * 0.095f, y = cardH * 0.062f)
              .width(cardW * 0.268f),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Image(
            painter = painterResource(id = R.drawable.resident_card_title_iqama),
            contentDescription = "هوية مقيم",
            contentScale = ContentScale.Fit,
            modifier = Modifier.width(cardW * 0.214f).height(cardH * 0.076f),
          )
          Spacer(modifier = Modifier.height(cardH * 0.010f))
          Text(
            text = "رقم النسخة ${toArabicIndicDigits(copyNumber)}",
            style =
              MaterialTheme.typography.labelMedium.copy(
                fontFamily = CairoFontFamily,
                fontSize = (11.2f * s).sp,
                lineHeight = (14f * s).sp,
                fontWeight = FontWeight.Medium,
                textDirection = TextDirection.Rtl,
              ),
            color = CardHeaderGold,
            textAlign = TextAlign.Center,
            maxLines = 1,
          )
        }

        // 4. Top-Right Header: Authentic "المملكة العربية السعودية / وزارة الداخلية" + Two-Tone Crest
        Image(
          painter = painterResource(id = R.drawable.resident_card_moi_header),
          contentDescription = "المملكة العربية السعودية - وزارة الداخلية",
          contentScale = ContentScale.Fit,
          alignment = Alignment.CenterEnd,
          modifier =
            Modifier.offset(x = cardW * 0.606f, y = cardH * 0.024f)
              .size(width = cardW * 0.368f, height = cardH * 0.200f),
        )

        // 5. Left Column: Portrait Photo
        Box(
          modifier =
            Modifier.offset(x = cardW * 0.100f, y = cardH * 0.275f)
              .size(width = cardW * 0.1785f, height = cardH * 0.466f)
              .clip(RoundedCornerShape((1.5f * s).dp))
              .background(Color(0xFFE4E6E3)),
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
              modifier = Modifier.size((42f * s).dp),
            )
          }
        }

        // 6. Left Column: White Rounded QR + 4-Line Notice Box
        Box(
          modifier =
            Modifier.offset(x = cardW * 0.075f, y = cardH * 0.761f)
              .size(width = cardW * 0.235f, height = cardH * 0.133f)
              .clip(RoundedCornerShape((7f * s).dp))
              .background(Color.White)
              .then(if (onQrClick != null) Modifier.clickable(onClick = onQrClick) else Modifier)
              .padding(horizontal = (4f * s).dp, vertical = (2.5f * s).dp),
          contentAlignment = Alignment.Center,
        ) {
          Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(cardH * 0.108f)
                  .background(Color.White)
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
              // Centered white square with green Absher mark matching reference card
              Box(
                modifier =
                  Modifier.size(width = cardH * 0.032f, height = cardH * 0.036f)
                    .background(Color.White)
                    .padding((1f * s).dp),
                contentAlignment = Alignment.Center,
              ) {
                AbsherCenterEmblem(modifier = Modifier.fillMaxSize())
              }
            }

            Spacer(modifier = Modifier.width((3f * s).dp))

            Text(
              text = "يجب التحقق\nمن الرمز السريع\nقبل اعتماد\nالتعامل مع الهوية",
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontFamily = CairoFontFamily,
                  fontSize = (5.2f * s).sp,
                  lineHeight = (6.3f * s).sp,
                  fontWeight = FontWeight.Bold,
                  textDirection = TextDirection.Rtl,
                  platformStyle = PlatformTextStyle(includeFontPadding = false),
                ),
              color = CardInkPrimary,
              textAlign = TextAlign.Center,
              modifier = Modifier.weight(1f),
            )
          }
        }

        // 7. Left Column: White Code-128 Barcode Box
        Box(
          modifier =
            Modifier.offset(x = cardW * 0.084f, y = cardH * 0.910f)
              .size(width = cardW * 0.219f, height = cardH * 0.072f)
              .clip(RoundedCornerShape((1.5f * s).dp))
              .background(Color.White)
              .padding(horizontal = (5f * s).dp, vertical = (2.5f * s).dp),
          contentAlignment = Alignment.Center,
        ) {
          if (barcodeBitmap != null) {
            Image(
              bitmap = barcodeBitmap,
              contentDescription = "Dynamic resident barcode",
              contentScale = ContentScale.FillBounds,
              modifier = Modifier.fillMaxSize().testTag("card_dynamic_barcode"),
            )
          }
        }

        // 8. Right Column: Arabic Name, English Name & Exact Aligned Metadata Rows
        Column(
          modifier =
            Modifier.offset(x = cardW * 0.335f, y = cardH * 0.268f)
              .width(cardW * 0.611f),
          horizontalAlignment = Alignment.End,
        ) {
          Text(
            text = arabicName,
            style =
              MaterialTheme.typography.titleMedium.copy(
                fontFamily = CairoFontFamily,
                fontSize = (13.4f * s).sp,
                lineHeight = (16.5f * s).sp,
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
                fontSize = (8.3f * s).sp,
                lineHeight = (10.2f * s).sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = (0.12f * s).sp,
              ),
            color = CardInkSecondary,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )

          Spacer(modifier = Modifier.height(cardH * 0.036f))

          val rowPitch = cardH * 0.062f

          // Top 2-column 3-row metadata block
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy((4f * s).dp),
          ) {
            Column(modifier = Modifier.weight(1.0f), horizontalAlignment = Alignment.End) {
              ArabicFieldLine(
                label = "تاريخ الانتهاء:",
                value = formatCardDateArabic(validThru),
                rowHeight = rowPitch,
                scale = s,
              )
              ArabicFieldLine(
                label = "مكان الميلاد:",
                value = birthPlace,
                rowHeight = rowPitch,
                scale = s,
              )
              ArabicFieldLine(
                label = "الديانة:",
                value = religion,
                rowHeight = rowPitch,
                scale = s,
              )
            }
            Column(modifier = Modifier.weight(1.12f), horizontalAlignment = Alignment.End) {
              ArabicFieldLine(
                label = "رقم الهوية:",
                value = toArabicIndicDigits(idNumber),
                rowHeight = rowPitch,
                scale = s,
              )
              ArabicFieldLine(
                label = "تاريخ الميلاد:",
                value = formatCardDateArabic(birthDate),
                rowHeight = rowPitch,
                scale = s,
              )
              ArabicFieldLine(
                label = "الجنسية:",
                value = nationality,
                rowHeight = rowPitch,
                scale = s,
              )
            }
          }

          // Lower single-column 5-row metadata block (identical vertical pitch)
          ArabicFieldLine(
            label = "المهنة:",
            value = occupation,
            rowHeight = rowPitch,
            scale = s,
          )
          ArabicFieldLine(
            label = "هوية صاحب العمل:",
            value = toArabicIndicDigits(employerId),
            rowHeight = rowPitch,
            scale = s,
          )
          ArabicFieldLine(
            label = "مكان الإصدار:",
            value = issuePlace,
            rowHeight = rowPitch,
            scale = s,
          )
          ArabicFieldLine(
            label = "مكان العمل:",
            value = workLocation,
            rowHeight = rowPitch,
            scale = s,
          )
          ArabicFieldLine(
            label = "اسم صاحب العمل:",
            value = employerName,
            rowHeight = rowPitch,
            scale = s,
          )

          if (!isActive) {
            Spacer(modifier = Modifier.height((2f * s).dp))
            Text(
              text = "الحالة: موقوفة",
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontFamily = CairoFontFamily,
                  fontSize = (8.2f * s).sp,
                  fontWeight = FontWeight.Bold,
                ),
              color = Color(0xFFB3261E),
            )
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
        .border(1.dp, CardBorderEdge, cardShape)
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
          color = CardLabelTaupe,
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
      val aspect = 958f / 603f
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
private fun ArabicFieldLine(
  label: String,
  value: String,
  rowHeight: Dp,
  scale: Float = 1f,
) {
  Row(
    modifier = Modifier.fillMaxWidth().height(rowHeight),
    horizontalArrangement = Arrangement.End,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = value,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontFamily = CairoFontFamily,
          fontSize = (8.5f * scale).sp,
          lineHeight = (10.5f * scale).sp,
          fontWeight = FontWeight.Bold,
          textDirection = TextDirection.Rtl,
          platformStyle = PlatformTextStyle(includeFontPadding = false),
        ),
      color = CardInkPrimary,
      textAlign = TextAlign.End,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f, fill = false),
    )
    Spacer(modifier = Modifier.width((4.5f * scale).dp))
    Text(
      text = label,
      style =
        MaterialTheme.typography.labelSmall.copy(
          fontFamily = CairoFontFamily,
          fontSize = (8.1f * scale).sp,
          lineHeight = (10.5f * scale).sp,
          fontWeight = FontWeight.Medium,
          textDirection = TextDirection.Rtl,
          platformStyle = PlatformTextStyle(includeFontPadding = false),
        ),
      color = CardLabelTaupe,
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
