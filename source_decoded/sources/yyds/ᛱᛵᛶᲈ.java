package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛶᲈ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛱᛳᛵ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲁᛲᲁᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛵᛶᲈ(ᲁᛲᲁᲁ r1, ᛶᛱᛳᛵ r2, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛷᛳᲇᲁ r9;
        ᛷᛳᲇᲁ r10;
        byte b = this.ᛲᛲᛸᲈ;
        ᲀᛱᲇᲇ r1 = ᲀᛱᲇᲇ.ᲁᲈᲁᛶ;
        ᲀᛱᲇᲇ r2 = ᲀᛱᲇᲇ.ᛲᛲᛸᲈ;
        ᲀᛱᲇᲇ r3 = ᲀᛱᲇᲇ.ᛴᛱᛲᛵ;
        float f = 1.0f;
        ᲁᛲᲁᲁ r8 = this.ᲁᲈᲁᛶ;
        ᛶᛱᛳᛵ r11 = this.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᲁᲇᛸ r12 = (ᛸᲁᲇᛸ) obj;
                if (r12.ᛶᛴᛵᲁ(r3, r2)) {
                    ᲀᛶᛴᛴ r13 = r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                    return (r13 == null || (r10 = r13.ᛶᛴᛵᲁ) == null) ? ᛳᛷᛲᲇ.ᲈᛵᲇᛶ : r10;
                }
                if (!r12.ᛶᛴᛵᲁ(r2, r1)) {
                    return ᛳᛷᛲᲇ.ᲈᛵᲇᛶ;
                }
                ᲀᛶᛴᛴ r14 = r11.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                return (r14 == null || (r9 = r14.ᛶᛴᛵᲁ) == null) ? ᛳᛷᛲᲇ.ᲈᛵᲇᛶ : r9;
            case 1:
                int iOrdinal = ((ᲀᛱᲇᲇ) obj).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        if (r11.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ != null) {
                            f = 0.0f;
                        }
                    }
                } else if (r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ != null) {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 2:
                ᛸᲁᲇᛸ r15 = (ᛸᲁᲇᛸ) obj;
                if (r15.ᛶᛴᛵᲁ(r3, r2)) {
                    ᛶᛵᲇᛲ r16 = r8.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
                    return r16 != null ? r16.ᲈᛵᲇᛶ : ᛳᛷᛲᲇ.ᲈᛵᲇᛶ;
                }
                if (!r15.ᛶᛴᛵᲁ(r2, r1)) {
                    return ᛳᛷᛲᲇ.ᲈᛵᲇᛶ;
                }
                ᛶᛵᲇᛲ r17 = r11.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
                return r17 != null ? r17.ᲈᛵᲇᛶ : ᛳᛷᛲᲇ.ᲈᛵᲇᛶ;
            default:
                int iOrdinal2 = ((ᲀᛱᲇᲇ) obj).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        if (r11.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ != null) {
                            f = 0.8f;
                        }
                    }
                } else if (r8.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ != null) {
                    f = 0.8f;
                }
                return Float.valueOf(f);
        }
    }
}
