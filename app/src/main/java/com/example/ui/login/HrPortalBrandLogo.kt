package com.example.ui.login

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.PortalEmeraldBrand

@Composable
fun HrPortalBrandLogo(modifier: Modifier = Modifier) {
  val logoDescription = stringResource(R.string.cd_brand_logo)
  val brandColor = PortalEmeraldBrand

  Row(
    modifier = modifier.semantics { contentDescription = logoDescription },
    horizontalArrangement = Arrangement.spacedBy(18.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    // Left geometric rounded-bar mark echoing the reference visual identity
    Canvas(modifier = Modifier.size(width = 46.dp, height = 56.dp)) {
      val w = size.width
      val h = size.height
      val barWidth = w * 0.12f
      val radius = CornerRadius(barWidth / 2f, barWidth / 2f)
      val gap = (w - barWidth * 5f) / 4f

      // Bar 1 (leftmost) + top accent dot
      val x0 = 0f
      drawRoundRect(
        color = brandColor,
        topLeft = Offset(x0, h * 0.34f),
        size = Size(barWidth, h * 0.66f),
        cornerRadius = radius,
      )

      // Bar 2
      val x1 = x0 + barWidth + gap
      drawRoundRect(
        color = brandColor,
        topLeft = Offset(x1, h * 0.14f),
        size = Size(barWidth, h * 0.72f),
        cornerRadius = radius,
      )

      // Bar 3 (center)
      val x2 = x1 + barWidth + gap
      drawRoundRect(
        color = brandColor,
        topLeft = Offset(x2, h * 0.24f),
        size = Size(barWidth, h * 0.66f),
        cornerRadius = radius,
      )

      // Bar 4 + lower dot
      val x3 = x2 + barWidth + gap
      drawRoundRect(
        color = brandColor,
        topLeft = Offset(x3, h * 0.14f),
        size = Size(barWidth, h * 0.66f),
        cornerRadius = radius,
      )
      drawCircle(
        color = brandColor,
        radius = barWidth * 0.52f,
        center = Offset(x3 + barWidth / 2f, h * 0.91f),
      )

      // Bar 5 + top dot
      val x4 = x3 + barWidth + gap
      drawCircle(
        color = brandColor,
        radius = barWidth * 0.52f,
        center = Offset(x4 + barWidth / 2f, h * 0.08f),
      )
      drawRoundRect(
        color = brandColor,
        topLeft = Offset(x4, h * 0.20f),
        size = Size(barWidth, h * 0.56f),
        cornerRadius = radius,
      )
    }

    // Right circular corporate HR Portal crest emblem
    Canvas(modifier = Modifier.size(56.dp)) {
      val cx = size.width / 2f
      val cy = size.height / 2f
      val outerRadius = size.minDimension * 0.46f
      val innerRadius = size.minDimension * 0.35f

      // Outer & inner seal rings
      drawCircle(
        color = brandColor,
        radius = outerRadius,
        center = Offset(cx, cy),
        style = Stroke(width = 2.2.dp.toPx()),
      )
      drawCircle(
        color = brandColor.copy(alpha = 0.85f),
        radius = innerRadius,
        center = Offset(cx, cy),
        style = Stroke(width = 1.2.dp.toPx()),
      )

      // Subtle laurel side arcs inside the crest
      drawArc(
        color = brandColor,
        startAngle = 128f,
        sweepAngle = 74f,
        useCenter = false,
        topLeft = Offset(cx - outerRadius * 0.88f, cy - outerRadius * 0.88f),
        size = Size(outerRadius * 1.76f, outerRadius * 1.76f),
        style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round),
      )
      drawArc(
        color = brandColor,
        startAngle = -22f,
        sweepAngle = 74f,
        useCenter = false,
        topLeft = Offset(cx - outerRadius * 0.88f, cy - outerRadius * 0.88f),
        size = Size(outerRadius * 1.76f, outerRadius * 1.76f),
        style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round),
      )

      // Stylized people / workforce silhouette inside the crest
      val headRadius = size.minDimension * 0.065f
      drawCircle(
        color = brandColor,
        radius = headRadius,
        center = Offset(cx, cy - size.minDimension * 0.11f),
      )
      drawArc(
        color = brandColor,
        startAngle = 195f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(cx - size.minDimension * 0.15f, cy - size.minDimension * 0.01f),
        size = Size(size.minDimension * 0.30f, size.minDimension * 0.24f),
        style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round),
      )

      // Side workforce dots
      drawCircle(
        color = brandColor,
        radius = headRadius * 0.72f,
        center = Offset(cx - size.minDimension * 0.16f, cy - size.minDimension * 0.03f),
      )
      drawCircle(
        color = brandColor,
        radius = headRadius * 0.72f,
        center = Offset(cx + size.minDimension * 0.16f, cy - size.minDimension * 0.03f),
      )
    }
  }
}
