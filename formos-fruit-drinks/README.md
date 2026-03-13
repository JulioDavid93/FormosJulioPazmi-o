# Formos Blended Fruit Drinks Vendor

A lightweight console application for a street vendor to sell blended fruit drinks and track ingredient inventory.

## Requirements

- Java 17 or higher
- Maven 3.6+

## Build

```bash
mvn clean compile
```

## Run

```bash
mvn exec:java -Dexec.mainClass="com.formos.fruitdrinks.Main"
```

Or after compiling:

```bash
java -cp target/classes com.formos.fruitdrinks.Main
```

## Features

### Core (Required)
1. **Hard-coded initial inventory** - Vendor starts with predefined ingredient quantities
2. **List inventory** - View current stock of all ingredients
3. **Sell a drink** - Reduces inventory when a drink is sold
4. **Deny sale** - Prevents sale when insufficient ingredients

### Optional
1. **Low stock warning** - Warns when any ingredient falls below the level needed for 4 more drinks
2. **Mixed fruit drinks** - Supports combinations (e.g., Banana + Strawberry)
3. **Three sizes** - Small (200ml), Medium (300ml), Large (400ml)

## Recipe (per 100ml)
- 50ml blended fruit
- 30ml ice
- 20ml condensed milk
- 8g sugar

## Fruit Requirements (per 100ml blended fruit)
- Strawberry: 100g strawberries
- Banana: 120g bananas
- Mango: 140g mangos
