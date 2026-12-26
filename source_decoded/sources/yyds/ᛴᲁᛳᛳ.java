package yyds;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛳᛳ implements ᛳᛸᲈᛴ {
    public final ScheduledFuture ᛴᛱᛲᛵ;

    public ᛴᲁᛳᛳ(ScheduledFuture scheduledFuture) {
        this.ᛴᛱᛲᛵ = scheduledFuture;
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.ᛴᛱᛲᛵ + ']';
    }

    @Override // yyds.ᛳᛸᲈᛴ
    public final void ᛶᛴᛵᲁ() {
        this.ᛴᛱᛲᛵ.cancel(false);
    }
}
