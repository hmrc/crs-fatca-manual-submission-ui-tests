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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Select, Wait}
import org.openqa.selenium.{By, JavascriptExecutor, WebDriver}
import org.scalatest.Assertion
import org.scalatest.matchers.should.Matchers
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.conf.TestConfiguration
import uk.gov.hmrc.ui.driver.BrowserDriver
import uk.gov.hmrc.ui.pages.manual.sponsor.SponsorNonUKAddressPage.{click, sendKeys}
import uk.gov.hmrc.ui.utils.{IdGenerators, TestData}

import java.time.Duration

trait BasePage extends BrowserDriver with Matchers with IdGenerators with PageObject {

  val pageUrl: String
  val baseUrlFi: String        = TestConfiguration.url("crs-fatca-fi-management-frontend")
  val baseUrlManualSub: String = TestConfiguration.url("crs-fatca-manual-submission-frontend")
  val submitButtonId: By       = By.id("submit")
  val backLinkText: By         = By.linkText("Back")
  val pageHeader: By           = By.tagName("h1")
  val pageSubHeader: By        = By.tagName("h2")
  val tempPageHeader: By       = By.tagName("h3")
  val yesRadioId: By           = By.id("value")
  val noRadioId: By            = By.id("value-no")
  val dayInputId: By           = By.id("value.day")
  val monthInputId: By         = By.id("value.month")
  val yearInputId: By          = By.id("value.year")
  val addressLineOne: By       = By.id("addressLine1")
  val addressLineTwo: By       = By.id("addressLine2")
  val cityNonUK: By            = By.id("addressLine3")
  val city: By                 = By.id("city")
  val regionNonUK: By          = By.id("addressLine4")
  val region: By               = By.id("county")
  val postcodeNonUK: By        = By.id("postcode")
  val postcode: By             = By.id("postCode")

  def removeCountryId(country: String): By         = By.id(s"remove-country-$country")
  def changeCountryId(country: String): By         = By.id(s"Change-country-$country")
  def changePaymentLink(changePayment: String): By = By.id(s"change_$changePayment")
  def removePaymentLink(removePayment: String): By = By.id(s"remove_$removePayment")
  def changeAccountLink(account: String): By       = By.id(s"change-account-$account")
  def removeAccountLink(account: String): By       = By.id(s"remove-account-$account")

  def waitUntilVisible(locator: By): Unit =
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator))

  def waitForStableText(locator: By): String = {
    fluentWait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)))
    getText(locator)
  }

  def clickOnBackLink(): Unit = {
    onPage()
    click(backLinkText)
  }

  def submitPage(): this.type = {
    onPage(pageUrl)
    click(submitButtonId)
    waitForSpinnerCycle(30)
    this
  }

  def waitForSpinnerCycle(timeoutSeconds: Int = 30): Unit = {
    val spinner = By.cssSelector("svg.ccms-loader")
    waitWith(timeoutSeconds).until(ExpectedConditions.invisibilityOfElementLocated(spinner))
  }

  def waitWith(timeoutSeconds: Int): FluentWait[WebDriver] =
    new FluentWait[WebDriver](Driver.instance)
      .withTimeout(Duration.ofSeconds(timeoutSeconds))
      .pollingEvery(Duration.ofMillis(200))

  def selectYesAndContinue(): Unit = {
    checkDynamicPage()
    click(yesRadioId)
    click(submitButtonId)
  }

  def checkDynamicPage(): this.type = {
    onPageContaining(pageUrl)
    this
  }

  def onPageContaining(urlPart: String): this.type = {
    fluentWait.until(ExpectedConditions.urlContains(urlPart))
    this
  }

  private def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(15))
    .pollingEvery(Duration.ofMillis(200))

  def selectNoAndContinue(): Unit = {
    checkDynamicPage()
    click(noRadioId)
    click(submitButtonId)
  }

  def checkH1(h1: String): Assertion =
    getText(pageHeader) should include(h1)

  def checkH2(h2: String): Assertion =
    getText(pageSubHeader) should include(h2)

  def checkH3(h3: String): Assertion =
    getText(tempPageHeader) should include(h3)

  def selectNoAndContinueFromChange(): Unit = {
    checkChangeDynamicPage()
    click(noRadioId)
    click(submitButtonId)
  }

  def checkChangeDynamicPage(): this.type = {
    onPageContaining(
      pageUrl
        .replace("/elections/crs/", "/elections/crs/change-")
        .replace("/elections/fatca/", "/elections/fatca/change-")
    )
    this
  }

  def selectYesAndContinueFromChange(): Unit = {
    checkChangeDynamicPage()
    click(yesRadioId)
    click(submitButtonId)
  }

  def isElementPresent(locator: By): Boolean =
    !Driver.instance.findElements(locator).isEmpty

  def selectCurrency(): Unit =
    selectFromAutocomplete("currency-select", TestData.currencyGbp)

  def selectOtherCurrency(): Unit =
    selectFromAutocomplete("currency-select", TestData.currencyUSD)

  def enterDateOfBirth(day: String = "12", month: String = "12", year: String = "1989"): Unit = {
    onPage()
    sendKeys(dayInputId, day)
    sendKeys(monthInputId, month)
    sendKeys(yearInputId, year)
    click(submitButtonId)
  }

  def enterAddressNonUK(): Unit = {
    onPage(pageUrl)
    sendKeys(addressLineOne, "42 Test Street")
    sendKeys(addressLineTwo, "Test Town")
    sendKeys(cityNonUK, "Test City")
    sendKeys(regionNonUK, "Test Region")
    sendKeys(postcodeNonUK, "TE57 1PC")
    selectCountry("Japan")
    click(submitButtonId)
  }

  def enterAddressUK(): Unit = {
    onPage(pageUrl)
    sendKeys(addressLineOne, "42 Test Street")
    sendKeys(addressLineTwo, "Test Town")
    sendKeys(city, "Test City")
    sendKeys(region, "Test Region")
    sendKeys(postcode, "TE57 1PC")
    selectCountry("United Kingdom")
    click(submitButtonId)
  }

  def selectCountry(countryName: String): Unit =
    selectFromAutocomplete("country-select", countryName)

  def selectFromAutocomplete(selectId: String, visibleText: String): Unit = {
    val js = Driver.instance.asInstanceOf[JavascriptExecutor]
    js.executeScript(s"document.getElementById('$selectId').style.display = 'block';")
    new Select(Driver.instance.findElement(By.id(selectId))).selectByVisibleText(visibleText)
  }

  def onPage(url: String = this.pageUrl): this.type = {
    fluentWait.until(ExpectedConditions.urlToBe(url))
    this
  }

  case class PageNotFoundException(message: String) extends Exception(message)
}
