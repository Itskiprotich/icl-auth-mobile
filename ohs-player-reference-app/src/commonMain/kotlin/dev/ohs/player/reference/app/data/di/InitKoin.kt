/*
 * Copyright 2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dev.ohs.player.reference.app.data.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.mp.KoinPlatform

/**
 * Starts the single global Koin instance for the app. [platformModule] supplies the
 * platform-specific [dev.ohs.fhir.FhirEngine] binding that [fhirEngineRepositoryModule] depends
 * on. Platforms without FhirEngine (e.g. web) that supply a
 * [dev.ohs.player.reference.app.data.repository.FhirRepository] directly in [platformModule] take
 * precedence over [fhirEngineRepositoryModule], because [platformModule] is loaded last.
 */
fun initKoin(platformModule: Module) {
  if (KoinPlatform.getKoinOrNull() != null) return

  startKoin {
    // platformModule goes last so its bindings win (Koin overrides by default).
    modules(fhirEngineRepositoryModule, repositoryModule, viewModelModule, platformModule)
  }
}
