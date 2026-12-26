package yyds;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᛱ extends ᲁᛶᛵᲀ {
    @Override // yyds.ᲁᛶᛵᲀ
    public final void ᛲᛶᲀᲀ() {
        this.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᛵᛷᛶ.ᲇᛴᲈᲈ();
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final int ᛷᲇᛲᛷ(ᛳᛵᛳᛷ r7) {
        ᲀᛴᲈᛴ r0 = this.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᛵᛷᛶ;
        ᲈᛷᲀᛳ r1 = r0.ᛷᲈᛸᲀ;
        int i = r1.ᛸᛲᛵᲁ;
        ᲀᲇᲇᲇ r3 = r0.ᛸᛴᲈᛳ;
        if (i == 2) {
            r3.ᲈᛵᲇᛶ = true;
            if (r3.ᛶᛴᛵᲁ) {
                r1.ᛴᛱᛲᛵ = true;
                r1.ᛲᛲᛸᲈ = true;
            }
        } else {
            r3.ᲇᛲᛲᛳ = true;
        }
        ᛷᛳᛱ r2 = r0.ᛶᛲᲁᲀ().ᛳᛱᲈᛳ;
        if (r2 != null) {
            r2.ᛲᛴᲁᛷ = true;
        }
        r0.ᲁᛵᛵᛶ();
        ᛷᛳᛱ r4 = r0.ᛶᛲᲁᲀ().ᛳᛱᲈᛳ;
        if (r4 != null) {
            r4.ᛲᛴᲁᛷ = false;
        }
        Integer num = (Integer) ((HashMap) r3.ᛴᛱᛲᛵ).get(r7);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.ᛶᛱᛳᛸ.ᛴᛱᛲᛵ(iIntValue, r7);
        return iIntValue;
    }

    @Override // yyds.ᛲᲈᲀᲇ
    public final ᛳᛱ ᲇᛸᛵᛶ(long j) {
        ᛳᛱᲈᛳ(j);
        ᛴᛶᛴᲀ r0 = this.ᲁᛵᲀᛵ;
        ᛵᲈᛴᛳ r1 = r0.ᲁᛵᲀᛵ.ᲈᛴᛱᲇ();
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i = r1.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛲᛴᲁᛷ = 3;
        }
        ᲀᛷᲈᲁ r2 = r0.ᲁᛵᲀᛵ;
        ᲈᲇᛱᲀ(r2.ᛲᲀᛳᛶ.ᛴᛱᛲᛵ(this, r2.ᛷᲈᛸᲀ(), j));
        return this;
    }
}
