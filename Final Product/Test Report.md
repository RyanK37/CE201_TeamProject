# Test Report
## Testing Performed
> The ChildHealth application was tested to ensure that all functionalities work as expected. The testing covered:

- Functional Testing:

    - Verified that users can add, update, and delete child records.
    - Checked if health tracking features (growth, medication, sleep, temperature) store and retrieve data correctly.
    - Ensured that only authenticated users can access the system.

- UI Testing:

    - Confirmed that Thymeleaf templates render correctly in the browser.
    - Checked for proper navigation between pages (e.g., child_info.html, children.html).

- API Testing :

    - Tested the /api/medication-plan/add endpoint by sending a POST request with a medication plan.
    - Verified that the /api/medication-plan/child/{childId} GET request returns the correct medication plans for a given child.

- Edge Case Testing:

    - Attempted to delete a child who has associated health records to check error handling.
    - Entered incorrect login credentials to ensure the authentication system blocks unauthorized access.
    - Tried submitting empty or invalid data to test backend validation.

### Screenshots of Expected vs. Actual Results

> Here are short descriptions for each section comparing the expected vs. current implementation based on the images in this report:


- The expected child operations feature aimed to provide a seamless way to manage child records.
- The current version appears to have been successfully implemented with a smooth database connection and proper UI integration.

<img src="images/childOperations.png" alt="Child Operations" width="400" height="500"/>

- The initial design planned to allow users to track and update a child's favorite foods.

<img src="images/favFoodExpected.png" alt="Favourite Food in MVP" width="400" height="300"/>

- The current version might include improvements or slight changes in how food data is stored and retrieved.

<img src="images/favFoodNow.png" alt="Favourite Food in Final" width="500" height="300"/>

- The planned website layout featured structured navigation and a clean UI.

<img src="images/websiteExpected.png" alt="Website Layout in MVP" width="500" height="300"/>

- The final version appears to have undergone styling and user experience improvements based on testing feedback.

<img src="images/websiteNow.png" alt="Website Layout in Final" width="500" height="300"/>

- This feature was not included in the MVP Report, but it has now been successfully implemented.
- Users can now add, track, and manage medication plans for children, enhancing the system’s health-tracking capabilities.

<img src="images/medicationNow.png" alt="Medication" width="400" height="500"/>

- This feature was missing in the MVP Report, but it has since been fully implemented.
- Caregivers can now log diaper changes, helping track a child's health and hygiene over time.

<img src="images/diaperChangeNow.png" alt="Diaper Change" width="400" height="500"/>



## Automatic Testing

### JUnit Tests

- Usage: JUnit tests were not extensively used in this project.

- Coverage: Due to the focus on manual testing, the percentage of automated test coverage is low. 

- Future Consideration: Adding unit tests for critical functions (such as childService and medicationPlanService) would improve reliability.

- The project includes JUnit tests for validating key functionalities.

### Handling Untested Functionality

- All functionalities were tested manually.
- When a new feature was added, the developer who implemented it tested it manually before merging.
- No automated integration testing was used, but future improvements could include CI/CD pipelines for running tests automatically.

Example test cases:

    - Checking if childService.addChild() correctly saves a child entity.
    - Verifying medicationPlanService.getMedicationPlansByChildId() returns expected results.


