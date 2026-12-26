package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᲀᛷ extends CancellationException {
    public final transient ᛳᛶᛷᛳ ᛴᛱᛲᛵ;

    public ᲇᛵᲀᛷ(ᛳᛶᛷᛳ r2) {
        super("Flow was aborted, no more elements needed");
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
