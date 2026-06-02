package com.Pom_Class;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base_Class.Base_Class;

public class Pom_Class extends Base_Class {
	public WebDriver driver;

	public Pom_Class(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

//Reistartion

	@FindBy(xpath = "//p[text()='Customer Relationship Management']")
	public WebElement CRMtitlepage;

	@FindBy(xpath = "//a[contains(@href,'/register')]")
	public WebElement Register;

	@FindBy(xpath = "//label[text()='Name']")
	public WebElement Registerpagetitile;

	@FindBy(xpath = "//input[@placeholder=\"Enter Name\"]")
	public WebElement Namefield;

	@FindBy(xpath = "//input[@placeholder=\"Enter email\"]")
	public WebElement Emailfield;

	@FindBy(xpath = "//input[@placeholder=\"Enter password\"]")
	public WebElement Passwordfield;

	@FindBy(xpath = "(//span[@class=\"absolute right-4 top-1/2 -translate-y-1/2 cursor-pointer text-gray-300\"])[1]")
	public WebElement viewpassword;

	@FindBy(xpath = "//input[@placeholder=\"Confirm password\"]")
	public WebElement Confirmpassword;

	@FindBy(xpath = "(//span[@class=\"absolute right-4 top-1/2 -translate-y-1/2 cursor-pointer text-gray-300\"])[2]")
	public WebElement Viewconfirmpassword;

	@FindBy(xpath = "//input[@placeholder=\"Enter a mobilenumber\"]")
	public WebElement Mobilenumber;

	@FindBy(xpath = "(//*[text()='Register Now'])[2]")
	public WebElement RegisterNOW;
	
	@FindBy(xpath="//p[@class=\"text-red-400 text-sm mt-1\"]")
	public WebElement InvalidRegisterMSG;

//Login

	@FindBy(xpath = "//label[text()='Email']")
	public WebElement loginpagetitle;

	@FindBy(xpath = "//input[@class=\"mr-2\"]")
	public WebElement Rememberme;

	@FindBy(xpath = "//div[@class=\"Toastify__toast-container Toastify__toast-container--top-right\"]")
	public WebElement loginsuccessfully;

	@FindBy(xpath = "//*[contains(@class,'text-xl sm:text-2xl lg:text-3xl font-bold t-color-3')]")
	public WebElement Title;
	
	@FindBy(xpath="//p[@class=\"text-red-400 text-sm mt-1\"]")
	public WebElement Invalid_Login;
	
	@FindBy(xpath="//*[text()='Log In']")
    public WebElement ClickLogin;
	// Dashboard

	@FindBy(xpath = "(//*[@class=\"flex items-center \"])[1]")
	public WebElement Dashboard;
	
	@FindBy(xpath="//h1[text()='Sales Dashboard']")
	public WebElement Dashboard_Title;

	@FindBy(xpath = "//div[@class=\"flex items-center border px-3 py-2 bg-white w-70 rounded cursor-pointer\"]")
	public WebElement calender;

	@FindBy(xpath = "(//div[text()='14'])[1]")
	public WebElement selectstating;

	@FindBy(xpath = "(//div[text()='18'])[2]")
	public WebElement selectend;

	@FindBy(xpath = "(//div[@class=\"flex justify-between mt-2 sm:mt-3 text-xs sm:text-sm\"])[1]")
	public WebElement clickmyleads;

	@FindBy(xpath = "(//*[@class=\"text-2xl sm:text-3xl lg:text-4xl font-bold mt-2 sm:mt-3\"])[1]")
	public WebElement dashboardleadtotal;

	@FindBy(xpath = "(//a[@class=\"flex items-center px-3 py-2 text-md font-medium rounded-md whitespace-nowrap text-white hover:bg-purple-700\"])[1]")
	public WebElement myleads;

	@FindBy(xpath = "class=\"text-2xl font-bold text-white  mt-2\"")
	public WebElement clicktotalmyleads;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold text-white  mt-2\"])[4]")
	public WebElement myleadstotal;

	@FindBy(xpath = "(//*[@class=\"bgcolor-41 t-color-3 hover:shadow-md hover:-translate-1 transition-all p-3 sm:p-4 lg:p-5 rounded-2xl w-full\"])[2]")
	public WebElement Activedealsindashboard;

	@FindBy(xpath = "(//*[@class=\"text-2xl sm:text-3xl lg:text-4xl font-bold mt-2 sm:mt-3\"])[2]")
	public WebElement DashboardActive;

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[4]")
	public WebElement Clickdeals;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold mt-1\"])[3]")
	public WebElement Deals_open;

	@FindBy(xpath = "(//*[@class=\"bgcolor-41 t-color-3 hover:shadow-md hover:-translate-1 transition-all p-3 sm:p-4 lg:p-5 rounded-2xl w-full\"])[3]")
	public WebElement Click_Pipeline_value;

	@FindBy(xpath = "(//*[@class=\"text-2xl sm:text-3xl lg:text-4xl font-bold mt-2 sm:mt-3\"])[3]")
	public WebElement Pipeline_value;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold mt-1\"])[1]")
	public WebElement Deals_pipeline;

	@FindBy(xpath = "(//*[@class=\"bgcolor-41 t-color-3 hover:shadow-md hover:-translate-1 transition-all p-3 sm:p-4 lg:p-5 rounded-2xl w-full\"])[4]")
	public WebElement Dashboard_revenue_closed;

	@FindBy(xpath = "(//*[@class=\"text-2xl sm:text-3xl lg:text-4xl font-bold mt-2 sm:mt-3\"])[4]")
	public WebElement Revenue_closed;

	@FindBy(xpath = "(//*[@class=\"flex items-center \"])[10]")
	public WebElement ClicksReport;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold mt-2\"])[1]")
	public WebElement Report_RevenuClosed;

	@FindBy(xpath = "(//*[@class=\"text-2xl sm:text-3xl lg:text-4xl font-bold mt-2 sm:mt-3\"])[5]")
	public WebElement Dashboard_Conversation_Rate;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold mt-2\"])[3]")
	public WebElement Conversation_Rate;

	@FindBy(xpath = "//*[@class=\"text-2xl font-bold t-color-3 bgcolor-40 rounded-xl shadow-sm p-3 sm:p-4 w-full hover:shadow-md hover:-translate-y-0.5 transition-all \"]")
	public WebElement Recent_Leads;

	@FindBy(xpath = "//*[@class=\"text-2xl font-bold t-color-3 bgcolor-40 rounded-xl shadow-sm p-3 sm:p-4 w-full hover:shadow-md hover:-translate-y-0.5 transition-all \"]//following::div[contains(@class,\"rounded-xl shadow-sm\")]")
	public List<WebElement> Recent_leads_count;

	@FindBy(xpath = "(//*[@class=\"text-lg sm:text-xl lg:text-2xl font-semibold\"])[1]")
	public WebElement newleadsindashboard;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold text-white  mt-2\"])[1]")
	public WebElement Newleads;

	@FindBy(xpath = "(//*[@class=\"text-lg sm:text-xl lg:text-2xl font-semibold\"])[2]")
	public WebElement Interested;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold text-white  mt-2\"])[2]")
	public WebElement myleadsInterested;

	@FindBy(xpath = "(//*[@class=\"text-lg sm:text-xl lg:text-2xl font-semibold\"])[3]")
	public WebElement Quotation;

	@FindBy(xpath = "//*[@class=\"px-4 py-2 rounded-md capitalize transition bg-purple-600 text-white\"]")
	public WebElement Clicksales;

	@FindBy(xpath = "(//*[@class=\"text-2xl font-bold mt-2\"])[4]")
	public WebElement ClickQuotation;

	// MYLEADS

	@FindBy(xpath = "//*[@class=\"bgcolor-40 p-4 sm:p-5 rounded-2xl mb-5\"]")
	public WebElement MyleadsTitle;

	@FindBy(xpath = "//input[@type=\"text\"]")
	public WebElement myleadssearchbar;

	@FindBy(xpath = "//td[text()='No Data Found']")
	public WebElement ValidMsg1;

	@FindBy(xpath = "//h2[@class=\"text-white text-lg font-semibold bgcolor-40 px-4 py-3 rounded-lg\"]")
	public WebElement leads;

	@FindBy(xpath = "//tbody[@class=\"bgcolor-54 text-white \"]//following::td[@class=\"px-5 py-3 text-md\"]//following::td[contains(text(),'Mani')]")
	public List<WebElement> leadsname;

	@FindBy(xpath = "//select[@class=\"bgcolor-54 border border-purple-500/40 rounded-xl px-5 py-3 outline-none appearance-none t-color-18\"]")
	public WebElement clickallstatus;

	@FindBy(xpath = "(//button[@class=\"flex items-center gap-1 cursor-pointer text-white\"])[1]")
	public WebElement ViewActions;

	@FindBy(xpath = "//*[@class=\"w-8 h-8 cursor-pointer\"]")
	public WebElement Viewactionclosed;

	@FindBy(xpath = "(//select[@class=\"border px-2 py-1 rounded  focus-none border-white/10 text-white \"])[1]")
	public WebElement showdropdown;

	@FindBy(xpath = "//thead[@class=\"bg-white/20  text-white\"]//th//following::tbody//tr")
	public List<WebElement> tablecount;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[3]")
	public WebElement Nextbutton;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[2]")
	public WebElement previewbutton;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[4]")
	public WebElement forwardbutton;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[1]")
	public WebElement backwardbutton;

	// Customers

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[6]")
	public WebElement Clickcustomers;

	@FindBy(xpath = "//div[@class=\"relative w-full md:w-[200px]\"]")
	public WebElement clickallstatus2;

	@FindBy(xpath = "//div[@class=\"flex justify-between p-2\"]")
	public List<WebElement> Totalallcards;

	@FindBy(xpath = "//div[@class=\"absolute w-full mt-2 bgcolor-54  text-white rounded-xl shadow-lg overflow-hidden z-50\"]//following::div[contains(text(),'Active')]")
	public WebElement Activecustomers;

	@FindBy(xpath = "//div[@class=\"absolute w-full mt-2 bgcolor-54  text-white rounded-xl shadow-lg overflow-hidden z-50\"]//following::div[contains(text(),'Inactive')]")
	public WebElement InactiveCustomers;

	@FindBy(xpath = "//input[@type=\"text\"]")
	public WebElement Customerssearch;

	@FindBy(xpath = "//h1[text()='Best Buy Corp']")
	public List<WebElement> Searchgettext;

	@FindBy(xpath = "(//button[@class=\"rounded-xl bgcolor-39 t-color-18 font-bold w-20 flex items-center justify-around p-2 cursor-pointer\"])[2]")
	public WebElement View_button_customers;

	@FindBy(xpath = "//button[@class=\" p-5 capitalize pb-2 cursor-pointer border-b-2 border-white-500 font-bold text-white\"]//following::div[@class=\"flex justify-between rounded-xl border border-purple-600 mt-1 p-1 bgcolor-40  items-center\"]")
	public List<WebElement> View_button_Deals_count;

	@FindBy(xpath = "//button[text()=\"deals\"]")
	public WebElement View_button_Deals;

	@FindBy(xpath = "//button[text()=\"quotations\"]")
	public WebElement View_button_Quotation;

	@FindBy(xpath = "//div[@class=\"flex justify-between bgcolor-40 rounded-xl border border-purple-600 mt-1 p-1 bg-white/20 items-center\"]")
	public List<WebElement> View_button_Quotation_count;

	@FindBy(xpath = "//button[text()=\"orders\"]")
	public WebElement View_button_Orders;

	@FindBy(xpath = "//div[@class=\"flex justify-between bgcolor-40 rounded-xl border border-purple-600 mt-1 p-1 bg-white/20 items-center\"]")
	public List<WebElement> View_button_Orders_Count;

	@FindBy(xpath = "//button[text()=\"tickets\"]")
	public WebElement View_button_Tickets;

	@FindBy(xpath = "//div[@class=\"flex justify-between bgcolor-40 rounded-xl border border-purple-600 mt-1 p-1 bg-white/20 items-center\"]")
	public List<WebElement> View_button_Tickets_Count;

	@FindBy(xpath = "//*[@class=\"w-8 h-8 cursor-pointer\"]")
	public WebElement Cancel_view_button;

	// Follow up

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[3]")
	public WebElement Clickfollowup;

	@FindBy(xpath = "//div[@class=\"bgcolor-58  rounded-2xl py-5 cursor-pointer active:scale-95 transition-all border border-purple-600\"]")
	public WebElement clicktotalfollowup;

	@FindBy(xpath = "//h1[@class=\"text-3xl t-color-11 font-bold flex justify-center\"]")
	public WebElement total_followup;

	@FindBy(xpath = "//div[@class=\"bgcolor-55 md-w-300 lg-w-250 rounded-2xl mb-3 border border border-purple-600\"]")
	public List<WebElement> count_of_Total_Followup;

	@FindBy(xpath = "(//input[@type=\"text\"])[1]")
	public WebElement Requirement_Follow_up;

	@FindBy(xpath = "(//textarea[@placeholder=\"Add notes\"])[1]")
	public WebElement Notes_follow_up;

	@FindBy(xpath = "(//button[@class=\"t-color-3 bgcolor-7 font-semibold p-2 flex justify-center rounded-md cursor-pointer\"])[1]")
	public WebElement Completed_Followup;

	@FindBy(xpath = "//h1[@class=\"text-3xl t-color-41 font-bold flex justify-center\"]")
	public WebElement Completed_card;

	@FindBy(xpath = "//input[@class=\"t-color-3 rounded-2xl border-0 w-full p-5 focus:outline-0\"]")
	public WebElement Follow_up_search;

	@FindBy(xpath = "//div[@class=\"text-center py-10 text-gray-400\"]")
	public WebElement Follow_up_result;

	@FindBy(xpath = "//div[@class=\"bgcolor-55 md-w-300 lg-w-250 rounded-2xl mb-3 border border border-purple-600\"]")
	public List<WebElement> follow_up_total;

	// Orders

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[7]")
	public WebElement Orders;

	@FindBy(xpath = "//select[@class=\"w-30 rounded t-color-3 font-bold focus:outline-0 flex items-center\"]")
	public WebElement All_status_dropdown_orders;

	@FindBy(xpath = "//tr[@class=\"none\"]//following::span[text()='New']")
	public List<WebElement> New_drop_down;

	@FindBy(xpath = "//h1[@class=\"text-2xl bgcolor-53 t-color-13 font-bold mb-4 p-2 rounded-md \"]")
	public List<WebElement> All_status;

	@FindBy(xpath = "//tr[@class=\"none\"]//following::span[text()='Processing']")
	public List<WebElement> Processing_drop_down;

	@FindBy(xpath = "//tr[@class=\"none\"]//following::span[text()='Completed']")
	public List<WebElement> Completed_drop_down;

	@FindBy(xpath = "//tr[@class=\"none\"]//following::span[text()='Cancelled']")
	public List<WebElement> Cancelled_drop_down;

	@FindBy(xpath = "//div[@class=\"p-6 border bgcolor-38 rounded-xl border-gray-500 mt-5\"]")
	public WebElement dropdown_orders_count;

	@FindBy(xpath = "//input[@type=\"search\"]")
	public WebElement search_for_orders;

	@FindBy(xpath = "//td[@class=\"text-center py-6\"]")
	public WebElement invalid_search_order;

	@FindBy(xpath = "//select[@class=\"border px-2 py-1 rounded  focus-none border-white/10 text-white \"]")
	public WebElement Show5_dropdown_orders;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[1]")
	public WebElement backward_button_orders;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[2]")
	public WebElement preview_button_orders;

	@FindBy(xpath = "(//button[@class=\\\"px-2 py-1 border rounded disabled:opacity-50 text-white\\\"])[3]")
	public WebElement Next_button_orders;

	@FindBy(xpath = "(//button[@class=\\\"px-2 py-1 border rounded disabled:opacity-50 text-white\\\"])[4]")
	public WebElement farward_button_orders;

	@FindBy(xpath = "//thead[@class=\" t-color-13 text-lg font-bold bg-white/20\"]//following::tbody[@class=\"bgcolor-38 t-color-13 text-md p-3\"]")
	public List<WebElement> table_count_in_orders;

//Quotation

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[5]")
	public WebElement Click_Quotation;

	@FindBy(xpath = "(//button[@type=\"button\"])[2]")
	public WebElement click_create_Quotation;

	@FindBy(xpath = "//h4[text()='Create a customer for a quotation']")
	public WebElement Create_quotation_title;

	@FindBy(xpath = "//select[@name=\"customer\"]")
	public WebElement Click_select;

	@FindBy(xpath = "//input[@placeholder=\"Enter email address\"]")
	public WebElement Enter_Email;

	@FindBy(xpath = "//input[@type=\"tel\"]")
	public WebElement Enter_phonenumber;

	@FindBy(xpath = "(//input[@type=\"date\"])[1]")
	public WebElement Enter_Date_Issued;

	@FindBy(xpath = "(//input[@type=\"date\"])[2]")
	public WebElement Enter_Valid_until;

	@FindBy(xpath = "//textarea[@name=\"notes\"]")
	public WebElement Enter_Notes;

	@FindBy(xpath = "//textarea[@name=\"terms\"]")
	public WebElement Enter_Termsandcondition;

	@FindBy(xpath = "(//button[@type=\"button\"])[5]")
	public WebElement Enter_Additem;

	@FindBy(xpath = "//input[@placeholder=\"Enter Item-name\"]")
	public WebElement Enter_item_name;

	@FindBy(xpath = "(//span[@class=\"flex-1 text-left\"])[7]")
	public WebElement Click_Create;

	@FindBy(xpath = "(//button[@type=\"button\"])[6]")
	public WebElement Click_Delete;

	@FindBy(xpath = "//h1[@class=\"text-2xl bgcolor-53 t-color-13 font-bold mb-4 p-2 rounded-md \"]")
	public WebElement Quotation_total;

	@FindBy(xpath = "//input[@type=\"search\"]")
	public WebElement Quotation_search;

	@FindBy(xpath = "//td[@class=\"text-center py-6\"]")
	public WebElement Invalid_message;

	@FindBy(xpath = "//thead[@class=\"bg-white/20 text-white text-lg\"]//following::tr[@class=\"p-5 border-b border-gray-50/10 hover:bg-white/10 transition\"]")
	public List<WebElement> Quotation_Table_count;

	@FindBy(xpath = "//select[@class=\"rounded-lg py-4 pl-3 pr-8 text-white outline-none bg-white/20 appearance-none cursor-pointer\"]")
	public WebElement Click_Allstatus_Quotation;

	@FindBy(xpath = "(//button[@class=\"flex items-center gap-1 cursor-pointer p-2 flex justify-center rounded w-auto  bg-blue-700\"])[1]")
	public WebElement Quotatin_View_button;

	@FindBy(xpath = "(//span[@class=\"flex-1 text-left\"])[4]")
	public WebElement CLick_create_order;

	@FindBy(xpath = "//input[@placeholder=\"Expected Delivery Date \"]")
	public WebElement View_Expected_date;

	@FindBy(xpath = "//textarea[@placeholder=\"Enter full delivery address\"]")
	public WebElement Delivery_address;

	@FindBy(xpath = "//select[@name=\"shipping_method\"]")
	public WebElement Shipping_Method;

	@FindBy(xpath = "(//input[@type=\"radio\"])[2]")
	public WebElement Payment_Information;

	@FindBy(xpath = "//input[@placeholder=\"Enter PO Number (Optional)\"]")
	public WebElement Enter_PO_Number;

	@FindBy(xpath = "//textarea[@placeholder=\"Add any special instruction for this order\"]")
	public WebElement Special_Instructions;

	@FindBy(xpath = "(//button[@type=\"button\"])[8]")
	public WebElement Create_Order;

	@FindBy(xpath = "//div[@class=\"Toastify__toast Toastify__toast-theme--light Toastify__toast--success\"]")
	public WebElement Create_order_successfull;

	@FindBy(xpath = "(//button[@type=\"button\"])[6]")
	public WebElement cancel;

	@FindBy(xpath = "//p[@class=\"text-red-400 text-xs mt-1\"]")
	public WebElement Invalid_Quotation_create;

	@FindBy(xpath = "(//span[@class=\"flex-1 text-left\"])[5]")
	public WebElement Download_Pdf;

	@FindBy(xpath = "//*[text()='Send Email']")
	public WebElement Send_Email;

	@FindBy(xpath = "(//button[@type=\"button\"])[3]")
	public WebElement Cancel_button;

	@FindBy(xpath = "//button[@class=\"bg-green-600 hover:bg-green-500 px-4 py-1.5 rounded-md text-sm\"]")
	public WebElement Click_Approved;

	@FindBy(xpath = "(//button[@class=\"flex items-center gap-1 cursor-pointer p-2 text-green-400 flex justify-center rounded w-auto  bg-green-300/20\"])[1]")
	public WebElement Click_approved_button;

	@FindBy(xpath = "(//button[@class=\"bg-red-600 hover:bg-red-500 px-4 py-1.5 rounded-md text-sm\"])[1]")
	public WebElement Click_Rejected;

	@FindBy(xpath = "(//button[@class=\"flex items-center gap-1 cursor-pointer p-2 text-red-500/50 bg-red-400/20 flex justify-center rounded w-auto \"])[1]")
	public WebElement Click_Rejected_button;

	@FindBy(xpath = "//select[@class=\"border px-2 py-1 rounded  focus-none border-white/10 text-white \"]")
	public WebElement Quotation_Show5_Dropdown;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[3]")
	public WebElement Quotation_next_button;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[2]")
	public WebElement Quotation_Preview_button;

	@FindBy(xpath = "(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[4]")
	public WebElement Quotation_Forward_button;

	@FindBy(xpath = "(//button[@class=\\\"px-2 py-1 border rounded disabled:opacity-50 text-white\\\"])[1]")
	public WebElement Quotation_backward_button;

	// Deals

	@FindBy(xpath = "(//div[@class=\"flex items-center \"])[4]")
	public WebElement Click_Deals;

	@FindBy(xpath = "//*[text()='+ Create Deal']")
	public WebElement Click_Add_Deals;

	@FindBy(xpath = "//input[@placeholder=\"Enter customer name\"]")
	public WebElement Enter_Customers_name;

	@FindBy(xpath = "//input[@placeholder=\"Enter deal name\"]")
	public WebElement Enter_Deals_Name;

	@FindBy(xpath = "//input[@placeholder=\"Enter deal value\"]")
	public WebElement Enter_Deals_Value;

	@FindBy(xpath = "//*[text()=\"Select\"]")
	public WebElement Select_Deals;

	@FindBy(xpath = "(//div[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[1]")
	public WebElement Select_new;

	@FindBy(xpath = "//input[@placeholder=\"Enter probability\"]")
	public WebElement Enter_probability;

	@FindBy(xpath = "//input[@name=\"expectedCloseDate\"]")
	public WebElement Enter_Expected_close_Date;

	@FindBy(xpath = "//textarea[@placeholder=\"Add notes\"]")
	public WebElement Enter_Notes_deals;

	@FindBy(xpath = "(//*[text()='Add Deal'])[2]")
	public WebElement Click_Add;

	@FindBy(xpath = "//span[contains(normalize-space(),'Deals')]")
	public List<WebElement> Totalpipeline;

	@FindBy(xpath = "(//span[contains(normalize-space(),'Deals')])[1]")
	public WebElement Compares_Total_Pipeline;

	@FindBy(xpath = "(//span[contains(normalize-space(),'Deals')])[32]")
	public WebElement Proposal_Total_pipline;

	@FindBy(xpath = "(//span[contains(normalize-space(),'Deals')])[36]")
	public WebElement Negotiation_Total_pipline;

	@FindBy(xpath = "(//span[contains(normalize-space(),'Deals')])[45]")
	public WebElement Won_Total_pipline;

	@FindBy(xpath = "(//span[contains(normalize-space(),'Deals')])[56]")
	public WebElement Lost_Total_pipline;

	@FindBy(xpath = "(//h2[@class=\"text-2xl font-bold mt-1\"])[1]")
	public WebElement Total_Pipe_line;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-1\"])[2]")
	public WebElement total_won;
	
	@FindBy(xpath="(//h2[@class='text-2xl font-bold mt-1'])[3]")
	public WebElement Open_card;
	
	@FindBy(xpath="(//div[contains(text(),'NEW')])[1]")
	public WebElement new_total;
	
	@FindBy(xpath=("(//div[contains(text(),'PROPOSAL')])[1]"))
	public WebElement proposal_total;
	
	@FindBy(xpath="(//div[contains(text(),'NEGOTIATION')])[1]")
	public WebElement Negotiation_total;
	
	@FindBy(xpath="(//div[@class=\"w-55 bgcolor-41 rounded-xl p-3 space-y-2 transition-all cursor-pointer my-3\"])[35]")
	public WebElement drog;
	
	@FindBy(xpath="(//div[@class=\"w-55 bgcolor-41 rounded-xl p-3 space-y-2 transition-all cursor-pointer my-3\"])[43]")
	public WebElement drop;
	
	@FindBy(xpath="(//*[@class=\"flex-1 text-left\"])[3]")
	public WebElement All_Status_Deals_;
	
	@FindBy(xpath="(//*[@class=\"flex-1 text-left\"])[3]//following::div[contains(text(),'All Stages')]")
	public WebElement All_status_dropdown_deals;
	
	@FindBy(xpath="(//div[contains(text(),'WON')])[1]")
	public WebElement Won_total;
	
	@FindBy(xpath="(//div[contains(text(),'LOST')])[1]")
	public WebElement Lost_total;

	@FindBy(xpath="//input[@placeholder=\"Search deals by name or company\"]")
	public WebElement Searchbar_deals;
	
   @FindBy(xpath="(//*[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[1]")
   public WebElement new_dropdown;
	
	@FindBy(xpath="(//*[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[2]")
	public WebElement proposal_dropdown;
	
	@FindBy(xpath="(//*[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[3]")
	public WebElement Negotiation_dropdown;
	
	@FindBy(xpath="(//*[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[4]")
	public WebElement Won_dropdown;
	
	@FindBy(xpath="(//*[@class=\"px-4 py-2 text-sm t-color-3 cursor-pointer transition-colors hover:bg-white/10 \"])[5]")
	public WebElement Lost_dropdown;
	
	@FindBy(xpath="(//div[contains(text(),'NEW')])[1]")
	public List<WebElement> New_dropdown_total;
	
	///Support
	
	@FindBy(xpath="(//div[@class=\"flex items-center \"])[9]")
	public WebElement Click_Support;
	
	@FindBy(xpath="//span[text()='+ Create Ticket']")
	public WebElement Click_Create_Ticktet;
	
	@FindBy(xpath="//input[@name=\"customerName\"]")
	public WebElement Customer_name_support;
	
	@FindBy(xpath="//select[@name=\"category\"]")
	public WebElement Select_Category_support;
	
	@FindBy(xpath="//select[@name=\"priority\"]")
	public WebElement Select_Priority_Support;
	
	@FindBy(xpath="//select[@name=\"assignTo\"]")
	public WebElement Select_Assignto_Support;
	
	@FindBy(xpath="//textarea[@placeholder=\"Enter the description for the ticket\"]")
	public WebElement Enter_Discription_Support;
	
	@FindBy(xpath="//textarea[@placeholder=\"Enter notes for the ticket\"]")
	public WebElement Enter_Notes_Support;
	
	@FindBy(xpath="//button[text()='open']")
	public WebElement Click_Open_Update_Status;
	
	@FindBy(xpath="//button[text()='inprogress']")
	public WebElement Click_Inprogress_Update_Status;
	
	@FindBy(xpath="//button[text()='resolved']")
	public WebElement Click_Resolved_Update_Status;
	
	@FindBy(xpath="//button[text()='onhold']")
	public WebElement Click_Onhold_Update_Status;
	
	@FindBy(xpath="//button[text()='closed']")
	public WebElement Click_Closed_Update_Status;
	
	@FindBy(xpath="//div[@class=\"w-10 h-10 rounded-full bg-white/10 flex items-center justify-center mb-2\"]")
	public WebElement Click_Add_attachment;
	
	@FindBy(xpath="//button[text()='Create Ticket']")
	public WebElement Click_Create_Ticktet_support;
	
	@FindBy(xpath="//span[text()='Cancel']")
	public WebElement Click_Cancel_Support;
	
	@FindBy(xpath="(//span[@class=\"flex-1 text-left\"])[3]")
	public WebElement Click_All_Status_Support;
	
	@FindBy(xpath="(//div[@class=\"px-4 py-2 cursor-pointer hover:bg-white/10\"])[1]")
	public WebElement select_All_Status_Support;
	
	@FindBy(xpath="//div[@class=\"absolute right-0 z-50 mt-1 rounded-xl overflow-hidden shadow-2xl border border-white/10 min-w-40 bgcolor-59\"]//following::div[text()='Open']")
	public WebElement Click_Open_Dropdown_Support;
	
	@FindBy(xpath="//div[@class=\"absolute right-0 z-50 mt-1 rounded-xl overflow-hidden shadow-2xl border border-white/10 min-w-40 bgcolor-59\"]//following::div[text()='In Progress']")
	public WebElement Click_inprogress_Dropdown_Support;
	
	@FindBy(xpath="//div[@class=\"absolute right-0 z-50 mt-1 rounded-xl overflow-hidden shadow-2xl border border-white/10 min-w-40 bgcolor-59\"]//following::div[text()='On Hold']")
	public WebElement Click_Onhold_Dropdown_Support;
	
	@FindBy(xpath="//div[@class=\"absolute right-0 z-50 mt-1 rounded-xl overflow-hidden shadow-2xl border border-white/10 min-w-40 bgcolor-59\"]//following::div[text()='Resolved']")
	public WebElement Click_Resolved_Dropdown_Support;
	
	@FindBy(xpath="//div[@class=\"absolute right-0 z-50 mt-1 rounded-xl overflow-hidden shadow-2xl border border-white/10 min-w-40 bgcolor-59\"]//following::div[text()='Closed']")
	public WebElement Click_Closed_Dropdown_Support;
	
	@FindBy(xpath="//h1[@class=\"bgcolor-53 p-3 t-color-3 text-2xl font-bold mb-4 rounded-md\"]")
	public WebElement Total_Tickets_Support;
	
	@FindBy(xpath="(//button[@class=\"flex items-center gap-1 cursor-pointer text-white\"])[1]")
	public WebElement Click_edit_button_Support;
	
	
	@FindBy(xpath="//button[text()='Update Ticket']")
	public WebElement Click_Update_Ticket;
	
	@FindBy(xpath="//thead[@class=\"bg-white/20  text-white\"]//following::tr")
	public List<WebElement> Table_Count_Support;
	
	@FindBy(xpath="//div[@class=\"flex-1 flex items-center gap-2 bg-white/10 border border-white/10 rounded-xl px-3 py-2\"]")
	public WebElement Search_Bar_support;
	
	@FindBy(xpath="//select[@class=\"border px-2 py-1 rounded  focus-none border-white/10 text-white \"]")
	public WebElement Show5_dropdown_Support;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[3]")
	public WebElement Next_Button_Support;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[2]")
    public WebElement Preview_Button_Support;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[1]")
	public WebElement Forward_Button_Support;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[4]")
	public WebElement Backward_button_Support;
	
	///Payment 
	
	
	@FindBy(xpath="(//div[@class=\"flex items-center \"])[8]")
	public WebElement Click_Payment;
	
	@FindBy(xpath="//*[@class=\" text-white \"]//tr/td[4]")
	public List<WebElement> Total_Amount;
	
	@FindBy(xpath="//*[@class=\" text-white \"]//tr/td[5]")
	public List<WebElement> Total_Paid;
	
	@FindBy(xpath="//*[@class=\" text-white \"]//tr/td[6]")
	public List<WebElement> Total_Pending;
	
	
	@FindBy(xpath="(//p[@class=\"font-bold text-lg text-white mt-2  \"])[1]")
	public WebElement TotalInvoiced;
	
	@FindBy(xpath="(//p[@class=\"font-bold text-lg text-white mt-2  \"])[2]")
	public WebElement Collected_Payment;
	
	@FindBy(xpath="(//p[@class=\"font-bold text-lg text-white mt-2  \"])[3]")
	public WebElement Pending_Payment;
	
	@FindBy(xpath="//*[@placeholder=\"Search by invoice ID or Customer\"]")
	public WebElement Search_bar_Payment;
	
	@FindBy(xpath="//*[@class=\"text-center py-6\"]")
	public WebElement Invalid_Msg_Payment;
	
	
	@FindBy(xpath="(//p[@class=\"font-bold text-lg text-white mt-2  \"])[4]")
	public WebElement Collection_Rate;
	
	@FindBy(xpath="//select[@class=\"bg-white/20 w-35 p-2 mt-7 rounded-lg\"]")
	public WebElement All_Status_payment;
	
	@FindBy(xpath="//*[@class=\"bg-white/20 text-white text-lg\"]//following::tr")
	public List<WebElement> Table_count_payment;
	
	@FindBy(xpath="//div[@class=\"bg-sky-300/30 rounded-sm p-3 mt-2 mb-2 text-white text-xl font-bold\"]")
	public List<WebElement> Table_Invoice_count;
	
	@FindBy(xpath="//thead[@class=\"bg-white/20 text-white text-lg\"]//following::tr[@class=\"p-5 border-b border-gray-50/10 hover:bg-white/10 transition\"]")
	public WebElement Table_Count_Payment;
	
	@FindBy(xpath="(//button[@class=\"flex items-center gap-1 cursor-pointer text-white\"])[1]")
	public WebElement View_button_Payment;
	
	@FindBy(xpath="//span[text()='Add Follow-up']")
	public WebElement Add_follow_up;
	
	@FindBy(xpath="//input[@type=\"date\"]")
	public WebElement Add_Follow_up_Date;
	
	@FindBy(xpath="//textarea[@placeholder=\"Enter follow up notes\"]")
	public WebElement Notes_Payment;
	
	@FindBy(xpath="//p[@class=\"text-red-400 text-sm mt-1\"]")
	public WebElement Invalid_add_Follow_Up_Msg;
	
	@FindBy(xpath="//span[text()='Cancel']")
    public WebElement Cancel_button_Add_Followup;
	
	@FindBy(xpath="//span[text()='Save Follow-Ups']")
	public WebElement Save_Follow_Ups;
	
	@FindBy(xpath="//span[text()='Send Email']")
	public WebElement Send_Email_payment;
	
	@FindBy(xpath="//span[text()='View Invoice Details']")
	public WebElement View_Invoice_details;
	
	@FindBy(xpath="//span[text()='Hide Invoice Details']")
	public WebElement Hide_invoice_Details;
	
	@FindBy(xpath="//span[text()='Close']")
	public WebElement Close_button_Payment;
	
	@FindBy(xpath="(//button[@type=\"button\"])[3]")
	public WebElement close_option_Payment;
	
	@FindBy(xpath="//select[@class=\"border px-2 py-1 rounded  focus-none border-white/10 text-white \"]")
	public WebElement Show_Dropdown_Payment;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[3]")
	public WebElement Next_Button_Payment;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[2]")
	public WebElement Preview_Button_Payment;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[4]")
	public WebElement Forward_button_Payment;
	
	@FindBy(xpath="(//button[@class=\"px-2 py-1 border rounded disabled:opacity-50 text-white\"])[1]")
	public WebElement Backward_Button_Payment;
	
	@FindBy(xpath="(//button[@type=\"button\"])[2]")
	public WebElement Pending_Collection_payment;
	

	///Report
	
	
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[1]")
	public WebElement Total_Revenue_Report;
	
	@FindBy(xpath="(//h3[@class=\"text-lg font-semibold mt-1\"])[3]")
	public WebElement FinancialSummary;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[2]")
	public WebElement Total_Customers_Report;
	
	@FindBy(xpath="//div[@class=\"flex justify-between p-2\"]")
	public List<WebElement> Customers_Count_report;
	
	@FindBy(xpath="//button[text()='overview']")
	public WebElement Overview_Report;
	
	@FindBy(xpath="//button[text()='leads']")
	public WebElement Leads_Report;
	
	@FindBy(xpath="//button[text()='sales']")
	public WebElement Sales_Report;
	
	@FindBy(xpath="//button[text()='support']")
	public WebElement Support_Report;
	
	@FindBy(xpath="//button[text()='team']")
	public WebElement Team_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[1]")
	public WebElement Total_Leads_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"])")
	public List<WebElement> Compare_Leads_count_report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[2]")
	public WebElement Coverted_card_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"])[6]")
	public WebElement Compare_Converted_card;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[2]")
	public WebElement Total_Order_Card_Report;
	
	@FindBy(xpath="//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"]")
	public List<WebElement> Total_Order_Pipeline_Stages_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[1]")
	public WebElement Total_Revenue_Sales_Card ;

	@FindBy(xpath="//div[@class=\"flex justify-between items-center text-sm t-color-3 opacity-80\"]")
	public List<WebElement> Total_Deal_Pipeline_Stages_Report;
	
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[3]")
	public WebElement Won_Deals_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"])[4]")
	public WebElement Won_Deals_Count_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[4]")
	public WebElement Quotation_Card_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[1]")
	public WebElement Total_tickets_Card_Report;
	
	@FindBy(xpath="//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"]")
	public List<WebElement> Total_Ticket_Count_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[2]")
	public WebElement Open_Tickets_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"])[1]")
	public  List<WebElement> Open_Ticket_Status_Distribution;

	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[3]")
	public WebElement Resolved_Card_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold t-color-3 mt-3\"])[4]")
	public List<WebElement> Resolved_Total_Count_Report;
	
	@FindBy(xpath="(//h2[@class=\"text-2xl font-bold mt-2\"])[4]")
	public WebElement Resolution_Rate_Report;
	
	//Header
	
	@FindBy(xpath="(//span[@class=\"leading-none\"])[2]")
	public WebElement  Profile_Icon;
	
	@FindBy(xpath="(//span[@class=\"flex-1 text-left\"])[4]")
	public WebElement Edit_Profile;
	
	@FindBy(xpath="//input[@placeholder=\"John Sales\"]")
	public WebElement Full_Name_Profile;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	
}
