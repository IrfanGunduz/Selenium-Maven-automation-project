package com.demoqa.pages;

import com.demoqa.pages.alerts_frames_windows.Alerts_Frames_WindowsPage;
import com.demoqa.pages.elements.ElementsPage;
import com.demoqa.pages.forms.FormsPage;
import com.base.BasePage;
import com.demoqa.pages.widgets.WidgetsPage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class HomePage extends BasePage {
    private By formsCard = By.xpath("//div[@class='home-body']//a[1]");
    private By elementsCard = By.xpath("//div[@id='root']//h5[normalize-space()='Elements']");
    private By widgetsCard = By.xpath("//div[@id='root']//h5[normalize-space()='Widgets']");
    private By alertsFrameWindowsCard = By.xpath("//div[@id='root']//h5[contains(text(), 'Alerts, Frame & Windows')]");

    public FormsPage goToForms(){
        //waitForVisibility(formsCard);
        scrollToElement(formsCard);
        //waitForClickability(formsCard);
        click(formsCard);
        return new FormsPage();
    }

    public ElementsPage goToElements(){
        scrollToElement(elementsCard);
        click(elementsCard);
        return new ElementsPage();
    }

    public WidgetsPage goToWidgets(){
        scrollToElementJS(widgetsCard);
        click(widgetsCard);
        return new WidgetsPage();
    }

    public Alerts_Frames_WindowsPage goToAlertsFramesWindowsCard(){
        scrollToElementJS(alertsFrameWindowsCard);
        click(alertsFrameWindowsCard);
        return new Alerts_Frames_WindowsPage();
    }
}
