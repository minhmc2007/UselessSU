package com.minhmc2077.uselesssu.ui.component.uninstalldialog

import androidx.compose.runtime.Composable
import com.minhmc2077.uselesssu.ui.LocalUiMode
import com.minhmc2077.uselesssu.ui.UiMode

@Composable
fun UninstallDialog(
    show: Boolean,
    onDismissRequest: () -> Unit
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> UninstallDialogMiuix(show, onDismissRequest)
        UiMode.Material -> UninstallDialogMaterial(show, onDismissRequest)
    }
}
