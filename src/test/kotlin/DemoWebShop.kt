import org.junit.jupiter.api.*
import org.openqa.selenium.By
import org.openqa.selenium.Keys
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.support.ui.Select
import org.junit.jupiter.params.*
import org.junit.jupiter.params.provider.ValueSource

class DemoWebShop {
    val driver = ChromeDriver()

    @BeforeEach
    fun openPage() {
        driver.get("https://demowebshop.tricentis.com")
    }

    @ParameterizedTest
    @ValueSource(strings = ["Laptop", "Smartphone", "Fiction"])
    fun addToCartTest(item: String) {
        val searchInput = driver.findElement(By.cssSelector("#small-searchterms"))
        searchInput.sendKeys(item)
        searchInput.sendKeys(Keys.ENTER)

        val itemName: String = driver.findElement(By.cssSelector(".product-title a")).text
        val addToCartButton = driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button"))
        addToCartButton.click()
        Thread.sleep(1000)

        val cartNavLink = driver.findElement(By.cssSelector("#topcartlink"))
        cartNavLink.click()

        val cartItemsList = driver.findElements(By.cssSelector(".product-name"))
        val cartItemNamesList = mutableListOf<String>()

        for (i in cartItemsList) {
            cartItemNamesList.add(i.text)
        }

        Assertions.assertTrue(cartItemNamesList.contains(itemName))
    }

    @Test
    fun itemsQuantityTest() {
        val bookNavigation = driver.findElement(By.xpath("//div[@class='header-menu']/ul/li/a[@href='/books']"))
        bookNavigation.click()

        var bookList = driver.findElements(By.xpath("//h2[@class='product-title']"))
        var selectedDisplayOption = driver.findElement(By.xpath("//*[@id='products-pagesize']/option[@selected='selected']")).text.toInt()
        Assertions.assertTrue(bookList.size <= selectedDisplayOption)

        val displayOption = Select(driver.findElement(By.cssSelector("#products-pagesize")))
        displayOption.selectByVisibleText("4")

        bookList = driver.findElements(By.xpath("//h2[@class='product-title']"))
        selectedDisplayOption = driver.findElement(By.xpath("//*[@id='products-pagesize']/option[@selected='selected']")).text.toInt()
        Assertions.assertTrue(bookList.size <= selectedDisplayOption)

    }

    @AfterEach
    fun closeDriver() {
        driver.quit()
    }

}