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
	File AddProductControler.java lines 177-188 made buyProduct method to check if there is inventory and route to successful or unsuccessful page accordingly
	Created successfulPurchase.html and unsuccessfulPurchase.html to be the pages you are routed to in buyProduct method


