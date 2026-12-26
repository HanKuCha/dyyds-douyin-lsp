package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛳᲇ implements ᛵᲁᲇᛶ {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ = true;
    public final ᛴᲀᛶᛷ ᛸᛳᛱᛷ = new ᛴᲀᛶᛷ();
    public boolean ᲁᲈᲁᛶ;

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[LOOP:0: B:5:0x000d->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[EDGE_INSN: B:23:0x0054->B:20:0x0054 BREAK  A[LOOP:0: B:5:0x000d->B:19:0x0051], SYNTHETIC] */
    public final void ᛶᛴᛵᲁ() {
        ᛴᲀᛶᛷ r14 = this.ᛸᛳᛱᛷ;
        Object[] objArr = r14.ᲇᛲᛲᛳ;
        long[] jArr = r14.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof ᛸᛱᛴᛸ) {
                                ᛸᛱᛴᛸ r10 = (ᛸᛱᛴᛸ) obj;
                                Object[] objArr2 = r10.ᛶᛴᛵᲁ;
                                int i4 = r10.ᲈᛵᲇᛶ;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    Object obj2 = objArr2[i5];
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        r14.ᛶᛴᛵᲁ();
    }
}
