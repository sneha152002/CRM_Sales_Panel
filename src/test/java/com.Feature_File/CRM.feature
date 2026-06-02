Feature: Verify the Functionality of CRM Sales Panel

  @Register
  Scenario: Verify the Functionality of Register on the CRM Sales Panel
    Given that the user launches the Application
    When User is on Login Page

  # And  User Clicks on Registration button
  @Register
  Scenario Outline: Verify the Functionality of Register on the CRM Sales Panel
      | Name  | Email                  | Password  | Confirmpassword | Mobilenumber | Status   |
      |       | sneha5.kiaq@gmail.com  | Sneha@123 | Sneha@123       | 8838175127   | InValid  |
      | 12345 | sneha5.kiaq@gmail.com  | Sneha@123 | Sneha@123       | 8838175127   | InValid  |
      | Sneha |                        | Sneha@123 | Sneha@123       | 8838175127   | InValid  |
      | Sneha | sneha5@.kiaq@gmail.com | Sneha@123 | Sneha@123       | 8838175127   | InValid  |
      | Sneha | sneha5.kiaq@gmail.com  | Sneha     | Sneha@123       | 8838175127   | InValid  |
      | Sneha | sneha5.kiaq@gmail.com  |           | Sneha@123       | 8838175127   | InValid  |
      | Sneha | sneha5.kiaq@gmail.com  | Sneha@123 | Sneha@          | 8838175127   | InValid  |
      | Sneha | sneha5.kiaq@gmail.com  | Sneha@123 |                 | 8838175127   | InValid  |
      | Sneha | sneha5.kiaq@gmail.com  | Sneha@123 | Sneha@123       | 8838175127   | Valid    |

  # Given  User Enters a  Name "<Name>" in the Registration field
  # When  User Enters a  Email "<Email>"  in the Registration field
  # And User Enters a Password  "<Password>" in the Registration field
  # And User Enters a  Confirmpassword "<Confirmpassword>" in the Registration field
  # And User Enters a  Mobilenumber "<Mobilenumber>" in the Registration field
  # And  User clicks  Register button in the Registration field
  # Then Enters all valid details it navigate to Login page "<Status>"
  # Examples:
  @Login
  Scenario Outline: Verify the Functionality of Login on the CRM Sales Panel
    Given User is on Login Page in Crm sales panel
    When User enters Valid Email "<Email>" in email field
    And User enters valid Password "<Password>" in password field
    And User clicks Remember checkbox in login page
    And User clicks on login button
    Then Enters all valid details it navigate to the next page "<Status>"

    Examples:
      | Email                | Password  | Status  |
      |                      | Sneha@123 | Invalid |
      | 122234345            | Sneha@123 | Invalid |
      | sneha.kiaq@gmail.com | sneha     | Invalid |
      | sneha.kiaq@gmail.com |           | Invalid |
      | sneha.kiaq@gmail.com | Sneha@123 | Valid   |

  @Dashboard
  Scenario: Verify the Functionality of Dashboard on the CRM Sales Panel
    Given User clicks on Calender in dashboard page
    When User Select the Staring and ending date
    And User Compares and Validates the myleads card in Dashboard page
  # And User Compares and Validates the Pipelinevalue card in Dashboard page
  # And User Compares and Validates the Revenue Closed card in Dashboard page
    # And User Compares and Validates the ActiveDeals card in Dashboard page
    And User Compares and Validates the Conversation Rate card in Dashboard page
    And User validate the recent section in Dashboard page
    And User Compares and Validates the New Lead card in Dashboard page
    And User Compares and Validates the Interested card in Dashboard page

  # And User Compares and Validates the Quotation card in Dashboard page
  # Then User Compares and Validates the Pending card in Dashboard page
  @Myleads
  Scenario: Verify the Functionality of My leads on the CRM Sales Panel
    Given User is on My leads page  in CRM sales panel
    When User is select All status filter
    And User is select new filter section
    And User is select Followup filter section
    And User is Select Appointment filter section
    And User is select Converted filter section
    And User is select Closed filter section
    And User is select ALL status filter section

  # And User Clicks viewaction in leads table
  # Then User Cliks viewaction cancel button in customerdetails
  # Scenario Outline: Verify the Functionality of My leads on the CRM Sales Panel
  # Given User clicks on search bar in Myleads section
  # When User enters "<Search>" in search bar myleads section
  # Then System outprint if all the entered details  valid  "<status>" in Leads section
  # Examples:
  # | Search  | status  |
  # | Siva123 | invalid |
  # | mani    | valid   |
  @Myleads @Myleads
  Scenario: Verify the Functionality of My leads on the CRM Sales Panel
    Given User Cliks Show5 dropdown
    And User is select Show5  customer details in Leads table
    And User is select Show10  customer details in Leads table
    And User is select Show15  customer details in Leads table
    And User is select Show20  customer details in Leads table

  # And User Clicks Next button in customer details in Leads table
  # And User Clicks preview button in customer details in Leads table
  # And User clicks Forwardbutton in customer details in Leads table
  # And User Clicks Backward button in customer details in Leads table
  @Customer
  Scenario: Verify the functionality of Customers on the CRM sales panel
    Given User is on Customers field
    When User Clicks all status Dropdown in Customers field
    And User Clicks Active Customers in all status Dropdown
    And User clicks InActive Customers In all status Dropdown
    And User Clicks All status Dropdown
    And User Clicks View button in customers details
    And User Clicks View button inside deals section
    And User Clicks View button Inside Quotation section
    And User Clicks view button Inside Orders Section
    And User Clicks View button Inside Tickets section
    And User Clicks Cancel button in customers details

  @Customer
  Scenario Outline: Verify the Functionality of Customers on the CRM Sales Panel
    Given User clicks on search bar in Customers field
    When User enters "<Search>" in search bar Customers field
    Then System outprint if all the entered details  valid  "<status>" in  Customers section

    Examples:
      | Search        | status |
      | Best Buy Corp | valid  |

  @Followup
  Scenario: Verify the functionality of Follow-up on the CRM sales panel
    Given User is on Followup field
    When User clicks on Totalfollowup in Followup field
    And User Compares and Validates the Total Followup card in Followup page
    And User giving data in the Requirement input field
    And User Giving data in the Notes Input field
    And User clicks completed button
    And User Compares and Validates the Completed card  Followup page

  @Followup
  Scenario Outline: Verify the functionality of Follow-up  on the CRM sales panel
    Given User clicks on search bar in Follow-up field
    When User enters "<Search>" in search bar Follow-up field
    Then System outprint if all the entered details  valid  "<status>" in Follow-up section

    Examples:
      | Search | status |
      | sneha  | valid  |

  @Orders
  Scenario: Verify the functionality of Orders on the CRM sales panel
    Given User is on Orders field
    When User clicks on All status Dropdown in orders field
    And User clicks on New Dropdown in orders field
    And User clicks on Processing Dropdown in orders field
    And User clicks on Completed Dropdown in orders field
    And User clicks on Cancelled Dropdown in orders field
    And User clicks on Alluser dropdown in orders field

  @Orders
  Scenario Outline: Verify the functionality of Orders on the CRM sales panel
    Given User clicks on search bar in Orders field
    When User enters "<Search>" in search bar  Orders field
    Then System outprint if all the entered details  valid  "<status>" in Orders section

    Examples:
      | Search | status  |
      | sneha  | Invalid |
      | Jane   | Valid   |

  @Orders
  Scenario: Verify the functionality of Orders on the CRM sales panel
    Given User clicks on Show5 Dropdown in order section
    When User clicks on next page button in customer details in order table
    And User clicks on preview page button in customer details in order table
    And User Clicks Backward button in customer details in order table
    And User clicks Forward button in customer details in order table
    And User clicks on Show10 Dropdown in order section
    And User clicks on Show20 Dropdown in order section
    And User clicks on Show50 Dropdown in order section

  @Quotation
  Scenario: Verify the functionality of Quotation on the CRM sales panel
    Given User is on  quotation  page
    When User clicks on Create Quotation in quotation field

  @Quotation
  Scenario Outline: Verify the functionality of Quotation on the CRM sales panel
    Given User clicks on select dropdown in create quotation
    When User enters a email "<Email>"  email field in create quotation
    And User Enters a Mobile number "<MobileNumber>" in mobile number field
    And User Enters Data Issued "<DataIssued>" in create quotation
    And User enters Valid Until "<ValidUntil >" in create quotation
    And User enters Notes "<Notes>" in create quotation
    And User enters TermsandConditions "< TermsandConditions >" in Create quotation
    And User clicks Add item in create quotation
    And User enters Item name "<Itemname >" in add item
    And User enters Quantitity in add item
    And User enters Unit price in add item
    And User Clicks Create quotation button

    Examples:
      | Email           | MobileNumber | DataIssued | ValidUntil | Notes           | TermsandConditions     | Itemname |
      | sneha@gmail.com | 8838175122   | 25/05/2026 | 29/05/2026 | additionalnotes | Payment within 30 days | laptop   |

  @Quotation
  Scenario Outline: Verify the functionality of Quotation on the CRM sales panel
    Given User clicks on search bar in Quotation field
    When User enters "<Search>" in search bar  Quotation field
    Then System outprint if all the entered details  valid  "<status>" in Quotation section

    Examples:
      | Search | status  |
      | sneha  | Invalid |
      | Jane   | Valid   |

  @Quotation
  Scenario: Verify the functionality of Quotation on the CRM sales panel
    Given User clicks on All status Dropdown in Quotation field
    When User select Draft  Dropdown in Quotation field
    And User select Sent Dropdown in Quotation field
    And User Select Approved in Quotation field
    And User Select Rejected in Quotation field
    And User  Select All status Dropdown

  @Quotation
  Scenario: Verify the functionality of Quotation on the CRM sales panel
    Given User clicks on View button in Total Quotation Table

  @Quotation
  Scenario Outline: Verify the functionality of Quotation on the CRM sales panel
    Given User Clicks on Create offer button in Quotation details page
    When User Enters Expected date "<Expecteddate>" in Create Order from Quotation page
    And User Select delivery address "<deliveryaddress>" in Create Order from Quotation
    And User Select Payment Information in Create Order from Quotation
    And User Enters Purchase Order Number "<PurchaseOrderNumber>" in Create Order from Quotation
    And User Enters Special Instructions "<SpecialInstructions>" in Create Order from Quotation
    And User Clicks on Create Order in in Create Order from Quotation
    Then Enters all valid details it navigate to the next page "<Status>" in Quotation field

    Examples:
      | Expecteddate | deliveryaddress | PurchaseOrderNumber | SpecialInstructions | Status  |
      |              | chennei         | 2345678             | Without Damage      | Invalid |
      | 30/05/2026   |                 | 2345678             | Without Damage      | Invalid |
      | 30/05/2026   | chennei         |                     | Without Damage      | Invalid |
      | 30/05/2026   | chennei         | 2345678             |                     | Invalid |
      | 30/05/2026   | chennei         | 2345678             | Without Damage      | Valid   |

  @Quotation
  Scenario: Verify the functionality of Quotation on the CRM sales panel
    Given User Clicks Downloadpdf in Quotation details page
    When User clicks Send email in Quotation details page
    And User Clicks on Approved button in Total Quotation Table
    And User Clicks Rejected Button in total Quotation Table

  @Quotation
  Scenario: Verify the functionality of Quotation on the CRM sales panel
    Given User clicks on Show5 Dropdown in Quotation field
    And User Clicks on Next button in Quotation field
    And User clicks on Preview button in Quotation field
    # And User Clicks on Backward button in Quotation field
    # And User Clicks on Forward button in Quotation field
    And User clicks on Show10 Dropdown in Quotation field
    And User Clicks on Show20 Dropdown in Quotation field
    And User Clicks on Show50 Dropdown in Quotation field

  @Deals
  Scenario: Verify the functionality of Deals on the CRM sales panel
    Given User is click on Deals Field
    When User is on Deals Field
    And User clicks on Create deals in deals field

  @Deals
  Scenario Outline: Verify the functionality of Deals on the CRM sales panel
    Given User enters Customers name "<Customersname>" in Add new deals
    When User enters Deal name "<Dealname>" in Add new deals
    And User enters Deal value "<Dealvalue>" in Add new deals
    And User Select stage in Add new deals
    And User Enters Probability "<Probability>" in Add new deals
    And User enters Expected Close Date "<ExpectedCloseDate>" in Add new deals
    And User enters Notes "<Notes>" in Add new deals
    And User clicks on Add deals

    Examples:
      | Customersname | Dealname          | Dealvalue | Probability | ExpectedCloseDate |
      | Sneha         | Retail Chain Crop | 3000      | 20          | 01/06/2026        |

  @Deals
  Scenario: Verify the functionality of Deals on the CRM sales panel
  # Given User Compares and Validates the Total Pipeline in deals field
    When User Compares and Validates the Won deals in deals field
    And User Compares and Validates the Open Deals in deals field
    When User drag and drop the card from new to won
    When User see the updated count
    And User Clicks All status dropdown in Deals field
    And User clicks New dropdown in Deals field
    And User clicks on Proposal dropdown in Deals field
    And User clicks Negosiation dropdown in Deals field
    And User clicks Won dropdown in Deals field
    And User clicks Lost dropdown in Deals field
    And User clicks All status in Deals field

  @Deals
  Scenario Outline: Verify the functionality of Deals on the CRM sales panel
    Given User clicks on search bar in Deals field
    When User enters "<Search>" in search bar  Deals field

    Examples:
      | Search |
      | sara   |

  @Support
  Scenario: Verify the functionality of Support on the CRM sales panel
    Given User clicks on Support field
    When User is on Support field
    And User clicks on Create ticket in support field

  @Support
  Scenario Outline: Verify the functionality of Support on the CRM sales panel
    Given User enters Customer name "<Customername>" in create tickets
    When User clicks on select Category dropdown in create tickets
    And User clicks on Select Priority dropdown in create tickets
    And User Clicks Assigned to dropdown in create tickets
    And User enters Description "<Description>" in Create tickets
    And User enters Notes "<Notes>" in create tickets
    And User clicks on Open Update status in create ticket
    And User clicks on Inprogress Update status in create ticket
    And User clicks on Resolved Update status in create ticket
    And User clicks on Onhold Update status in create ticket
    And User clicks on Closed Update status in create ticket
    And User Upload to the Ticket
    And User clicks on Create ticket button

    Examples:
      | Customername | Description             | Notes                  |
      | Sneha        | Ticket has been created | Kindly Check the issue |

  @Support
  Scenario: Verify the functionality of Support on the CRM sales panel
    Given User  clicks on All status dropdown in Support field
    When User Select on Open dropdown in Support field
    And User Select on Inprogress  dropdown in Support field
    And User Select on Onhold  dropdown in Support field
    And User Select on Resolved dropdown in Support field
    And User Select on Closed dropdown in Support field
    And User Select on All status dropdown in Support field

  # Scenario Outline: Verify the functionality of Support on the CRM sales panel
  # Given User clicks on search bar in  Support  field
  # When User enters "<Search>" in search bar   Support  field
  # Then System outprint if all the entered details  valid  "<status>" in  Support  section
  # Examples:
  # | Search    | status  |
  # | sneha     | Invalid |
  # | Meenatchi | Valid   |
  # Scenario Outline: Verify the functionality of Support on the CRM sales panel
  # Given User enters Customer name "<Customername>" in edit tickets
  # When User clicks on select Category dropdown in edit tickets
  # And User clicks on Select Priority dropdown in edit tickets
  # And User Clicks Assigned to dropdown in edit tickets
  # And User enters Description "<Description>" in edit tickets
  # And User enters Notes "<Notes>" in edit tickets
  # And User clicks on Open Update status in edit ticket
  # And User clicks on Inprogress Update status in edit ticket
  # And User clicks on Resolved Update status in edit ticket
  # And User clicks on Onhold Update status in edit ticket
  # And User clicks on Closed Update status in edit ticket
  # And User Upload to the Edit Ticket
  # And User clicks on Update ticket button
  # And User clicks on Cancel edit button
  # Examples:
  # | Customername | Description             | Notes                  |
  # | Sneha        | Ticket has been created | Kindly Check the issue |
  @Support
  Scenario: Verify the functionality of Support on the CRM sales panel
    Given User clicks on Show5 dropdown in Support Field
    When User clicks on Show10 dropdown in Support Field
    And User clicks on Show20 dropdown in Support Field
    And User clicks on Show50 dropdown in Support Field

  # And User Clicks on Next button in Support field
  # And User clicks on Preview button in Support field
  # And User Clicks on Backward button in Support field
  # And User Clicks on Forward button in Support field
  @Payment
  Scenario: Verify the functionality of Payment on the CRM sales panel
    Given User clicks on Payment Field
    When User is on Payment field
    And User Compares and Validates the Total invoiced in Payment Field
    And User Compares and Validates the Collected in Payment Field
    And User Compares and Validates the Pending in Payment Field
    And User Compares and Validates the Collection Rate in Payment Field

  @Payment
  Scenario Outline:
    Given User clicks on search bar in  Payment  field
    When User enters "<Search>" in search bar   Payment  field
    Then System outprint if all the entered details  valid  "<status>" in  Payment  section

    Examples:
      | Search | status  |
      | sneha  | Invalid |
      | Jane   | Valid   |

  @Payment
  Scenario: Verify the functionality of Payment on the CRM sales panel
    Given User clicks on All status Dropdown in Payment field
    When User Clicks on Pending Dropdown in Payment field
    And User Clicks on partial Dropdown in Payment field
    And User Clicks on Paid Dropdown in Payment field
    And User clicks on view button in Invoice & Payments table
    And User clicks on Add Follow_up in Followup history

  @Payment
  Scenario Outline: Verify the functionality of Payment on the CRM sales panel
    Given User Enter on Follow up Date "<FollowupDate>" in Followup history
    When User Enter Notes "<Notes>" in Followup history
    Then System outprint if all the entered details  valid  "<status>" in Followup history

    Examples:
      | FollowupDate | Notes              | Status  |
      |              |                    | InValid |
      | 5/06/2026    | Need Extra Details | Valid   |

  @Payment
  Scenario: Verify the functionality of Payment on the CRM sales panel
    Given User clicks on Send email in Followup history
    When User Clicks on View invoice Details in Followup history
    And User Clicks Close button in  Followup history
    And User clicks on Show5 dropdown in Payment Field
    And User Clicks on Next button in Payment field
    And User clicks on Preview button in Payment field
    And User Clicks on Backward button in Payment field
    And User Clicks on Forward button in Payment field
    And User clicks on Show10 dropdown in Payment Field
    And User clicks on Show20 dropdown in Payment Field
    And User clicks on Show50 dropdown in Payment Field

  @Report
  Scenario: Verify the functionality of Report on the CRM sales panel
    Given User clicks on Report Field
    When User is on Report field
    And User Clicks on Overview Section
    And User Compares and Validates the totalRevenue card in Overview Section
  # And User Compares and Validates the totalCustomers card in Overview Section
    And User Compares and Validates Convertion Rate Card in Overview Section

  @Report
  Scenario: Verify the functionality of Report on the CRM sales panel
    Given User Clicks on Leads Section
    When User Compares and Validates Total Leads Card in Leads Section
    And User Compares and Validates Converted Card in Leads Section
    And User Compares and Validates Convertion Rate Card in Leads Section

  @Report
  Scenario: Verify the functionality of Report on the CRM sales panel
    Given User clicks on sales Section
  # When User Compares and Validates the totalRevenue card in sales Section
  # And User Compares and Validates the totalOrders card in sales Section
    And User Compares and Validates the WonDeals card in sales Section
    And User Compares and Validates the Quotation card in sales Section

  @Report
  Scenario: Verify the functionality of Report on the CRM sales panel
    Given User Clicks on Support Section
    When User Compares and Validates the Totalticktes card in Support Section
  # And User Compares and Validates the Open Tickets card in Support Section
    And User Compares and Validates the Resolved card in Support Section
    And User Compares and Validates the Resolution Rate card in Support Section
    And User clicks on Team section

  @Header
  Scenario: Verify the functionality of Header on the CRM sales panel
    Given User clicks on Profile  Icon in Dashboard field
    When User is on Profile page
    And User Clicks on Edit profile in Personal Information

  @Header
  Scenario Outline: Verify the functionality of Header on the CRM sales panel
    Given User enters Full name "<Fullname>" in Personal Information
    When User enters Email Address "<EmailAddress>" in Personal Information
    And User enters Mobile Number "<MobileNumber>" in Personal Information
    And User enters Username "<Username>" in Personal Information
    And User enters Account Created "<AccountCreated>" in Personal Information
    And User enters Last Login "<LastLogin>" in Personal Information
    And User clicks on Update Profile
 
 Examples:
 
      | Fullname  | EmailAddress  | MobileNumber | Username | AccountCreated | LastLogin        |
      | Snehakiaq | sneha@crm.com | 8838175122   | Sneha    | 25/06/2026     | 2026-03-03T12:27 |
      
      
   
    Scenario Outline: Verify the functionality of Header on the CRM sales panel
    Given User Clicks on Password Change 
    When User enters New Password "<NewPassword>" in Change password section 
    And User enters Confirm Password "<ConfirmPassword>" in Change password section 
    And User Clicks Sumbit button in Change password section 
    Then System outprint if all the entered details  valid  "<status>" in Change password section
    And User Clicks Cancel button in Change password section   
 
      
  Examples:     
      
    |NewPassword|ConfirmPassword|  
    |Sneha@123  | Sneha@123     | 
      
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
