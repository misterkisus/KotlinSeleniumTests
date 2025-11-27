import org.junit.jupiter.api.*
import org.openqa.selenium.By
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.interactions.Actions

class FormDesigner {
    val driver = ChromeDriver()

    @BeforeEach
    fun openPage() {
        driver.get("https://formdesigner.ru/examples/order.html")

        val acceptCookieButton = driver.findElements(By.cssSelector("#c-p-bn"))
        if (acceptCookieButton.isNotEmpty()) {
            acceptCookieButton[0].click()
        }
    }

    @Test
    fun inputErrorTextTest() {
        val formHeader = driver.findElement(By.xpath("//*[@class='wrap__content']/h3"))
        Actions(driver).scrollToElement(formHeader).perform()

        val iframe = driver.findElement(By.xpath("//iframe"))
        driver.switchTo().frame(iframe)

        val iframeSendButton = driver.findElement(By.cssSelector(".button.submit.send"))
        iframeSendButton.click()

        val errorList = driver.findElements(By.cssSelector(".errorSummary.errorSummary_top ul li"))
        try {
            Assertions.assertEquals(
                "ФИО: field is required.",
                errorList[0].text,
                "Неверный текст ошибки при пустом ФИО"
            )
            Assertions.assertEquals(
                "E-mail field is required.",
                errorList[1].text,
                "Неверный текст ошибки при пустой почте"
            )
            Assertions.assertEquals(
                "Количество field is required.",
                errorList[2].text,
                "Неверный текст ошибки при пустом количестве"
            )
            Assertions.assertEquals(
                "Дата доставки field is required.",
                errorList[3].text,
                "Неверный текст ошибки при пустой дате доставки"
            )
        }
        catch(exception: IndexOutOfBoundsException) {
            Assertions.fail("Неверное количество строк ошибок")
        }
    }

    @AfterEach
    fun closeDriver() {
        driver.quit()
    }

}