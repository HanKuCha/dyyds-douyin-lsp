package yyds;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᲈᲁ implements ThreadFactory {
    public final String ᛶᛴᛵᲁ;
    public final AtomicInteger ᲇᛲᛲᛳ = new AtomicInteger();
    public final boolean ᲈᛵᲇᛶ;

    public ᲁᛸᲈᲁ(ᛴᛳᛶᲇ r1, String str, boolean z) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ᲁᲁᛳᛳ r3 = new ᲁᲁᛳᛳ(new ᛲᲀᛱᲁ(this, runnable, (byte) 3));
        r3.setName("glide-" + this.ᛶᛴᛵᲁ + "-thread-" + this.ᲇᛲᛲᛳ.getAndIncrement());
        return r3;
    }
}
