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

# How prepare and Run


# Endpoints
| api endpoints   | Protocol | Description                      |
|-----------------|----------|----------------------------------|
| `/hello`        | GET      | Test endpoint                    |
| `/wallets`      | POST     | Create a new Wallet              |
| `/wallets/{id}` | GET      | list the wallet with selected id |


### Create Wallet
#### Endpoint POST: /wallets
localhost:8080/wallets
<br>Request Body - JSON
```json
    {
      "accountNumber": "ACC001",
      "balance": 100
    }
```
#### Notes:
<ul>
    <li>accountNumber is required</li>
    <li>balance is optional (if isn't provide will start with a balance zero)</li>
</ul>

#### Endpoint GET: /wallets/{id}
localhost:8080/wallets/1
```json
    {
      "accountNumber": "ACC001",
      "balance": 100,
      "createdAt": "2026-03-14T09:52:28.56764",
      "id": 1
    }
```
#### Notes:
<ul>
    <li>It must have the ID when start the GET action</li>
</ul>
# Explain the code
I create the entity Wallet and Transaction, on h2-database the parameter `entity` make tables.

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

Using BigDecimal unless double or float, which the computers can't represent many decimal numbers. Imagine a Banking system Balance: 100.00
</br>Deposit: 0.10
</br>Deposit: 0.10
</br>Deposit: 0.10
</br> Using `double` you might get *100.29999999999998*, This is why use BigDecimal because stores numbers as exact decimal values

# Swagger

```
http://localhost:8080/swagger-ui/index.html
```

# H2 database
```
http://localhost:8080/h2-console/
```
|             | LOGIN                   |
|-------------|-------------------------|
|Driver Class | org.h2.Driver           |
|JDBC URL | jdbc:h2:file:./data/walletdb |
|User Name | sa                      |
| Password |                         |

