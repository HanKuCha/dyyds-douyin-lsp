package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛷᛲ {
    public boolean ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public Object ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public final int ᛶᛴᛵᲁ(ᲇᛱᛳᛶ r17, ᲈᛲᛵᛷ r18, boolean z) {
        Object[] objArr;
        int i;
        int i2;
        ᛶᛱᛵᲀ r0 = (ᛶᛱᛵᲀ) this.ᲇᛲᛲᛳ;
        ᛷᛶᛱᲁ r6 = (ᛷᛶᛱᲁ) this.ᲇᛸᛵᛶ;
        if (this.ᛶᛴᛵᲁ) {
            return 0;
        }
        try {
            this.ᛶᛴᛵᲁ = true;
            ᛸᛴᲇ r10 = ((ᛸᛴᲀᲈ) this.ᛸᛲᛵᲁ).ᲀᛵᛵᲁ(r17, r18);
            ᛴᛳᛵᛵ r11 = (ᛴᛳᛵᛵ) r10.ᛲᛲᛸᲈ;
            int i3 = r11.ᛴᛱᛲᛵ();
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    objArr = true;
                    break;
                }
                ᲈᛱᛴᲀ r5 = (ᲈᛱᛴᲀ) r11.ᛲᛲᛸᲈ(i4);
                if (r5.ᛸᛲᛵᲁ || r5.ᲁᲈᲁᛶ) {
                    objArr = false;
                    break;
                }
                i4++;
            }
            int i5 = r11.ᛴᛱᛲᛵ();
            for (int i6 = 0; i6 < i5; i6++) {
                ᲈᛱᛴᲀ r15 = (ᲈᛱᛴᲀ) r11.ᛲᛲᛸᲈ(i6);
                if (objArr != false || ᛱᛶᲀᲁ.ᛴᛱᛲᛵ(r15)) {
                    ((ᲀᛷᲈᲁ) this.ᲈᛵᲇᛶ).ᛶᛱᛳᛸ(r15.ᲇᛲᛲᛳ, r6, r15.ᛸᛳᛱᛷ, true);
                    if (!r6.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ()) {
                        r0.ᛶᛴᛵᲁ(r15.ᛶᛴᛵᲁ, r6, ᛱᛶᲀᲁ.ᛴᛱᛲᛵ(r15));
                        r6.clear();
                    }
                }
            }
            boolean z2 = r0.ᲈᛵᲇᛶ(r10, z);
            int i7 = r11.ᛴᛱᛲᛵ();
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    i = 0;
                    break;
                }
                ᲈᛱᛴᲀ r7 = (ᲈᛱᛴᲀ) r11.ᛲᛲᛸᲈ(i8);
                if (!ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(ᛱᛶᲀᲁ.ᲇᲈᛷᲈ(r7, true), 0L) && r7.ᲈᛵᲇᛶ()) {
                    i = 1;
                    break;
                }
                i8++;
            }
            int i9 = r11.ᛴᛱᛲᛵ();
            for (int i10 = 0; i10 < i9; i10++) {
                if (((ᲈᛱᛴᲀ) r11.ᛲᛲᛸᲈ(i10)).ᲈᛵᲇᛶ()) {
                    i2 = 1;
                    return (z2 ? 1 : 0) | (i << 1) | (i2 << 2);
                }
            }
            i2 = 0;
            return (z2 ? 1 : 0) | (i << 1) | (i2 << 2);
        } finally {
            this.ᛶᛴᛵᲁ = false;
        }
    }
}
