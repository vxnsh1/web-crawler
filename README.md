# Java Web Crawler + Scraper

A simple Java web crawler that automatically navigates a website, extracts product data, and saves it to CSV.

---

## Description

This project crawls multiple pages of a website (up to a configurable depth), scrapes product information (name, price, image URL), and exports it to `product_data.csv`. Perfect for learning web crawling, scraping, and data extraction in Java.

---

## Features

- Recursive crawling with depth limit
- Duplicate URL prevention
- Extracts product name, price, and image URL
- Saves data to a CSV file
- Works with any static HTML website (adjust CSS selectors as needed)

---

## Requirements

- Java 11+
- Jsoup library (`jsoup-1.16.1.jar` or Maven dependency)

---

## How to Run

### Using Maven:

1. Clone the repository:

```bash
git clone <your-repo-url>
cd <repo-folder>
```

2. Build the project with Maven:

```bash
mvn clean install
```

3. Run the crawler:

```bash
mvn exec:java -Dexec.mainClass="Crawler"
```
