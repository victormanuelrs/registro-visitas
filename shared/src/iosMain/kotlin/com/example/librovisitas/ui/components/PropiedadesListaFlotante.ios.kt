package com.example.librovisitas.ui.components

import androidx.compose.ui.window.PopupProperties

actual fun propiedadesListaFlotante(): PopupProperties = PopupProperties(
    focusable = false,
    dismissOnBackPress = false,
    dismissOnClickOutside = false
)