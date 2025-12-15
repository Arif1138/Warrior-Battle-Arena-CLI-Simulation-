⚔️ Warrior Battle Arena (CLI Simulation)
A text-based battle simulation game developed in Java. This project demonstrates core Object-Oriented Programming (OOP) concepts by allowing users to create custom warriors, manage their health stats, and simulate combat scenarios in a dynamic arena.

🚀 Project Overview
This application serves as an interactive console game where the user acts as the "Game Master." You can generate a specific number of warriors, name them, and control the flow of the battle by choosing to attack or heal specific characters in real-time.

🛠️ Key Features
Dynamic Character Creation: Users can define the number of warriors and name them individually using Scanner.

Health Management Logic:

Damage System: Reduces health based on user input. Health cannot drop below 0.

Healing System: Restores health. Includes logic to cap health at a maximum of 100 HP.

Object-Oriented Design: Utilizes Classes, Objects, Constructors, and the this keyword effectively.

Data Structures: Uses Arrays of Objects to manage multiple warrior instances dynamically.

Interactive Menu: A while loop driven menu system for continuous gameplay until exit.

💻 Tech Stack
Language: Java (JDK 8+)

Concepts: OOP (Encapsulation, Constructors), Control Flow, Arrays, Input Handling (java.util.Scanner)

🎮 How to Run
Clone the repository:

Bash

git clone https://github.com/KullaniciAdin/warrior-arena.git
Navigate to the project directory.

Compile the Java file:

Bash

javac GelismisArena.java
Run the application:

Bash

java GelismisArena
📸 Usage Example
Plaintext

Arenaya kaç savaşçı katılacak?: 2
1. Savaşçının ismini giriniz: Geralt
2. Savaşçının ismini giriniz: Arthur

--- MÜCADELE BAŞLIYOR! ---

Güncel Durum:
1-Geralt (100 Can)  2-Arthur (100 Can)

Ne yapmak istersiniz?
1 - Saldırı Yap
2 - İyileştirme Yap
0 - Çıkış
