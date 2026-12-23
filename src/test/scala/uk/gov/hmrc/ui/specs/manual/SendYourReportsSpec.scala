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

package uk.gov.hmrc.ui.specs.manual

import uk.gov.hmrc.ui.pages.ManageReportsPage
import uk.gov.hmrc.ui.pages.manual.*
import uk.gov.hmrc.ui.pages.manual.ManualSendAReportIndexPage.StatusType.*
import uk.gov.hmrc.ui.pages.manual.accountholder.AccountHolderJourneyHelper
import uk.gov.hmrc.ui.pages.manual.controllingpersonandsubstantialowners.SendYourReportJourneyHelper
import uk.gov.hmrc.ui.pages.manual.sendTheReport.{ReportSentPage, SendYourReportPage}
import uk.gov.hmrc.ui.pages.manual.sponsor.SponsorJourneyHelper
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.{ManualSubmissionTests, SoloTests}
import uk.gov.hmrc.ui.utils.TestData

class SendYourReportsSpec extends BaseSpec with SponsorJourneyHelper {

  Feature("CRS/FATCA Manual - Send your reports") {

    Scenario("Send your report - CRS (end-to-end)", ManualSubmissionTests, SoloTests) {

      Given("The user has reached the Manual task lists as CRS")
      journeyToYourFis()
      selectTheSuitableFI("FirstFI")
      navigateToTaskList("CRS")

      When("They achieve the Reporting financial institution details status to Completed")
      ManualSendAReportIndexPage.clickReportingFIDetails()
      ReportingFinancialInstitutionPage.selectYesAndContinue()

      And("They achieve the Accounts status as Completed")
      ManualSendAReportIndexPage.clickAccounts()
      AccountHolderJourneyHelper.completeAccountByNumberCrs()
      AccountHolderJourneyHelper.completeAccountsSection(TestData.firstFi)

      And("They achieve the Account holders status as Completed")
      AccountHolderJourneyHelper.openAccountHoldersAndSelectFirstAccount()
      AccountHolderJourneyHelper.completeOrganisationAccountHolderCrs()

      And("They achieve the Controlling persons status as Completed")
      ManualSendAReportIndexPage.clickCpOrSoLink()
      SendYourReportJourneyHelper.completeControllingPersonJourney()

      Then("The status of all journeys should show as Completed except Send the report")
      ManualSendAReportIndexPage.checkStatus(ReportingFiDetailsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(AccountsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(AccountHoldersStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(CpSoStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(SendReportStatus, "Incomplete")

      When("They click on Send the report for FirstFI")
      ManualSendAReportIndexPage.clickSendTheReportLink()

      Then("They reach Send your report page")
      SendYourReportPage.checkPage()

      When("They click Confirm and send")
      SendYourReportPage.submitPage()

      Then("The user lands on report sent successfully page")
      ReportSentPage.checkPage()
      ReportSentPage.checkThePageContent

    }

    Scenario("Send your report - FATCA (end-to-end)", ManualSubmissionTests, SoloTests) {
      Given("The user has reached the manual task list as FATCA")
      journeyToYourFis()
      selectTheSuitableFI("FourthFI")
      navigateToTaskList("FATCA")

      When("They achieve the Reporting financial institution details status to Completed")
      ManualSendAReportIndexPage.clickReportingFIDetails()
      ReportingFinancialInstitutionPage.selectYesAndContinue()

      And("They achieve the SponsorDetails Status Completed")
      completeTheSponsorJourney()

      And("They achieve the FilerCategory status Completed")
      completeFilerCategoryJourney()

      And("They achieve the Account status Completed")
      ManualSendAReportIndexPage.clickAccounts()
      AccountHolderJourneyHelper.completeAccountByIdentifierFatca()
      AccountHolderJourneyHelper.completeAccountsSection(TestData.fourthFi)

      And("They achieve the Account holders status Completed")
      AccountHolderJourneyHelper.openAccountHoldersAndSelectFirstAccount()
      AccountHolderJourneyHelper.completeOrganisationAccountHolderFatca()

      And("They achieve the Substantial owners status Completed")
      ManualSendAReportIndexPage.clickCpOrSoLink()
      SendYourReportJourneyHelper.completeSubstantialOwnerJourney()

      Then("The status of all journeys should show as Completed except Send the report")
      ManualSendAReportIndexPage.checkStatus(ReportingFiDetailsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(SponsorDetailsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(FilerCategoryStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(AccountsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(AccountHoldersStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(CpSoStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(SendReportStatus, "Incomplete")

      When("They click on Send the report for FourthFI")
      ManualSendAReportIndexPage.clickSendTheReportLink()

      Then("They reach Send your report page")
      SendYourReportPage.checkPage()

      When("They click Confirm and send")
      SendYourReportPage.submitPage()

      Then("The user lands on report sent successfully page")
      ReportSentPage.checkPage()
      ReportSentPage.checkThePageContent

    }

    Scenario("Send your report - FATCA - Nil report (end-to-end)", ManualSubmissionTests, SoloTests) {

      Given("The user has reached the manual task list as FATCA")
      journeyToYourFis()
      selectTheSuitableFI("SecondFI")
      ManageReportsPage.clickFillInOnlineManualReport()
      CrsOrFatcaPage.selectReportType("FATCA")
      ReportingDetailsYearPage.enterYearAndContinue()

      When("They select a nil report with no reportable information and continue to Send a report page")
      TypeOfReportPage.selectNilReportAndContinue()
      ReportCheckAnswersPage.checkPage(TestData.secondFi)
      ReportCheckAnswersPage.clickCreateDraft()

      And("They achieve the Reporting financial institution details status to Completed")
      ManualSendAReportIndexPage.clickReportingFIDetails()
      ReportingFinancialInstitutionPage.selectYesAndContinue()

      And("They achieve the SponsorDetails Status Completed")
      completeTheSponsorJourney()

      And("They achieve the FilerCategory status Completed")
      completeFilerCategoryJourney()

      Then("The status of all journeys should show as Completed except Send the report")
      ManualSendAReportIndexPage.checkStatus(ReportingFiDetailsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(SponsorDetailsStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(FilerCategoryStatus, "Completed")
      ManualSendAReportIndexPage.checkStatus(SendReportStatus, "Incomplete")

      When("They click on Send the Nil report for Second FI")
      ManualSendAReportIndexPage.clickSendTheReportLink()

      Then("They reach Send your report page")
      SendYourReportPage.checkPageForNilReport()

      When("They click Confirm and send")
      SendYourReportPage.submitPage()

      Then("The user lands on report sent successfully page")
      ReportSentPage.checkPage()
      ReportSentPage.checkThePageContent

    }
  }

}
