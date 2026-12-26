package yyds;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᲁᲈ {
    public volatile boolean ᛸᛲᛵᲁ;
    public final boolean[] ᲇᛲᛲᛳ;
    public final long[] ᲈᛵᲇᛶ;
    public final ReentrantLock ᛶᛴᛵᲁ = new ReentrantLock();
    public final ReentrantLock ᲇᛸᛵᛶ = new ReentrantLock();

    public ᛲᛳᲁᲈ(int i) {
        this.ᲈᛵᲇᛶ = new long[i];
        this.ᲇᛲᛲᛳ = new boolean[i];
    }
}
