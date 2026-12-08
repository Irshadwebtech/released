package com.example.ui.login

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.R

object LocalOtpNotifier {
  private const val CHANNEL_ID = "absher_local_otp_channel"
  private const val NOTIFICATION_ID = 4102

  fun showLocalOtpNotification(context: Context, employeeId: String, otpCode: String) {
    if (
      Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
          PackageManager.PERMISSION_GRANTED
    ) {
      return
    }

    ensureChannel(context)

    val notification =
      NotificationCompat.Builder(context, CHANNEL_ID)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setContentTitle(context.getString(R.string.app_name) + " Verification Code")
        .setContentText("Your local OTP for ID $employeeId is $otpCode (valid 60s).")
        .setStyle(
          NotificationCompat.BigTextStyle()
            .bigText(
              "Your Absher local OTP verification code for ID $employeeId is $otpCode. It expires in 60 seconds."
            )
        )
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setAutoCancel(true)
        .build()

    runCatching { NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification) }
  }

  private fun ensureChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        ?: return
      if (manager.getNotificationChannel(CHANNEL_ID) == null) {
        val channel =
          NotificationChannel(
            CHANNEL_ID,
            "Local OTP Verification",
            NotificationManager.IMPORTANCE_HIGH,
          ).apply {
            description = "Delivers local one-time verification codes during login."
          }
        manager.createNotificationChannel(channel)
      }
    }
  }
}
