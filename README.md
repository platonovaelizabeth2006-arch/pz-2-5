# RunStore — Liquibase, пагінація/сортування та SQL VIEW/функції (Заняття 2.2)

Продовження проєкту `runstore`: керування схемою бази даних переведено на **Liquibase** (`ddl-auto: validate`), додано пагінацію та сортування (`Pageable` / `PageDto`), а також SQL `VIEW` (`discounted_gear`) і збережену функцію PostgreSQL (`count_gear_by_category`).

## Що реалізовано
1. **Liquibase-міграції (`src/main/resources/db/changelog/`):**
   - `001-create-gear.yaml` — створення таблиць `running_gear`, `gear_gallery_images`, `gear_specifications`.
   - `002-seed-gear.yaml` — вставка початкових 4 товарів + `ALTER TABLE running_gear ALTER COLUMN id RESTART WITH 5`.
   - `003-view-and-function.yaml` — створення SQL-view `discounted_gear` (товари дешевші за 2500 грн) та збереженої функції `count_gear_by_category(text)`.
   - `004-seed-more-gear.yaml` — додавання ще 12 товарів (разом 16 товарів для демонстрації багатосторінкової пагінації) та зсув лічильника `RESTART WITH 17`.
2. **Пагінація і сортування:**
   - Ендпоінт `GET /api/gear/page?page=0&size=5&sort=price,desc` (повертає `PageDto<GearCardDto>` із метаданими `content`, `page`, `size`, `totalElements`, `totalPages`).
3. **SQL VIEW та збережена функція (оглядово):**
   - `GET /api/gear/discounted` та `GET /api/gear/discounted/page` — читання з `discounted_gear` через нативний запит.
   - `GET /api/gear/count?category=...` — виклик збереженої функції `count_gear_by_category`.

## Що станеться, якщо змінити вже застосований changeSet (Checksum)
Liquibase обчислює контрольну суму (`MD5SUM`) для кожного застосованого `changeSet` і зберігає її в службовій таблиці `DATABASECHANGELOG`. Якщо відредагувати файл уже застосованої міграції (наприклад, змінити ціну або колонку в `002-seed-gear.yaml`), під час наступного запуску застосунку Liquibase виявить розбіжність контрольної суми (`Validation Failed: 1 change sets check sum`) і **зупинить старт застосунку**, щоб захистити цілісність історії змін. Тому будь-які зміни схеми чи даних оформлюють **новим** `changeSet`-файлом.

## Запуск на чистій базі
```bash
docker compose down -v
docker compose up -d
./mvnw spring-boot:run
```

## Запуск тестів
```bash
./mvnw test
```
