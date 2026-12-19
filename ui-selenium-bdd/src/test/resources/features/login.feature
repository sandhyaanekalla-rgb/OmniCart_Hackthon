Feature: Login validation
  @smoke @regression
  Scenario Outline: Invalid credentials are rejected
    Given the user is on the OmniCart login page
    When the user logs in with username "<username>" and password "<password>"
    Then the login error contains "<message>"

    Examples:
      | username        | password      | message |
      | locked_out_user | secret_sauce  | locked out |
      |                 | secret_sauce  | username is required |
      | standard_user   | bad_password  | do not match |
