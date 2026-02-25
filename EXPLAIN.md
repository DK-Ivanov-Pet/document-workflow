# EXPLAIN

## Пример поискового запроса

```java
Page<Document> findAll(Pageable pageable);
```

Преобразуется в примерно такой SQL

```SQL
SELECT *
FROM documents
ORDER BY status ASC, created_at DESC
LIMIT 20 OFFSET 40;
```

## Пример EXPLAIN (ANALYZE, BUFFERS)

```sql
"Limit  (cost=31.37..31.42 rows=20 width=76) (actual time=0.459..0.462 rows=20.00 loops=1)"
"  Buffers: shared hit=9"
"  ->  Sort  (cost=31.27..32.52 rows=500 width=76) (actual time=0.454..0.457 rows=60.00 loops=1)"
"        Sort Key: status, created_at DESC"
"        Sort Method: top-N heapsort  Memory: 40kB"
"        Buffers: shared hit=9"
"        ->  Seq Scan on documents  (cost=0.00..14.00 rows=500 width=76) (actual time=0.025..0.136 rows=611.00 loops=1)"
"              Buffers: shared hit=9"
"Planning:"
"  Buffers: shared hit=49"
"Planning Time: 0.620 ms"
"Execution Time: 0.490 ms"
```


## Индексы

Таблица documents:
- idx_documents_status_created  
  поля: status, created_at
- idx_documents_author_created  
  поля: author_id, created_at
- idx_documents_author  
  поле: author_id

Таблиц history:
- idx_history_document  
  поле: document_id
- idx_history_author  
  поле: author_id

Таблица approved_registry:
- idx_approval_registry_document  
  поле: document_id (unique)

