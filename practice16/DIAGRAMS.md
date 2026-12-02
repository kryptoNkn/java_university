# Activity-диаграмма

```mermaid
flowchart TD
    start([Начало processAll])
    empty{"docs == null или пустой список?"}
    retEmpty["Вернуть пустой BatchResult"]
    pool{"poolSize от 1 до 8?"}
    badPool["Выбросить IllegalArgumentException"]
    create["Создать ExecutorService.newFixedThreadPool"]
    loop["Для каждого Document: submit Callable"]
    wait["Для каждого Future: get"]
    shut["finally: pool.shutdown"]
    ret["Вернуть BatchResult"]
    stop([Конец])

    start --> empty
    empty -->|да| retEmpty --> stop
    empty -->|нет| pool
    pool -->|нет| badPool --> stop
    pool -->|да| create --> loop --> wait --> shut --> ret --> stop

    subgraph callable [Один Callable, ошибка не отменяет остальные]
        val{"DocumentRules.validate: id не пустой, 0 ≤ sizeKb ≤ 45?"}
        work["process: sleep 30 мс, посчитать checksum"]
        succ["registerSuccess AtomicInteger"]
        err["registerError в ConcurrentHashMap"]
        val -->|да| work --> succ
        val -->|нет| err
    end

    loop -.-> callable
```

# Диаграмма классов

```mermaid
classDiagram
    class Document {
        <<record>>
        +String id
        +int sizeKb
        +String type
    }

    class ProcessingResult {
        <<record>>
        +String documentId
        +long checksum
    }

    class DocumentRules {
        <<utility>>
        +int MAX_SIZE_KB
        +validate(Document d)$
        +normalizePoolSize(int poolSize)$ int
    }

    class DocumentProcessor {
        +process(Document d) ProcessingResult
    }

    class BatchResult {
        -AtomicInteger success
        -ConcurrentMap~String,String~ errors
        +registerSuccess()
        +registerError(String id, String msg)
        +successCount() int
        +errors() ConcurrentMap
    }

    class BatchProcessor {
        -DocumentProcessor processor
        +processAll(List~Document~ docs, int poolSize) BatchResult
    }

    class SelfCheck {
        +main(String[] args)$
    }

    BatchProcessor --> DocumentProcessor : process
    BatchProcessor --> DocumentRules : normalizePoolSize
    DocumentProcessor --> DocumentRules : validate, MAX_SIZE_KB
    DocumentProcessor --> Document : вход
    DocumentProcessor --> ProcessingResult : выход
    BatchProcessor --> Document : пакет
    BatchProcessor --> BatchResult : агрегация
    DocumentRules --> Document : проверяет
    SelfCheck --> BatchProcessor
    SelfCheck --> DocumentProcessor
    SelfCheck --> Document
    SelfCheck --> BatchResult
```