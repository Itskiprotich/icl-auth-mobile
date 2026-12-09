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

import dev.ohs.fhir.engine.NetworkConfiguration
import dev.ohs.fhir.engine.ServerConfiguration
import dev.ohs.player.reference.app.REFERENCE_FHIR_BASE_URL
import dev.ohs.player.reference.app.auth.FhirBearerAuthenticator

/**
 * The FHIR server every platform's `FhirEngineProvider.init()` syncs against. Requests carry the
 * signed-in user's icl-auth token through [FhirBearerAuthenticator].
 */
internal fun referenceFhirServerConfiguration(): ServerConfiguration =
  ServerConfiguration(
    baseUrl = REFERENCE_FHIR_BASE_URL,
    networkConfiguration =
      NetworkConfiguration(
        connectionTimeOut = SYNC_TIMEOUT_DURATION,
        readTimeOut = SYNC_TIMEOUT_DURATION,
        writeTimeOut = SYNC_TIMEOUT_DURATION,
      ),
    authenticator = FhirBearerAuthenticator,
  )
