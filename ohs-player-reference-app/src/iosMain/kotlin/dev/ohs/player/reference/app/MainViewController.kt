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
package dev.ohs.player.reference.app

import androidx.compose.ui.window.ComposeUIViewController
import dev.ohs.fhir.engine.FhirEngine
import dev.ohs.fhir.engine.FhirEngineConfiguration
import dev.ohs.fhir.engine.FhirEngineProvider
import dev.ohs.player.reference.app.auth.AppleAuthSessionStore
import dev.ohs.player.reference.app.auth.initializeReferenceAuth
import dev.ohs.player.reference.app.data.di.initKoin
import dev.ohs.player.reference.app.data.sync.IosSyncManager
import dev.ohs.player.reference.app.data.sync.SyncManager
import dev.ohs.player.reference.app.data.sync.referenceFhirServerConfiguration
import org.koin.dsl.module

/**
 * Created once per process: its constructor registers the BGTaskScheduler handler, which iOS only
 * allows once and only during app launch — see IosBgSyncScheduler.
 */
private val iosSyncManager: IosSyncManager by lazy { IosSyncManager() }

fun MainViewController() = run {
  initializeReferenceAuth(AppleAuthSessionStore())
  if (FhirEngineProvider.isNotInitialized()) {
    FhirEngineProvider.init(
      FhirEngineConfiguration(serverConfiguration = referenceFhirServerConfiguration())
    )
  }
  // Touched eagerly (not inside the lazy Koin lambda) so BGTaskScheduler registration happens now.
  val syncManager = iosSyncManager
  initKoin(
    module {
      single<FhirEngine> { FhirEngineProvider.getInstance() }
      single<SyncManager> { syncManager }
    }
  )
  ComposeUIViewController { App() }
}
