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

import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.manual.*
import uk.gov.hmrc.ui.pages.manual.ManualSendAReportIndexPage.StatusType.*
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.*
import uk.gov.hmrc.ui.utils.TestData

class ReportDetailsManualSpec extends BaseSpec with ManualJourneyHelper {

  Feature("CRS/FATCA Manual - Report details") {

    Scenario(
      "Report details - complete journey (CRS, report with information)",
      ManualSubmissionTests,
      SoloTests
    ) {
      Given("The user logs in as a standard User")
      AuthLoginPage.loginAsBasic()

      And("The user is on the manage your financial institutions page")
      FiManagementPage.clickManageYourFinancialInstitutions()

      When("The user clicks manage reports for an FI")
      YourFisPage.clickOnManageReports("FirstFI")

      And("The user clicks 'filling in an online form for manual reporting'")
      ManageReportsPage.clickFillInOnlineManualReport()

      And("They select CRS and continue")
      CrsOrFatcaPage.selectReportType("CRS")

      And("They enter a valid year and continue")
      ReportingDetailsYearPage.enterYearAndContinue()

      Then("They are on the 'Type of report' page")
      TypeOfReportPage.checkPage()

      And("The legend shows the correct FI name and year")
      TypeOfReportPage.checkLegend()

      And("They select a report with information and continue")
      TypeOfReportPage.selectReportWithInformationAndContinue()

      Then("They are on the check your report details page for the FI")
      ReportCheckAnswersPage.checkPage(TestData.firstFi)

      And("The warning text is displayed")
      ReportCheckAnswersPage.checkWarningText()

      And("The button reads 'Create draft'")
      ReportCheckAnswersPage.checkButtonText()

      When("They click 'Create draft'")
      ReportCheckAnswersPage.clickCreateDraft()

      Then("They are on the manual send a report task list page")
      ManualSendAReportIndexPage.checkDynamicPage()
    }
  }

  Scenario(
    "Report details - complete journey (CRS, Nil report)",
    ManualSubmissionTests,
    SoloTests
  ) {

    Given("The user logs in as a standard User")
    AuthLoginPage.loginAsBasic()

    And("The user is on the manage your financial institutions page")
    FiManagementPage.clickManageYourFinancialInstitutions()

    When("The user clicks manage reports for an FI")
    YourFisPage.clickOnManageReports("ThirdFI")

    And("The user clicks 'filling in an online form for manual reporting'")
    ManageReportsPage.clickFillInOnlineManualReport()

    And("They select CRS and continue")
    CrsOrFatcaPage.selectReportType("CRS")

    And("They enter a valid year and continue")
    ReportingDetailsYearPage.enterYearAndContinue()

    Then("They are on the 'Type of report' page")
    TypeOfReportPage.checkPage()

    And("The legend shows the correct FI name and year")
    TypeOfReportPage.checkLegendForThirdFI()

    And("They select a nil report with no reportable information and continue")
    TypeOfReportPage.selectNilReportAndContinue()

    Then("They are on the check your report details page for the FI")
    ReportCheckAnswersPage.checkPage(TestData.thirdFi)

    And("The warning text is displayed")
    ReportCheckAnswersPage.checkWarningText()

    And("The button reads 'Create draft'")
    ReportCheckAnswersPage.checkButtonText()

    When("They click 'Create draft'")
    ReportCheckAnswersPage.clickCreateDraft()

    Then("They are on the manual send a report task list page")
    ManualSendAReportIndexPage.checkDynamicPage()

    And("They can check the status of the Nil report")
    ManualSendAReportIndexPage.checkNilReportPage()
    ManualSendAReportIndexPage.checkStatus(NilReportStatus, "Incomplete")
  }

  Scenario(
    "Report details - complete journey (FATCA, Nil report)",
    ManualSubmissionTests,
    SoloTests
  ) {
    Given("The user logs in as a standard User and sending FATCA nil report")
    journeyToYourFis()
    selectTheSuitableFI("FourthFI")
    ManageReportsPage.clickFillInOnlineManualReport()
    CrsOrFatcaPage.selectReportType("FATCA")
    ReportingDetailsYearPage.enterYearAndContinue()

    When("They select a nil report with no reportable information and continue")
    TypeOfReportPage.selectNilReportAndContinue()
    ReportCheckAnswersPage.checkPage(TestData.fourthFi)

    And("They continue to create draft")
    ReportCheckAnswersPage.checkButtonText()
    ReportCheckAnswersPage.clickCreateDraft()

    Then("They are on the manual send a report task list page")
    ManualSendAReportIndexPage.checkDynamicPage()

    And("They can check the status of the Nil report")
    ManualSendAReportIndexPage.checkStatus(ReportingFiDetailsStatus, "Incomplete")
    ManualSendAReportIndexPage.checkStatus(SponsorDetailsStatus, "Incomplete")
    ManualSendAReportIndexPage.checkStatus(FilerCategoryStatus, "Cannot start yet")
    ManualSendAReportIndexPage.checkStatus(SendReportStatus, "Cannot start yet")

  }
}
