package yyds;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛳᛷ implements ᛷᛴᲇ {
    public volatile boolean ᛴᛱᛲᛵ = false;
    public final ConcurrentHashMap ᛲᛲᛸᲈ = new ConcurrentHashMap();
    public final LinkedBlockingQueue ᲁᲈᲁᛶ = new LinkedBlockingQueue();

    @Override // yyds.ᛷᛴᲇ
    public final synchronized ᲈᛲᛶᛱ ᲇᛸᛵᛶ(String str) {
        ᲈᲈᲁᛳ r0;
        r0 = (ᲈᲈᲁᛳ) this.ᛲᛲᛸᲈ.get(str);
        if (r0 == null) {
            r0 = new ᲈᲈᲁᛳ(str, this.ᲁᲈᲁᛶ, this.ᛴᛱᛲᛵ);
            this.ᛲᛲᛸᲈ.put(str, r0);
        }
        return r0;
    }
}
