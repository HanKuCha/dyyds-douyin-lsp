package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲀᲇ extends RuntimeException {
    public final transient ᲁᲇᛷᛱ ᛴᛱᛲᛵ;

    public ᛸᛴᲀᲇ(ᲁᲇᛷᛱ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.ᛴᛱᛲᛵ.toString();
    }
}
