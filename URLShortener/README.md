# URL Shortener

A Spring Boot URL shortener with custom short codes, 24-hour link expiration, and click analytics powered by RabbitMQ.

## Tech Stack

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- MySQL
- RabbitMQ
- Maven

## Features

- Create short URLs from long URLs
- Optionally provide a custom short code
- Redirect short URLs to the original URL
- Track click metadata like IP address, user agent, referer, and click time
- View analytics for a short URL
- Automatically remove expired links

## Project Configuration

Keep shared non-secret settings in `src/main/resources/application.properties`.

Keep local machine secrets in `src/main/resources/application-local.properties`. This file is already ignored by Git and should not be pushed.

### `application.properties`

```properties
spring.application.name=URLShortener
spring.config.import=optional:classpath:application-local.properties

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update

rabbitmq.queue.name=click_queue
rabbitmq.exchange.name=urlShortener_exchange
rabbitmq.routing.key=url_routing_key
```

### `application-local.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url
spring.datasource.username=root
spring.datasource.password=your_mysql_password

spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
```

## Prerequisites

- Java 21 installed
- MySQL running locally
- RabbitMQ running locally on port `5672`
- A MySQL database named `url`

## Running the App

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The app will start on the default Spring Boot port:

```text
http://localhost:8080
```

## API Endpoints

### 1. Create a short URL

`POST /shorten`

Request body:

```json
{
  "url": "https://example.com/some/long/path",
  "customCode": "mycode"
}
```

`customCode` is optional.

Example response:

```json
{
  "shortCode": "mycode",
  "shortUrl": "http://localhost:8080/mycode",
  "expireAt": "2026-06-12T10:30:00"
}
```

### 2. Redirect to the original URL

`GET /{shortUrl}`

Example:

```text
GET /mycode
```

Returns an HTTP `302` redirect to the original URL.

### 3. Get analytics records for a short URL

`GET /analytics/{shortUrl}`

Example:

```text
GET /analytics/mycode
```

Returns the stored click events for that short URL.

### 4. Get total click count

`GET /analytics/{shortUrl}/count`

Example:

```text
GET /analytics/mycode/count
```

Returns the total number of clicks.

## Current Behavior

- Generated short codes are 6 characters long
- Links expire 24 hours after creation
- Expired links are deleted by a scheduled job every hour
- Valid URLs must start with `http://` or `https://`

## Pushing to GitHub

Before pushing, make sure:

- `src/main/resources/application-local.properties` is not committed
- no real passwords are stored in tracked files
- the `target/` folder remains ignored

Then initialize Git and push:

```powershell
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```
