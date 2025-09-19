package org.example.pharmaadmin.di

import io.ktor.client.HttpClient
import org.example.pharmaadmin.data.api.ApiClient
import org.example.pharmaadmin.data.api.AuthServices
import org.example.pharmaadmin.data.api.AuthServicesImpl
import org.example.pharmaadmin.data.repository.AuthRepository
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module
import org.example.pharmaadmin.presentation.viewmodel.LoginViewModel

val sharedModule: Module = module {
    single { ApiClient() }
    single<AuthServices> { AuthServicesImpl(get()) }
    single { AuthRepository(get()) }
    single { LoginViewModel(get()) }
}

fun initKoin(additionalModules: List<Module> = emptyList()): KoinApplication = startKoin {
    modules(listOf(sharedModule) + additionalModules)
}


