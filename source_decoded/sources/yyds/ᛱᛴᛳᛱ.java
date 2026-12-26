package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛳᛱ implements ᲁᛱᲈᛷ {
    public final ᛳᛸᛷᛴ ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛱᛴᛳᛱ(ᛳᛸᛷᛴ r1, boolean z) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛴᛳᛱ)) {
            return false;
        }
        ᛱᛴᛳᛱ r3 = (ᛱᛴᛳᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", propagateMinConstraints=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(final ᛱ r14, List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        ᛶᲇᛵᲈ r8 = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
        if (zIsEmpty) {
            return r14.ᲀᛱᛶ(ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), r8, new ᛱᲇᲇᲀ((byte) 10));
        }
        long j2 = this.ᲈᛵᲇᛶ ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final ᛲᲈᲀᲇ r2 = (ᛲᲈᲀᲇ) list.get(0);
            r2.ᛲᛲᛸᲈ();
            final ᛳᛱ r1 = r2.ᲇᛸᛵᛶ(j2);
            final int iMax = Math.max(ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), r1.ᛴᛱᛲᛵ);
            final int iMax2 = Math.max(ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), r1.ᛲᛲᛸᲈ);
            return r14.ᲀᛱᛶ(iMax, iMax2, r8, new ᲀᛸᲁᛱ() { // from class: yyds.ᛶᛷᛲᲁ
                @Override // yyds.ᲀᛸᲁᛱ
                public final Object ᲁᲈᲁᛶ(Object obj) {
                    ᛵᲀᲇᲇ.ᛸᛲᛵᲁ((ᛵᲈᛸᛶ) obj, r1, r2, r14.getLayoutDirection(), iMax, iMax2, this.ᛶᛴᛵᲁ);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            });
        }
        ᛳᛱ[] r4 = new ᛳᛱ[list.size()];
        ᛷᛷᛳᛸ r5 = new ᛷᛷᛳᛸ();
        r5.ᛴᛱᛲᛵ = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
        ᛷᛷᛳᛸ r6 = new ᛷᛷᛳᛸ();
        r6.ᛴᛱᛲᛵ = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛲᲈᲀᲇ r10 = (ᛲᲈᲀᲇ) list.get(i);
            r10.ᛲᛲᛸᲈ();
            ᛳᛱ r11 = r10.ᲇᛸᛵᛶ(j2);
            r4[i] = r11;
            r5.ᛴᛱᛲᛵ = Math.max(r5.ᛴᛱᛲᛵ, r11.ᛴᛱᛲᛵ);
            r6.ᛴᛱᛲᛵ = Math.max(r6.ᛴᛱᛲᛵ, r11.ᛲᛲᛸᲈ);
        }
        return r14.ᲀᛱᛶ(r5.ᛴᛱᛲᛵ, r6.ᛴᛱᛲᛵ, r8, new ᲁᛵᲇᛳ(r4, list, r14, r5, r6, this, (byte) 0));
    }
}
