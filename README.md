# Global Bank Internship Coding Challenge

Welcome to the SumUp internship coding challenge!

In this coding challenge, we kindly ask you to implement a simple wallet API that allows users to manage their wallets.

## Your task
The API should allow users to perform the following operations:
1. Create a wallet
2. View a wallet balance
3. Deposit money to a wallet
4. Withdraw money from a wallet

The API must be built using either Java/Kotlin or Golang and must use a RESTful API to interact with the wallets.

The source code must include:
1. The source code for the API
2. Instructions on how to set up and run the API locally
3. Instructions on how to test the API
4. The README file should include a brief overview of the API, the technologies used, and any additional notes or comments that you would like to share with the interviewers

There are no other specific requirements, and you are free to make your design and implementation decisions.

## Note on Using AI Tools
> ⚠️ At SumUp, we encourage the responsible use of AI tools to support learning, productivity, and problem-solving.

AI can be a helpful assistant, but your understanding matters most. Any code or solutions generated with AI must be fully tested, validated, and understood by you.

During technical assessments, we will ask you about your decisions, trade-offs, and reasoning behind your implementation. AI can assist in generating code or ideas, but we will be looking for your understanding of the concepts, architecture, and technical choices.

<hr>

# Overview API

## Technologies

- Java LTS
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Swagger / OpenAPI (Springdoc)
- Maven
### Main Dependencies

| Dependency                     | Purpose                        |
|--------------------------------|--------------------------------|
| spring-boot-starter-webmvc     | REST API development           |
| spring-boot-starter-data-jpa   | ORM and database interaction   |
| h2                             | In-memory database             |
| springdoc-openapi              | API documentation with Swagger |
| spring-boot-starter-validation | Request validation             |


## How prepare to run
Make sure you have the following installed on your machine:
- Java LTS 25
- Maven 3.9.14
- Git 2.53.x

In my pc the version was java 17.0.10 LTS, but that's no problem because java has backward compatibility 

### Download JAVA and MAVEN

Tutorial: made by [OSTechHelp](https://www.youtube.com/watch?v=lIUeFkR37VI)
- https://maven.apache.org/download.cgi
- https://www.oracle.com/java/technologies/downloads/#java25
- https://git-scm.com/install/windows

## Run the application
clone the repository:
```
https://github.com/sumup-challenges/HenriquePontes.git
```
Using intellij, just go to apiApplication `src/main/java/com/mywallet/api/ApiApplication.java` and click the play button top-right.
<br>
Or you can open your project on cmd, and run:
```cmd
    ./mvnw spring-boot:run
```
and follow the steps below on `endpoints`
<hr>

##  Explain the structure

Was created the entity Wallet and Transaction, on h2-database the parameter The `@Entity` annotation allows JPA to map the class to a database table like this:

| WALLET (field) | type       |
|----------------|------------|
| ID             | int        |
| ACCOUNT_NUMBER | String     |
| BALANCE        | BigDecimal |
| CREATED_AT     | TimeStamp  |

| TRANSACTION (field) | type        |
|---------------------|-------------|
| ID                  | int         |
| AMOUNT              | BigDecimal  |
| TYPE                | Enum        |
| CREATED_AT          | TimeStamp   |
| FROM_WALLET_ID      | FK - Wallet |
| TO_WALLET_ID        | FK - Wallet |

This table make the system talk with persiste data

#### Why use BigDecimal
Using BigDecimal instead of double or float, which the computers can't represent many decimal numbers. Imagine a Banking system Balance: 100.00
</br>Deposit: 0.10
</br>Deposit: 0.10
</br>Deposit: 0.10
</br> Using `double` you might get *100.29999999999998*, This is why use BigDecimal because stores numbers as exact decimal values

### Code Structure

The project uses a **layered architecture** where each layer has a specific responsibility, improving code organization, maintainability, and testability.

- `controller/` → REST endpoints  
- `service/` → business logic  
- `repository/` → database access ()  
- `model/` → JPA entities (Tables)
- `dto/` → Data Transfer Objects used for request and response payloads between the API and the client



<hr>

## H2 database
To access the database, be sure to copy this path into your browser and mirror these instructions below.
```
http://localhost:8080/h2-console/
```
|              | LOGIN                        |
|--------------|------------------------------|
| Driver Class | org.h2.Driver                |
| JDBC URL     | jdbc:h2:file:./data/walletdb |
| User Name    | sa                           |
| Password     |                              |


![Image h2-console](assets/h2console.png)

## Swagger
To access the API documentation created by Swagger, simply copy this path into your browser.
```
http://localhost:8080/swagger-ui/index.html
```

<hr>

## Endpoints
| api endpoints   | Protocol | Description                      |
|-----------------|----------|----------------------------------|
| `/hello`        | GET      | Test endpoint                    |
| `/wallets`      | POST     | Create a new Wallet              |
| `/wallets/{id}` | GET      | list the wallet with selected id |

#### `POST` /wallets
create a new wallet on the system
```
POST http://localhost:8080/wallets
```

Request Body

```json
    {
      "accountNumber": "ACC001",
      "balance": 100
    }
```
##### Notes:
- accountNumber is required
- balance is optional (if isn't provide will start with a balance zero)


<hr>

#### `GET` /wallets/{id}
Get all the data on the wallet selected, it must have the id to work.
```
GET localhost:8080/wallets/1
```
Response:
```json
    {
      "accountNumber": "ACC001",
      "balance": 100,
      "createdAt": "2026-03-14T09:52:28.56764",
      "id": 1
    }
```


<hr>

#### `GET` /wallets/{id}/balance
Get the balance from selected wallet, it must have the id to work
```
GET localhost:8080/wallets/1/balance
```
Response:
```json
    100
```




## Referencies
- [spring Boot h2 database docs](https://www.baeldung.com/spring-boot-h2-database)
- [insomnia download](https://insomnia.rest/)
- [Postman](https://www.postman.com/downloads/)
- [Springboot Initialize](https://start.spring.io/)
- [Swagger](https://www.baeldung.com/swagger-2-documentation-for-spring-rest-api)
- Some materials java DDD in my university [FIAP](https://www.fiap.com.br)