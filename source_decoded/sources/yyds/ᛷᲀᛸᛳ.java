package yyds;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛸᛳ implements ᲀᲀᲈᛶ, ᲁᛳᛵᛶ {
    public final /* synthetic */ ᲈᛶᛶᛳ ᛲᛲᛸᲈ;
    public final ᛶᛴᛲᛵ ᛴᛱᛲᛵ;

    public ᛷᲀᛸᛳ(ᲈᛶᛶᛳ r1, ᛶᛴᛲᛵ r2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final void ᛵᲇᛴᲇ(Object obj) {
        this.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ(obj);
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final void ᛶᛲᲁᲀ(Object obj, ᛱᲀᛶᲁ r4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ᲈᛶᛶᛳ.ᛸᛳᛱᛷ;
        ᲈᛶᛶᛳ r0 = this.ᛲᛲᛸᲈ;
        atomicReferenceFieldUpdater.set(r0, null);
        ᛸᛲᲁᲀ r3 = new ᛸᛲᲁᲀ(r0, this);
        ᛶᛴᛲᛵ r2 = this.ᛴᛱᛲᛵ;
        r2.ᲇᛵᲀᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, r2.ᲁᲈᲁᛶ, new ᲁᛵᛲᛸ(r3, (byte) 2));
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(obj);
    }

    @Override // yyds.ᲁᛳᛵᛶ
    public final void ᲈᛵᲇᛶ(ᛱᲁᲇᛱ r1, int i) {
        this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(r1, i);
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final ᛸᛲᲈᛴ ᲈᛶᛱᛳ(Object obj, ᛱᲀᛶᲁ r4) {
        ᲈᛶᛶᛳ r1 = this.ᛲᛲᛸᲈ;
        ᲁᛵᛲᛸ r5 = new ᲁᛵᛲᛸ(r1, this, (byte) 5);
        ᛸᛲᲈᛴ r2 = this.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ((ᛲᛱᛴᲀ) obj, r5);
        if (r2 != null) {
            ᲈᛶᛶᛳ.ᛸᛳᛱᛷ.set(r1, null);
        }
        return r2;
    }
}
