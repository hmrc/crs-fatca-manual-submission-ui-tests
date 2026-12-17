/*
 * Copyright 2023 HM Revenue & Customs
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

package uk.gov.hmrc.ui.pages.manual

import org.openqa.selenium.By
import org.scalactic.Prettifier.default
import uk.gov.hmrc.ui.pages.BasePage

object ManualSendAReportIndexPage extends BasePage {

  override val pageUrl: String = baseUrlManualSub + "/manual/send-a-report"

  val sponsorDetailsLink: By       = By.cssSelector("a[href*='sponsor/have-sponsor']")
  val accountsLink: By             = By.cssSelector("a[href*='account/have-number']")
  val accountHoldersLink: By       = By.cssSelector("a[href*='account-holder/account']")
  val manualAccountHoldersLink: By = By.cssSelector("a[href*='manual/account-holders']")
  val filerCategoryLink: By        = By.cssSelector("a[href*='filer-category/sponsor']")
  val reportingFiDetailsLink: By   = By.cssSelector("a[href*='reporting-financial-institution']")
  val sendTheReportLink: By        = By.cssSelector("a[href*='manual/send-your-report']")
  val cpOrSoLink: By               = By.cssSelector("a[href*='cp-so/check-cpso-add-or-allowed']")
  val cpSoStatus: By               = By.id("accounts-information-3-status")

  def checkNilReportPage(): this.type = {
    onPage(pageUrl)
    checkH1("Send a CRS nil report for Third FI for 2025")
    this
  }

  def clickSponsorDetails(): this.type = {
    onPage(pageUrl)
    click(sponsorDetailsLink)
    this
  }

  def clickAccounts(): this.type = {
    onPage(pageUrl)
    click(accountsLink)
    this
  }

  def clickManualAccountHoldersLink(): this.type = {
    onPage(pageUrl)
    click(manualAccountHoldersLink)
    this
  }

  def clickAccountHolders(): this.type = {
    onPage(pageUrl)
    click(accountHoldersLink)
    this
  }

  def clickReportingFIDetails(): this.type = {
    onPage(pageUrl)
    click(reportingFiDetailsLink)
    this
  }

  def clickFilerCategory(): this.type = {
    onPage(pageUrl)
    click(filerCategoryLink)
    this
  }

  def clickCpOrSoLink(): this.type = {
    onPage(pageUrl)
    click(cpOrSoLink)
    this
  }

  def clickSendTheReportLink(): this.type = {
    onPage(pageUrl)
    click(sendTheReportLink)
    this
  }

  def checkStatus(statusType: StatusType, expected: String): this.type = {
    onPageContaining("/manual/send-a-report")
    val actual = getText(statusType.locator).trim
    assert(
      actual.equalsIgnoreCase(expected.trim),
      s"Expected the ${statusType.label} status '$expected' but found '$actual'"
    )
    this
  }

  sealed trait StatusType {
    def label: String
    def locator: By
  }

  object StatusType {
    case object NilReportStatus extends StatusType {
      val label       = "NilReport"
      val locator: By = By.id("send-report-1-status")
    }

    case object ReportingFiDetailsStatus extends StatusType {
      val label       = "ReportingFi"
      val locator: By = By.id("financial-institution-1-status")
    }

    case object SponsorDetailsStatus extends StatusType {
      val label       = "SponsorDetails"
      val locator: By = By.id("sponsor-1-status")
    }

    case object FilerCategoryStatus extends StatusType {
      val label       = "FilerCategory"
      val locator: By = By.id("filer-category-1-status")
    }

    case object AccountsStatus extends StatusType {
      val label       = "Account"
      val locator: By = By.id("accounts-information-1-status")
    }

    case object AccountHoldersStatus extends StatusType {
      val label       = "AccountHolders"
      val locator: By = By.id("accounts-information-2-status")
    }

    case object CpSoStatus extends StatusType {
      val label       = "CpSoType"
      val locator: By = By.id("accounts-information-3-status")
    }

    case object SendReportStatus extends StatusType {
      val label       = "sendReport"
      val locator: By = By.id("send-report-1-status")
    }

  }
}
