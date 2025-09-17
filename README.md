# Java Networked Trading Card Game Client

This is a client-side application built in Java to communicate with a server for the "Hollomon" trading card game. It was developed as a university project to demonstrate core networking, data handling, and object-oriented programming principles in Java.

## The Challenge

The objective was to build a client capable of interacting with a pre-existing server protocol. This involved establishing a network connection, sending text-based commands, and parsing the server's text responses into structured, usable Java objects.

## Key Features

*   **Network Communication:** Connects to a server via TCP/IP using Java Sockets to send and receive data streams.
*   **User Authentication:** Implements a `login()` method to handle user authentication against the server.
*   **Data Management:** Provides functionality to `getCards()`, `getOffers()`, `getCredits()`, `buyCard()`, and `sellCard()`, managing the full lifecycle of a player's interaction with the game's marketplace.
*   **Custom Data Parsing:** A custom `CardInputStream` class handles the deserialization of raw server text into structured `Card` objects.

## Object-Oriented Design & Core Java

A key focus of this project was the correct implementation of the `Card` model object.
*   **`equals()` & `hashCode()`:** These methods were carefully overridden to ensure that each card is treated as a unique entity based on its properties (ID, name, rank), allowing for correct behavior in data structures like `HashSet`.
*   **`compareTo()`:** The `Card` class implements the `Comparable` interface, providing custom sorting logic. Cards are sorted first by rank, then by name, and finally by ID, enabling ordered collections like `TreeSet`.
*   **Unit Testing:** A `CardTest` class was developed to validate the core logic using assertions, ensuring the correctness of the `Card` object's behavior.

## Technologies & Concepts
*   **Language:** Java
*   **Core Concepts:** Client-Server Networking (TCP/IP Sockets), Object-Oriented Programming, Data Parsing/Deserialization, Unit Testing (JUnit/Assertions), `equals()`/`hashCode()` contract, Java Collections Framework.

**Note:** This project is a client application and requires the corresponding Hollomon server (provided by the university) to be running for full functionality.