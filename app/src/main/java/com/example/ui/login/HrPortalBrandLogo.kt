package com.example.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun AbsherCalligraphyMark(
  color: Color = Color.White,
  width: Dp = 44.dp,
  height: Dp = 54.dp,
  modifier: Modifier = Modifier,
) {
  Image(
    painter = painterResource(id = R.drawable.absher_mark_logo),
    contentDescription = null,
    contentScale = ContentScale.Fit,
    colorFilter = ColorFilter.tint(color),
    modifier = modifier.size(width = width, height = height),
  )
}

@Composable
fun HrPortalBrandLogo(
  modifier: Modifier = Modifier,
  tintColor: Color? = null,
  compact: Boolean = false,
  showCrest: Boolean = true,
) {
  val logoDescription = stringResource(R.string.cd_brand_logo)
  val logoHeight = if (compact) 34.dp else 56.dp

  if (showCrest) {
    Image(
      painter = painterResource(id = R.drawable.absher_brand_logo),
      contentDescription = logoDescription,
      contentScale = ContentScale.Fit,
      colorFilter = tintColor?.let { ColorFilter.tint(it) },
      modifier = modifier.height(logoHeight).aspectRatio(826f / 403f),
    )
  } else {
    Image(
      painter = painterResource(id = R.drawable.absher_mark_logo),
      contentDescription = logoDescription,
      contentScale = ContentScale.Fit,
      colorFilter = tintColor?.let { ColorFilter.tint(it) },
      modifier = modifier.height(logoHeight).aspectRatio(277f / 403f),
    )
  }
}

