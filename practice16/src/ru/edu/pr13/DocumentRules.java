package ru.edu.pr13;
public final class DocumentRules {
    public static final int MAX_SIZE_KB = 45;
    private DocumentRules() {}

    public static void validate(Document d) {
        if(d == null) {
            throw new IllegalArgumentException("документ равен null");
        }

        if(d.id() == null || d.id().isBlank()) {
            throw new IllegalArgumentException("пустой id");
        }

        if(d.sizeKb() < 0) {
            throw new IllegalArgumentException("размер");
        }

        if(d.sizeKb() > MAX_SIZE_KB) {
            throw new IllegalArgumentException("размер > " + MAX_SIZE_KB);
        }
    }

    public static int normalizePoolSize(int poolSize) {
        if(poolSize < 1 || poolSize > 8) {
            throw new IllegalArgumentException("poolSize должен быть от 1 до 8");
        }
        return poolSize;
    }
}