package ru.edu.pr13;
public class DocumentProcessor {
    public ProcessingResult process(Document d) {
        DocumentRules.validate(d);
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("прерванный", e);
        }
        long x = (long) d.id().hashCode() * 31 + d.sizeKb();
        return new ProcessingResult(d.id(), x);
    }
}