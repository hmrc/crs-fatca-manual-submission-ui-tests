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

package uk.gov.hmrc.ui.pages.manual.controllingpersonandsubstantialowners

import uk.gov.hmrc.ui.utils.TestData

object SendYourReportJourneyHelper {

  def completeControllingPersonJourney(): Unit = {
    CpSoAccountHolderPage.selectFirstAccountHolderAndContinue()
    CpSoIndividualNamePage.enterNameAndContinue("Sarah", "Smith")
    CpSoIndividualHaveDoB.selectYesAndContinue()
    CpSoIndividualD0B.enterDateOfBirth()
    CpSoIndividualHavePlaceOfBirthPage.selectYesAndContinue()
    CpSoIndividualPlaceOfBirthPage.enterPlaceOfBirthAndContinue("city", "Region", "Japan")
    CpSoControllingPersonTypePage.selectTypesAndContinue(
      "Ownership of a legal person",
      "Settlor of a trust",
      "Trustee of a trust"
    )
    CpSoSelfCertificationPage.selectSelfCertificationAndContinue("Yes")
    CpSoWhereAreTheyBasedPage.selectYesAndContinue()
    CpSoUKPostcodePage.enterPostcodeAndFindAddress(TestData.postcodeMultipleAddressEnv)
    CpSoSelectAddressPage.selectFirstAddressAndContinue()
    CpSoResidentForTaxPage.addResidentForTaxCountry(TestData.residentForTax)
    CpSoHaveIdentificationPage.selectNoAndContinue()
    CpSoTaxResidentCountriesPage.selectNoAndContinue()
    CpSoCheckAnswersPage.checkPageCRS()
    CpSoCheckAnswersPage.submitPage()
    CpSoListPage.checkAddedCount("CRS", 1)
    CpSoListPage.checkNotMarkedIncomplete("Sarah Smith")
    CpSoListPage.chooseNoAnotherAndContinue()
    CpSoSectionCompletedPage.checkPage("CRS", TestData.firstFi)
    CpSoSectionCompletedPage.selectYesAndContinue()
  }

  def completeSubstantialOwnerJourney(): Unit = {
    CpSoAccountHolderPage.selectFirstAccountHolderAndContinue()
    CpSoIndividualOrOrganisationPage.selectOrganisationAndContinue()
    CpSoOrganisationNamePage.enterNameAndContinue("ABC Corp")
    CpSoWhereAreTheyBasedPage.selectYesAndContinue()
    CpSoUKPostcodePage.enterAddressManually()
    CpSoAddressUKPage.enterAddressUK()
    CpSoResidentForTaxPage.addResidentForTaxCountry(TestData.residentForTax)
    CpSoIdentificationNumberPage.enterIdentificationAndContinue("123-45-6789")
    CpSoTaxResidentCountriesPage.selectNoAndContinue()
    CpSoCheckAnswersPage.submitPage()
    CpSoListPage.chooseNoAnotherAndContinue()
    CpSoSectionCompletedPage.selectYesAndContinue()

  }
}
