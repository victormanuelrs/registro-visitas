package com.example.librovisitas.ui.components

import android.view.WindowManager
import androidx.compose.ui.window.PopupProperties

actual fun propiedadesListaFlotante(): PopupProperties = PopupProperties(
    flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM,
    dismissOnBackPress = false,
    dismissOnClickOutside = false
)