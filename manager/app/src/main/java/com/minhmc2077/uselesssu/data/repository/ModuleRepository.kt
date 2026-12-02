package com.minhmc2077.uselesssu.data.repository

import com.minhmc2077.uselesssu.data.model.Module
import com.minhmc2077.uselesssu.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
