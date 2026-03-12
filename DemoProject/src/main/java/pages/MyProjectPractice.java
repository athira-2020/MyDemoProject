package pages;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MyProjectPractice {

	public WebDriver driver;

	public void browserLaunch() {
		driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	}

	public void browserQuit() {
		driver.quit();
	}

	public void weboperations() {
		// Title of page
		String title = driver.getTitle();
		System.out.println(title);

		// Textbox data inputting
		WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("Athira A");
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("athiraveneu2020@gmail.com");
		WebElement phone = driver.findElement(By.xpath("//input[@id='phone']"));
		phone.sendKeys("2344568764");
		WebElement address = driver.findElement(By.xpath("//textarea[@id='textarea']"));
		address.sendKeys("Athira nivas");

		// Rdiobutton
		WebElement femalegender = driver.findElement(By.xpath("//input[@id='female']"));
		if (femalegender.isSelected() && femalegender.isDisplayed() && femalegender.isEnabled()) {
			System.out.println("Female radiobutton in selected state");
		} else {
			femalegender.click();
		}

		// checkboxes doubt//how to eleminate unwanted checkbox
		List<WebElement> allcheckboxes = driver.findElements(By.xpath("//input[@class='form-check-input']"));
		for (WebElement checkboxes : allcheckboxes) {
			checkboxes.click();
		}

		// Dropdown
		WebElement country = driver.findElement(By.xpath("//select[@id='country']"));
		Select select = new Select(country);
		select.selectByIndex(3);
		select.selectByValue("australia");
		select.selectByVisibleText("India");

		// Table
		WebElement table = driver.findElement(By.xpath("//div[@id='HTML1']"));// all table value getting
		System.out.println(table.getText());
		WebElement tablerow = driver.findElement(By.xpath("//div[@id='HTML1']//tbody//tr[3]"));// 3 rd row getting
		System.out.println(tablerow.getText());
		WebElement tablerowelement = driver.findElement(By.xpath("//div[@id='HTML1']//tbody//tr[3]//td[4]"));// element
																												// in 3
																												// rd
																												// row
																												// getting
		System.out.println(tablerowelement.getText());
		List<WebElement> tablecolumnelement = driver.findElements(By.xpath("//div[@id='HTML1']//tbody//tr//td[3]"));// 3
																													// rd
																													// column
																													// getting
		for (WebElement column : tablecolumnelement) {
			System.out.println(column.getText());
		}

		String specialText = "Selenium";
		int count = 0;
		List<WebElement> tablecoluelement = driver.findElements(By.xpath("//div[@id='HTML1']//tbody//tr//td[3]"));// element
																													// in
																													// 3
																													// rd
																													// column
																													// getting
		for (WebElement columnn : tablecoluelement) {
			String columnText = columnn.getText();
			System.out.println(columnText);

			if (columnText.equals(specialText))// Doubt how to eleminate unwanted data
			{
				System.out.println("Selenium found");
				count++;
			}
		}
		System.out.println("Total count: " + count);

		// file upload
		WebElement fileupload = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		fileupload.sendKeys("C:\\Users\\ACER\\Desktop\\Obsquara\\Core JAVA_Syllabus with WorkSheet.pdf");
		WebElement uploadfile = driver.findElement(By.xpath("//button[text()='Upload Single File']"));
		uploadfile.click();

		// alerts
		WebElement simplealert = driver.findElement(By.xpath("//button[@id='alertBtn']"));
		simplealert.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		WebElement confirmationalert = driver.findElement(By.xpath("//button[@id='confirmBtn']"));
		confirmationalert.click();
		Alert alert1 = driver.switchTo().alert();
		alert1.dismiss();
		WebElement promptalert = driver.findElement(By.xpath("//button[@id='promptBtn']"));
		promptalert.click();
		Alert alert2 = driver.switchTo().alert();
		alert2.sendKeys("hi");
		alert2.accept();

		// action class -used for drag and drop,click,mouse over,double click,right
		// click

	}

	public static void main(String[] args) {
		MyProjectPractice m1 = new MyProjectPractice();
		m1.browserLaunch();
		// m1.browserQuit();
		m1.weboperations();

	}

}
