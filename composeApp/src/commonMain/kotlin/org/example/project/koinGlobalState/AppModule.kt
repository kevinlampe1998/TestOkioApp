package org.example.project.koinGlobalState

import org.koin.dsl.module

val appModule = module { single { AppStore() } }