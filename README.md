# Video Game Store API

The backend of an online video game store, built with **Java and Spring Boot**.
The store's website uses it to show categories and to search for products,
and admins use it to manage the catalog.

I started from an existing project. I built the category endpoints, fixed two
product bugs, and wrote unit tests for both fixes.

## Features

- Browse all categories, or the products in one category
- Search products by category, price range and subcategory
- Register and log in with a JWT token
- Only admins can add, change or delete categories and products
- Clear status codes, like `404` when a category doesn't exist

## Category endpoints

| Method | URL | Who | Success |
|---|---|---|---|
| GET | `/categories` | Everyone | 200 |
| GET | `/categories/{id}` | Everyone | 200 |
| GET | `/categories/{id}/products` | Everyone | 200 |
| POST | `/categories` | Admin | 201 |
| PUT | `/categories/{id}` | Admin | 200 |
| DELETE | `/categories/{id}` | Admin | 204 |

## How to run it

You need Java 17, MySQL and IntelliJ.

1. In MySQL Workbench, run `database/create_database_videogamestore.sql`.
   It creates the `videogamestore` database. Running it again resets all the data.
2. Open the project in IntelliJ.
3. In the run configuration, add the environment variable `DB_PASSWORD`
   with your MySQL password. The username is `root` unless you set `DB_USERNAME`.
4. Run `ECommerceApplication.java`.
5. Open `http://localhost:8080/categories` to check that it works.
6. Open the website: http://localhost:63342/capstone-client-videogamestore/#

To try every request, import `insomnia-collection.yaml` into Insomnia and run
the **0 - Setup** folder first.

## Interesting code

The search was leaving products out: `GET /products` returned 24 of the 62
products. The debugger showed that they were lost in the last filter:

```java
return products.stream()
               .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
               .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
               .filter(p -> subCategory == null || subCategory.equalsIgnoreCase(p.getSubCategory()))
               .filter(Product::isFeatured) // the bug: I removed this line
               .toList();
```

Every other filter is skipped when the shopper doesn't use it. This one always
ran, so only featured products came back. A unit test now checks that products
that aren't featured are returned too.

## Screenshots

### The website

![raw-data-website.png](images/raw-data-website.png)
![website.png](images/website.png)

### Passing tests

![my-bug-requests.png](images/my-bug-requests.png)

![phase-1-categories.png](images/phase-1-categories.png)

![phase-2-bug-fixes.png](images/phase-2-bug-fixes.png)

## Future versions

1. **Shopping cart:** add products, change quantities and clear the cart
2. **Checkout:** turn the cart into an order
3. **User profile:** let shoppers see and update their information

Made by Gabriel Ponce for the [Java Academy](https://craigmckeachie.github.io/java-academy-docs/).

https://www.linkedin.com/in/gabriel-m-ponce/