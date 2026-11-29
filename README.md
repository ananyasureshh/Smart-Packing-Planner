# Smart Packing Planner
A Java terminal application that generates customizable packing lists based on trip duration, activities, and travel preferences.

## The Problem

Packing for a trip can be stressful because travelers often forget important items or pack things they do not need. The goal of Smart Packing Planner is to simplify the packing process by automatically generating a personalized packing list based on a user's trip details, while allowing them to customize items and keep track of what they have packed.

## Working MVP (Section 2.1)

The Minimum Viable Product (MVP) for Smart Packing Planner focuses on helping travelers prepare for trips by generating packing lists based on trip duration and selected activities.

### MVP Features (HW9 Do Quadrant)

- [x] Enter trip duration
- [x] Select a trip activity
- [x] Generate a personalized packing list
- [x] Add custom packing items
- [x] Mark items packed or unpacked
- [x] View packed and remaining items

### MVP Testing

The application is tested using normal inputs and edge cases, including different trip durations, activity selections, invalid menu choices, custom items, packing checklist updates, and packing progress.

The application can be cloned from GitHub, compiled using `javac`, and launched from a fresh terminal using the setup instructions below.

## How It Works

Smart Packing Planner asks the user for their trip duration, planned activity, and trip profile. Based on this information, it generates a packing list containing essential items and additional recommendations.

Users can interact with the generated list through a menu that allows them to view, add, remove, search, sort, and manage items. The packing checklist lets users mark items as packed or unpacked, while the progress and summary features help them keep track of their preparation. Packing lists can also be saved and loaded.

### System Diagram

```mermaid
flowchart TD
    A[User] --> B[Trip Information Input]
    B --> C[Packing Planner]
    C --> D[Basic Packing Items]
    C --> E[Activity Recommendations]
    C --> F[Trip Profile Recommendations]
    D --> G[Generated Packing List]
    E --> G
    F --> G
    G --> H[Main Menu]
    H --> I[View Packing List]
    H --> J[Checklist and Progress]
    H --> K[Add or Remove Items]
    H --> L[Search and Sort]
    H --> M[Packing Summary]
    H --> N[Save or Load List]
    N --> O[File Storage]
```

## Tech Stack

- **Language:** Java
- **Libraries:** Java standard libraries
- **Data Structures:** ArrayLists
- **Concepts:** Object-oriented programming, classes, methods, encapsulation, collections
- **External Tools:** Git, GitHub, terminal, Java compiler (`javac`)
- **Data Storage:** File-based saving and loading of packing lists
- **Interface:** Command-line / terminal interface

## Setup and Installation

### Requirements

- Java JDK installed
- Git installed
- Terminal or command-line interface

### 1. Clone the repository

```bash
git clone https://github.com/ananyasureshh/Smart-Packing-Planner.git
```

### 2. Navigate into the project

```bash
cd Smart-Packing-Planner
```

### 3. Compile the Java files

```bash
javac src/*.java
```

### 4. Run the application

```bash
java -cp src Main
```

## Example Run

### Example Input

```text
How many days is your trip? 3

Choose an activity:
1. Beach
2. Hiking
3. Camping
4. None

Enter choice: 1

Choose a trip profile:
1. Business
2. Weekend
3. International
4. None

Enter choice: 4
```

### Example Output

```text
========== PACKING LIST ==========

1. [ ] Phone - ELECTRONICS
2. [ ] Phone charger - ELECTRONICS
3. [ ] Toothbrush - TOILETRIES
4. [ ] Toothpaste - TOILETRIES
5. [ ] Deodorant - TOILETRIES
6. [ ] Shampoo - TOILETRIES
7. [ ] Pajamas - CLOTHING
8. [ ] Walking shoes - CLOTHING
9. [ ] Shirts (x3) - CLOTHING
10. [ ] Underwear (x3) - CLOTHING
11. [ ] Socks (x3) - CLOTHING
12. [ ] Extra outfit - CLOTHING
13. [ ] Sunscreen - OTHER
14. [ ] Sunglasses - OTHER
15. [ ] Swimsuit - OTHER
16. [ ] Beach towel - OTHER
```

The user can then choose from the main menu to manage the packing list, track packing progress, save the list, or load a previously saved list.

## Main Features

- Generates packing lists based on trip duration
- Provides recommendations for beach, hiking, and camping activities
- Provides business, weekend, and international trip profile recommendations
- Categorizes packing items
- Supports quantities for items such as shirts, socks, and underwear
- Adds custom packing items
- Removes items from the packing list
- Searches for packing items
- Sorts packing items alphabetically
- Interactive packing checklist
- Tracks packing progress
- Displays a packing summary
- Saves and loads packing lists

## Project Roadmap

- [x] Set up Java project and GitHub repository
- [x] Create packing item class
- [x] Implement trip duration input
- [x] Generate basic packing lists
- [x] Add activity-specific recommendations
- [x] Support multiple activities and combine recommendations without duplicates
- [x] Add trip profile recommendations
- [x] Implement packing checklist
- [x] Add packed/unpacked functionality
- [x] Implement packing progress tracking
- [x] Add packing summary
- [x] Implement custom packing items
- [x] Add item removal
- [x] Implement item search
- [x] Add alphabetical sorting
- [x] Implement saving and loading packing lists
- [x] Add packing categories
- [x] Add item quantities
- [x] Compile and test program functionality
- [ ] Add a graphical user interface
- [ ] Add weather-based packing recommendations
- [ ] Expand activity and travel recommendations

## Demo

[Add your video walkthrough link here](YOUR_VIDEO_LINK_HERE)

## Author

Ananya Suresh
