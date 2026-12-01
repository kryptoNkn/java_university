## Activity-диаграмма

```mermaid
flowchart TD
    start([Начало: NotificationService.notify]) --> qReq{Запрос r равен null<br/>или type равен null?}
    qReq -->|да| errReq[Результат: недействительный запрос]
    errReq --> endFail([Конец])

    qReq -->|нет| qEmpty{message равен null<br/>или пустая строка?}
    qEmpty -->|да| errMsg[Результат: пустое сообщение]
    errMsg --> endFail

    qEmpty -->|нет| qLen{Длина message больше 45?}
    qLen -->|да| errLen[Результат: сообщение длиннее 45 символов]
    errLen --> endFail

    qLen -->|нет| factory["ChannelFactory.get(type)<br/>EMAIL → EmailChannel<br/>SMS → SmsChannel<br/>INTERNAL → InternalChannel"]

    factory --> qType{Тип канала?}

    qType -->|EMAIL| qMail{recipient не пустой,<br/>есть @, после @ есть точка,<br/>не заканчивается точкой?}
    qMail -->|нет| errRec[Результат: недействительный получатель]
    qMail -->|да| sendMail["EmailChannel.send"]

    qType -->|SMS| qSms{recipient начинается с +,<br/>длина 11–15,<br/>после + только цифры?}
    qSms -->|нет| errRec
    qSms -->|да| sendSms["SmsChannel.send"]

    qType -->|INTERNAL| qInt{recipient не null<br/>и не пустая строка?}
    qInt -->|нет| errRec
    qInt -->|да| sendInt["InternalChannel.send"]

    errRec --> endFail
    sendMail --> ok([Результат success = true])
    sendSms --> ok
    sendInt --> ok
    ok --> endOk([Конец])
```

## Диаграмма классов

```mermaid
classDiagram
    class ChannelType {
        <<enumeration>>
        EMAIL
        SMS
        INTERNAL
    }

    class NotificationRequest {
        +ChannelType type
        +String recipient
        +String message
    }

    class NotificationResult {
        +boolean success
        +String details
    }

    class NotificationChannel {
        <<interface>>
        +supports(r NotificationRequest) boolean
        +send(r NotificationRequest) NotificationResult
    }

    class EmailChannel {
        +supports(r NotificationRequest) boolean
        +send(r NotificationRequest) NotificationResult
    }

    class SmsChannel {
        +supports(r NotificationRequest) boolean
        +send(r NotificationRequest) NotificationResult
    }

    class InternalChannel {
        +supports(r NotificationRequest) boolean
        +send(r NotificationRequest) NotificationResult
    }

    class ChannelFactory {
        +get(t ChannelType) NotificationChannel
    }

    class NotificationService {
        -int MAX_MESSAGE_LENGTH
        -ChannelFactory factory
        +NotificationService(f ChannelFactory)
        +notify(r NotificationRequest) NotificationResult
    }

    NotificationRequest --> ChannelType
    NotificationService --> ChannelFactory : конструктор
    NotificationService --> NotificationRequest
    NotificationService --> NotificationResult
    NotificationService --> NotificationChannel : supports / send
    ChannelFactory --> NotificationChannel : создаёт
    ChannelFactory --> ChannelType
    EmailChannel ..|> NotificationChannel
    SmsChannel ..|> NotificationChannel
    InternalChannel ..|> NotificationChannel
    EmailChannel ..> NotificationRequest
    SmsChannel ..> NotificationRequest
    InternalChannel ..> NotificationRequest
    EmailChannel ..> NotificationResult
    SmsChannel ..> NotificationResult
    InternalChannel ..> NotificationResult
```