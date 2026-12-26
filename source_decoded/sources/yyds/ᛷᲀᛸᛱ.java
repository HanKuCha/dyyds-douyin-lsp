package yyds;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛸᛱ extends ᲇᛳᛴᛸ implements Executor {
    public static final ᛷᲀᛸᛱ ᛲᛲᛸᲈ = new ᛷᲀᛸᛱ();
    public static final ᛴᛶᛲᛳ ᲁᲈᲁᛶ;

    static {
        ᲁᛳᛸᛳ r0 = ᲁᛳᛸᛳ.ᛲᛲᛸᲈ;
        int i = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        if (64 >= i) {
            i = 64;
        }
        ᲁᲈᲁᛶ = r0.ᲀᲈᛳᲁ(ᲈᲀᛳᛷ.ᲁᛵᛵᛶ("kotlinx.coroutines.io.parallelism", i, 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ᛱᛸᛷᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ, runnable);
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        return "Dispatchers.IO";
    }
}
