# REQUIREMENTS
### User Stories
- As a father of three kids, I want to be able to add my three kids separately and each of their personal information and keep a track on them.
- https://ce201-tm05.atlassian.net/browse/SCRUM-32 


This task was assigned to Win Pain Heing.The task was completed.

- As a mother,I want tips and  some ideas that can help my child in his overall development.

- https://ce201-tm05.atlassian.net/browse/SCRUM-39


This task was assigned to Anandita Khanna.The task was completed.

- As a mother, I want to track my child's medical health, including vaccinations, and any symptoms, so that I can stay on top of their health needs and ensure timely medical care.
-  https://ce201-tm05.atlassian.net/browse/SCRUM-38

This task was assigned to Anandita Khanna.The task is still ongoing.

-  As a father, I would like to track my kids food intake to ensure they eat healthier, focusing on nutrition and reducing processed foods.
- https://ce201-tm05.atlassian.net/browse/SCRUM-44

This task was assigned to Burak Ozteke.The task is still ongoing.

-  As a babysitter of two kids, I feel responsible for managing their diaper changes to keep them more comfortable and to prevent rashes or other harmful effects.
- https://ce201-tm05.atlassian.net/browse/SCRUM-43

This task was assigned to Burak Ozteke.The task is still ongoing.

-  As a mother of one I would like to be able to track my children sleep schedule to help them develop a healty routine .
- https://ce201-tm05.atlassian.net/browse/SCRUM-40

This task was assigned to Salaar Muhammad.The task is still ongoing.

- As a father of four children I would like to be able to track all my children's temperature regularly.
- https://ce201-tm05.atlassian.net/browse/SCRUM-42

This task was assigned to Salaar Muhammad.The task is still ongoing.
### User Personas
We also made some suitable visual user personas for the website as another modelling technique.

<img src="images/User1.png" alt="Alt Text" width="800" height="400">
<img src="images/User2.png" alt="Alt Text" width="800" height="400">
<img src="images/User3.png" alt="Alt Text" width="800" height="400">

### Requirement modelling Technique (Use case Diagram)
<img src="images/Requirement%20Modeling.png" alt="Alt Text" width="800" height="400">

### Functional Requirements
- **User Registration**: Register users with details like name, email, and password.
- **User Login**: Authenticate and allow access to registered users only.
- **Add Child Details**: Add and link child details (name, age, DOB) to user accounts.
- **Track Patterns**:
    - Feeding, Sleep, Growth, Diaper Change, and Medication records.
- **Generate Reports**: Create reports by aggregating child-related data.
- **Access Control**: Restrict data access to authorized users.


### Non-Functional Requirements
- Performance (eg. speed, no lag)
- Usability (eg. User Friendly interface)
- Data Security
- Data Loss Management (eg. backup data)
- Maintainable System 

# RISK ASSESSMENT
https://ce201-tm05.atlassian.net/browse/SCRUM-45
- The issue: Enhancing Data Security - data such as user log in details and children information
- Description: Encryption of user log in details while mapping the user with associated user id for children information. (Right now the browser(mapping) is showing the login user id which will affect the data security of the user )
Similarly, when accessing the children info mapping is showing the real id of child which in turn could make the data at risk. 
- The issue has not been assigned yet.
- So far the system is focusing on main functionalities, so no notable mitigating actions have been made.

https://ce201-tm05.atlassian.net/browse/SCRUM-46
- The issue: Null values handling
- Description: Right now, even though the database can store null values, when showing the data on html pages the Thyme leaf structure is getting errors on null values.
We will have to think the best way for these null values.
- The issue has not been assigned yet.
- So far the system is focusing on main functionalities, so no notable mitigating actions have been made.

https://ce201-tm05.atlassian.net/browse/SCRUM-47
- The issue: Access level for system admin
- Description: The system admin should be an entity who have control over the whole system.
We are thinking about a system admin entity that can have access to all children of all users and also user data
The system admin details should be highly encrypted.
- The issue has not been assigned yet. 
- So far the system is focusing on main functionalities, so no notable mitigating actions have been made.