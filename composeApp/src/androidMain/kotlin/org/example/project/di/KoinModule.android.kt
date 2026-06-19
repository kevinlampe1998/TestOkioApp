package org.example.project.di

import android.content.Context
import org.example.project.androidContext
import org.example.project.data.local.AndroidDatabaseDriverFactory
import org.example.project.data.local.DatabaseDriverFactory
import org.example.project.koinGlobalState.appModule
import org.example.project.testOkioAndroid.appContext
import org.koin.core.module.Module

import org.koin.dsl.module
actual val targetModule = module {
    single<DatabaseDriverFactory> {
        AndroidDatabaseDriverFactory(androidContext())
    }
}