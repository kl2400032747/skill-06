# Spring MVC Web Request Handling Demo — Online Library System

A Spring Boot REST API demonstrating Spring MVC core annotations.

## How to Run

```bash
mvn spring-boot:run
```
Server starts at http://localhost:8080

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /welcome | Welcome message |
| GET | /count | Total books (int) |
| GET | /price | Sample price (double) |
| GET | /books | List of all book titles |
| GET | /books/{id} | Book details by ID (@PathVariable) |
| GET | /search?title= | Search by title (@RequestParam) |
| GET | /author/{name} | Books by author (@PathVariable) |
| POST | /addbook | Add a book (JSON @RequestBody) |
| GET | /viewbooks | View all added books |

## Test with curl

```bash
curl http://localhost:8080/welcome
curl http://localhost:8080/books
curl http://localhost:8080/books/2
curl "http://localhost:8080/search?title=1984"
curl http://localhost:8080/author/George-Orwell

curl -X POST http://localhost:8080/addbook \
  -H "Content-Type: application/json" \
  -d '{"id":10,"title":"Clean Code","author":"Robert Martin","genre":"Technology","price":499.00}'

curl http://localhost:8080/viewbooks
```

## POST /addbook Request Body
```json
{
  "id": 10,
  "title": "Clean Code",
  "author": "Robert Martin",
  "genre": "Technology",
  "price": 499.00
}
```

## Key Annotations Used
- @RestController — REST controller (no view resolution)
- @GetMapping — maps HTTP GET
- @PostMapping — maps HTTP POST
- @PathVariable — URI path segment binding
- @RequestParam — query parameter binding
- @RequestBody — JSON body deserialization

## Push to GitHub
```bash
git init
git add .
git commit -m "Spring MVC Library Demo"
git remote add origin https://github.com/YOUR_USERNAME/spring-mvc-library.git
git push -u origin main
```
