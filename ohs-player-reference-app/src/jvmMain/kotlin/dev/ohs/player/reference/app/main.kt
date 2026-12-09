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

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.ohs.fhir.engine.FhirEngine
import dev.ohs.fhir.engine.FhirEngineConfiguration
import dev.ohs.fhir.engine.FhirEngineProvider
import dev.ohs.player.reference.app.auth.FileAuthSessionStore
import dev.ohs.player.reference.app.auth.defaultReferenceStorageDirectory
import dev.ohs.player.reference.app.auth.initializeReferenceAuth
import dev.ohs.player.reference.app.data.di.initKoin
import dev.ohs.player.reference.app.data.sync.ForegroundSyncManager
import dev.ohs.player.reference.app.data.sync.SyncManager
import dev.ohs.player.reference.app.data.sync.referenceFhirServerConfiguration
import org.koin.dsl.module

fun main() = application {
  val storageDirectory = defaultReferenceStorageDirectory()
  initializeReferenceAuth(FileAuthSessionStore(storageDirectory))
  FhirEngineProvider.init(
    FhirEngineConfiguration(
      storageDirectory = storageDirectory.absolutePath,
      serverConfiguration = referenceFhirServerConfiguration(),
    )
  )
  initKoin(
    module {
      single<FhirEngine> { FhirEngineProvider.getInstance() }
      single<SyncManager> { ForegroundSyncManager() }
    }
  )
  Window(onCloseRequest = ::exitApplication, title = "OHS Player Reference App") { App() }
}
