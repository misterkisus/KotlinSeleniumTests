import org.junit.jupiter.api.*
import org.openqa.selenium.By
import org.openqa.selenium.Keys
import org.openqa.selenium.chrome.ChromeDriver

class TestForm {
    val driver = ChromeDriver()
    val testDataInput = listOf("TestFirstName TestLastName", "test@test.ru", "Female", "1234567890", "30 October,2025",
        "Arts", "Sports, Music", "photo.jpg", "Los-Angeles, Unites States", "Haryana Panipat")

    @BeforeEach
    fun openPage() {
        driver.get("https://demoqa.com/automation-practice-form")
    }

    @Test
    fun fillFormTest() {
        val firstNameInput = driver.findElement(By.cssSelector("#firstName"))
        firstNameInput.sendKeys("TestFirstName")

        val lastNameInput = driver.findElement(By.cssSelector("#lastName"))
        lastNameInput.sendKeys("TestLastName")

        val emailInput = driver.findElement(By.cssSelector("#userEmail"))
        emailInput.sendKeys(testDataInput[1])

        val genderList = driver.findElements(By.cssSelector(".custom-control-label"))
        genderList[1].click()

        val phoneNumberInput = driver.findElement(By.cssSelector("#userNumber"))
        phoneNumberInput.sendKeys(testDataInput[3])

        val dateOfBirth = driver.findElement(By.cssSelector("#dateOfBirthInput"))
        dateOfBirth.click()
        driver.findElement(By.cssSelector(".react-datepicker__day.react-datepicker__day--030.react-datepicker__day--outside-month")).click()

        val subjetPicker = driver.findElement(By.cssSelector("#subjectsInput"))
        subjetPicker.sendKeys(testDataInput[5])
        subjetPicker.sendKeys(Keys.ENTER)

        val firstHobbyCheckbox = driver.findElement(By.xpath("//*[@id=\'hobbiesWrapper\']/div[2]/div[1]/label"))
        firstHobbyCheckbox.click()
        val thirdHobbyCheckbox = driver.findElement(By.xpath("//*[@id=\'hobbiesWrapper\']/div[2]/div[3]/label"))
        thirdHobbyCheckbox.click()

        val pictureInput = driver.findElement(By.cssSelector("#uploadPicture"))
        pictureInput.sendKeys("D:\\photo.jpg")

        val addressInput = driver.findElement(By.cssSelector("#currentAddress"))
        addressInput.sendKeys(testDataInput[8])

        val statePicker = driver.findElement(By.cssSelector("#state"))
        statePicker.click()

        val thirdState = driver.findElement(By.cssSelector("#react-select-3-option-2"))
        thirdState.click()

        val cityPicker = driver.findElement(By.cssSelector("#city"))
        cityPicker.click()

        val secondCity = driver.findElement(By.cssSelector("#react-select-4-option-1"))
        secondCity.click()

        val submitButton = driver.findElement(By.cssSelector("#submit"))
        submitButton.click()

        val submitModalData = driver.findElements(By.xpath("//table[@class='table table-dark table-striped table-bordered table-hover']/tbody/tr/td[2]"))

        for (i in 0..< testDataInput.size) {
            Assertions.assertEquals(testDataInput[i], submitModalData[i].text, "Введено: ${testDataInput[i]}" +
                    "Отображается: ${submitModalData[i].toString()}")
        }
    }

    @AfterEach
    fun closeBrowser() {
        driver.quit()
    }
}