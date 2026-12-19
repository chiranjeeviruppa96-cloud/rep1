# Audi Service Centre Management System

A Java console-based prototype for managing a vehicle service visit, checking spare-part compatibility, calculating replacement costs, and displaying updated inventory.

## Overview

The program collects vehicle details from the user and creates a sample spare-parts inventory. It then lets the user select parts for replacement. A selected part is checked against the vehicle's model number before its price is added to the service total. At the end, the program prints a vehicle summary and the inventory stock levels.

## Features

- **Vehicle details:** Enter the vehicle model name, model number, year of manufacture, manufacturer, and country of origin.
- **Sample inventory generation:** Creates 10 spare-part entries with sample prices, quality values, stock quantities, and compatible model numbers.
- **Compatibility check:** Checks whether a selected spare part is compatible with the entered vehicle model number.
- **Replacement cost calculation:** Adds the prices of compatible selected parts and displays the total.
- **Inventory update:** Decreases the stock count for replaced parts and displays the resulting inventory.
- **Service summary:** Prints the entered vehicle information and updated stock levels.

## Technology

- Java
- Java standard library: `java.util` and `java.io`
- Console-based user interface

## Project structure

```text
.
├── Q_audicentre.java
└── README.md
```

The source file contains the `Q1` entry-point class and the supporting `vehicle`, `spare_parts`, and `custumor` classes.

## How to run

The source file is named `Q_audicentre.java`, while its public class is named `Q1`. Java requires a public class to be stored in a file with the same name. To compile the current source without editing it, make a copy named `Q1.java`:

```bash
cp Q_audicentre.java Q1.java
javac Q1.java
java Q1
```

On Windows Command Prompt, use:

```bat
copy Q_audicentre.java Q1.java
javac Q1.java
java Q1
```

A JDK must be installed and available on your system's PATH.

## Usage

1. Run the program.
2. Enter the requested vehicle details.
3. Review the displayed spare-parts list.
4. Enter the part selections as prompted. Enter `-1` when you have finished selecting.
5. Review the replacement cost and final vehicle/inventory summary.

## Notes and current limitations

- Inventory data is generated randomly each time the program runs; it is not stored permanently.
- This is a learning/prototype project, not a production service-centre or billing system.
- Input validation and selection-boundary handling can be improved before real-world use.

## Possible improvements

- Add persistent storage for vehicles, parts, and inventory.
- Add stronger input validation and clearer part-selection handling.
- Allow inventory and compatibility data to be managed by an administrator.
- Separate the classes into appropriately named files and packages.
- Add service history, invoices, and automated tests.

---

Created as a Java programming project to practise classes, objects, arrays, user input, conditional logic, and basic inventory operations.
