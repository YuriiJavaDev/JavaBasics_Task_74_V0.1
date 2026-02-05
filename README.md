# Financial Report (JavaBasics_Task_74_V0.1)

## 📖 Description
This project simulates the preparation of a quarterly financial report for investors. It demonstrates how to use the **DecimalFormat** class in Java to maintain a consistent professional appearance by ensuring all monetary values are displayed with exactly two decimal places.

## 📋 Requirements Compliance
Task 74:
**Format quarterly revenue to exactly two decimal places using DecimalFormat.**

**Requirements:**
- Declare a `double` variable `quarterlyRevenue` (e.g., 3.1).
- Initialize `DecimalFormat` with the pattern `"0.00"`.
- Convert the `double` value into a formatted `String`.
- Output the formatted result to the console, ensuring trailing zeros are present.

## 🚀 Architectural Stack
- **UI/UX Data Formatting**: Standardizing numerical output for human-readable reports and interfaces.
- **Java Text Utilities**: Utilizing the `java.text` package to handle locale-independent number formatting.

## 🏗️ Implementation Details
- **The Padding Effect**: Unlike mathematical rounding, `DecimalFormat("0.00")` forces the inclusion of zeros. For example, `3.1` becomes `"3.10"`.
- **String Conversion**: The result of formatting is a `String`, which is ideal for final output but not for further mathematical calculations.

## 📋 Expected result
```text
Quarterly Revenue: 3.10M
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── FinancialReport.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.text.DecimalFormat;

public class FinancialReport {
    public static void main(String[] args) {
        double quarterlyRevenue = 3.1;
        DecimalFormat df = new DecimalFormat("0.00");
        String formattedRevenue = df.format(quarterlyRevenue);

        System.out.println("Quarterly Revenue: " + formattedRevenue + "M");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
