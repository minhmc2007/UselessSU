package com.minhmc2077.uselesssu.ui.component

import androidx.compose.runtime.Composable
import com.minhmc2077.uselesssu.Natives

@Composable
fun KsuIsValid(
    content: @Composable () -> Unit
) {
    val isManager = Natives.isManager
    val ksuVersion = if (isManager) Natives.version else null

    if (ksuVersion != null) {
        content()
    }
}
