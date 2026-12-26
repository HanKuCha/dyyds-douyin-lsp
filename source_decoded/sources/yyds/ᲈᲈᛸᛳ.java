package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛸᛳ {
    public boolean ᛶᛴᛵᲁ;
    public final ᛷᛸᛶᛳ ᲈᛵᲇᛶ = new ᛷᛸᛶᛳ();
    public final ᲁᲁᛷᛱ ᲇᛲᛲᛳ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
    public final ᲁᲁᛷᛱ ᛸᛲᛵᲁ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
    public final ᲁᲁᛷᛱ ᲇᛸᛵᛶ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛶᛴᛵᲁ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This NavigationEventDispatcher has already been disposed and cannot be used.");
            return;
        }
        this.ᛶᛴᛵᲁ = true;
        ᛴᛳᛸᛶ r1 = new ᛴᛳᛸᛶ();
        r1.addLast(this);
        while (!r1.isEmpty()) {
            ᲈᲈᛸᛳ r2 = (ᲈᲈᛸᛳ) r1.removeFirst();
            r2.ᛶᛴᛵᲁ = true;
            ᲁᲁᛷᛱ r3 = r2.ᛸᛲᛵᲁ;
            ᲁᲁᛷᛱ r4 = r2.ᲇᛸᛵᛶ;
            ᲁᲁᛷᛱ r5 = r2.ᲇᛲᛲᛳ;
            Object[] objArr = r5.ᲈᛵᲇᛶ;
            long[] jArr = r5.ᲇᛲᛲᛳ;
            int i = r5.ᲇᛸᛵᛶ;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                r1.addLast((ᲈᲈᛸᛳ) objArr[i]);
                i = i2;
            }
            ᲁᲁᛷᛱ r6 = ᛸᲁᛴᛵ.ᲇᛱᲈᛵ(r4);
            Object[] objArr2 = r6.ᲈᛵᲇᛶ;
            long[] jArr2 = r6.ᲇᛲᛲᛳ;
            int i3 = r6.ᲇᛸᛵᛶ;
            if (i3 != Integer.MAX_VALUE) {
                long j = jArr2[i3];
                if (objArr2[i3] != null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                } else {
                    this.ᲈᛵᲇᛶ.getClass();
                    throw null;
                }
            }
            r4.ᲈᛵᲇᛶ();
            ᲁᲁᛷᛱ r7 = ᛸᲁᛴᛵ.ᲇᛱᲈᛵ(r3);
            Object[] objArr3 = r7.ᲈᛵᲇᛶ;
            long[] jArr3 = r7.ᲇᛲᛲᛳ;
            int i4 = r7.ᲇᛸᛵᛶ;
            while (i4 != Integer.MAX_VALUE) {
                int i5 = (int) ((jArr3[i4] >> 31) & 2147483647L);
                ((ᛲᛲᲈᲀ) objArr3[i4]).ᛶᛴᛵᲁ();
                i4 = i5;
            }
            r3.ᲈᛵᲇᛶ();
            r5.ᲈᛵᲇᛶ();
        }
    }
}
