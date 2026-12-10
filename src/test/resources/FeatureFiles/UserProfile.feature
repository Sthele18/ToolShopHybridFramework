Feature: User Profile Management


  @LoginRequired
  Scenario: Verify user cannot change password with incorrect current password
    When the user opens the My Profile page
    And the user enters an incorrect current password
    And the user enters a new password
    And the user confirms the new password
    And the user clicks on Change Password
    Then the user should remain on the My Profile page

 @LoginRequired
  Scenario: Verify user can change password successfully
    When the user opens the My Profile page
    And the user enters the current password
    And the user enters a new password
    And the user confirms the new password
    And the user clicks on Change Password
    Then User should be redirected to Login page

