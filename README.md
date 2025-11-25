C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
	File: mainscreen.html 
	Line 14 changed title to Jeremy's Baseball Shop
	Line 19 changed header to Jeremy's Baseball Shop
	Line 21 changed header to Equipment
	Line 53 changed header to Packages

D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
	Created about.html file that contains html for about page
	Created AboutController.java to route mainscreen.html to about.html
	File: mainscreen.html line 90 added button to route to about.html

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
	File: BootStrapData.java
	Line 42 added if statement to only show if both parts and product lists are empty
	Lines 44-80 created 5 sample parts
	Lines 103-112 created 5 sample products

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
•  The “Buy Now” button must be next to the buttons that update and delete products.
• The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
•  Display a message that indicates the success or failure of a purchase
	File: mainscreen.html line 85 created Buy Now button for products
	File: AddProductControler.java lines 177-188 made buyProduct method to check if there is inventory and route to successful or unsuccessful page accordingly
	Created successfulPurchase.html and unsuccessfulPurchase.html to be the pages you are routed to in buyProduct method

G.  Modify the parts to track maximum and minimum inventory by doing the following:
•  Add additional fields to the part entity for maximum and minimum inventory.
•  Modify the sample inventory to include the maximum and minimum fields.
•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
•  Rename the file the persistent storage is saved to.
•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.
	File: Part.java
	Lines 32-36 made 2 variables for minInventory and maxInventory
	Lines 50-51 and 59-60 added minInventory and maxInventory to both part constructors
	Lines 103-109 made getter and setter for minInventory and maxInventory
	File: BootStrapData.java lines 50, 51, 60, 61, 70, 71, 79, 80, 88, 89 added minInventory and maxInventory for all sample parts
	File: InhousePartForm.html lines 26-30 added additional text inputs for inventory to InhousePartForm so the user can set the maximum and minimum inventory
	File: OutsourcedPartForm.html lines 27-31 added additional text inputs for inventory to OutsourcedPartForm so the user can set the maximum and minimum inventory
	File: application.properties line 6 changed the file name the persistent storage is saved to
	File: AddInhousePartController.java lines 43-52 	modified code to ensure the inventory is between minInventory and maxInventory and added error message for low and high 	inventory in part H
	File: AddOutsourcedPartController.java lines 44-53 modified code to ensure the inventory is between minInventory and maxInventory and added error message for low and high inventory 	in part H

H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
•  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
•  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
•  Display error messages when adding and updating parts if the inventory is greater than the maximum.
	File: EnufPartsValidator.java 
	Lines 37-38 Displays error message for low inventory when adding and updating products lowers the part inventory bellow the minimum

I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.
	File: PartTest.java 
	Lines 160-175 added test for the maximum and minimum fields

J.  Remove the class files for any unused validators in order to clean your code.
	Deleted DeletePartValidator.java after using find usage feature and returning no results