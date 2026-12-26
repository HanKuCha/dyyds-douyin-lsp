package yyds;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲇᛱᛵ extends ᲇᛳᛸᛱ {
    public final Thread ᛸᛳᛱᛷ;
    public final ᛵᛵᛱᲁ ᲀᛵᛵᲁ;

    public ᛲᲇᛱᛵ(ᲁᲇᛷᛱ r2, Thread thread, ᛵᛵᛱᲁ r4) {
        super(r2, true);
        this.ᛸᛳᛱᛷ = thread;
        this.ᲀᛵᛵᲁ = r4;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final void ᲁᛵᲀᛵ(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.ᛸᛳᛱᛷ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
