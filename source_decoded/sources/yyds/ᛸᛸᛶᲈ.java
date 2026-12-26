package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛶᲈ extends ᲁᛱᛶᛷ {
    public final AtomicReferenceFieldUpdater ᛲᛲᛸᲈ;
    public final AtomicReferenceFieldUpdater ᛴᛱᛲᛵ;
    public final AtomicReferenceFieldUpdater ᛸᛲᛵᲁ;
    public final AtomicReferenceFieldUpdater ᲁᲈᲁᛶ;
    public final AtomicReferenceFieldUpdater ᲇᛸᛵᛶ;

    public ᛸᛸᛶᲈ(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.ᛸᛲᛵᲁ = atomicReferenceFieldUpdater;
        this.ᲇᛸᛵᛶ = atomicReferenceFieldUpdater2;
        this.ᛴᛱᛲᛵ = atomicReferenceFieldUpdater3;
        this.ᛲᛲᛸᲈ = atomicReferenceFieldUpdater4;
        this.ᲁᲈᲁᛶ = atomicReferenceFieldUpdater5;
    }

    @Override // yyds.ᲁᛱᛶᛷ
    public final boolean ᛸᛲᛵᲁ(ᲇᲀᛵᛴ r3, ᛲᛶᲀᲀ r4, ᛲᛶᲀᲀ r5) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.ᛴᛱᛲᛵ;
            if (atomicReferenceFieldUpdater.compareAndSet(r3, r4, r5)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(r3) == r4);
        return false;
    }

    @Override // yyds.ᲁᛱᛶᛷ
    public final void ᲁᛵᛵᛶ(ᛲᛶᲀᲀ r1, ᛲᛶᲀᲀ r2) {
        this.ᲇᛸᛵᛶ.lazySet(r1, r2);
    }

    @Override // yyds.ᲁᛱᛶᛷ
    public final boolean ᲇᛲᛲᛳ(ᲇᲀᛵᛴ r3, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.ᲁᲈᲁᛶ;
            if (atomicReferenceFieldUpdater.compareAndSet(r3, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(r3) == obj);
        return false;
    }

    @Override // yyds.ᲁᛱᛶᛷ
    public final void ᲇᲀᛴᛸ(ᛲᛶᲀᲀ r1, Thread thread) {
        this.ᛸᛲᛵᲁ.lazySet(r1, thread);
    }

    @Override // yyds.ᲁᛱᛶᛷ
    public final boolean ᲈᛵᲇᛶ(ᲇᲀᛵᛴ r3, ᛳᛶᲇᛵ r4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.ᛲᛲᛸᲈ;
            if (atomicReferenceFieldUpdater.compareAndSet(r3, r4, ᛳᛶᲇᛵ.ᲈᛵᲇᛶ)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(r3) == r4);
        return false;
    }
}
