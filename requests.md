# Перевірка Liquibase, пагінації та VIEW/функцій (Заняття 2.2)

## 1. Підняти чисту базу PostgreSQL і застосунок
```bash
docker compose down -v
docker compose up -d
./mvnw spring-boot:run
```

## 2. Перевірити журнал застосованих міграцій Liquibase (DATABASECHANGELOG)
```bash
docker compose exec postgres psql -U runstore -d runstore -c "SELECT id, author, filename FROM databasechangelog ORDER BY orderexecuted;"
```

## 3. Пагінація та сортування переліку товарів
```bash
curl -i "http://localhost:8080/api/gear/page?page=0&size=5&sort=price,desc"
curl -i "http://localhost:8080/api/gear/page?page=1&size=5&sort=title,asc"
curl -i "http://localhost:8080/api/gear/page?category=Бігові%20кросівки&page=0&size=3"
```

## 4. SQL VIEW (знижки) та збережена функція PostgreSQL (підрахунок за категорією)
```bash
curl -i "http://localhost:8080/api/gear/discounted"
curl -i "http://localhost:8080/api/gear/discounted/page?page=0&size=3"
curl -i "http://localhost:8080/api/gear/count?category=Бігові%20кросівки"
```
