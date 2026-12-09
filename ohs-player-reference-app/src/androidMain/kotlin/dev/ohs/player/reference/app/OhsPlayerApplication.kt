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

import android.app.Application
import dev.ohs.fhir.engine.FhirEngine
import dev.ohs.fhir.engine.FhirEngineConfiguration
import dev.ohs.fhir.engine.FhirEngineProvider
import dev.ohs.player.reference.app.auth.AndroidAuthSessionStore
import dev.ohs.player.reference.app.auth.initializeReferenceAuth
import dev.ohs.player.reference.app.data.di.initKoin
import dev.ohs.player.reference.app.data.sync.SyncManager
import dev.ohs.player.reference.app.data.sync.WorkManagerSyncManager
import dev.ohs.player.reference.app.data.sync.referenceFhirServerConfiguration
import org.koin.dsl.module

class OhsPlayerApplication : Application() {
  override fun onCreate() {
    super.onCreate()
    // Before anything else: the sync-timestamp DataStore reaches for this, and a headless
    // WorkManager launch never goes through MainActivity.
    AndroidAppContext.init(this)
    // Restores the persisted session, so a background sync worker also has the user's token.
    initializeReferenceAuth(AndroidAuthSessionStore(this))
    FhirEngineProvider.init(
      FhirEngineConfiguration(serverConfiguration = referenceFhirServerConfiguration()),
      applicationContext,
    )
    initKoin(
      module {
        single<FhirEngine> { FhirEngineProvider.getInstance(applicationContext) }
        single<SyncManager> { WorkManagerSyncManager(applicationContext) }
      }
    )
  }
}
