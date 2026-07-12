Feature: Search and place the order for products

Scenario: Search experience for product in both and offers page
Given User is on greenCart landing page
When User searched with shortname "Tom" and extracted actual name of product
Then user searched for "Tom" same shortname in offers page 
And validate product name in offers page matches with landing page


