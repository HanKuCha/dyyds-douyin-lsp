package yyds;

import java.util.LinkedHashMap;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛳᲇᲀ implements Runnable {
    public final CompletableFuture ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᛷᛷᲈ ᲁᲈᲁᛶ;

    public ᛷᛳᲇᲀ(ᛲᛷᛷᲈ r3, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958542755926016L);
        this.ᲁᲈᲁᛶ = r3;
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = new CompletableFuture();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        try {
            obj = (ᛶᛲᛲᛸ) ((ᛶᛴᛱᛳ) this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ);
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = null;
        }
        ᛶᛲᛲᛸ r0 = (ᛶᛲᛲᛸ) obj;
        ᛲᛷᛷᲈ r1 = this.ᲁᲈᲁᛶ;
        synchronized (r1) {
            ((LinkedHashMap) r1.ᛷᲈᛸᲀ).remove(this.ᛴᛱᛲᛵ, this);
        }
        this.ᛲᛲᛸᲈ.complete(r0);
    }
}
