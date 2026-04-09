import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.verifyElementPresent(findTestObject('Product Page/Txt product'), 3)

WebUI.click(findTestObject('Add To Cart/Button add to cart'))

WebUI.click(findTestObject('Add To Cart/span_1'))

WebUI.click(findTestObject('Add To Cart/span_Your Cart'))

WebUI.click(findTestObject('Checkout/Button checkout'))

WebUI.verifyElementPresent(findTestObject('Checkout/Information message'), 5)

WebUI.click(findTestObject('Checkout/Button finish'))

WebUI.verifyElementPresent(findTestObject('Checkout/Error message'), 3)

WebUI.setText(findTestObject('Checkout/Input first name'), 'Giacinta')

WebUI.click(findTestObject('Checkout/Button finish'))

WebUI.verifyElementPresent(findTestObject('Checkout/Error message'), 3)

WebUI.setText(findTestObject('Checkout/Input last name'), 'Marescotti')

WebUI.click(findTestObject('Checkout/Button finish'))

WebUI.verifyElementPresent(findTestObject('Checkout/Error message'), 3)

WebUI.setText(findTestObject('Checkout/Input zip portal'), '11111')

WebUI.click(findTestObject('Checkout/Button finish'))

WebUI.verifyElementPresent(findTestObject('Checkout/Txt overview'), 5)

WebUI.verifyElementPresent(findTestObject('Checkout/Overview Message'), 5)

WebUI.click(findTestObject('Checkout/Button finish'))

WebUI.verifyElementPresent(findTestObject('Checkout/Txt complete'), 10)

WebUI.click(findTestObject('Checkout/Back home'))

WebUI.verifyElementPresent(findTestObject('Product Page/Txt product'), 10)

