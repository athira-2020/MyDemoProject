package utilities;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	//PageUtility is a helper class-used to help page class

	//Dropdown methods
	public void dropDownVisibleText(WebElement element,String text)
	{
		Select select=new Select(element);
		select.selectByVisibleText(text);
	}
	
	public void dropDownIndex(WebElement element,int index)
	{
		Select select=new Select(element);
		select.selectByIndex(index);
	}

	public void dropDownValue(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	//alert methods
	public void simpleAlert(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	public void confirmationAlert(WebElement element,String ok,String cancel)
	{
		Select select=new Select(element);
		select.selectByValue(ok);
		
	}
	
	public void promptAlert(WebElement element,String ok,String cancel)
	{
		Select select=new Select(element);
		select.selectByValue(ok);
		
	}
	
	//action class
	public void dragAndDrop(WebElement element,int value)
	{
		Select select=new Select(element);
		select.selectByIndex(0);
	}
	public void rightClick(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	public void mouseOver(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	public void click(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	public void doubleClick(WebElement element,String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	
	
}
