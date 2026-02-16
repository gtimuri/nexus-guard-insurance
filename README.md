# Travel Insurance Premium Calculator

## Описание

**Travel Insurance Premium Calculator** — это современное веб-приложение для расчета страховых премий по страхованию путешествий. Приложение разработано на Java с использованием Spring Boot и предоставляет как веб-интерфейс, так и REST API для интеграции с внешними системами.

## Основные возможности

### Типы страховых рисков
- **TRAVEL_MEDICAL** — медицинское страхование
- **TRAVEL_CANCELLATION** — страхование отмены поездки  
- **TRAVEL_EVACUATION** — страхование эвакуации
- **TRAVEL_SPORT_ACTIVITIES** — страхование спортивных активностей
- **TRAVEL_THIRD_PARTY_LIABILITY** — страхование гражданской ответственности
- **TRAVEL_LOSS_BAGGAGE** — страхование потери багажа

### Расчет премий
Приложение использует сложную систему расчета премий, учитывающую множество факторов:

#### Медицинское страхование (TRAVEL_MEDICAL):
- Количество дней поездки
- Страна назначения и базовый тариф
- Возраст застрахованного
- Уровень медицинского лимита (LEVEL_10000, LEVEL_15000, LEVEL_50000, LEVEL_100000)

#### Страхование отмены поездки (TRAVEL_CANCELLATION):
- Стоимость поездки
- Возраст застрахованного
- Рейтинг безопасности страны назначения

### Интерфейсы

#### Web UI (Веб-интерфейс)
- **V1**: `http://localhost:8080/insurance/travel/web/v1` — Форма для одного путешественника
- **V2**: `http://localhost:8080/insurance/travel/web/v2` — Расширенная форма для нескольких путешественников

#### REST API
- **V1**: `POST http://localhost:8080/insurance/travel/api/v1/` — API для одного путешественника
- **V2**: `POST http://localhost:8080/insurance/travel/api/v2/` — API для группы путешественников

#### Дополнительные эндпоинты
- **GET Agreement**: `GET http://localhost:8080/insurance/travel/internal/{uuid}` — Получение договора по UUID

## Технический стек

- **Java 24** (OpenJDK)
- **Spring Boot 3.5.3**
- **Spring Data JPA** — для работы с базой данных
- **Spring Validation** — валидация данных
- **Thymeleaf** — шаблонизатор для веб-интерфейса
- **Liquibase** — миграции базы данных
- **H2 Database** — встроенная база данных (для разработки)
- **MySQL** — production база данных
- **Lombok** — упрощение кода
- **JUnit 5** — тестирование
- **Mockito** — мокирование для тестов

## Архитектура проекта

```
src/main/java/ru/itlab/ensuranceapp/
├── core/                          # Бизнес-логика
│   ├── api/                       # API интерфейсы и DTO
│   ├── domain/                    # JPA сущности
│   ├── repositories/              # Spring Data репозитории
│   ├── services/                  # Сервисный слой
│   ├── underwriting/              # Система расчета премий
│   ├── validations/               # Валидация бизнес-правил
│   └── util/                      # Утилиты
├── dto/                           # DTO для REST API
│   ├── v1/                        # DTO версии 1
│   ├── v2/                        # DTO версии 2
│   └── internal/                  # Внутренние DTO
├── rest/                          # REST контроллеры
│   ├── v1/                        # API версии 1
│   ├── v2/                        # API версии 2
│   └── internal/                  # Внутренние API
├── web/                           # Web контроллеры
│   ├── v1/                        # Web UI версии 1
│   └── v2/                        # Web UI версии 2
└── jobs/                          # Фоновые задачи
```

## Быстрый старт

### Требования
- Java 24+
- Gradle 8.14+

### Запуск приложения

1. **Клонируйте репозиторий:**
```bash
git clone <repository-url>
cd ensurance-app
```

2. **Настройте Java (если используете другую версию):**
```bash
# Создайте файл gradle.properties
echo "org.gradle.java.home=<path_to_java_sdk>" > gradle.properties
```

3. **Запустите приложение:**
```bash
./gradlew bootRun
```

4. **Откройте в браузере:**
   - Web UI V1: http://localhost:8080/insurance/travel/web/v1
   - Web UI V2: http://localhost:8080/insurance/travel/web/v2

### Запуск тестов
```bash
./gradlew test
```

## Конфигурация

### База данных
Приложение поддерживает две конфигурации БД:

#### H2 (по умолчанию, для разработки):
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
```

#### MySQL (для production):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ensurance
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
```

### Настройки бизнес-логики
```properties
# Включить/выключить коэффициенты
medical.risk.limit.level.enabled=true
medical.risk.age.coefficient.enabled=true

# Настройки экспорта XML
agreement.xml.exporter.job.enabled=true
agreement.xml.exporter.job.path=./export/agreements
agreement.xml.exporter.job.thread.count=5
```

## Примеры использования

### REST API V1 (один путешественник)
```bash
curl -X POST http://localhost:8080/insurance/travel/api/v1/ \
  -H "Content-Type: application/json" \
  -d '{
    "personFirstName": "John",
    "personLastName": "Doe",
    "personCode": "123456-12345",
    "personBirthDate": "1990-01-01",
    "agreementDateFrom": "2025-07-01",
    "agreementDateTo": "2025-07-10",
    "country": "SPAIN",
    "medicalRiskLimitLevel": "LEVEL_10000",
    "selected_risks": ["TRAVEL_MEDICAL"]
  }'
```

### REST API V2 (группа путешественников)
```bash
curl -X POST http://localhost:8080/insurance/travel/api/v2/ \
  -H "Content-Type: application/json" \
  -d '{
    "agreementDateFrom": "2025-07-01",
    "agreementDateTo": "2025-07-10",
    "country": "SPAIN",
    "selected_risks": ["TRAVEL_MEDICAL", "TRAVEL_CANCELLATION"],
    "persons": [
      {
        "personFirstName": "John",
        "personLastName": "Doe",
        "personCode": "123456-12345",
        "personBirthDate": "1990-01-01",
        "medicalRiskLimitLevel": "LEVEL_10000",
        "travelCost": 1000.00
      },
      {
        "personFirstName": "Jane",
        "personLastName": "Doe",
        "personCode": "654321-54321",
        "personBirthDate": "1985-05-15",
        "medicalRiskLimitLevel": "LEVEL_15000",
        "travelCost": 1500.00
      }
    ]
  }'
```
