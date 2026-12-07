
# Project: Number to Text Converter


## Prepared By:
**Sirena Mansurova SCA 25C**

## Contents
- Presentation
- Video
- [Description](#description)
- [Algorithms](#algorithms)
- [Code I Learned](#code-i-learned)
- [Screenshots](#screenshots)
- [Tests](#tests)
- [Conclusion](#conclusion)

---

## Presentation Link

Click [here](https://github.com/sirena090909/project_number_to_text/blob/819a0d3b885fba70b027699bd5f2e7edec6e28d5/Number%20To%20Text.pdf) to open my presentation.

## Video Link

Click [here](YOUR_VIDEO_LINK) to watch my project explanation.

---

## Description

This project is about a Number to Text Converter.

This program is written in Java.

The main purpose of this project is to convert numbers from 0 to 1,000,000 into written words in the Kyrgyz language.

The user enters a number, and the program converts it into Kyrgyz words.

### Example

**Input:**
```text
19856
```

**Output:**
```text
он тогуз миң сегиз жүз элүү алты
```

The program also checks whether the entered number is within the allowed range.

---

## Algorithms

The program uses simple algorithms and conditions to convert numbers into Kyrgyz words.

The conversion is divided into several parts:

 **Ones (0–9):** Converts individual digits into Kyrgyz words.
 **Tens (10–99):** Converts tens and combines them with ones.
 **Hundreds (100–999):** Converts numbers into hundreds.
 **Thousands (1,000–999,999):** Converts thousands and the remaining numbers.
 **One Million (1,000,000):** Converts one million into Kyrgyz words.

The program uses the following Java concepts:

- String
- Arrays
- Scanner
- If-else conditions
- Methods (functions)
- Return statements

The project contains more than 10 methods. Each method performs a specific task.

---

## Code I Learned

While working on this project, I learned how to create and use methods in Java.

For example:

```java
static String convert(int n) {
    if (n < 10) {
        return ones[n];
    }

    if (n < 100) {
        return convertTens(n);
    }

    if (n < 1000) {
        return convertHundreds(n);
    }

    return convertThousands(n);
}
```

This method checks the number and calls the appropriate method to convert it into Kyrgyz words.

I also learned how to use String arrays, conditions, and return statements.

---

## Screenshots

Below are screenshots showing how my program works.

### 1. Program Code

![Program Code](https://github.com/sirena090909/project_number_to_text/tree/7f127c23e0d21da95f879cf71c6b561169f8bb09/screenshots1)

### 2. Program Input and Output

![Program Output](images/screenshot2.png)

### 3. Example of Number Conversion

![Number Conversion](images/screenshot3.png)

---

## Tests

I tested my program using different numbers to check whether it works correctly.

| Test | Input | Expected Output |
|---|---:|---|
| 1 | 0 | нөл |
| 2 | 5 | беш |
| 3 | 10 | он |
| 4 | 25 | жыйырма беш |
| 5 | 99 | токсон тогуз |
| 6 | 100 | жүз |
| 7 | 250 | эки жүз элүү |
| 8 | 1000 | миң |
| 9 | 19856 | он тогуз миң сегиз жүз элүү алты |
| 10 | 1000000 | бир миллион |

I also tested invalid numbers, such as -5 and 1000001.

The program displays an error message if the entered number is outside the allowed range.

The test cases helped me check the accuracy of the program.

---

## Conclusion

In conclusion, this project helped me improve my Java programming skills and understand how number conversion works.

During this project, I learned how to:

- Work with String variables and arrays.
- Use Scanner to receive user input.
- Create and use methods.
- Apply if-else conditions.
- Use mathematical operations.
- Convert numbers into Kyrgyz words.
- Test a program with different inputs.

I also learned how to organize code into smaller methods and make a program easier to understand.

In the future, I would like to improve this project by adding a graphical user interface and supporting more languages.
