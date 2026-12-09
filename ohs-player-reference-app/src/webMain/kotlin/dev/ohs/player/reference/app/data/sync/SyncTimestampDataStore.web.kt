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
package dev.ohs.player.reference.app.data.sync

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

/**
 * The web build keeps FHIR data in memory and has no FhirEngine, so it never constructs an
 * [AppFhirSyncTask] (it binds [NoOpSyncManager]). Fail loudly if that ever changes.
 */
internal actual fun createSyncTimestampDataStore(): DataStore<Preferences> =
  error("FHIR sync is not available on the web build")
