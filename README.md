# LDTS - TURMA 12, GRUPO 6
# **Soltem a parede!**



### This project was developed by:

up202304904 Santiago Ferreira 

up202006475 Miguel Neri

up201907520 Sofia Miguel Coutinho

---
## Table of contents
**1. Introduction**

**2. List of features**

**3. Planned features**

**4. Design patterns and consequences**

**5. Unit Tests**

**6. Planned unit tests**

---
## Introduction
>Our project consists in a game where the user controls a character that can only move horizontally, and the main objetive is to avoid a set of barriers that keep moving towards the player. 
>
>The game is ruled by a timer, and it ends when it reaches zero. The time decreases as the game is running and when a barrier is hit. On the other hand, if the player successfully avoids the barrier, the time increases. 
>
>There are several types of barriers, and all have different effects on the player and timer. The player can also pick up random powerups that spawn to facilitate the game.

---
## List of features

**Preferences:** The user can change its preferences.

**Menus:** An initial menu where the user can change its preferences and start the game; Final menu  where the user can start a new game or quit.

**Instructions:** A page that shows instructions.

**Timer:** A timer that starts at a designated value and changes throughout the game.

**Barriers:** Randomly generated barriers that have effects on the player.

**Powerups:** Randomly generated powerups that have effects on the player.

**Movement:** Both AD and left_arrow/right_arrow movement allowed.

**Score:** Counts the number of barriers successfully avoided by the player.

---
## Planned features:

**Types of barriers:** Several types of barriers that will affect the game and the player differently. For example: a barrier that inverts the player's movement.

**Types of powerups:** Several types of powerups that will affect the game and the player differently, such as shields, missiles, clock and a superstar.

![Mockup-Main Menu](images/Mockup-5.png)

![Mockup-Barrier Passed](images/Mockup-2.png)

![Mockup-Barrier Hit](images/Mockup-3.png)

![Mockup-Game Started](images/Mockup-1.png)

![Mockup-Game Over](images/Mockup-4.png)

---
## Design patterns and consequences:

**MCV Pattern:** Organizes the application into three distinct parts to improve separation of concerns and facilitate maintenance.

**Factory Pattern:**  Simplifies the creation of new objects (barriers, powerups) without needing to specify concrete classes.

**Observer Pattern:**  Automatically updates parts of the game (score, timer) when the state changes, avoiding repetitive logic.

**State Pattern:**  Manages changes in game behavior based on the current state (menu, playing, game over).

**Component Pattern:**  Allows for the creation of objects composed of modular and reusable components (movement, effects, etc.), enhancing flexibility and maintenance.

### **UML diagram:**
![Class Uml with Patterns](images/ldts.uml.png)                                                                                            


---
## Unit tests:
1) **Player's movement:** checks if the player correctly moves left or right.


2) **Barriers collision:** checks if the player coliides with a barrier.


3) **Barriers' effect on timer:**
- checks if the timer is affected when a barrier hits the player.
- checks if the timer is affected when a player successfully avoids a barrier.


4) **Timer:** checks if the time is decreasing correctly throughout the game.


5) **Score:** checks if the score increases correctly if a player successfully avoids a barrier.

## Planned unit tests:
1. **Effects of powerups:** checks if the different types of powerups work correctly.


2. **Barriers' effect on the player:** checks if the different types of barriers affect the player accordingly.


3. **End of game:** checks if, when the timer reaches zero, the game ends successfully.


### *Coverage Report*
![img.png](img.png)