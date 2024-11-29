# MVP Demonstration and MVP Quality
## 1. Brief Description:
>The current MVP includes the layout of the final website with partial implementation of core functionalities such as databese connection, register/login functionality, add child functionality, specific child's details and Spring Boot integration. Future updates will focus on adding features like child management, food tracking, and growth tracking with their graphs to enhance the product's capabilities.
## 2.Screenshots and Narratives:
### Website Layout:

<img src="images/website.png" alt="Website Layout" width="800" height="400"/>

> The homepage of "Pure Growth" presents a clean and user-friendly design, emphasizing simplicity and functionality. It features a navigation bar with links to key sections, including Home, About, Sign In, and Tips, ensuring seamless access to various parts of the platform. At the center, a family-themed illustration reflects the platform's focus on growth and nurturing, creating a visually engaging experience. The footer includes a copyright notice, reinforcing the branding with "© 2024 Pure Growth. All rights reserved." This layout effectively combines aesthetics and usability to create a welcoming first impression.

### Register/Login Functionality:
<img src="images/register.png" alt="Sign Up" width="800" height="400"/>

<img src="images/signin.png" alt="Sign In" width="800" height="400"/>

> Provides user account management through registration and authentication.
> * Login: 
> Registered users log in by entering their username and password.
    The system verifies credentials against the database and grants access upon successful authentication.
    Incorrect credentials prompt an error message for reattempt.
> * Register: Users create an account by entering their username, email, and password in the registration form.
    The system validates and stores the information securely in the database for future authentication.
### Adding Child:
- Below is the screenshot attached for the add child option.As the user clicks in the '+' symbol in the box it allows the user to add a child and then it redirects the user to the child information page whose screenshot is also attached . The user then enters the child information like the (name,sex,age,height). In order to save the child the user then clicks on the add child button at the bottom of the box.Therefore, after doing all this the respective child is added cand is visible on the website.
- There is also a female screenshot attached below which means that if the user has added the child (sex:female) it will show that default picture for female children in the MVP.
- For the final product the user can add their child's specific image.



<img src="images/addchild.png" alt="1" width="600" height="500"/>
-
<img src="images/Addnewchild.png" alt="2" width="600" height="500"/>
-
<img src="images/addchild3.png" alt="3" width="600" height="400"/>
-
<img src="images/allchildren.png" alt="3" width="600" height="400"/>
-

### Specific Child's Details
- When the user click on a child card it will redirect to that specific child's details.
  <img src="images/childdetails.png" alt="3" width="600" height="400"/>
- The buttons for Sleep Tracking, Growth Tracking and etc are still not working as the functionalities have not been implemented.
- The functions are to be implemented in the future.

## 3. Functionality Highlights
> * Website Layout: A responsive and user-friendly design containing as the foundation for future features.
> * Database Connection: Basic setup to handle data storage and retrieval effectively.
> * User Authentication: Initial implementation of register and login functionalities.
> * Spring Boot Integration: Backend framework connected for streamlined application logic.
> * Scalable Structure: The MVP is built with scalability in mind to support upcoming features like growth tracking and food tracking which have been depicted with screenshots below.
## Future Layouts
### Growth Track:
<img src="images/weight_percentile.png" alt="Weight" width="800" height="500"/>

<img src="images/height.png" alt="Height" width="800" height="600"/>

>Displays a planned feature to monitor and visualize user growth over time, currently in development...
### Favorite Food Track:
<img src="images/FavoriteFood.png" alt="Food" width="800" height="400"/>

> A feature to log and track favorite foods, currently in development...

- Other Tracking systems are also still in development including the daily report for the child. <b>Stay Tuned!!