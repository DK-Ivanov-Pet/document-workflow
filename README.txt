Document workflow
Система для управления жизненным циклом документов: создание,
отправка на согласование, утверждение и регистрация в реестре.


Стек технологий:
- Java 17, Spring Boot 3
- PostgreSQL 15 (alpine) (Docker Compose)
- Spring Data JPA / Hibernate
- Liquibase,
- Maven/Gradle.
- Docker


Система состоит из двух модулей и базы данных:
- document-workflow-service - основной сервис обработки документов;
- document-generator-service - утилита для генерации и отправки документов в основной сервис;
- PostgreSQL - база данных.


Запуск через Docker:
    1. Указать название базы данных, имя пользователя и пароль в файле secret.properties.
       В реальном проекте этот файл не должен попадать в репозиторий. Здесь он демонстрационный.
    2. Запуск сервисов: docker-compose up --build


Переменные окружения:
    workflow-service:
        - BATCH_SIZE - размер пакета для автоматической отправки/утверждения (по умолчанию 10).
    generator-service:
        - COUNT - количество документов для генерации (по умолчанию 50);
        - REQ_PATH - путь к API создания документа (/document);
        - BASE_URL - URL сервиса workflow (http://workflow-service:8080).


Rest API
    1. Создание документа:
        Пример запроса:
            POST /document
            Content-Type: application/json

            {
              "name": "Документ 1",
              "author": {
                "firstName": "Иван",
                "lastName": "Иванов",
                "email": "ivan@example.com"
              }
            }

    2. Получение документа по ID:
        GET /document/{id}
        Пример запроса:
            GET /document/123

    3. Получение документов по ID с пагинацией:
        GET /document/search
        Пример запроса:
            GET /document/search?ids=101,102,103&page=0&size=10&sort=createdAt&direction=ASC

    4. Отправка документа на согласование:
        POST /document/submit/{id}
        Пример запроса:
            POST /document/submit/123

            {
              "ids": [101, 102, 103],
              "author": {
                "firstName": "Ivan",
                "lastName": "Petrov",
                "email": "ivan.petrov@example.com"
              }
            }

        Ошибки:
        - 409 Conflict - документ уже отправлен или находится не в статусе DRAFT.
        - 404 Not Found - документ с указанным ID не найден.

    5. Утверждение документа:
        POST /document/approve/{id}
        Пример запроса:
            POST /document/approve/123

            {
              "ids": [101, 102, 103],
              "author": {
                "firstName": "System",
                "lastName": "Auto",
                "email": "company_1@example.ru"
              }
            }

        Ошибки:
        - 409 Conflict - документ не в статусе SUBMITTED или уже утвержден.
        - 404 Not Found - документ с указанным ID не найден.
        - 500 Internal Server Error - ошибка при записи в реестр утверждений.

    6. Поиск документов с пагинацией и сортировкой
        GET /document/search
        Параметры запроса:
        - page - номер страницы (начинается с 0);
        - size - количество документов на странице;
        - sort - поле для сортировки (id, name, author, createdAt);
        - direction - направление сортировки (ASC или DESC).
        Пример запроса:
            GET /document/search?page=0&size=10&sort=createdAt&direction=DESC


Планировщики:
    Пакетная обработка документов автоматизирована через Spring Scheduler:
        - SubmitScheduler
            - Каждые 5 секунд проверяет базу данных на наличие документов со статусом DRAFT;
            - Если накоплено BATCH_SIZE документов, отправляет их на согласование (SUBMITTED).
        - ApproveScheduler
            - Каждые 5 секунд проверяет базу данных на наличие документов со статусом DRAFT;
            - Если накоплено BATCH_SIZE документов, утверждает их (APPROVED)
              и создает записи в реестре ApprovalRegistry.
    Прогресс выполнения можно смотреть в логах сервиса:
        Submit documents 1/10
        Approve documents 1/10


Логирование
- Каждая операция по отправке и утверждению документов логируется через ProcessingLogger.
- Для пакетной обработки логируются прогресс и количество обработанных документов:
      Submit documents 3/10
      Approve documents 5/10
- Ошибки логируются через GlobalExceptionHandler.


Обработка ошибок
    Глобальный обработчик исключений GlobalExceptionHandler обеспечивает корректные HTTP-ответы:
        404 - документ не найден;
        409 - конфликт / недопустимая операция;
        400 - ошибки валидации;
        500 - внутренняя ошибка сервера.


Масштабирование для 5000+ документов
    1. Использовать пакетное обновление (UPDATE ... WHERE id IN (...)) вместо "по одному".

Вынос ApprovalRegistry в отдельную систему:
    1. Отдельный микросервис с HTTP API для записи утверждений + отдельная база данных.

