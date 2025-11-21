Feature: Facebok application

  Scenario Outline: Validate register page functionality
    Given User should be on register page
    When User should enter all test data from Excel sheet "<Sheetname>" and row <RowNumber>
    Then User click on signup button

    Examples: 
      | Sheetname | RowNumber |
      | Fb_V      |         1 |
      | Fb_V      |         4 |
