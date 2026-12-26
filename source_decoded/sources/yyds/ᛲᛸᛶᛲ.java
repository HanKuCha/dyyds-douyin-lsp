package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛶᛲ implements ᛴᛲᛲᛱ {
    public final int ᛲᛲᛸᲈ;
    public final ᲁᲇᛷᛱ ᛴᛱᛲᛵ;
    public final ᛴᛲᛲᛱ ᛸᛳᛱᛷ;
    public final ᛱᲀᛶᲁ ᲀᛵᛵᲁ;
    public final int ᲁᲈᲁᛶ;

    public ᛲᛸᛶᛲ(ᛱᲀᛶᲁ r1, ᛴᛲᛲᛱ r2, ᲁᲇᛷᛱ r3, int i, int i2) {
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r1;
    }

    public final String toString() {
        return this.ᛸᛳᛱᛷ + " -> " + ᲈᛵᲇᛶ();
    }

    public final Object ᛶᛴᛵᲁ(ᛷᲁᲈᲈ r3, ᲀᛶᛲᲀ r4) {
        Object obj = ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᛶᛱᛱᛲ(this, r3, null), r4);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[RETURN] */
    @Override // yyds.ᛴᛲᛲᛱ
    public final Object ᲁᛱᲇᛳ(ᛷᲁᲈᲈ r9, ᛲᛲᛷ r10) {
        Object obj;
        int i = this.ᛲᛲᛸᲈ;
        ᛲᛲᛷ r2 = null;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i == -3) {
            ᲁᲇᛷᛱ r0 = r10.ᛶᛴᛵᲁ();
            Boolean bool = Boolean.FALSE;
            ᛴᛶᲈᛱ r5 = new ᛴᛶᲈᛱ((byte) 22);
            ᲁᲇᛷᛱ r6 = this.ᛴᛱᛲᛵ;
            ᲁᲇᛷᛱ r1 = !((Boolean) r6.ᲇᛸᛵᛶ(bool, r5)).booleanValue() ? r0.ᲇᲀᛴᛸ(r6) : ᛴᛸᛳᛶ.ᛶᛲᲁᲀ(r0, r6, false);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, r0)) {
                Object obj2 = ᛶᛴᛵᲁ(r9, (ᲀᛶᛲᲀ) r10);
                if (obj2 == r4) {
                    return obj2;
                }
            } else {
                ᛱᲇᛵ r7 = ᛱᲇᛵ.ᲁᲈᲁᛶ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᛳᲈᲁᛲ(r7), r0.ᛳᲈᲁᛲ(r7))) {
                    ᲁᲇᛷᛱ r8 = r10.ᛶᛴᛵᲁ();
                    if (!(r9 instanceof ᲀᛲᲁᛶ) && !(r9 instanceof ᛵᲁᲇᲁ)) {
                        r9 = new ᛳᛶᛸᛵ(r9, r8);
                    }
                    Object obj3 = ᲈᲀᛳᛷ.ᲀᲈᛳᲁ(r1, r9, r1.ᲇᛸᛵᛶ(0, ᛲᛸᛸᛲ.ᲇᛸᛵᛶ), new ᛵᛱᛲᛴ(this, r2, (byte) 4), r10);
                    if (obj3 == r4) {
                        return obj3;
                    }
                } else {
                    obj = ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᲇᛱᲈᛵ(r9, this, r2, (byte) 2), r10);
                    if (obj != r4) {
                        obj = r3;
                    }
                    if (obj == r4) {
                        return obj;
                    }
                }
            }
        } else {
            obj = ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(new ᲇᛱᲈᛵ(r9, this, r2, (byte) 2), r10);
            if (obj != r4) {
                obj = r3;
            }
            if (obj == r4) {
                return obj;
            }
        }
        return r3;
    }

    public final String ᲈᛵᲇᛶ() {
        ArrayList arrayList = new ArrayList(4);
        ᛲᛲᲈᛶ r1 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        ᲁᲇᛷᛱ r2 = this.ᛴᛱᛲᛵ;
        if (r2 != r1) {
            arrayList.add("context=" + r2);
        }
        int i = this.ᛲᛲᛸᲈ;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        int i2 = this.ᲁᲈᲁᛶ;
        if (i2 != 1) {
            arrayList.add("onBufferOverflow=".concat(ᲁᛸᛵᛴ.ᲈᛴᛱᲇ(i2)));
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ", ", null, null, null, 62), ']');
    }
}
