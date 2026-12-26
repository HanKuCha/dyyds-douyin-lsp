package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᲁᛱ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ long ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛱᲈᛷᛵ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᲇᲁᛱ(ᛱᲈᛷᛵ r1, long j, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = j;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        int iOrdinal;
        byte b = this.ᛲᛲᛸᲈ;
        long j = 0;
        long j2 = this.ᛸᛳᛱᛷ;
        ᛱᲈᛷᛵ r8 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int iOrdinal2 = ((ᲀᛱᲇᲇ) obj).ordinal();
                if (iOrdinal2 == 0) {
                    ᛱᛲᛱᛷ r11 = r8.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
                    if (r11 != null) {
                        j2 = ((ᛸᲇᛵᛶ) r11.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j2))).ᛶᛴᛵᲁ;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    ᛱᛲᛱᛷ r12 = r8.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
                    if (r12 != null) {
                        j2 = ((ᛸᲇᛵᛶ) r12.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j2))).ᛶᛴᛵᲁ;
                    }
                }
                return new ᛸᲇᛵᛶ(j2);
            case 1:
                ᲀᛱᲇᲇ r13 = (ᲀᛱᲇᲇ) obj;
                if (r8.ᲇᲀᛴᛸ != null && r8.ᛸᛸᛶᲈ() != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᲇᲀᛴᛸ, r8.ᛸᛸᛶᲈ()) && (iOrdinal = r13.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    ᛱᛲᛱᛷ r14 = r8.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
                    if (r14 != null) {
                        ᲀᛸᲁᛱ r15 = r14.ᛶᛴᛵᲁ;
                        long j3 = this.ᛸᛳᛱᛷ;
                        long j4 = ((ᛸᲇᛵᛶ) r15.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j3))).ᛶᛴᛵᲁ;
                        ᛳᛸᛷᛴ r1 = r8.ᛸᛸᛶᲈ();
                        ᲀᲈᲈᲁ r6 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
                        j = ᛷᲀᲈᛶ.ᲈᛵᲇᛶ(r1.ᛶᛴᛵᲁ(j3, j4, r6), r8.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(j3, j4, r6));
                    }
                }
                return new ᛷᲀᲈᛶ(j);
            default:
                ᲀᛱᲇᲇ r16 = (ᲀᛱᲇᲇ) obj;
                ᛴᛳᛲᲈ r17 = r8.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                long j5 = r17 != null ? ((ᛷᲀᲈᛶ) r17.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j2))).ᛶᛴᛵᲁ : 0L;
                ᛴᛳᛲᲈ r18 = r8.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                long j6 = r18 != null ? ((ᛷᲀᲈᛶ) r18.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(new ᛸᲇᛵᛶ(j2))).ᛶᛴᛵᲁ : 0L;
                int iOrdinal3 = r16.ordinal();
                if (iOrdinal3 == 0) {
                    j = j5;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    j = j6;
                }
                return new ᛷᲀᲈᛶ(j);
        }
    }
}
