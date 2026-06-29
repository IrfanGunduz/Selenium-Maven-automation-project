package com.demoqa.pages.elements;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;
public class WebTablesPage extends ElementsPage{

    private By registrationAgeField = By.id("age");
    private By submitButton = By.id("submit");

    public void clickEdit(String email){
        By edit = By.xpath("//tr[td[normalize-space()='" + email + "']]//span[@title='Edit']");
        try{
            scrollToElement(edit);
            click(edit);
            waitForClickability(registrationAgeField, 10);
        }catch (Exception e){
            throw new RuntimeException("Edit butonuna tıklanamadı: " + email, e);
        }

    }

    public void setAge(String age){
        set(registrationAgeField, age);
    }

    public void clickSubmitButton(){
        click(submitButton);
    }


    public String getTableAge(String email){
        By tableAge = By.xpath("//tr[td[normalize-space()='"+ email +"']]//following::td[2]");
        return find(tableAge).getText();
    }


}
