package com.example

import com.example.data.local.EmployeeEntity
import com.example.ui.landing.QrBarcodeGenerator
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import org.junit.Assert.*
import org.junit.Test

/**
 * Local unit tests for portal utilities and dynamic QR/barcode payloads.
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun qrPayloadContainsUserDataAndRotatesEveryStep() {
    val emp =
      EmployeeEntity(
        employeeId = "2566794042",
        fullName = "ILYAS HUSAN PERVIZ",
        passwordHash = "hash",
        department = "Transport",
        jobTitle = "سائق حافلة",
        cardNumber = "ID-2566794042",
        cardValidity = "2027/01/17",
        issueDate = "13/02/2024",
        workPermitExpiry = "2027/01/17",
        insuranceClass = "Class A",
        leaveBalanceDays = 15,
        phoneNumber = "0500000000",
        email = "ilyas@example.com",
        arabicName = "الياس حسن برويز",
        passportNumber = "PK998877",
        borderNumber = "3045998877",
      )

    val payloadStep1 = QrBarcodeGenerator.buildResidentQrPayload(emp, "2566794042", 100L)
    val payloadStep2 = QrBarcodeGenerator.buildResidentQrPayload(emp, "2566794042", 101L)

    assertTrue(payloadStep1.contains("2566794042"))
    assertTrue(payloadStep1.contains("ILYAS HUSAN PERVIZ"))
    assertTrue(payloadStep1.contains("الياس حسن برويز"))
    assertTrue(payloadStep1.contains("Issuing Date: 13/02/2024"))
    assertTrue(payloadStep1.contains("Expiry: 2027/01/17"))
    assertTrue(payloadStep1.contains("Passport: PK998877"))
    assertTrue(payloadStep1.contains("Border No: 3045998877"))
    assertNotEquals(payloadStep1, payloadStep2)

    val bar1 = QrBarcodeGenerator.buildResidentBarcodePayload("2566794042", 100L)
    val bar2 = QrBarcodeGenerator.buildResidentBarcodePayload("2566794042", 101L)
    assertNotEquals(bar1, bar2)

    val matrix =
      QRCodeWriter().encode(
        payloadStep1,
        BarcodeFormat.QR_CODE,
        256,
        256,
        mapOf(EncodeHintType.CHARACTER_SET to "UTF-8"),
      )
    assertEquals(256, matrix.width)
  }
}
