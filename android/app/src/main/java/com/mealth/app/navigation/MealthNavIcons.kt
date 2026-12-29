package com.mealth.app.navigation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Explicit 24dp vector icons for Mealth's four primary navigation tabs.
 * Avoids adding the large material-icons-extended dependency for four icons.
 */
object MealthNavIcons {
    fun iconFor(tab: MealthTab, selected: Boolean): ImageVector = when (tab) {
        MealthTab.HOME -> if (selected) HomeFilled else HomeOutlined
        MealthTab.VAULT -> if (selected) VaultFilled else VaultOutlined
        MealthTab.ASK -> if (selected) AskFilled else AskOutlined
        MealthTab.CARE -> if (selected) CareFilled else CareOutlined
    }

    private val HomeFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "HomeFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10f, 20f)
                verticalLineTo(14f)
                horizontalLineTo(14f)
                verticalLineTo(20f)
                horizontalLineTo(19f)
                verticalLineTo(12f)
                horizontalLineTo(22f)
                lineTo(12f, 3f)
                lineTo(2f, 12f)
                horizontalLineTo(5f)
                verticalLineTo(20f)
                close()
            }
        }.build()
    }

    private val HomeOutlined: ImageVector by lazy {
        ImageVector.Builder(
            name = "HomeOutlined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 10.5f)
                lineTo(12f, 3f)
                lineTo(21f, 10.5f)
                verticalLineTo(20f)
                horizontalLineTo(14.5f)
                verticalLineTo(14f)
                horizontalLineTo(9.5f)
                verticalLineTo(20f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
    }

    private val VaultFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "VaultFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10f, 4f)
                horizontalLineTo(4f)
                curveTo(2.9f, 4f, 2f, 4.9f, 2f, 6f)
                verticalLineTo(18f)
                curveTo(2f, 19.1f, 2.9f, 20f, 4f, 20f)
                horizontalLineTo(20f)
                curveTo(21.1f, 20f, 22f, 19.1f, 22f, 18f)
                verticalLineTo(8f)
                curveTo(22f, 6.9f, 21.1f, 6f, 20f, 6f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
    }

    private val VaultOutlined: ImageVector by lazy {
        ImageVector.Builder(
            name = "VaultOutlined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 6f)
                curveTo(3f, 4.9f, 3.9f, 4f, 5f, 4f)
                horizontalLineTo(10f)
                lineTo(12f, 6f)
                horizontalLineTo(19f)
                curveTo(20.1f, 6f, 21f, 6.9f, 21f, 8f)
                verticalLineTo(18f)
                curveTo(21f, 19.1f, 20.1f, 20f, 19f, 20f)
                horizontalLineTo(5f)
                curveTo(3.9f, 20f, 3f, 19.1f, 3f, 18f)
                close()
            }
        }.build()
    }

    private val AskFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "AskFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2f)
                lineTo(14.5f, 9.5f)
                lineTo(22f, 12f)
                lineTo(14.5f, 14.5f)
                lineTo(12f, 22f)
                lineTo(9.5f, 14.5f)
                lineTo(2f, 12f)
                lineTo(9.5f, 9.5f)
                close()
            }
        }.build()
    }

    private val AskOutlined: ImageVector by lazy {
        ImageVector.Builder(
            name = "AskOutlined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2.5f)
                lineTo(14.3f, 9.7f)
                lineTo(21.5f, 12f)
                lineTo(14.3f, 14.3f)
                lineTo(12f, 21.5f)
                lineTo(9.7f, 14.3f)
                lineTo(2.5f, 12f)
                lineTo(9.7f, 9.7f)
                close()
            }
        }.build()
    }

    private val CareFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "CareFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 21.35f)
                lineTo(10.55f, 20.03f)
                curveTo(5.4f, 15.36f, 2f, 12.28f, 2f, 8.5f)
                curveTo(2f, 5.42f, 4.42f, 3f, 7.5f, 3f)
                curveTo(9.24f, 3f, 10.91f, 3.81f, 12f, 5.09f)
                curveTo(13.09f, 3.81f, 14.76f, 3f, 16.5f, 3f)
                curveTo(19.58f, 3f, 22f, 5.42f, 22f, 8.5f)
                curveTo(22f, 12.28f, 18.6f, 15.36f, 13.45f, 20.04f)
                close()
            }
        }.build()
    }

    private val CareOutlined: ImageVector by lazy {
        ImageVector.Builder(
            name = "CareOutlined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 20.5f)
                lineTo(10.55f, 19.18f)
                curveTo(5.4f, 14.51f, 2.5f, 11.8f, 2.5f, 8.5f)
                curveTo(2.5f, 5.8f, 4.6f, 3.7f, 7.3f, 3.7f)
                curveTo(9.0f, 3.7f, 10.7f, 4.6f, 12f, 6.0f)
                curveTo(13.3f, 4.6f, 15.0f, 3.7f, 16.7f, 3.7f)
                curveTo(19.4f, 3.7f, 21.5f, 5.8f, 21.5f, 8.5f)
                curveTo(21.5f, 11.8f, 18.6f, 14.51f, 13.45f, 19.19f)
                close()
            }
        }.build()
    }
}
