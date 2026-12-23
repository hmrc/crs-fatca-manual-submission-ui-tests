/*
 * Copyright 2026 HM Revenue & Customs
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

package uk.gov.hmrc.ui.pages.manual.sendTheReport

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage

import scala.collection.JavaConverters.asScalaBufferConverter

case class pageContent(
  reportInformation: String,
  messageRefIdInfo: String,
  fiInformation: String,
  reportingPeriod: String
)

object ReportSentPage extends BasePage {

  override val pageUrl: String = baseUrlManualSub + "/manual/report-sent"
  private val summaryRows      = By.cssSelector("dl.govuk-summary-list > div")

  def checkPage(): this.type = {
    onPage(pageUrl)
    checkH1("report successfully sent")
    this
  }

  def checkThePageContent: pageContent = {
    val values: Map[String, String] =
      driver
        .findElements(summaryRows)
        .asScala
        .map { row =>
          val key   = row.findElement(By.tagName("dt")).getText.trim
          val value = row.findElement(By.tagName("dd")).getText.replace("\"", "").trim
          key -> value
        }
        .toMap

    pageContent(
      reportInformation = values("Report information"),
      messageRefIdInfo = values("MessageRefId information"),
      fiInformation = values("Financial institution"),
      reportingPeriod = values("Reporting period")
    )
  }
}
