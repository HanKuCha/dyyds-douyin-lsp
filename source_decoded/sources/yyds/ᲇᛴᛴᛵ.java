package yyds;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᛴᛵ extends ᛱᲁᲇᛱ {
    public final /* synthetic */ AtomicReferenceArray ᛲᛲᛸᲈ;

    public ᲇᛴᛴᛵ(long j, ᲇᛴᛴᛵ r3, int i) {
        super(j, r3, i);
        this.ᛲᛲᛸᲈ = new AtomicReferenceArray(ᛲᛷᛴᛱ.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.ᛸᛲᛵᲁ + ", hashCode=" + hashCode() + ']';
    }

    @Override // yyds.ᛱᲁᲇᛱ
    public final int ᛲᛲᛸᲈ() {
        return ᛲᛷᛴᛱ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛱᲁᲇᛱ
    public final void ᲁᲈᲁᛶ(int i, ᲁᲇᛷᛱ r3) {
        this.ᛲᛲᛸᲈ.set(i, ᛲᛷᛴᛱ.ᲇᛸᛵᛶ);
        ᛸᛳᛱᛷ();
    }
}
