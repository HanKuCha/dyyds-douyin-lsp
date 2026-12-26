package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛳᛱᲇ {
    public static final ᛱᛲᛱᲀ ᛶᛴᛵᲁ;
    public static final ᛱᛷᛵ[] ᲈᛵᲇᛶ;

    static {
        ᛱᛲᛱᲀ r0 = new ᛱᛲᛱᲀ(8);
        ᛱᛷᛵ.ᛶᛴᛵᲁ.getClass();
        ᛱᛵᛸᲁ r2 = ᛱᛴᲇᛵ.ᛲᛲᛸᲈ;
        r0.ᛲᛲᛸᲈ(1, r2);
        ᛱᛵᛸᲁ r4 = ᛱᛴᲇᛵ.ᛴᛱᛲᛵ;
        r0.ᛲᛲᛸᲈ(2, r4);
        ᛱᛵᛸᲁ r6 = ᛱᛴᲇᛵ.ᲈᛵᲇᛶ;
        r0.ᛲᛲᛸᲈ(4, r6);
        ᛱᛵᛸᲁ r8 = ᛱᛴᲇᛵ.ᛸᛲᛵᲁ;
        r0.ᛲᛲᛸᲈ(8, r8);
        ᛱᛵᛸᲁ r9 = ᛱᛴᲇᛵ.ᲁᲈᲁᛶ;
        r0.ᛲᛲᛸᲈ(16, r9);
        ᛱᛵᛸᲁ r10 = ᛱᛴᲇᛵ.ᲇᛸᛵᛶ;
        r0.ᛲᛲᛸᲈ(32, r10);
        ᛱᛵᛸᲁ r11 = ᛱᛴᲇᛵ.ᛸᛳᛱᛷ;
        r0.ᛲᛲᛸᲈ(64, r11);
        ᛱᛵᛸᲁ r12 = ᛱᛴᲇᛵ.ᲇᛲᛲᛳ;
        r0.ᛲᛲᛸᲈ(128, r12);
        ᛶᛴᛵᲁ = r0;
        ᲈᛵᲇᛶ = new ᛱᛷᛵ[]{r2, r4, r6, r11, r9, r10, r8, ᛱᛴᲇᛵ.ᲀᛵᛵᲁ, r12};
    }

    public static final void ᛶᛴᛵᲁ(ᛲᲈᛵᛵ r6, ᛶᛲᛷᛸ r7, long j, int i, int i2) {
        if (ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j, -1L)) {
            return;
        }
        r6.ᛶᛴᛵᲁ(r7.ᲈᛵᲇᛶ, (int) ((j >>> 48) & 65535));
        r6.ᛶᛴᛵᲁ(r7.ᲇᛲᛲᛳ, (int) ((j >>> 32) & 65535));
        r6.ᛶᛴᛵᲁ(r7.ᛸᛲᛵᲁ, i - ((int) ((j >>> 16) & 65535)));
        r6.ᛶᛴᛵᲁ(r7.ᲇᛸᛵᛶ, i2 - ((int) (j & 65535)));
    }
}
