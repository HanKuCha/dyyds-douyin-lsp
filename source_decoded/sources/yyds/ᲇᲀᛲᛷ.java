package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛲᛷ implements ᛲᛲᛷ, ᛵᲇᲀᛱ {
    public static final AtomicReferenceFieldUpdater ᛲᛲᛸᲈ = AtomicReferenceFieldUpdater.newUpdater(ᲇᲀᛲᛷ.class, Object.class, "result");
    private volatile Object result;
    public final ᛲᛲᛷ ᛴᛱᛲᛵ;

    public ᲇᲀᛲᛷ(ᛲᛲᛷ r2) {
        ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = r2;
        this.result = r0;
    }

    public final String toString() {
        return "SafeContinuation for " + this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛴᛱᛲᛵ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᛲᛲᛸᲈ;
        while (true) {
            Object obj2 = this.result;
            ᛱᲇᛶ r2 = ᛱᲇᛶ.ᛲᛲᛸᲈ;
            if (obj2 == r2) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, r2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != r2) {
                    }
                }
                return;
            }
            ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 != r3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already resumed");
                return;
            }
            ᛱᲇᛶ r1 = ᛱᲇᛶ.ᲁᲈᲁᛶ;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, r3, r1)) {
                    this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == r3);
        }
    }
}
