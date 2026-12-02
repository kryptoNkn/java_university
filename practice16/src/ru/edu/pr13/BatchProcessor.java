package ru.edu.pr13;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class BatchProcessor {
    private final DocumentProcessor processor;

    public BatchProcessor(DocumentProcessor p) {
        processor = p;
    }

    public BatchResult processAll(List<Document> docs, int poolSize) {
        BatchResult result = new BatchResult();

        if(docs == null || docs.isEmpty()) {
            return result;
        }
        int n = DocumentRules.normalizePoolSize(poolSize);
        ExecutorService pool = Executors.newFixedThreadPool(n);
        try {
            List<Future<Void>> futures = new ArrayList<>();
            for (Document d : docs) {
                Callable<Void> task = () -> {
                    try {
                        processor.process(d);
                        result.registerSuccess();
                    } catch(Exception e) {
                        String id = (d == null || d.id() == null || d.id().isBlank())
                                ? "unknown"
                                : d.id();
                        result.registerError(id, e.getMessage());
                    }
                    return null;
                };
                futures.add(pool.submit(task));
            }
            for(Future<Void> f : futures) {
                try {
                    f.get();
                } catch (Exception ignored) {
                }
            }
        } finally {
            pool.shutdown();
        }
        return result;
    }
}