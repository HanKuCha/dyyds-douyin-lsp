package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛱᲁᛱ {
    public static final long ᛶᛴᛵᲁ;
    public static final /* synthetic */ int ᲈᛵᲇᛶ = 0;

    static {
        ᛲᛴᲈᛶ[] r0 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        ᛶᛴᛵᲁ = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
    }

    public static final ᛸᛱᛲᛴ ᛶᛴᛵᲁ(ᛸᛱᛲᛴ r17, int i, int i2, long j, ᲀᛴᛱᲈ r22, ᛱᛴᛲᛷ r23, ᛷᛵᛱᲀ r24, int i3, int i4, ᲁᛴᲀᛲ r27) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        ᲀᛴᛱᲈ r5 = r22;
        ᛱᛴᛲᛷ r6 = r23;
        ᛷᛵᛱᲀ r7 = r24;
        int i7 = i3;
        int i8 = i4;
        ᲁᛴᲀᛲ r10 = r27;
        if (i5 == 0 || i5 == r17.ᛶᛴᛵᲁ) {
            ᛲᛴᲈᛶ[] r15 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(j3, r17.ᲇᛲᛲᛳ)) {
                }
            }
            if ((r5 == null || r5.equals(r17.ᛸᛲᛵᲁ)) && ((i6 == 0 || i6 == r17.ᲈᛵᲇᛶ) && ((r6 == null || r6.equals(r17.ᲇᛸᛵᛶ)) && ((r7 == null || r7.equals(r17.ᛴᛱᛲᛵ)) && ((i7 == 0 || i7 == r17.ᛲᛲᛸᲈ) && ((i8 == 0 || i8 == r17.ᲁᲈᲁᛶ) && (r10 == null || r10.equals(r17.ᛸᛳᛱᛷ)))))))) {
                return r17;
            }
        } else {
            j2 = 0;
        }
        ᛲᛴᲈᛶ[] r11 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        if ((j3 & 1095216660480L) == j2) {
            j3 = r17.ᲇᛲᛲᛳ;
        }
        if (r5 == null) {
            r5 = r17.ᛸᛲᛵᲁ;
        }
        if (i5 == 0) {
            i5 = r17.ᛶᛴᛵᲁ;
        }
        if (i6 == 0) {
            i6 = r17.ᲈᛵᲇᛶ;
        }
        ᛱᛴᛲᛷ r12 = r17.ᲇᛸᛵᛶ;
        if (r12 != null && r6 == null) {
            r6 = r12;
        }
        if (r7 == null) {
            r7 = r17.ᛴᛱᛲᛵ;
        }
        if (i7 == 0) {
            i7 = r17.ᛲᛲᛸᲈ;
        }
        if (i8 == 0) {
            i8 = r17.ᲁᲈᲁᛶ;
        }
        if (r10 == null) {
            r10 = r17.ᛸᛳᛱᛷ;
        }
        return new ᛸᛱᛲᛴ(i5, i6, j3, r5, r6, r7, i7, i8, r10);
    }
}
