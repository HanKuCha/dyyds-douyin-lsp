package yyds;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛵᛶᛴ extends ᛱᛶᛴᛷ {
    public final ᛱᛵᛴᛶ ᲈᛵᲇᛶ;

    public ᲈᛵᛶᛴ(ᛳᛴᛱᛸ r7) {
        ExecutorService executorServiceNewFixedThreadPool;
        ᲀᛲᛳᛷ r0 = new ᲀᛲᛳᛷ(this);
        ᛶᲀᛸᛱ r2 = new ᛶᲀᛸᛱ((Object) this, (byte) 5);
        synchronized (ᛲᲈᛴᛵ.ᛶᛴᛵᲁ) {
            executorServiceNewFixedThreadPool = ᛲᲈᛴᛵ.ᲈᛵᲇᛶ;
            if (executorServiceNewFixedThreadPool == null) {
                executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
                ᛲᲈᛴᛵ.ᲈᛵᲇᛶ = executorServiceNewFixedThreadPool;
            }
        }
        ᛱᛵᛴᛶ r1 = new ᛱᛵᛴᛶ(r2, new ᛸᛴᲇ(executorServiceNewFixedThreadPool, r7, (byte) 7));
        this.ᲈᛵᲇᛶ = r1;
        r1.ᛸᛲᛵᲁ.add(r0);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ.size();
    }
}
