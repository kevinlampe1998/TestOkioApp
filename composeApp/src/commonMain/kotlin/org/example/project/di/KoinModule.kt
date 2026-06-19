package org.example.project.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.russhwolf.settings.Settings
import org.example.project.MainViewModel
import org.example.project.data.PostSDK
import org.example.project.data.local.LocalDatabase
import org.example.project.data.remote.PostApi
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


expect val targetModule: Module

val sharedModule = module {
    single<PostApi> { PostApi() }
    single<LocalDatabase> { LocalDatabase(get()) }
    single<Settings> { Settings() }
    single<PostSDK> {
        PostSDK(
            api = get(),
            database = get(),
            settings = get()
        )
    }
    viewModel { MainViewModel(sdk = get()) }
}

fun initializeKoin(config: (KoinApplication.() -> Unit)? = null) {
    startKoin {
        config?.invoke(this)
        modules(targetModule, sharedModule)
    }
}