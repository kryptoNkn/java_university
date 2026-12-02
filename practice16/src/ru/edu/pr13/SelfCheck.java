package ru.edu.pr13;
import java.util.List;
public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = true;

        DocumentProcessor p = new DocumentProcessor();
        BatchProcessor batch = new BatchProcessor(p);

        BatchResult r1 = batch.processAll(List.of(new Document("A", 0, "TXT"), new Document("B", 45, "PDF"), new Document("C", 46, "PDF"), new Document("D", -1, "DOCX")), 4);

        ok &= r1.successCount() == 2;
        ok &= r1.errors().containsKey("C");
        ok &= r1.errors().containsKey("D");

        try {
            batch.processAll(List.of(new Document("E", 10, "TXT")), 0);
            ok = false;
        } catch (IllegalArgumentException expected) {
        }

        BatchResult empty = batch.processAll(List.of(), 2);
        ok &= empty.successCount() == 0;

        System.out.println(ok ? "PASS" : "FAIL  выполнить TODO методы");
    }
}