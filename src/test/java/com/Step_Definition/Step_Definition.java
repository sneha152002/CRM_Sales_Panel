package com.Step_Definition;

import java.awt.AWTException;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.Base_Class.Base_Class;
import com.Pom_Class.Pom_Class;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_Definition extends Base_Class {
	Pom_Class pom = new Pom_Class(driver);

	@Given("that the user launches the Application")
	public void that_the_user_launches_the_application() {
		driver.get("https://d1b2j2qkt1bss3.cloudfront.net/");
	}

	@When("User is on Login Page")
	public void user_is_on_login_page() {
		if (pom.CRMtitlepage.isDisplayed()) {
			System.out.println("CRM sales panel page:" + pom.CRMtitlepage.getText());
		} else {
			System.out.println("Page is not found");
		}
	}

	@When("User Clicks on Registration button")
	public void user_clicks_on_registration_button()  {
		jsclick(pom.Register);
		
	}

	@When("User Enters a  Name {string} in the Registration field")
	public void user_enters_a_name_in_the_registration_field(String Name) {
		sendKeys(pom.Namefield, Name);
	}

	@When("User Enters a  Email {string}  in the Registration field")
	public void user_enters_a_email_in_the_registration_field(String Email) {
		sendKeys(pom.Emailfield, Email);
	}

	@When("User Enters a Password  {string} in the Registration field")
	public void user_enters_a_password_in_the_registration_field(String Password) {
		sendKeys(pom.Passwordfield, Password);
		click(pom.viewpassword);
	}

	@When("User Enters a  Confirmpassword {string} in the Registration field")
	public void user_enters_a_confirmpassword_in_the_registration_field(String Confirmpassword) {
		sendKeys(pom.Confirmpassword, Confirmpassword);
		click(pom.Confirmpassword);

	}

	@When("User Enters a  Mobilenumber {string} in the Registration field")
	public void user_enters_a_mobilenumber_in_the_registration_field(String Mobilenumber) {
		sendKeys(pom.Mobilenumber, Mobilenumber);
	}

	@When("User clicks  Register button in the Registration field")
	public void user_clicks_register_button_in_the_registration_field() {
		click(pom.RegisterNOW);
	}
	
	@Then("Enters all valid details it navigate to Login page {string}")
	public void enters_all_valid_details_it_navigate_to_login_page(String Status) {
		if (Status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.InvalidRegisterMSG.getText());
		} else {
			System.out.println("Entered details are valid It Navigates to Next Page");
		}
	}
	
	
//	 Login
	
	@Given("User is on Login Page in Crm sales panel")
	public void user_is_on_login_page_in_crm_sales_panel() {
		if (pom.loginpagetitle.isDisplayed()) {
			System.out.println("CRM sales panel page:" + pom.loginpagetitle.getText());
		} else {
			System.out.println("Page is not found");
		}
	}

	@When("User enters Valid Email {string} in email field")
	public void user_enters_valid_email_in_email_field(String Email) {
		clear(pom.Emailfield);
		sendKeys(pom.Emailfield, Email);
	}

	@When("User enters valid Password {string} in password field")
	public void user_enters_valid_password_in_password_field(String Password) {
		clear(pom.Passwordfield);
		sendKeys(pom.Passwordfield, Password);
	}

	@When("User clicks Remember checkbox in login page")
	public void user_clicks_remember_checkbox_in_login_page() {
		clear(pom.Rememberme);
		clickCheckBox(pom.Rememberme);
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button()  {
		click(pom.ClickLogin);
	}

	@Then("Enters all valid details it navigate to the next page {string}")
	public void enters_all_valid_details_it_navigate_to_the_next_page(String Status) {
		if (Status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Invalid_Login.getText());
		} else {
			System.out.println("Entered details are valid It Navigates to Next Page");
		}
	}
	
//Dashboard

	@Given("User clicks on Calender in dashboard page")
	public void user_clicks_on_calender_in_dashboard_page() throws InterruptedException {
		
		if (pom.loginpagetitle.isDisplayed()) {
			System.out.println("CRM sales panel page:" + pom.loginpagetitle.getText());
		} else {
			System.out.println("Page is not found");
		}
		click(pom.calender);
	}

	@When("User Select the Staring and ending date")
	public void user_select_the_staring_and_ending_date() {
		
		click(pom.selectstating);
		
		click(pom.selectend);
	}

	@When("User Compares and Validates the myleads card in Dashboard page")
	public void user_compares_and_validates_the_myleads_card_in_dashboard_page() throws InterruptedException {
		waitForVisibility(pom.clickmyleads);
		click(pom.clickmyleads);
		String Lead_Card_Details = getText(pom.dashboardleadtotal);
		int Count = Integer.parseInt(Lead_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Myleads totalCard Count: " + Count);
		click(pom.myleads);
		String Count2 = getText(pom.myleadstotal);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" MyLeadstotal card Count: " + size);
		Assert.assertEquals(Count, size);
		Thread.sleep(1000);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the ActiveDeals card in Dashboard page")
	public void user_compares_and_validates_the_active_deals_card_in_dashboard_page() {
		click(pom.Activedealsindashboard);
		String Activedeals_Card_Details = getText(pom.DashboardActive);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard ActiveDeals totalCard Count: " + Count);
		click(pom.Clickdeals);
		String Count2 = getText(pom.Deals_open);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Deals card Count: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);
	}

	@When("User Compares and Validates the Pipelinevalue card in Dashboard page")
	public void user_compares_and_validates_the_pipelinevalue_card_in_dashboard_page() {
		click(pom.Click_Pipeline_value);
		String Activedeals_Card_Details = getText(pom.Pipeline_value);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Pipeline_value totalCard Count: " + Count);
		click(pom.Clickdeals);
		String Count2 = getText(pom.Deals_pipeline);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Deals Pipeline_value: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the Revenue Closed card in Dashboard page")
	public void user_compares_and_validates_the_revenue_closed_card_in_dashboard_page() throws InterruptedException {
		String Activedeals_Card_Details = getText(pom.Revenue_closed);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Revenue Closed totalCard Count: " + Count);
		Thread.sleep(2000);
		click(pom.ClicksReport);
		String Count2 = getText(pom.Report_RevenuClosed);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Deals Revenue Closed: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the Conversation Rate card in Dashboard page")
	public void user_compares_and_validates_the_conversation_rate_card_in_dashboard_page() throws InterruptedException {
		String Activedeals_Card_Details = getText(pom.Dashboard_Conversation_Rate);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Conversation Rate totalCard Count: " + Count);
		Thread.sleep(2000);
		click(pom.ClicksReport);
		String Count2 = getText(pom.Conversation_Rate);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Deals Conversation Rate: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User validate the recent section in Dashboard page")
	public void user_validate_the_recent_section_in_dashboard_page() {
		if (pom.Recent_Leads.isDisplayed()) {
			System.out.println(pom.Recent_Leads.getText());
		} else {
			System.out.println("Something went wrong");
		}
		int Size = pom.Recent_leads_count.size();
		System.out.println("Total Recent leads count=-->" + Size);
	}

	@When("User Compares and Validates the New Lead card in Dashboard page")
	public void user_compares_and_validates_the_new_lead_card_in_dashboard_page() {

		String Activedeals_Card_Details = getText(pom.newleadsindashboard);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Newleads totalCard Count: " + Count);
		click(pom.myleads);
		String Count2 = getText(pom.Newleads);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" My leads new lead card: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the Interested card in Dashboard page")
	public void user_compares_and_validates_the_interested_card_in_dashboard_page() {

		String Activedeals_Card_Details = getText(pom.Interested);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Interested totalCard Count: " + Count);
		click(pom.myleads);
		String Count2 = getText(pom.myleadsInterested);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" My leads Interested card: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the Quotation card in Dashboard page")
	public void user_compares_and_validates_the_quotation_card_in_dashboard_page() {
		String Activedeals_Card_Details = getText(pom.Quotation);
		int Count = Integer.parseInt(Activedeals_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Dashboard Quotation totalCard Count: " + Count);
		click(pom.ClicksReport);
		click(pom.Clicksales);
		String Count2 = getText(pom.ClickQuotation);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Reports Field Quotation card: " + size);
		Assert.assertEquals(Count, size);
		click(pom.Dashboard);

	}

	@When("User Compares and Validates the Pending card in Dashboard page")
	public void user_compares_and_validates_the_pending_card_in_dashboard_page() {

	}

//MYLEADS
	@Given("User is on My leads page  in CRM sales panel")
	public void user_is_on_my_leads_page_in_crm_sales_panel() {
		click(pom.myleads);

	}

	@When("User is select All status filter")
	public void user_is_select_all_status_filter() {
		click(pom.clickallstatus);
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}
	}

	@When("User is select new filter section")
	public void user_is_select_new_filter_section() {
		selectDropdownByValue(pom.clickallstatus, "new");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}

	}

	@When("User is select Followup filter section")
	public void user_is_select_followup_filter_section() {

		selectDropdownByValue(pom.clickallstatus, "Followup");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}

	}

	@When("User is Select Appointment filter section")
	public void user_is_select_appointment_filter_section() {
		selectDropdownByValue(pom.clickallstatus, "Appointment");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}

	}

	@When("User is select Converted filter section")
	public void user_is_select_converted_filter_section() {
		selectDropdownByValue(pom.clickallstatus, "converted");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}

	}

	@When("User is select Closed filter section")
	public void user_is_select_closed_filter_section() {
		selectDropdownByValue(pom.clickallstatus, "Closed");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}
	}

	@When("User is select ALL status filter section")
	public void user_is_select_all_status_filter_section() {
		selectDropdownByValue(pom.clickallstatus, "All Status");
		if (pom.leads.isDisplayed()) {
			System.out.println("Total leads count:" + pom.leads.getText());
		} else {
			System.out.println("NO data found");
		}
	}

	@When("User Clicks viewaction in leads table")
	public void user_clicks_viewaction_in_leads_table() {
		click(pom.ViewActions);
	}

	@When("User Cliks viewaction cancel button in customerdetails")
	public void user_cliks_viewaction_cancel_button_in_customerdetails() throws InterruptedException {
		Thread.sleep(2000);
		click(pom.Viewactionclosed);
	}

	@Given("User clicks on search bar in Myleads section")
	public void user_clicks_on_search_bar_in_myleads_section() {
		waitForVisibility(pom.myleadssearchbar);
		click(pom.myleadssearchbar);
	}

	@When("User enters {string} in search bar myleads section")
	public void user_enters_in_search_bar_myleads_section(String Search) {
		clear(pom.myleadssearchbar);
		sendKeys(pom.myleadssearchbar, Search);

	}

	@Then("System outprint if all the entered details  valid  {string} in Leads section")
	public void system_outprint_if_all_the_entered_details_valid_in_leads_section(String status) {

		if (status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.ValidMsg1.getText());
		} else {
			System.out.println("Entered details are valid ");
			if (pom.leads.isDisplayed()) {
				System.out.println("Total leads count:" + pom.leads.getText());
				int Size = pom.leadsname.size();
				System.out.println("leadsname=-->" + Size);

			} else {

			}
		}
		clear(pom.myleadssearchbar);
	}

	@When("User Cliks Show5 dropdown")
	public void user_cliks_show5_dropdown() {
		click(pom.showdropdown);
	}

	@When("User is select Show5  customer details in Leads table")
	public void user_is_select_show5_customer_details_in_leads_table() {
		selectDropdownByValue(pom.showdropdown, "5");
		int Size = pom.tablecount.size();
		System.out.println("leadscount=-->" + Size);
	}

	@When("User is select Show10  customer details in Leads table")
	public void user_is_select_show10_customer_details_in_leads_table() {
		selectDropdownByValue(pom.showdropdown, "10");

		int Size = pom.tablecount.size();
		System.out.println("leadscount=-->" + Size);
	}

	@When("User is select Show15  customer details in Leads table")
	public void user_is_select_show15_customer_details_in_leads_table() {
		selectDropdownByValue(pom.showdropdown, "20");

		int Size = pom.tablecount.size();
		System.out.println("leadscount=-->" + Size);
	}

	@When("User is select Show20  customer details in Leads table")
	public void user_is_select_show20_customer_details_in_leads_table() {
		selectDropdownByValue(pom.showdropdown, "50");

		int Size = pom.tablecount.size();
		System.out.println("leadscount=-->" + Size);
		Scrollup();
	}

	@Given("User Clicks Next button in customer details in Leads table")
	public void user_clicks_next_button_in_customer_details_in_leads_table() {
		click(pom.Nextbutton);

	}

	@Given("User Clicks preview button in customer details in Leads table")
	public void user_clicks_preview_button_in_customer_details_in_leads_table() {
		click(pom.previewbutton);
	}

	@Given("User clicks Forwardbutton in customer details in Leads table")
	public void user_clicks_forwardbutton_in_customer_details_in_leads_table() {
		click(pom.forwardbutton);
	}

	@Given("User Clicks Backward button in customer details in Leads table")
	public void user_clicks_backward_button_in_customer_details_in_leads_table() {
		click(pom.backwardbutton);
		selectDropdownByValue(pom.showdropdown, "5");
		

	}

//Customers 

	@Given("User is on Customers field")
	public void user_is_on_customers_field() {
		click(pom.Clickcustomers);

	}

	@When("User Clicks all status Dropdown in Customers field")
	public void user_clicks_all_status_dropdown_in_customers_field() {
		click(pom.clickallstatus2);
		int Size = pom.Totalallcards.size();
		System.out.println("Customers count in all status=-->" + Size);

	}

	@When("User Clicks Active Customers in all status Dropdown")
	public void user_clicks_active_customers_in_all_status_dropdown() {
		waitForVisibility(pom.Activecustomers);
		click(pom.Activecustomers);
		int Size = pom.Totalallcards.size();
		System.out.println("Active customers count=-->" + Size);
		click(pom.clickallstatus2);
	}

	@When("User clicks InActive Customers In all status Dropdown")
	public void user_clicks_in_active_customers_in_all_status_dropdown() throws InterruptedException {
		Thread.sleep(2000);
		waitForVisibility(pom.InactiveCustomers);
		click(pom.InactiveCustomers);
		int Size = pom.Totalallcards.size();
		System.out.println("InActive customers count=-->" + Size);

	}

	@When("User Clicks All status Dropdown")
	public void user_clicks_all_status_dropdown() {
//		click(pom.clickallstatus2);

	}

	@When("User Clicks View button in customers details")
	public void user_clicks_view_button_in_customers_details() {
		waitForVisibility(pom.View_button_customers);
		click(pom.View_button_customers);
	}

	@When("User Clicks View button inside deals section")
	public void user_clicks_view_button_inside_deals_section() {

		click(pom.View_button_Deals);

		int Size = pom.View_button_Deals_count.size();
		System.out.println("View button Deals count=-->" + Size);
	}

	@When("User Clicks View button Inside Quotation section")
	public void user_clicks_view_button_inside_quotation_section() {
		click(pom.View_button_Quotation);
		int Size = pom.View_button_Quotation_count.size();
		System.out.println("View button Quotation count=-->" + Size);
	}

	@When("User Clicks view button Inside Orders Section")
	public void user_clicks_view_button_inside_orders_section() {
		click(pom.View_button_Orders);
		int Size = pom.View_button_Orders_Count.size();
		System.out.println("View button Orders count=-->" + Size);

	}

	@When("User Clicks View button Inside Tickets section")
	public void user_clicks_view_button_inside_tickets_section() {
		click(pom.View_button_Tickets);
		int Size = pom.View_button_Tickets_Count.size();
		System.out.println("View button Orders count=-->" + Size);
	}

	@When("User Clicks Cancel button in customers details")
	public void user_clicks_cancel_button_in_customers_details() {
		click(pom.Cancel_view_button);
	}

	@Given("User clicks on search bar in Customers field")
	public void user_clicks_on_search_bar_in_customers_field() {
		click(pom.Customerssearch);

	}

	@When("User enters {string} in search bar Customers field")
	public void user_enters_in_search_bar_customers_field(String Search) {

		sendKeys(pom.Customerssearch, Search);

	}

	@Then("System outprint if all the entered details  valid  {string} in  Customers section")
	public void system_outprint_if_all_the_entered_details_valid_in_customers_section(String status) {

		if (pom.Customerssearch.isDisplayed()) {
			System.out.println(pom.Customerssearch.getText());
		} else {
			System.out.println("NO data found");
		}

		int Size = pom.Searchgettext.size();
		System.out.println(" customers count=-->" + Size);
		clear(pom.Customerssearch);
		Scrollup();
	}

	// Followup

	@Given("User is on Followup field")
	public void user_is_on_followup_field() {
		waitForVisibility(pom.Clickfollowup);
		click(pom.Clickfollowup);
	}

	@When("User clicks on Totalfollowup in Followup field")
	public void user_clicks_on_totalfollowup_in_followup_field() {
		waitForVisibility(pom.clicktotalfollowup);
		click(pom.clicktotalfollowup);

	}

	@When("User Compares and Validates the Total Followup card in Followup page")
	public void user_compares_and_validates_the_total_followup_card_in_followup_page() {
		String Followup_Card_Details = getText(pom.clicktotalfollowup);
		int Count = Integer.parseInt(Followup_Card_Details.replaceAll("\\D", ""));
		System.out.println(" Followup totalCard Count: " + Count);
		String Count2 = getText(pom.total_followup);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Follow-Up Schedules: " + size);
		Assert.assertEquals(Count, size);

		int Size = pom.count_of_Total_Followup.size();
		System.out.println(" customers count=-->" + Size);

	}

	@When("User giving data in the Requirement input field")
	public void user_giving_data_in_the_requirement_input_field() {
		waitForVisibility(pom.Requirement_Follow_up);
		click(pom.Requirement_Follow_up);
		sendKeys(pom.Requirement_Follow_up, "Customer Interest in product,but need some time");

	}

	@When("User Giving data in the Notes Input field")
	public void user_giving_data_in_the_notes_input_field() {
		waitForVisibility(pom.Notes_follow_up);
		click(pom.Notes_follow_up);
		sendKeys(pom.Notes_follow_up, "Hi!! This Sneha");

	}

	@When("User clicks completed button")
	public void user_clicks_completed_button() {
		click(pom.Completed_Followup);
	}

	@When("User Compares and Validates the Completed card  Followup page")
	public void user_compares_and_validates_the_completed_card_followup_page() {

		String Count2 = getText(pom.Completed_card);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Follow-Up Schedules: " + size);

	}

	@Given("User clicks on search bar in Follow-up field")
	public void user_clicks_on_search_bar_in_follow_up_field() {
		Scrollup();
		waitForVisibility(pom.Follow_up_search);
		click(pom.Follow_up_search);
	}

	@When("User enters {string} in search bar Follow-up field")
	public void user_enters_in_search_bar_follow_up_field(String Search) {
		waitForVisibility(pom.Follow_up_search);
		clear(pom.Follow_up_search);
		sendKeys(pom.Follow_up_search, Search);

	}

	@Then("System outprint if all the entered details  valid  {string} in Follow-up section")
	public void system_outprint_if_all_the_entered_details_valid_in_follow_up_section(String status) {

		if (status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Follow_up_result.getText());
		} else {
			System.out.println("Entered details are valid ");

		}

		int Size = pom.follow_up_total.size();
		System.out.println(" customers count=-->" + Size);
	}

//Orders

	@Given("User is on Orders field")
	public void user_is_on_orders_field() {
		click(pom.Orders);
	}

	@When("User clicks on All status Dropdown in orders field")
	public void user_clicks_on_all_status_dropdown_in_orders_field() {
		click(pom.All_status_dropdown_orders);

	}

	@When("User clicks on New Dropdown in orders field")
	public void user_clicks_on_new_dropdown_in_orders_field() {
		selectDropdownByIndex(pom.All_status_dropdown_orders, 1);
		int Size = pom.New_drop_down.size();
		System.out.println(" Orders count=-->" + Size);

	}

	@When("User clicks on Processing Dropdown in orders field")
	public void user_clicks_on_processing_dropdown_in_orders_field() {
		selectDropdownByIndex(pom.All_status_dropdown_orders, 2);

		int Size = pom.Processing_drop_down.size();
		System.out.println(" Orders count=-->" + Size);

	}

	@When("User clicks on Completed Dropdown in orders field")
	public void user_clicks_on_completed_dropdown_in_orders_field() {
		selectDropdownByIndex(pom.All_status_dropdown_orders, 3);
		int Size = pom.Completed_drop_down.size();
		System.out.println(" Orders count=-->" + Size);
	}

	@When("User clicks on Cancelled Dropdown in orders field")
	public void user_clicks_on_cancelled_dropdown_in_orders_field() {
		selectDropdownByIndex(pom.All_status_dropdown_orders, 4);
		int Size = pom.Cancelled_drop_down.size();
		System.out.println(" Orders count=-->" + Size);
		click(pom.Clickcustomers);
		click(pom.Orders);
	}

	@When("User clicks on Alluser dropdown in orders field")
	public void user_clicks_on_alluser_dropdown_in_orders_field() {
		selectDropdownByIndex(pom.All_status_dropdown_orders, 0);

		int Size = pom.All_status.size();
		System.out.println(" Orders count=-->" + Size);
	}

	@Given("User clicks on search bar in Orders field")
	public void user_clicks_on_search_bar_in_orders_field() {
		click(pom.search_for_orders);
	}

	@When("User enters {string} in search bar  Orders field")
	public void user_enters_in_search_bar_orders_field(String Search) {
		clear(pom.search_for_orders);
		sendKeys(pom.search_for_orders, Search);

	}

	@Then("System outprint if all the entered details  valid  {string} in Orders section")
	public void system_outprint_if_all_the_entered_details_valid_in_orders_section(String status) {
		if (status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.invalid_search_order.getText());
		} else {
			System.out.println("Entered details are valid ");
			int Size = pom.table_count_in_orders.size();
			System.out.println(" Orders count=-->" + Size);
			clear(pom.search_for_orders);
		}

	}

	@Given("User clicks on Show5 Dropdown in order section")
	public void user_clicks_on_show5_dropdown_in_order_section() {

		click(pom.Show5_dropdown_orders);
		selectDropdownByValue(pom.Show5_dropdown_orders, "5");

//		int Size = pom.table_count_in_orders.size();
//		System.out.println(" Orders count=-->" + Size);
	}

	@When("User clicks on next page button in customer details in order table")
	public void user_clicks_on_next_page_button_in_customer_details_in_order_table() {

//		click(pom.Next_button_orders);
	}

	@When("User clicks on preview page button in customer details in order table")
	public void user_clicks_on_preview_page_button_in_customer_details_in_order_table() {
//		click(pom.preview_button_orders);
	}

	@When("User Clicks Backward button in customer details in order table")
	public void user_clicks_backward_button_in_customer_details_in_order_table() {
//		click(pom.backward_button_orders);
	}

	@When("User clicks Forward button in customer details in order table")
	public void user_clicks_forward_button_in_customer_details_in_order_table() {
//		click(pom.forwardbutton);
	}

	@When("User clicks on Show10 Dropdown in order section")
	public void user_clicks_on_show10_dropdown_in_order_section() {
		selectDropdownByValue(pom.Show5_dropdown_orders, "10");

	}

	@When("User clicks on Show20 Dropdown in order section")
	public void user_clicks_on_show20_dropdown_in_order_section() {
		selectDropdownByValue(pom.Show5_dropdown_orders, "20");

	}

	@When("User clicks on Show50 Dropdown in order section")
	public void user_clicks_on_show50_dropdown_in_order_section() {
		selectDropdownByValue(pom.Show5_dropdown_orders, "50");
		Scrollup();
	}
///Quotation

	@Given("User is on  quotation  page")
	public void user_is_on_quotation_page() {
		click(pom.Click_Quotation);

	}

	@When("User clicks on Create Quotation in quotation field")
	public void user_clicks_on_create_quotation_in_quotation_field() {
		click(pom.click_create_Quotation);
	}

	@Given("User clicks on select dropdown in create quotation")
	public void user_clicks_on_select_dropdown_in_create_quotation() {
		click(pom.Click_select);
		selectDropdownByIndex(pom.Click_select, 2);
	}

	@When("User enters a email {string}  email field in create quotation")
	public void user_enters_a_email_email_field_in_create_quotation(String Email) {
		sendKeys(pom.Enter_Email, Email);
	}

	@When("User Enters a Mobile number {string} in mobile number field")
	public void user_enters_a_mobile_number_in_mobile_number_field(String MobileNumber) {
		sendKeys(pom.Enter_phonenumber, MobileNumber);
	}

	@When("User Enters Data Issued {string} in create quotation")
	public void user_enters_data_issued_in_create_quotation(String DataIssued) {
		sendKeys(pom.Enter_Date_Issued, DataIssued);
	}

	@When("User enters Valid Until {string} in create quotation")
	public void user_enters_valid_until_in_create_quotation(String ValidUntil) {
		sendKeys(pom.Enter_Valid_until, ValidUntil);
	}

	@When("User enters Notes {string} in create quotation")
	public void user_enters_notes_in_create_quotation(String Notes) {
		sendKeys(pom.Enter_Notes, Notes);
	}

	@When("User enters TermsandConditions {string} in Create quotation")
	public void user_enters_termsand_conditions_in_create_quotation(String TermsandConditions) {
		sendKeys(pom.Enter_Termsandcondition, TermsandConditions);
	}

	@When("User clicks Add item in create quotation")
	public void user_clicks_add_item_in_create_quotation() {
		click(pom.Enter_Additem);
	}

	@When("User enters Item name {string} in add item")
	public void user_enters_item_name_in_add_item(String Itemname) {
		sendKeys(pom.Enter_item_name, Itemname);
	}

	@When("User enters Quantitity in add item")
	public void user_enters_quantitity_in_add_item() {

	}

	@When("User enters Unit price in add item")
	public void user_enters_unit_price_in_add_item() {

	}

	@When("User Clicks Create quotation button")
	public void user_clicks_create_quotation_button() {
		click(pom.Click_Create);
	}

	@Given("User clicks on search bar in Quotation field")
	public void user_clicks_on_search_bar_in_quotation_field() {
		click(pom.Quotation_search);
	}

	@When("User enters {string} in search bar  Quotation field")
	public void user_enters_in_search_bar_quotation_field(String Search) {
		sendKeys(pom.Quotation_search, Search);
	}

	@Then("System outprint if all the entered details  valid  {string} in Quotation section")
	public void system_outprint_if_all_the_entered_details_valid_in_quotation_section(String status) {
		if (status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Invalid_message.getText());
		} else {
			System.out.println("Entered details are valid ");
			int Size = pom.Quotation_Table_count.size();
			System.out.println(" Quotation count=-->" + Size);
			clear(pom.search_for_orders);
		}
	}

	@Given("User clicks on All status Dropdown in Quotation field")
	public void user_clicks_on_all_status_dropdown_in_quotation_field() {
		click(pom.Quotation_Show5_Dropdown);
		selectDropdownByIndex(pom.Quotation_Show5_Dropdown, 3);
		Scrollup();
		click(pom.Click_Allstatus_Quotation);
	}

	@When("User select Draft  Dropdown in Quotation field")
	public void user_select_draft_dropdown_in_quotation_field() {
		selectDropdownByIndex(pom.Click_Allstatus_Quotation, 1);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@When("User select Sent Dropdown in Quotation field")
	public void user_select_sent_dropdown_in_quotation_field() {
		selectDropdownByIndex(pom.Click_Allstatus_Quotation, 2);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@When("User Select Approved in Quotation field")
	public void user_select_approved_in_quotation_field() {
		selectDropdownByIndex(pom.Click_Allstatus_Quotation, 3);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@When("User Select Rejected in Quotation field")
	public void user_select_rejected_in_quotation_field() {
		selectDropdownByIndex(pom.Click_Allstatus_Quotation, 4);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@When("User  Select All status Dropdown")
	public void user_select_all_status_dropdown() {
		selectDropdownByIndex(pom.Click_Allstatus_Quotation, 0);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@Given("User clicks on View button in Total Quotation Table")
	public void user_clicks_on_view_button_in_total_quotation_table() {
		Scrollupanddown(pom.Quotatin_View_button);
		Scrollup();

		click(pom.Quotatin_View_button);
	}

	@Given("User Clicks on Create offer button in Quotation details page")
	public void user_clicks_on_create_offer_button_in_quotation_details_page() {

		click(pom.CLick_create_order);
	}

	@When("User Enters Expected date {string} in Create Order from Quotation page")
	public void user_enters_expected_date_in_create_order_from_quotation_page(String Expecteddate) {
		sendKeys(pom.View_Expected_date, Expecteddate);
	}

	@When("User Select delivery address {string} in Create Order from Quotation")
	public void user_select_delivery_address_in_create_order_from_quotation(String deliveryaddress) {
		sendKeys(pom.Delivery_address, deliveryaddress);
		selectDropdownByIndex(pom.Shipping_Method, 2);
	}

	@When("User Select Payment Information in Create Order from Quotation")
	public void user_select_payment_information_in_create_order_from_quotation() {
		clickCheckBox(pom.Payment_Information);
	}

	@When("User Enters Purchase Order Number {string} in Create Order from Quotation")
	public void user_enters_purchase_order_number_in_create_order_from_quotation(String PurchaseOrderNumber) {
		sendKeys(pom.Enter_PO_Number, PurchaseOrderNumber);
	}

	@When("User Enters Special Instructions {string} in Create Order from Quotation")
	public void user_enters_special_instructions_in_create_order_from_quotation(String SpecialInstructions) {
		sendKeys(pom.Special_Instructions, SpecialInstructions);
	}

	@When("User Clicks on Create Order in in Create Order from Quotation")
	public void user_clicks_on_create_order_in_in_create_order_from_quotation() throws InterruptedException {
		click(pom.Create_Order);

	}

	@Then("Enters all valid details it navigate to the next page {string} in Quotation field")
	public void enters_all_valid_details_it_navigate_to_the_next_page_in_quotation_field(String Status)
			throws InterruptedException {
		if (Status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Invalid_Quotation_create.getText());
		} else {
			System.out.println("Entered details are valid ");
		}
		Thread.sleep(3000);
		click(pom.cancel);
	}

	@Given("User Clicks Downloadpdf in Quotation details page")
	public void user_clicks_downloadpdf_in_quotation_details_page() {
		click(pom.Download_Pdf);
	}

	@When("User clicks Send email in Quotation details page")
	public void user_clicks_send_email_in_quotation_details_page() throws InterruptedException {
		Thread.sleep(2000);
		click(pom.Send_Email);
		click(pom.Cancel_button);
		Scrollupanddown(pom.Click_approved_button);
		Scrollup();

	}

	@When("User Clicks on Approved button in Total Quotation Table")
	public void user_clicks_on_approved_button_in_total_quotation_table() {
		click(pom.Click_approved_button);
		click(pom.Click_Approved);
	}

	@When("User Clicks Rejected Button in total Quotation Table")
	public void user_clicks_rejected_button_in_total_quotation_table() {

		click(pom.Click_Rejected_button);
		click(pom.Click_Rejected);
		Scrollupanddown(pom.Quotation_Show5_Dropdown);
		Scrollup();
	}

	@Given("User clicks on Show5 Dropdown in Quotation field")
	public void user_clicks_on_show5_dropdown_in_quotation_field() {
		click(pom.Quotation_Show5_Dropdown);
		selectDropdownByIndex(pom.Quotation_Show5_Dropdown, 0);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@Given("User Clicks on Next button in Quotation field")
	public void user_clicks_on_next_button_in_quotation_field() {
		click(pom.Quotation_next_button);
	}

	@Given("User clicks on Preview button in Quotation field")
	public void user_clicks_on_preview_button_in_quotation_field() {
		click(pom.Quotation_Preview_button);
	}

	@Given("User Clicks on Backward button in Quotation field")
	public void user_clicks_on_backward_button_in_quotation_field() {
		click(pom.backward_button_orders);
	}

	@Given("User Clicks on Forward button in Quotation field")
	public void user_clicks_on_forward_button_in_quotation_field() {
		click(pom.farward_button_orders);
	}

	@Given("User clicks on Show10 Dropdown in Quotation field")
	public void user_clicks_on_show10_dropdown_in_quotation_field() {
		selectDropdownByIndex(pom.Quotation_Show5_Dropdown, 1);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@Given("User Clicks on Show20 Dropdown in Quotation field")
	public void user_clicks_on_show20_dropdown_in_quotation_field() {
		selectDropdownByIndex(pom.Quotation_Show5_Dropdown, 2);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
	}

	@Given("User Clicks on Show50 Dropdown in Quotation field")
	public void user_clicks_on_show50_dropdown_in_quotation_field() {
		selectDropdownByIndex(pom.Quotation_Show5_Dropdown, 3);
		int Size = pom.Quotation_Table_count.size();
		System.out.println(" Quotation count=-->" + Size);
		Scrollup();
		;
	}

	/// DEALS

	@Given("User is click on Deals Field")
	public void user_is_click_on_deals_field() {
		click(pom.Click_Deals);
	}

	@When("User is on Deals Field")
	public void user_is_on_deals_field() {

	}

	@When("User clicks on Create deals in deals field")
	public void user_clicks_on_create_deals_in_deals_field() {
		click(pom.Click_Add_Deals);
	}

	@Given("User enters Customers name {string} in Add new deals")
	public void user_enters_customers_name_in_add_new_deals(String Customersname) {
		sendKeys(pom.Enter_Customers_name, Customersname);
	}

	@When("User enters Deal name {string} in Add new deals")
	public void user_enters_deal_name_in_add_new_deals(String Dealname) {

		sendKeys(pom.Enter_Deals_Name, Dealname);
	}

	@When("User enters Deal value {string} in Add new deals")
	public void user_enters_deal_value_in_add_new_deals(String Dealvalue) {
		sendKeys(pom.Enter_Deals_Value, Dealvalue);
	}

	@When("User Select stage in Add new deals")
	public void user_select_stage_in_add_new_deals() {
		click(pom.Select_Deals);
		click(pom.Select_new);

	}

	@When("User Enters Probability {string} in Add new deals")
	public void user_enters_probability_in_add_new_deals(String Probability) {
		sendKeys(pom.Enter_probability, Probability);
	}

	@When("User enters Expected Close Date {string} in Add new deals")
	public void user_enters_expected_close_date_in_add_new_deals(String ExpectedCloseDate) {
		sendKeys(pom.Enter_Expected_close_Date, ExpectedCloseDate);
	}

	@When("User enters Notes {string} in Add new deals")
	public void user_enters_notes_in_add_new_deals(String Notes) {
		sendKeys(pom.Enter_Notes_deals, Notes);
	}

	@When("User clicks on Add deals")
	public void user_clicks_on_add_deals() {
		click(pom.Click_Add);
	}

	@Given("User Compares and Validates the Total Pipeline in deals field")
	public void user_compares_and_validates_the_total_pipeline_in_deals_field() {
		int Totalamount = 0;
		String Text1 = getText(pom.Compares_Total_Pipeline);
		int amount1 = Integer.parseInt(Text1.substring(Text1.indexOf("$") + 1).replace(",", ""));
		System.out.println(amount1);
		Totalamount += amount1;
		String Text2 = getText(pom.Proposal_Total_pipline);
		int amount2 = Integer.parseInt(Text2.substring(Text2.indexOf("$") + 1).replace(",", ""));
		System.out.println(amount2);
		Totalamount += amount2;
		String Text3 = getText(pom.Negotiation_Total_pipline);
		int amount3 = Integer.parseInt(Text3.substring(Text3.indexOf("$") + 1).replace(",", ""));
		System.out.println(amount3);
		Totalamount += amount3;
		String Text4 = getText(pom.Won_Total_pipline);
		int amount4 = Integer.parseInt(Text4.substring(Text4.indexOf("$") + 1).replace(",", ""));
		System.out.println(amount4);
		Totalamount += amount4;
		String Text5 = getText(pom.Lost_Total_pipline);
		int amount5 = Integer.parseInt(Text5.substring(Text5.indexOf("$") + 1).replace(",", ""));
		System.out.println(amount5);
		Totalamount += amount5;
		System.out.println("Total Pipeline in Table  :" + Totalamount);

		String Count2 = getText(pom.Total_Pipe_line);
		int size = Integer.parseInt(Count2.replaceAll("\\D", ""));
		System.out.println(" Total Pipeline : " + size);
		Assert.assertEquals(Totalamount, size);

	}

	@When("User Compares and Validates the Won deals in deals field")
	public void user_compares_and_validates_the_won_deals_in_deals_field() {

		String Followup_Card_Details = getText(pom.total_won);
		int Count = Integer.parseInt(Followup_Card_Details.replaceAll("\\D", ""));
		System.out.println(" won Count: " + Count);
		String Count2 = getText(pom.Won_Total_pipline);
		int size1 = Integer.parseInt(Count2.substring(Count2.indexOf("$") + 1).replace(",", ""));
		System.out.println(" Won count in table: " + size1);
		Assert.assertEquals(Count, size1);
	}

	@When("User Compares and Validates the Open Deals in deals field")
	public void user_compares_and_validates_the_open_deals_in_deals_field() {
		int Totalcount = 0;
		String Text1 = getText(pom.new_total);
		int Count1 = Integer.parseInt(Text1.replaceAll("\\D", ""));
		System.out.println(Count1);
		Totalcount += Count1;
		String Text2 = getText(pom.proposal_total);
		int Count2 = Integer.parseInt(Text2.replaceAll("\\D", ""));
		System.out.println(Count2);
		Totalcount += Count2;
		String Text3 = getText(pom.Negotiation_total);
		int Count3 = Integer.parseInt(Text3.replaceAll("\\D", ""));
		System.out.println(Count3);
		Totalcount += Count3 ;
		System.out.println("Total open deals in Table  :" + Totalcount);

		String Count4 = getText(pom.Open_card);
		int size = Integer.parseInt(Count4.replaceAll("\\D", ""));
		System.out.println(" Total Pipeline : " + size);
		Assert.assertEquals(size, Totalcount);

	}
	@When("User drag and drop the card from new to won")
	public void user_drag_and_drop_the_card_from_new_to_won() {
	   
		Dragdrop(pom.drog, pom.drop);

	}

	@When("User see the updated count")
	public void user_see_the_updated_count() {
	    
	}

	@When("User Clicks All status dropdown in Deals field")
	public void user_clicks_all_status_dropdown_in_deals_field() {
		Scrollup();
		click(pom.All_Status_Deals_);
	}

	@When("User clicks New dropdown in Deals field")
	public void user_clicks_new_dropdown_in_deals_field() {
		click(pom.new_dropdown);
		String Text1 = getText(pom.new_total);
		int Count1 = Integer.parseInt(Text1.replaceAll("\\D", ""));
		System.out.println("New deals count :"+Count1);
		click(pom.All_Status_Deals_);
	}

	@When("User clicks on Proposal dropdown in Deals field")
	public void user_clicks_on_proposal_dropdown_in_deals_field() {
	    click(pom.proposal_dropdown);
	    String Text2 = getText(pom.proposal_total);
		int Count2 = Integer.parseInt(Text2.replaceAll("\\D", ""));
		System.out.println("Proposal deals count :"+Count2);
		click(pom.All_Status_Deals_);
	}
	@When("User clicks Negosiation dropdown in Deals field")
	public void user_clicks_negosiation_dropdown_in_deals_field() {
		click(pom.Negotiation_dropdown);
		String Text3 = getText(pom.Negotiation_total);
		int Count3 = Integer.parseInt(Text3.replaceAll("\\D", ""));
		System.out.println("Negotiation deals count :"+Count3);
		click(pom.All_Status_Deals_);
	}

	@When("User clicks Won dropdown in Deals field")
	public void user_clicks_won_dropdown_in_deals_field() {
		click(pom.Won_dropdown);
		String Text4 = getText(pom.Won_total);
		int Count4 = Integer.parseInt(Text4.replaceAll("\\D", ""));
		System.out.println("Won deals count :"+Count4);
		click(pom.All_Status_Deals_);
	}

	@When("User clicks Lost dropdown in Deals field")
	public void user_clicks_lost_dropdown_in_deals_field() {
		click(pom.Lost_dropdown);
		String Text5 = getText(pom.Lost_total);
		int Count5 = Integer.parseInt(Text5.replaceAll("\\D", ""));
		System.out.println("Lost deals count :"+Count5);
		click(pom.All_Status_Deals_);
	}

	@When("User clicks All status in Deals field")
	public void user_clicks_all_status_in_deals_field() throws InterruptedException {
		
		click(pom.All_status_dropdown_deals);
		int Totalcount = 0;
		String Text1 = getText(pom.new_total);
		int Count1 = Integer.parseInt(Text1.replaceAll("\\D", ""));
		System.out.println(Count1);
		Totalcount += Count1;
		String Text2 = getText(pom.proposal_total);
		int Count2 = Integer.parseInt(Text2.replaceAll("\\D", ""));
		System.out.println(Count2);
		Totalcount += Count2;
		String Text3 = getText(pom.Negotiation_total);
		int Count3 = Integer.parseInt(Text3.replaceAll("\\D", ""));
		System.out.println(Count3);
		Totalcount += Count3 ;
		
		String Text4 = getText(pom.Won_total);
		int Count4 = Integer.parseInt(Text4.replaceAll("\\D", ""));
		System.out.println(Count4);
		Totalcount += Count4 ;
		String Text5 = getText(pom.Lost_total);
		int Count5 = Integer.parseInt(Text5.replaceAll("\\D", ""));
		System.out.println(Count5);
		Totalcount += Count5 ;
		System.out.println("Total All deals in Table  :" + Totalcount);
		
	}

	@Given("User clicks on search bar in Deals field")
	public void user_clicks_on_search_bar_in_deals_field() {
		click(pom.Searchbar_deals);
	}

	@When("User enters {string} in search bar  Deals field")
	public void user_enters_in_search_bar_deals_field(String Search) {
	   
		sendKeys(pom.Searchbar_deals, Search);
		int Totalcount = 0;
		String Text1 = getText(pom.new_total);
		int Count1 = Integer.parseInt(Text1.replaceAll("\\D", ""));
		System.out.println(Count1);
		Totalcount += Count1;
		String Text2 = getText(pom.proposal_total);
		int Count2 = Integer.parseInt(Text2.replaceAll("\\D", ""));
		System.out.println(Count2);
		Totalcount += Count2;
		System.out.println("Total All deals in Table  :" + Totalcount);
		
		Scrollup();
		
	}

//Support
	
	@Given("User clicks on Support field")
	public void user_clicks_on_support_field() {
	   click(pom.Click_Support);
	}

	@When("User is on Support field")
	public void user_is_on_support_field() {
	   
	}

	@When("User clicks on Create ticket in support field")
	public void user_clicks_on_create_ticket_in_support_field() {
	    click(pom.Click_Create_Ticktet);
	}

	@Given("User enters Customer name {string} in create tickets")
	public void user_enters_customer_name_in_create_tickets(String Customername) {
	sendKeys(pom.Customer_name_support, Customername);
	}

	@When("User clicks on select Category dropdown in create tickets")
	public void user_clicks_on_select_category_dropdown_in_create_tickets() {
	  click(pom.Select_Category_support);
	  selectDropdownByIndex(pom.Select_Category_support, 1);
	}

	@When("User clicks on Select Priority dropdown in create tickets")
	public void user_clicks_on_select_priority_dropdown_in_create_tickets() {
		click(pom.Select_Priority_Support);
		selectDropdownByIndex(pom.Select_Priority_Support, 1);
	}

	@When("User Clicks Assigned to dropdown in create tickets")
	public void user_clicks_assigned_to_dropdown_in_create_tickets() {
	  click(pom.Select_Assignto_Support);
	  selectDropdownByIndex(pom.Select_Assignto_Support, 1);
	}

	@When("User enters Description {string} in Create tickets")
	public void user_enters_description_in_create_tickets(String Description) {
	  sendKeys(pom.Enter_Discription_Support, Description);
	}

	@When("User enters Notes {string} in create tickets")
	public void user_enters_notes_in_create_tickets(String Notes) {
	   sendKeys(pom.Enter_Notes_Support, Notes);
	}

	@When("User clicks on Open Update status in create ticket")
	public void user_clicks_on_open_update_status_in_create_ticket() {
	    click(pom.Click_Open_Update_Status);
	}

	@When("User clicks on Inprogress Update status in create ticket")
	public void user_clicks_on_inprogress_update_status_in_create_ticket() {
	   click(pom.Click_Inprogress_Update_Status);
	}

	@When("User clicks on Resolved Update status in create ticket")
	public void user_clicks_on_resolved_update_status_in_create_ticket() {
	    click(pom.Click_Resolved_Update_Status);
	}

	@When("User clicks on Onhold Update status in create ticket")
	public void user_clicks_on_onhold_update_status_in_create_ticket() {
	   click(pom.Click_Onhold_Update_Status);
	}

	@When("User clicks on Closed Update status in create ticket")
	public void user_clicks_on_closed_update_status_in_create_ticket() {
	    click(pom.Click_Closed_Update_Status);
	    click(pom.Click_Open_Update_Status);
	}

	@When("User Upload to the Ticket")
	public void user_upload_to_the_ticket() throws AWTException {
		uploadRobot1(pom.Click_Add_attachment, "\"C:\\Users\\Admin\\Downloads\\Q-1780031095335.pdf\"");
	}

	@When("User clicks on Create ticket button")
	public void user_clicks_on_create_ticket_button() {
	   click(pom.Click_Create_Ticktet_support);
	}

	@Given("User  clicks on All status dropdown in Support field")
	public void user_clicks_on_all_status_dropdown_in_support_field() {
	    click(pom.Click_All_Status_Support);
	    String Text = getText(pom.Total_Tickets_Support);
		int Count = Integer.parseInt(Text.replaceAll("\\D", ""));
		System.out.println("All status Count Before:"+Count);
		
	}

	@When("User Select on Open dropdown in Support field")
	public void user_select_on_open_dropdown_in_support_field() {
	    click(pom.Click_Open_Dropdown_Support);
	    String Text1 = getText(pom.Total_Tickets_Support);
		int Count1 = Integer.parseInt(Text1.replaceAll("\\D", ""));
		System.out.println("Open status Count:"+Count1);
		click(pom.Click_All_Status_Support);
	    
	}

	@When("User Select on Inprogress  dropdown in Support field")
	public void user_select_on_inprogress_dropdown_in_support_field() {
	   click(pom.Click_inprogress_Dropdown_Support);
	   String Text2 = getText(pom.Total_Tickets_Support);
		int Count2 = Integer.parseInt(Text2.replaceAll("\\D", ""));
		System.out.println("Inprogress status Count:"+Count2);
		click(pom.Click_All_Status_Support);
	}

	@When("User Select on Onhold  dropdown in Support field")
	public void user_select_on_onhold_dropdown_in_support_field() {
	    click(pom.Click_Onhold_Dropdown_Support);
	    String Text3 = getText(pom.Total_Tickets_Support);
		int Count3 = Integer.parseInt(Text3.replaceAll("\\D", ""));
		System.out.println("Onhold status Count:"+Count3);
		click(pom.Click_All_Status_Support);
	}

	@When("User Select on Resolved dropdown in Support field")
	public void user_select_on_resolved_dropdown_in_support_field() {
	    click(pom.Click_Resolved_Dropdown_Support);
	    String Text4 = getText(pom.Total_Tickets_Support);
		int Count4 = Integer.parseInt(Text4.replaceAll("\\D", ""));
		System.out.println("Resolved status Count:"+Count4);
		click(pom.Click_All_Status_Support);
		
	}

	@When("User Select on Closed dropdown in Support field")
	public void user_select_on_closed_dropdown_in_support_field() {
	  click(pom.Click_Closed_Dropdown_Support);
	    String Text5 = getText(pom.Total_Tickets_Support);
		int Count5 = Integer.parseInt(Text5.replaceAll("\\D", ""));
		System.out.println("Closed status Count:"+Count5);
		click(pom.Click_All_Status_Support);
	}

	@When("User Select on All status dropdown in Support field")
	public void user_select_on_all_status_dropdown_in_support_field() {
	   click(pom.select_All_Status_Support);
	   String Text6 = getText(pom.Total_Tickets_Support);
		int Count6 = Integer.parseInt(Text6.replaceAll("\\D", ""));
		System.out.println( "All status Count:"+Count6);
		Scrollup();
		click(pom.myleads);
		click(pom.Click_Support);
		
	}

	@Given("User clicks on search bar in  Support  field")
	public void user_clicks_on_search_bar_in_support_field() {
	    click(pom.Search_Bar_support);
	}

	@When("User enters {string} in search bar   Support  field")
	public void user_enters_in_search_bar_support_field(String Search  ) {
	    clear(pom.Search_Bar_support);
		sendKeys(pom.Search_Bar_support, Search);
	}

	@Then("System outprint if all the entered details  valid  {string} in  Support  section")
	public void system_outprint_if_all_the_entered_details_valid_in_support_section(String status) {
//		if (status.equalsIgnoreCase("invalid")) {
//			System.out.println("Validation message: " + pom..getText());
//		} else {
//			System.out.println("Entered details are valid ");
//		}
		
	}
	@Given("User enters Customer name {string} in edit tickets")
	public void user_enters_customer_name_in_edit_tickets(String Customername) {
	    click(pom.Click_edit_button_Support);
	    clear(pom.Customer_name_support);
	    sendKeys(pom.Customer_name_support, Customername);
	}

	@When("User clicks on select Category dropdown in edit tickets")
	public void user_clicks_on_select_category_dropdown_in_edit_tickets() {
		 click(pom.Select_Category_support);
		  selectDropdownByIndex(pom.Select_Category_support, 2);
	}

	@When("User clicks on Select Priority dropdown in edit tickets")
	public void user_clicks_on_select_priority_dropdown_in_edit_tickets() {
		click(pom.Select_Priority_Support);
		selectDropdownByIndex(pom.Select_Priority_Support, 2);
	}

	@When("User Clicks Assigned to dropdown in edit tickets")
	public void user_clicks_assigned_to_dropdown_in_edit_tickets() {
		click(pom.Select_Assignto_Support);
		  selectDropdownByIndex(pom.Select_Assignto_Support, 2);
	}

	@When("User enters Description {string} in edit tickets")
	public void user_enters_description_in_edit_tickets(String Description) {
	    clear(pom.Enter_Discription_Support);
	    sendKeys(pom.Enter_Discription_Support, Description);
	}

	@When("User enters Notes {string} in edit tickets")
	public void user_enters_notes_in_edit_tickets(String Notes) {
	   clear(pom.Enter_Notes_Support);
	   sendKeys(pom.Enter_Notes_Support, Notes);
	}

	@When("User clicks on Open Update status in edit ticket")
	public void user_clicks_on_open_update_status_in_edit_ticket() {
		 click(pom.Click_Open_Update_Status);
	}

	@When("User clicks on Inprogress Update status in edit ticket")
	public void user_clicks_on_inprogress_update_status_in_edit_ticket() {
		 click(pom.Click_Inprogress_Update_Status);
	}

	@When("User clicks on Resolved Update status in edit ticket")
	public void user_clicks_on_resolved_update_status_in_edit_ticket() {
		click(pom.Click_Resolved_Update_Status);
	}

	@When("User clicks on Onhold Update status in edit ticket")
	public void user_clicks_on_onhold_update_status_in_edit_ticket() {
		 click(pom.Click_Onhold_Update_Status);
	}

	@When("User clicks on Closed Update status in edit ticket")
	public void user_clicks_on_closed_update_status_in_edit_ticket() {
		 click(pom.Click_Closed_Update_Status);
		    click(pom.Click_Open_Update_Status);
	}

	@When("User Upload to the Edit Ticket")
	public void user_upload_to_the_edit_ticket() throws AWTException {
		uploadRobot1(pom.Click_Add_attachment, "\"C:\\Users\\Admin\\Downloads\\Q-1780031095335.pdf\"");
	}

	@When("User clicks on Update ticket button")
	public void user_clicks_on_update_ticket_button() {
	   click(pom.Click_Update_Ticket);
	}

	@When("User clicks on Cancel edit button")
	public void user_clicks_on_cancel_edit_button() {
	    
	}

	@Given("User clicks on Show5 dropdown in Support Field")
	public void user_clicks_on_show5_dropdown_in_support_field() {
	    click(pom.Show5_dropdown_Support);
	    selectDropdownByIndex(pom.Show5_dropdown_Support, 0);
	    int Size = pom.Table_Count_Support.size();
		System.out.println(" Support count=-->" + Size);
	}

	@When("User clicks on Show10 dropdown in Support Field")
	public void user_clicks_on_show10_dropdown_in_support_field() {
	    selectDropdownByIndex(pom.Show5_dropdown_Support, 1);
	    int Size = pom.Table_Count_Support.size();
		System.out.println(" Support count=-->" + Size);
	    
	}

	@When("User clicks on Show20 dropdown in Support Field")
	public void user_clicks_on_show20_dropdown_in_support_field() {
	    selectDropdownByIndex(pom.Show5_dropdown_Support, 2);
	    int Size = pom.Table_Count_Support.size();
		System.out.println(" Support count=-->" + Size);
	}

	@When("User clicks on Show50 dropdown in Support Field")
	public void user_clicks_on_show50_dropdown_in_support_field() {
		selectDropdownByIndex(pom.Show5_dropdown_Support, 3);
		int Size = pom.Table_Count_Support.size();
		System.out.println(" Support count=-->" + Size);
		 Scrollup();
	}

	@When("User Clicks on Next button in Support field")
	public void user_clicks_on_next_button_in_support_field() {
		click(pom.Next_Button_Support);
	}

	@When("User clicks on Preview button in Support field")
	public void user_clicks_on_preview_button_in_support_field() {
	    click(pom.Preview_Button_Support);
	}

	@When("User Clicks on Backward button in Support field")
	public void user_clicks_on_backward_button_in_support_field() {
	    click(pom.Backward_button_Support);
	}

	@When("User Clicks on Forward button in Support field")
	public void user_clicks_on_forward_button_in_support_field() {
	   click(pom.Forward_Button_Support);
	  
	}


///Payment Field

	
	
	@Given("User clicks on Payment Field")
	public void user_clicks_on_payment_field() {
	click(pom.Click_Payment);
	}

	@When("User is on Payment field")
	public void user_is_on_payment_field() {
	
	}

	@When("User Compares and Validates the Total invoiced in Payment Field")
	public void user_compares_and_validates_the_total_invoiced_in_payment_field() {
		String Followup_Card_Details = getText(pom.TotalInvoiced);
		int Count = Integer.parseInt(Followup_Card_Details.replaceAll("\\D", ""));
		System.out.println("Payment totalCard Count: " + Count);
		
		List<WebElement> Amountlist=pom.Total_Amount;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Payment total Count in  Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(Count, tabletotal);
	
	}

	@When("User Compares and Validates the Collected in Payment Field")
	public void user_compares_and_validates_the_collected_in_payment_field() {
		String Followup_Card_Details = getText(pom.Collected_Payment);
		int Count = Integer.parseInt(Followup_Card_Details.replaceAll("\\D", ""));
		System.out.println("Collected totalCard Count: " + Count);
		
		List<WebElement> Amountlist=pom.Total_Paid;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Collected paid total Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(Count, tabletotal);
	
	}

	@When("User Compares and Validates the Pending in Payment Field")
	public void user_compares_and_validates_the_pending_in_payment_field() {
		String Followup_Card_Details = getText(pom.Pending_Payment);
		int Count = Integer.parseInt(Followup_Card_Details.replaceAll("\\D", ""));
		System.out.println("Pending totalCard Count: " + Count);
		
		List<WebElement> Amountlist=pom.Total_Pending;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Balance total Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(Count, tabletotal);
	}

	@When("User Compares and Validates the Collection Rate in Payment Field")
	public void user_compares_and_validates_the_collection_rate_in_payment_field() {
	    
	}

	@Given("User clicks on search bar in  Payment  field")
	public void user_clicks_on_search_bar_in_payment_field() {
	    click(pom.Search_bar_Payment);
	}

	@When("User enters {string} in search bar   Payment  field")
	public void user_enters_in_search_bar_payment_field(String Search) {
	  clear(pom.Search_bar_Payment);
		sendKeys(pom.Search_bar_Payment, Search);
	}

	@Then("System outprint if all the entered details  valid  {string} in  Payment  section")
	public void system_outprint_if_all_the_entered_details_valid_in_payment_section(String status) {
		if (status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Invalid_Msg_Payment.getText());
		} else {
			System.out.println("Entered Search is valid ");
			int Size = pom.Table_count_payment.size();
			System.out.println(" Invoice&Payment count=-->" + Size);
			clear(pom.Search_bar_Payment);
		}

	}

	@Given("User clicks on All status Dropdown in Payment field")
	public void user_clicks_on_all_status_dropdown_in_payment_field() {
	   click(pom.All_Status_payment);
	   
	}

	@When("User Clicks on Pending Dropdown in Payment field")
	public void user_clicks_on_pending_dropdown_in_payment_field() {
	    selectDropdownByIndex(pom.All_Status_payment, 1);
	    int Size = pom.Table_count_payment.size();
		System.out.println(" Invoice&Payment count=-->" + Size);
	}

	@When("User Clicks on partial Dropdown in Payment field")
	public void user_clicks_on_partial_dropdown_in_payment_field() {
		selectDropdownByIndex(pom.All_Status_payment, 2);
		int Size = pom.Table_count_payment.size();
		System.out.println(" Invoice&Payment count=-->" + Size);
	}

	@When("User Clicks on Paid Dropdown in Payment field")
	public void user_clicks_on_paid_dropdown_in_payment_field() {
		selectDropdownByIndex(pom.All_Status_payment, 3);
		int Size = pom.Table_count_payment.size();
		System.out.println(" Invoice&Payment count=-->" + Size);
		click(pom.All_Status_payment);
		selectDropdownByIndex(pom.All_Status_payment, 0);
	}

	@When("User clicks on view button in Invoice & Payments table")
	public void user_clicks_on_view_button_in_invoice_payments_table() {
	    click(pom.View_button_Payment);
	}

	@When("User clicks on Add Follow_up in Followup history")
	public void user_clicks_on_add_follow_up_in_followup_history() {
	    click(pom.Add_follow_up);
	}

	@Given("User Enter on Follow up Date {string} in Followup history")
	public void user_enter_on_follow_up_date_in_followup_history(String FollowupDate ) {
		sendKeys(pom.Add_Follow_up_Date, FollowupDate );
		
	}

	@When("User Enter Notes {string} in Followup history")
	public void user_enter_notes_in_followup_history(String Notes) {
	   clear(pom.Notes_Payment);
		sendKeys(pom.Notes_Payment, Notes);
	}

	@Then("System outprint if all the entered details  valid  {string} in Followup history")
	public void system_outprint_if_all_the_entered_details_valid_in_followup_history(String Status) {
		if (Status.equalsIgnoreCase("invalid")) {
			System.out.println("Validation message: " + pom.Invalid_add_Follow_Up_Msg.getText());
		} else {
			System.out.println("Entered Details are Valid  ");
	}
	}

	@Given("User clicks on Send email in Followup history")
	public void user_clicks_on_send_email_in_followup_history() {
	    click(pom.Send_Email_payment);
	}

	@When("User Clicks on View invoice Details in Followup history")
	public void user_clicks_on_view_invoice_details_in_followup_history() {
	    click(pom.View_Invoice_details);
	    click(pom.Hide_invoice_Details);
	    click(pom.View_Invoice_details);
	}

	@When("User Clicks Close button in  Followup history")
	public void user_clicks_close_button_in_followup_history() {
	   click(pom.Close_button_Payment);
	}

	@When("User clicks on Show5 dropdown in Payment Field")
	public void user_clicks_on_show5_dropdown_in_payment_field() {
	    click(pom.Show_Dropdown_Payment);
	   selectDropdownByValue(pom.Show_Dropdown_Payment, "5");
	    int Size = pom.Table_count_payment.size();
		System.out.println(" Invoice&Payment count=-->" + Size);
	}
	@When("User Clicks on Next button in Payment field")
	public void user_clicks_on_next_button_in_payment_field() {
	   click(pom.Next_Button_Payment);
	}

	@When("User clicks on Preview button in Payment field")
	public void user_clicks_on_preview_button_in_payment_field() {
	   click(pom.Preview_Button_Payment);
	}

	@When("User Clicks on Backward button in Payment field")
	public void user_clicks_on_backward_button_in_payment_field() {
		click(pom.Forward_button_Payment);
		
	}

	@When("User Clicks on Forward button in Payment field")
	public void user_clicks_on_forward_button_in_payment_field() {
		click(pom.Backward_Button_Payment);	}

	@When("User clicks on Show10 dropdown in Payment Field")
	public void user_clicks_on_show10_dropdown_in_payment_field() {
		selectDropdownByValue(pom.Show_Dropdown_Payment, "10");
	   int Size = pom.Table_count_payment.size();
		System.out.println(" Invoice&Payment count=-->" + Size);
		
	}

	@When("User clicks on Show20 dropdown in Payment Field")
	public void user_clicks_on_show20_dropdown_in_payment_field() {
		selectDropdownByValue(pom.Show_Dropdown_Payment, "20");
		 int Size = pom.Table_count_payment.size();
			System.out.println(" Invoice&Payment count=-->" + Size);
	}

	@When("User clicks on Show50 dropdown in Payment Field")
	public void user_clicks_on_show50_dropdown_in_payment_field() {
		selectDropdownByValue(pom.Show_Dropdown_Payment, "50");                                                                                     
		 int Size = pom.Table_count_payment.size();
			System.out.println(" Invoice&Payment count=-->" + Size);
			Scrollup();
	}

//REPORT
	
	
	@Given("User clicks on Report Field")
	public void user_clicks_on_report_field() {
	    click(pom.ClicksReport);
	}

	@When("User is on Report field")
	public void user_is_on_report_field() {
	   
	}

	@When("User Clicks on Overview Section")
	public void user_clicks_on_overview_section() {
	click(pom.Overview_Report);
	}

	@When("User Compares and Validates the totalRevenue card in Overview Section")
	public void user_compares_and_validates_the_total_revenue_card_in_overview_section() {
		String totalRevenue_Card_Details = getText(pom.Total_Revenue_Report);
		System.out.println("Total Revenue : " + totalRevenue_Card_Details);
		String Count2 = getText(pom.FinancialSummary);
		System.out.println(" Total Revenue Count in Financial Summary: " + Count2);
		Assert.assertEquals(totalRevenue_Card_Details , Count2);
	}

	@When("User Compares and Validates the totalCustomers card in Overview Section")
	public void user_compares_and_validates_the_total_customers_card_in_overview_section() {
		String totalcustomers_Card_Details = getText(pom.Total_Customers_Report);
		System.out.println("Total Customers  : " + totalcustomers_Card_Details);
		click(pom.Clickcustomers);
		int Size = pom.Customers_Count_report.size();
		System.out.println("Customers count =-->" + Size);
		Assert.assertEquals(totalcustomers_Card_Details , Size);
			
	}

	@When("User Compares and Validates Convertion Rate Card in Overview Section")
	public void user_compares_and_validates_convertion_rate_card_in_overview_section() {
	    
		
		
	}

	@Given("User Clicks on Leads Section")
	public void user_clicks_on_leads_section() {
	   click(pom.Leads_Report);
	}

	@When("User Compares and Validates Total Leads Card in Leads Section")
	public void user_compares_and_validates_total_leads_card_in_leads_section() {
	   
		String totalleads_Card_Details = getText(pom.Total_Leads_Report);
		int size = Integer.parseInt(totalleads_Card_Details.replaceAll("\\D+", ""));
		System.out.println("Total Leads : " + totalleads_Card_Details);
		List<WebElement> Amountlist=pom.Compare_Leads_count_report;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Total Leads Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
		
	}

	@When("User Compares and Validates Converted Card in Leads Section")
	public void user_compares_and_validates_converted_card_in_leads_section() {
		String Converted_Card_Details = getText(pom.Coverted_card_Report);
		System.out.println("Total Converted : " + Converted_Card_Details);
		String Count2 = getText(pom.Compare_Converted_card);
		System.out.println(" Total Converted Card in Leads Status Breakdown: " + Count2);
		Assert.assertEquals(Converted_Card_Details , Count2);
	}

	@When("User Compares and Validates Convertion Rate Card in Leads Section")
	public void user_compares_and_validates_convertion_rate_card_in_leads_section() {
	   
	}

	@Given("User clicks on sales Section")
	public void user_clicks_on_sales_section() {
	    click(pom.Sales_Report);
	}

	@When("User Compares and Validates the totalRevenue card in sales Section")
	public void user_compares_and_validates_the_total_revenue_card_in_sales_section() {
	    
		String totalRevenue_Card_Details = getText(pom.Total_Revenue_Sales_Card);
		int size = Integer.parseInt( totalRevenue_Card_Details.replaceAll("\\D+", ""));
		System.out.println("Total Revenue Sales Card : " +  totalRevenue_Card_Details);
		
		
		List<WebElement> Amountlist=pom.Total_Deal_Pipeline_Stages_Report;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			int count = Integer.parseInt(value.replaceAll("\\D+", ""));
			}
	
	System.out.println("Total Leads Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
		
		
	}

	@When("User Compares and Validates the totalOrders card in sales Section")
	public void user_compares_and_validates_the_total_orders_card_in_sales_section() {
	    
		String totalleads_Card_Details = getText(pom.Total_Order_Card_Report);
		int size = Integer.parseInt(totalleads_Card_Details.replaceAll("\\D+", ""));
		System.out.println("Total Orders : " + totalleads_Card_Details);
		List<WebElement> Amountlist=pom.Total_Order_Pipeline_Stages_Report;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Total Orders Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
		
	}

	@When("User Compares and Validates the WonDeals card in sales Section")
	public void user_compares_and_validates_the_won_deals_card_in_sales_section() {
		String Wondeals_Card_Details = getText(pom.Won_Deals_Report);
		System.out.println("Total Won Deals : " + Wondeals_Card_Details);
		String Count2 = getText(pom.Won_Deals_Count_Report);
		System.out.println(" Total Won Deals  Card in Pipeline Stages: " + Count2);
		Assert.assertEquals(Wondeals_Card_Details , Count2);
	}

	@When("User Compares and Validates the Quotation card in sales Section")
	public void user_compares_and_validates_the_quotation_card_in_sales_section() {
	 
	}

	@Given("User Clicks on Support Section")
	public void user_clicks_on_support_section() {
	    click(pom.Support_Report);
	}

	@When("User Compares and Validates the Totalticktes card in Support Section")
	public void user_compares_and_validates_the_totalticktes_card_in_support_section() {
		String totalleads_Card_Details = getText(pom. Total_tickets_Card_Report);
		int size = Integer.parseInt(totalleads_Card_Details.replaceAll("\\D+", ""));
		System.out.println("TotalTickets : " + totalleads_Card_Details);
		List<WebElement> Amountlist=pom.Total_Ticket_Count_Report;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Total Tickets Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
		
	
	}

	@When("User Compares and Validates the Open Tickets card in Support Section")
	public void user_compares_and_validates_the_open_tickets_card_in_support_section() {
		String totalleads_Card_Details = getText(pom.Open_Tickets_Report);
		int size = Integer.parseInt(totalleads_Card_Details.replaceAll("\\D+", ""));
		System.out.println("Total Open Ticket : " + totalleads_Card_Details);
		List<WebElement> Amountlist=pom.Open_Ticket_Status_Distribution;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Total Open Ticket Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
	}

	@When("User Compares and Validates the Resolved card in Support Section")
	public void user_compares_and_validates_the_resolved_card_in_support_section() {
		String totalleads_Card_Details = getText(pom.Resolved_Card_Report);
		int size = Integer.parseInt(totalleads_Card_Details.replaceAll("\\D+", ""));
		System.out.println("Total Resolved : " + totalleads_Card_Details);
		List<WebElement> Amountlist=pom.Resolved_Total_Count_Report;
		double total=0;
		for (WebElement amount : Amountlist) {
			String value= amount.getText();
			value=value.replace("$", "").replace(",", "").trim();
			total=total +Double.parseDouble(value);
			}
	
	System.out.println("Total Resolved Count in Table :"+total);
	int tabletotal=(int) total;
	Assert.assertEquals(size, tabletotal);
	}

	@When("User Compares and Validates the Resolution Rate card in Support Section")
	public void user_compares_and_validates_the_resolution_rate_card_in_support_section() {
	    
	}

	@When("User clicks on Team section")
	public void user_clicks_on_team_section() {
	click(pom.Team_Report);
	
	}



//Header
	
	@Given("User clicks on Profile  Icon in Dashboard field")
	public void user_clicks_on_profile_icon_in_dashboard_field() {
	  
		
		
	}

	@When("User is on Profile page")
	public void user_is_on_profile_page() {
	   
		
		
	}

	@When("User Clicks on Edit profile in Personal Information")
	public void user_clicks_on_edit_profile_in_personal_information() {
	   
		
		
	}

	@Given("User enters Full name {string} in Personal Information")
	public void user_enters_full_name_in_personal_information(String string) {
	  
		
		
	}

	@When("User enters Email Address {string} in Personal Information")
	public void user_enters_email_address_in_personal_information(String string) {
	 
		
		
	}

	@When("User enters Mobile Number {string} in Personal Information")
	public void user_enters_mobile_number_in_personal_information(String string) {
	  
		
		
	}

	@When("User enters Username {string} in Personal Information")
	public void user_enters_username_in_personal_information(String string) {
	    
		
		
	}

	@When("User enters Account Created {string} in Personal Information")
	public void user_enters_account_created_in_personal_information(String string) {
	   
		
		
	}

	@When("User enters Last Login {string} in Personal Information")
	public void user_enters_last_login_in_personal_information(String string) {
	 
		
		
	}

	@When("User clicks on Update Profile")
	public void user_clicks_on_update_profile() {
	 
		
		
		
	}

	@Given("User Clicks on Password Change")
	public void user_clicks_on_password_change() {
	    
		
	
	}

	@When("User enters New Password {string} in Change password section")
	public void user_enters_new_password_in_change_password_section(String string) {
	    
		
		
	}

	@When("User enters Confirm Password {string} in Change password section")
	public void user_enters_confirm_password_in_change_password_section(String string) {
	  
		
		
	}

	@When("User Clicks Sumbit button in Change password section")
	public void user_clicks_sumbit_button_in_change_password_section() {
	  
		
		
		
	}

	@Then("System outprint if all the entered details  valid  {string} in Change password section")
	public void system_outprint_if_all_the_entered_details_valid_in_change_password_section(String string) {
	    
		
		
	}

	@Then("User Clicks Cancel button in Change password section")
	public void user_clicks_cancel_button_in_change_password_section() {
	   
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
