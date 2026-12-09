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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.PortalEmeraldBrand

@Composable
fun AbsherCalligraphyMark(
  color: Color = Color.White,
  width: Dp = 44.dp,
  height: Dp = 54.dp,
  modifier: Modifier = Modifier,
) {
  Canvas(modifier = modifier.size(width = width, height = height)) {
    val w = size.width
    val h = size.height
    val barWidth = w * 0.125f
    val radius = CornerRadius(barWidth / 2f, barWidth / 2f)
    val gap = (w - barWidth * 5f) / 4f

    // Left vertical bar
    val x0 = 0f
    drawRoundRect(
      color = color,
      topLeft = Offset(x0, h * 0.32f),
      size = Size(barWidth, h * 0.68f),
      cornerRadius = radius,
    )

    // Second bar (curved bottom hook feeling)
    val x1 = x0 + barWidth + gap
    drawRoundRect(
      color = color,
      topLeft = Offset(x1, h * 0.13f),
      size = Size(barWidth, h * 0.72f),
      cornerRadius = radius,
    )

    // Center bar
    val x2 = x1 + barWidth + gap
    drawRoundRect(
      color = color,
      topLeft = Offset(x2, h * 0.22f),
      size = Size(barWidth, h * 0.68f),
      cornerRadius = radius,
    )

    // Fourth bar + bottom dot
    val x3 = x2 + barWidth + gap
    drawRoundRect(
      color = color,
      topLeft = Offset(x3, h * 0.13f),
      size = Size(barWidth, h * 0.66f),
      cornerRadius = radius,
    )
    drawCircle(
      color = color,
      radius = barWidth * 0.52f,
      center = Offset(x3 + barWidth / 2f, h * 0.91f),
    )

    // Rightmost bar + top dot (أ)
    val x4 = x3 + barWidth + gap
    drawCircle(
      color = color,
      radius = barWidth * 0.52f,
      center = Offset(x4 + barWidth / 2f, h * 0.08f),
    )
    drawRoundRect(
      color = color,
      topLeft = Offset(x4, h * 0.20f),
      size = Size(barWidth, h * 0.56f),
      cornerRadius = radius,
    )
  }
}

@Composable
fun SaudiInteriorCrest(
  color: Color = Color.White,
  sizeDp: Dp = 54.dp,
  modifier: Modifier = Modifier,
) {
  Canvas(modifier = modifier.size(sizeDp)) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val outerRadius = size.minDimension * 0.46f
    val innerRadius = size.minDimension * 0.36f

    drawCircle(
      color = color,
      radius = outerRadius,
      center = Offset(cx, cy),
      style = Stroke(width = (sizeDp.value * 0.036f).dp.toPx()),
    )
    drawCircle(
      color = color.copy(alpha = 0.88f),
      radius = innerRadius,
      center = Offset(cx, cy),
      style = Stroke(width = (sizeDp.value * 0.02f).dp.toPx()),
    )

    // Side laurel branches
    drawArc(
      color = color,
      startAngle = 126f,
      sweepAngle = 78f,
      useCenter = false,
      topLeft = Offset(cx - outerRadius * 0.88f, cy - outerRadius * 0.88f),
      size = Size(outerRadius * 1.76f, outerRadius * 1.76f),
      style = Stroke(width = (sizeDp.value * 0.03f).dp.toPx(), cap = StrokeCap.Round),
    )
    drawArc(
      color = color,
      startAngle = -24f,
      sweepAngle = 78f,
      useCenter = false,
      topLeft = Offset(cx - outerRadius * 0.88f, cy - outerRadius * 0.88f),
      size = Size(outerRadius * 1.76f, outerRadius * 1.76f),
      style = Stroke(width = (sizeDp.value * 0.03f).dp.toPx(), cap = StrokeCap.Round),
    )

    // Crossed swords & palm tree motif
    val sw = (sizeDp.value * 0.032f).dp.toPx()
    drawLine(
      color = color,
      start = Offset(cx - innerRadius * 0.52f, cy + innerRadius * 0.44f),
      end = Offset(cx + innerRadius * 0.52f, cy - innerRadius * 0.28f),
      strokeWidth = sw,
      cap = StrokeCap.Round,
    )
    drawLine(
      color = color,
      start = Offset(cx + innerRadius * 0.52f, cy + innerRadius * 0.44f),
      end = Offset(cx - innerRadius * 0.52f, cy - innerRadius * 0.28f),
      strokeWidth = sw,
      cap = StrokeCap.Round,
    )
    val palmTrunk =
      Path().apply {
        moveTo(cx, cy - innerRadius * 0.52f)
        lineTo(cx, cy + innerRadius * 0.16f)
      }
    drawPath(palmTrunk, color = color, style = Stroke(width = sw, cap = StrokeCap.Round))
    drawArc(
      color = color,
      startAngle = 210f,
      sweepAngle = 120f,
      useCenter = false,
      topLeft = Offset(cx - innerRadius * 0.34f, cy - innerRadius * 0.56f),
      size = Size(innerRadius * 0.68f, innerRadius * 0.38f),
      style = Stroke(width = sw, cap = StrokeCap.Round),
    )
  }
}

@Composable
fun HrPortalBrandLogo(
  modifier: Modifier = Modifier,
  tintColor: Color = PortalEmeraldBrand,
  compact: Boolean = false,
  showCrest: Boolean = true,
) {
  val logoDescription = stringResource(R.string.cd_brand_logo)
  val markWidth = if (compact) 28.dp else 46.dp
  val markHeight = if (compact) 34.dp else 56.dp
  val crestSize = if (compact) 34.dp else 56.dp
  val spacing = if (compact) 10.dp else 16.dp

  Row(
    modifier = modifier.semantics { contentDescription = logoDescription },
    horizontalArrangement = Arrangement.spacedBy(spacing),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    AbsherCalligraphyMark(color = tintColor, width = markWidth, height = markHeight)
    if (showCrest) {
      SaudiInteriorCrest(color = tintColor, sizeDp = crestSize)
    }
  }
}
