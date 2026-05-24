package com.kamalbramwell.dating.di

import com.kamalbramwell.dating.auth.data.*
import com.kamalbramwell.dating.auth.ui.CreateAccountViewModel
import com.kamalbramwell.dating.auth.ui.LoginViewModel
import com.kamalbramwell.dating.onboarding.ui.OnboardingViewModel
import com.kamalbramwell.dating.splash.SplashScreenViewModel
import com.kamalbramwell.dating.user.data.DummyUserProfileDataSource
import com.kamalbramwell.dating.user.data.UserProfileDataSource
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {
    single(named("DefaultDispatcher")) { Dispatchers.Default }
    single(named("IoDispatcher")) { Dispatchers.IO }

    single<AuthDataSource> { LocalAuthDataSource(androidContext(), get(named("IoDispatcher"))) }
    
    factory<AuthUseCase>(named("Login")) { LoginUseCase(get()) }
    factory<AuthUseCase>(named("Create")) { CreateAccountUseCase(get()) }

    single<UserProfileDataSource> { DummyUserProfileDataSource(both = true) }

    viewModel { SplashScreenViewModel(get(), get(named("DefaultDispatcher"))) }
    viewModel { CreateAccountViewModel(get(named("Create")), get(named("IoDispatcher"))) }
    viewModel { LoginViewModel(get(named("Login")), get(named("IoDispatcher"))) }
    viewModel { OnboardingViewModel(get(), get(named("DefaultDispatcher"))) }
}
