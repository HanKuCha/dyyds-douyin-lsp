package yyds;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛸᲇ implements ᲀᛳᲈᲈ, Serializable {
    public static final AtomicReferenceFieldUpdater ᲁᲈᲁᛶ = AtomicReferenceFieldUpdater.newUpdater(ᲀᛸᛸᲇ.class, Object.class, "ᛲᛲᛸᲈ");
    public volatile Object ᛲᛲᛸᲈ;
    public volatile ᛷᛲᲁᛶ ᛴᛱᛲᛵ;

    @Override // yyds.ᲀᛳᲈᲈ
    public final Object getValue() {
        Object obj = this.ᛲᛲᛸᲈ;
        ᛱᲇᛵ r1 = ᛱᲇᛵ.ᲇᲈᛱᛵ;
        if (obj != r1) {
            return obj;
        }
        ᛷᛲᲁᛶ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            Object obj2 = r0.ᲈᛵᲇᛶ();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᲁᲈᲁᛶ;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, r1, obj2)) {
                if (atomicReferenceFieldUpdater.get(this) != r1) {
                }
            }
            this.ᛴᛱᛲᛵ = null;
            return obj2;
        }
        return this.ᛲᛲᛸᲈ;
    }

    public final String toString() {
        return this.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
