Feature:Program list for Download file

  Scenario: successfully download the file
    Given click on "https://the-internet.herokuapp.com/download"
    When click on link "some-file.txt"
    Then check file is present