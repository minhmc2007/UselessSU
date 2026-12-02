package com.minhmc2077.uselesssu.ui.component.choosekmidialog

import androidx.compose.runtime.Composable
import com.minhmc2077.uselesssu.ui.LocalUiMode
import com.minhmc2077.uselesssu.ui.UiMode

@Composable
fun ChooseKmiDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    onSelected: (String?) -> Unit
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> ChooseKmiDialogMiuix(show, onDismissRequest, onSelected)
        UiMode.Material -> ChooseKmiDialogMaterial(show, onDismissRequest, onSelected)
    }
}
