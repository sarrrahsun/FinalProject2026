# Student Course Management System
By: Soroh Sonnenschein, Student ID: 2543344

## Description

This project is a student course management system developed with Java,
made for the Introduction to Programming final project.

## Features

- Student registration and course withdrawal
- Department and course management
- Assignment creation and weight validation
- Random score generation
- Weighted average calculations
- Grade display in tabular format

## Technologies

- Java
- Maven
- Lombok
- JUnit
- Git and GitHub
- Visual Paradigm

## Project Structure

The project consists of six main classes:

- Address: stores address information and validates postal codes
- Department: manages department names and automatic department IDs
- Student: handles student information, course registration and withdrawal
- Assignment: manages assignment weights, scores and average calculations
- Course: manages students, assignments and final grades
- Util: provides a utility method for title case conversion

In addition, each user-defined method in each class was tested using JUnit 5 testing. 
The tests cover:

- Postal code validation
- Department name validation
- Title case conversion
- Assignment average calculations
- Random score generation
- Student registration and withdrawal
- Assignment weight validation
- Weighted average calculations
- String representations of objects

## Class Diagram

![UML Class Diagram](ClassDiagram.png)