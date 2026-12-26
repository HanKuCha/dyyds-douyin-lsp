package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᲇᲁ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᲈᛷᛵ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛶᲇᲁ(ᛱᲈᛷᛵ r1, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᲀᛱᲇᲇ r1 = ᲀᛱᲇᲇ.ᲁᲈᲁᛶ;
        ᲀᛱᲇᲇ r2 = ᲀᛱᲇᲇ.ᛲᛲᛸᲈ;
        ᲀᛱᲇᲇ r3 = ᲀᛱᲇᲇ.ᛴᛱᛲᛵ;
        ᛱᲈᛷᛵ r4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᲁᲇᛸ r5 = (ᛸᲁᲇᛸ) obj;
                boolean z = r5.ᛶᛴᛵᲁ(r3, r2);
                ᛷᲁᲇᛷ r6 = null;
                if (z) {
                    ᛱᛲᛱᛷ r7 = r4.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
                    if (r7 != null) {
                        r6 = r7.ᲈᛵᲇᛶ;
                    }
                } else if (r5.ᛶᛴᛵᲁ(r2, r1)) {
                    ᛱᛲᛱᛷ r8 = r4.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
                    if (r8 != null) {
                        r6 = r8.ᲈᛵᲇᛶ;
                    }
                } else {
                    r6 = ᛳᛷᛲᲇ.ᛸᛲᛵᲁ;
                }
                return r6 == null ? ᛳᛷᛲᲇ.ᛸᛲᛵᲁ : r6;
            default:
                ᛸᲁᲇᛸ r9 = (ᛸᲁᲇᛸ) obj;
                if (r9.ᛶᛴᛵᲁ(r3, r2)) {
                    ᛴᛳᛲᲈ r10 = r4.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                    return r10 != null ? r10.ᲈᛵᲇᛶ : ᛳᛷᛲᲇ.ᲇᛲᛲᛳ;
                }
                if (!r9.ᛶᛴᛵᲁ(r2, r1)) {
                    return ᛳᛷᛲᲇ.ᲇᛲᛲᛳ;
                }
                ᛴᛳᛲᲈ r11 = r4.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                return r11 != null ? r11.ᲈᛵᲇᛶ : ᛳᛷᛲᲇ.ᲇᛲᛲᛳ;
        }
    }
}
