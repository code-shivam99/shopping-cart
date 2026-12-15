# Shopping Cart

Spring Boot + Maven shopping cart. Runs on **port 8070**.

## Run locally
    mvn clean package
    java -jar target/shopping-cart.jar
Open http://localhost:8070

## Docker
    mvn clean package
    docker build -f docker/Dockerfile -t shopping-cart:latest .
    docker run -d -p 8070:8070 --name shopping-cart shopping-cart:latest

## REST API
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | List products |
| GET | /api/products/{id} | Get one product |
| GET | /api/cart | View cart |
| POST | /api/cart/items?productId=1&quantity=2 | Add item |
| PUT | /api/cart/items/{productId}?quantity=3 | Update quantity |
| DELETE | /api/cart/items/{productId} | Remove item |
| DELETE | /api/cart | Clear cart |
| GET | /actuator/health | Health check |
