package com.example.ui.landing

import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.example.data.local.EmployeeEntity
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.MultiFormatWriter
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import kotlin.math.abs

object QrBarcodeGenerator {

  fun buildResidentQrPayload(
    employee: EmployeeEntity?,
    fallbackEmployeeId: String,
    rotationStep: Long,
  ): String {
    val idNumber = employee?.employeeId?.ifBlank { fallbackEmployeeId } ?: fallbackEmployeeId
    val fullName = employee?.fullName?.ifBlank { "RESIDENT USER" } ?: fallbackEmployeeId
    val arabicName = employee?.arabicName?.ifBlank { fullName } ?: fullName
    val copyNumber = employee?.copyNumber?.ifBlank { "1" } ?: "1"
    val issueDate = employee?.issueDate?.ifBlank { "13/02/2024" } ?: "13/02/2024"
    val expiryDate = employee?.cardValidity?.ifBlank { "2027/01/17" } ?: "2027/01/17"
    val dob = employee?.birthDate?.ifBlank { "2003/08/02" } ?: "2003/08/02"
    val birthPlace = employee?.birthPlace?.ifBlank { "باكستان" } ?: "باكستان"
    val nationality = employee?.nationality?.ifBlank { "باكستان" } ?: "باكستان"
    val religion = employee?.religion?.ifBlank { "الإسلام" } ?: "الإسلام"
    val occupation = employee?.jobTitle?.ifBlank { "عامل إنشاءات" } ?: "عامل إنشاءات"
    val employerId = employee?.employerId?.ifBlank { "7052420382" } ?: "7052420382"
    val employerName =
      employee?.employerName?.ifBlank { "شركة حنين سعد الفطيحي للمقاولات العامة" }
        ?: "شركة حنين سعد الفطيحي للمقاولات العامة"
    val issuePlace = employee?.issuePlace?.ifBlank { "البوابة الإلكترونية" } ?: "البوابة الإلكترونية"
    val workLocation = employee?.workLocation?.ifBlank { "جدة" } ?: "جدة"
    val status = if (employee?.isActive != false) "Active" else "Inactive"
    val token = computeDynamicToken(idNumber, rotationStep)

    return buildString {
      appendLine("ABSHER RESIDENT ID (هوية مقيم)")
      appendLine("ID: $idNumber | Version: $copyNumber")
      appendLine("Name: ${fullName.uppercase()}")
      appendLine("Arabic Name: $arabicName")
      appendLine("Issuing Date: $issueDate | Expiry: $expiryDate")
      appendLine("DOB: $dob | Birth Place: $birthPlace")
      appendLine("Nationality: $nationality | Religion: $religion")
      appendLine("Occupation: $occupation")
      appendLine("Employer ID: $employerId | Employer: $employerName")
      appendLine("Issue Place: $issuePlace | Work Area: $workLocation")
      if (!employee?.passportNumber.isNullOrBlank()) {
        appendLine("Passport: ${employee.passportNumber}")
      }
      if (!employee?.borderNumber.isNullOrBlank()) {
        appendLine("Border No: ${employee.borderNumber}")
      }
      append("Status: $status | Ref: $token")
    }
  }

  fun buildResidentBarcodePayload(idNumber: String, rotationStep: Long): String {
    val cleanId = idNumber.filter { it.isLetterOrDigit() }.ifBlank { "2603937588" }
    val token = computeDynamicToken(cleanId, rotationStep)
    return "$cleanId-$token"
  }

  fun computeDynamicToken(idNumber: String, rotationStep: Long): String {
    val rawHash = abs((idNumber.hashCode().toLong() * 31L) xor (rotationStep * 2654435761L))
    return (100000L + (rawHash % 900000L)).toString()
  }

  fun generateQrBitmap(
    content: String,
    sizePx: Int = 512,
    errorLevel: ErrorCorrectionLevel = ErrorCorrectionLevel.H,
  ): ImageBitmap? {
    return runCatching {
      val hints =
        mapOf(
          EncodeHintType.CHARACTER_SET to "UTF-8",
          EncodeHintType.MARGIN to 1,
          EncodeHintType.ERROR_CORRECTION to errorLevel,
        )
      val matrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
      val width = matrix.width
      val height = matrix.height
      val pixels = IntArray(width * height)
      val dark = 0xFF111613.toInt()
      val light = 0xFFFFFFFF.toInt()
      for (y in 0 until height) {
        val offset = y * width
        for (x in 0 until width) {
          pixels[offset + x] = if (matrix.get(x, y)) dark else light
        }
      }
      Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888).apply {
        setPixels(pixels, 0, width, 0, 0, width, height)
      }.asImageBitmap()
    }.getOrNull()
  }

  fun generateCode128Bitmap(
    content: String,
    widthPx: Int = 420,
    heightPx: Int = 64,
  ): ImageBitmap? {
    return runCatching {
      val hints = mapOf(EncodeHintType.MARGIN to 2)
      val matrix = MultiFormatWriter().encode(content, BarcodeFormat.CODE_128, widthPx, heightPx, hints)
      val width = matrix.width
      val height = matrix.height
      val pixels = IntArray(width * height)
      val dark = 0xFF1A1E1B.toInt()
      val transparent = 0x00000000
      for (y in 0 until height) {
        val offset = y * width
        for (x in 0 until width) {
          pixels[offset + x] = if (matrix.get(x, y)) dark else transparent
        }
      }
      Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888).apply {
        setPixels(pixels, 0, width, 0, 0, width, height)
      }.asImageBitmap()
    }.getOrNull()
  }
}
