# Property Listing Manager

Веб-приложение для управления объявлениями о недвижимости на **Spring Boot**.

**Ссылка на репозиторий:** https://github.com/nelliewxs/property-listing-manager2.git

## Описание предметной области

Система автоматизирует работу агентства недвижимости.

- **Клиент** просматривает каталог объектов, фильтрует их по городу, типу и цене, добавляет объекты в избранное и оставляет заявки на просмотр.
- **Администратор** управляет объектами, типами недвижимости и агентами, а также одобряет или отклоняет заявки на просмотр.

### Модель данных

| Сущность | Связи |
|---|---|
| PropertyType | 1:N с Property |
| Agent | 1:N с Property |
| Property | N:1 PropertyType, N:1 Agent |
| Customer | N:M с Property через `favorite`; 1:N с ViewingRequest |
| ViewingRequest | N:1 Customer, N:1 Property |

### Бизнес-правила (сервисный слой)

- цена и площадь должны быть больше 0, минимум 1 комната;
- заявку на просмотр можно подать только на объект со статусом `AVAILABLE`;
- дата просмотра не может быть в прошлом;
- при одобрении заявки объект переходит в статус `RESERVED`;
- нельзя удалить тип или агента, к которым привязаны объекты;
- собственные исключения: `PropertyNotFoundException`, `PropertyNotAvailableException`, `InvalidDataException`.

## Технологии

Java 17+, Spring Boot, Spring Web (MVC), Spring JDBC (`JdbcTemplate`), Thymeleaf, Bootstrap 5, H2 (in-memory), Maven.

## Архитектура

```
controller  ->  service  ->  repository (interface + Jdbc implementation)  ->  H2
```

Внедрение зависимостей выполняется через конструкторы (Spring IoC / DI).

## Сборка и запуск

```bash
mvn spring-boot:run
```

Приложение будет доступно по адресу http://localhost:8080

Схема БД создаётся из `schema.sql`, тестовые данные загружаются из `data.sql`.

## Список эндпоинтов

### Клиентская часть

| Метод | URL | Описание |
|---|---|---|
| GET | `/` | Каталог с фильтрами (`city`, `typeId`, `maxPrice`) |
| GET | `/properties/{id}` | Карточка объекта |
| GET | `/favorites` | Избранное |
| POST | `/favorites/{propertyId}` | Добавить в избранное |
| POST | `/favorites/{propertyId}/remove` | Убрать из избранного |
| GET | `/viewings` | Мои заявки на просмотр |
| POST | `/viewings` | Создать заявку (`propertyId`, `date`) |

### Админ-панель

| Метод | URL | Описание |
|---|---|---|
| GET | `/admin/properties` | Список объектов |
| GET | `/admin/properties/new` | Форма создания |
| POST | `/admin/properties` | Создать объект |
| GET | `/admin/properties/{id}/edit` | Форма редактирования |
| POST | `/admin/properties/{id}` | Обновить объект |
| POST | `/admin/properties/{id}/delete` | Удалить объект |
| GET | `/admin/viewings` | Все заявки |
| POST | `/admin/viewings/{id}/approve` | Одобрить заявку |
| POST | `/admin/viewings/{id}/reject` | Отклонить заявку |
| GET / POST | `/admin/agents` | Список / добавление агентов |
| POST | `/admin/agents/{id}/delete` | Удалить агента |
| GET / POST | `/admin/types` | Список / добавление типов |
| POST | `/admin/types/{id}/delete` | Удалить тип |

## Автор

Нурия
