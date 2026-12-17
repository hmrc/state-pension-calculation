/*
 * Copyright 2019 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import sbt.*

object AppDependencies {

  private val playBootstrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc" %% "play-hmrc-api-play-30"     % "9.0.0",
    "uk.gov.hmrc" %% "bootstrap-backend-play-30" % playBootstrapVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc" %% "bootstrap-test-play-30" % playBootstrapVersion % "test, it", // bootstrap version limited by play-hmrc-api
    "org.mockito"             % "mockito-core"           % "5.23.0" % "test"
  )

}
