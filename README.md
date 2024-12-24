# LDTS - TURMA 12, GRUPO 6
# **Soltem a parede!**

---
## Table of contents
**1. Introduction**

**2. List of features**

**3. Planned features**

**4. Design patterns and consequences**

**5. Unit Tests**


---
## Introduction
"Soltem a parede" is an enthusiastic game where your objective is to dodge a series of barriers coming your way!
These barriers have different abilities, and you can collect powerups throughout the game to help achieve the highest possible score.
However, as the game progresses, the difficulty increases, requiring you to be agile and strategic. 

This project was developed by Miguel Neri (up202006475@up.pt), Santiago Ferreira (up202304904@up.pt), and Sofia Miguel Coutinho (up201907520@up.pt) for the LDTS course 2024-2025.

---
## Implemented Features



**Connected Menus:** The user has the capability of browsing through the different menus including in the game (Guide Menu, Main Menu and the Game Over Menu when the player loose)

**Timer:** A timer that starts at a designated value and changes throughout the game.

**Barriers:** Randomly generated barriers that have effects on the player.

**Powerups:** Randomly generated powerups that have effects on the player.

**Movement:**  Left_arrow/right_arrow movement allowed.

**Score:** Counts the number of barriers successfully avoided by the player.

**Difficulty:** Ramping up difficulty system, that increases based on the score (the higher the score the faster the barriers fall).

**Music:** A soundtrack for the game (with two different types of music, one for the menus and the other to play while the game is running).

---

![Main Menu](images/main-menu-state.png)

![Guide Menu](images/guide-menu-state.png)

![Game state 1](images/game-state-1.png)

![Game state 2](images/game-state-2.png)

![Game Over](images/game-over-state.png)

![Difficulty system](images/print_Difficulty.png)


## Planned features:


Given more time, we would like to implement some more powerups and barriers, such as a SlowDown Barrier, which would slow the movement of the player, and a Missile Powerup, which would, when activated, destroy the next barrier approaching.


---
## Design patterns and consequences:


### 1) Code Structure

**Problem Context:**

To better organize our code, enabling us to work as a team without conflicts, perform deeper testing of small actions, and manage the code more efficiently, it was necessary to choose the best approach for the project.

**Model-View-Controller Pattern:**

We decided to use the "MVC Pattern", dividing the code into three parts:

**Model:** Represents the data for the elements, the arena, and the game menu.

**Viewer:** Displays the Model's data and forwards user inputs to the Controller.

**Controller:** Provides data from the Model to the Viewer while interpreting user inputs based on game rules.

These three packages are independent but interact with each other to ensure the game functions and flows properly.


***Implementation:***


![MVC_Pattern](images/MVC.png)

These patterns can be found at:
   - [Model](../src/main/java/com/SofiaMiguel9/projeto/model)
   - [Viewer](../src/main/java/com/SofiaMiguel9/projeto/viewer)
   - [Controller](../src/main/java/com/SofiaMiguel9/projeto/controller)


**Consequences:**

This model makes the code easier to test and more organized, simplifying modifications. Although it is not a model we were accustomed to using, it has proven to be a good choice. 


### 2) Game State

**Problem Context:**

In our game, the player can switch between various states, such as the main menu, the instructions menu, and the game itself. Therefore, the program must handle these states simply and efficiently, allowing seamless transitions between states based on user input.

**State Pattern:**

We decided to use the "State Pattern", enabling an object to have its behavior determined by the state it is currently in.

***Implementation:***

![MVC_Pattern](images/State.png)

These patterns can be found at:

- [States](../src/main/java/com/SofiaMiguel9/projeto/state)

**Consequences:**

This model allows the user to change the game state multiple times during a single session, reflecting these transitions more clearly in the code without the need for multiple flags and complex condition sets. While this approach creates more classes, it simplifies the overall program design.


### 3) Unique Instance Management

**Problem Context:**

In our game, certain components must have a single, shared instance throughout the program to ensure consistent behavior and state management. Allowing multiple instances of these components could lead to inconsistencies, errors, and difficulty in managing global state. Thus, a reliable solution is required to ensure these components remain singular and globally accessible.

**Singleton pattern:**

To address this, we decided to use the "Singleton Pattern", ensuring that only one instance of a class is created and providing a global point of access to it.

These patterns can be found at classes such as Game and MusicPlayer.

**Consequences:**

The Singleton Pattern ensures a single, consistent instance for critical components, reducing the complexity of managing shared resources. It avoids errors related to multiple instances while making the code more modular and organized.

### 4) Object Creation Management

**Problem Context:**

In our game, we need to create various types of objects, such as barriers, power-ups, and elements, each with unique properties and behaviors. Manually creating these objects throughout the code would lead to duplication, reduced maintainability, and increased complexity when adding new types or modifying existing ones. A structured approach was required to centralize and simplify the object creation process.

**Factory Pattern:**

To address this, we decided to use the "Factory Pattern", delegating the responsibility of object creation to a dedicated factory class. This pattern allows us to encapsulate the instantiation logic, making the code more flexible and easier to extend.

***Implementation:***

![Factory_Pattern](images/Factory.png)

**Consequences:**

The Factory Pattern simplifies the creation of game elements by centralizing the logic in a single place. This approach makes the code more modular, easier to maintain, and scalable when adding new types of objects.


### 5) Behavior flexibility

**Problem Context:**

In our game, different components require varied behaviors that can change dynamically, such as movement patterns, scoring systems, or collision detection. Hardcoding these behaviors would make the code inflexible, harder to maintain, and more prone to errors when new behaviors are introduced or existing ones are modified.

**Strategy Pattern:**

To address this, we decided to use the "Strategy Pattern", allowing algorithms to be defined and encapsulated independently and enabling their behavior to be swapped dynamically at runtime.

**Consequences:**

The Strategy Pattern allows us to separate and encapsulate different behaviors, making the code more flexible and easier to extend. It simplifies the process of adding or modifying behaviors without affecting other parts of the system.

---
### **UML diagram:**
![Class Uml with Patterns](images/final_uml.png)                                                                                            


---
## Unit tests:
1) **Player's movement:** checks if the player correctly moves left or right.


2) **Barriers collision:** checks if the player coliides with a barrier.


3) **Barriers' effect on timer:**
- checks if the timer is affected when a barrier hits the player.
- checks if the timer is affected when a player successfully avoids a barrier.


4) **Timer:** checks if the time is decreasing correctly throughout the game.


5) **Score:** checks if the score increases correctly if a player successfully avoids a barrier.

---

### *Coverage Report*
![img.png](images/Tests.png)


### AUTO-AVALIAÇÃO

- Sofia: 33.3%
- Santiago: 33.3%
- Miguel: 33.3%
