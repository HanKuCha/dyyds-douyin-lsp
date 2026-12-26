package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛲᲇ implements ᛳᛷᛴᛱ, Iterable, ᛸᛱᛳᛸ {
    public ᛶᲀᛷ ᛲᛲᛸᲈ;
    public final ᛴᲀᛶᛷ ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    public ᛵᲁᛲᲇ() {
        long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᛴᛱᛲᛵ = new ᛴᲀᛶᛷ();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲁᛲᲇ)) {
            return false;
        }
        ᛵᲁᛲᲇ r3 = (ᛵᲁᛲᲇ) obj;
        return this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r3.ᛸᛳᛱᛷ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᛸᛳᛱᛷ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ.hashCode() * 31, 31, this.ᲁᲈᲁᛶ);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ᛶᲀᛷ r0 = this.ᛲᛲᛸᲈ;
        if (r0 == null) {
            r0 = new ᛶᲀᛷ(this.ᛴᛱᛲᛵ);
            this.ᛲᛲᛸᲈ = r0;
        }
        return ((ᛴᛸ) r0.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.ᲁᲈᲁᛶ) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.ᛸᛳᛱᛷ) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        ᛴᲀᛶᛷ r4 = this.ᛴᛱᛲᛵ;
        Object[] objArr = r4.ᲈᛵᲇᛶ;
        Object[] objArr2 = r4.ᲇᛲᛲᛳ;
        long[] jArr = r4.ᛶᛴᛵᲁ;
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
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((ᲀᛳᛱᲇ) obj).ᛶᛴᛵᲁ);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return ᲀᛷᛷᛱ.ᛵᛸᛵᛴ(this) + "{ " + ((Object) sb) + " }";
    }

    @Override // yyds.ᛳᛷᛴᛱ
    public final void ᛶᛴᛵᲁ(ᲀᛳᛱᲇ r4, Object obj) {
        boolean z = obj instanceof ᛵᲈᛲᛴ;
        ᛴᲀᛶᛷ r3 = this.ᛴᛱᛲᛵ;
        if (z && r3.ᲇᛲᛲᛳ(r4)) {
            ᛵᲈᛲᛴ r0 = (ᛵᲈᛲᛴ) r3.ᛲᛲᛸᲈ(r4);
            ᛵᲈᛲᛴ r5 = (ᛵᲈᛲᛴ) obj;
            String str = r5.ᛶᛴᛵᲁ;
            if (str == null) {
                str = r0.ᛶᛴᛵᲁ;
            }
            ᛵᛲᛱᛴ r6 = r5.ᲈᛵᲇᛶ;
            if (r6 == null) {
                r6 = r0.ᲈᛵᲇᛶ;
            }
            r3.ᲁᲈᛳᛸ(r4, new ᛵᲈᛲᛴ(str, r6));
        } else {
            r3.ᲁᲈᛳᛸ(r4, obj);
        }
        r4.getClass();
    }

    public final void ᛸᛲᛵᲁ(ᛵᲁᛲᲇ r17) {
        ᛴᲀᛶᛷ r0 = r17.ᛴᛱᛲᛵ;
        Object[] objArr = r0.ᲈᛵᲇᛶ;
        Object[] objArr2 = r0.ᲇᛲᛲᛳ;
        long[] jArr = r0.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        ᲀᛳᛱᲇ r12 = (ᲀᛳᛱᲇ) obj;
                        ᛴᲀᛶᛷ r14 = this.ᛴᛱᛲᛵ;
                        Object obj3 = r12.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(r14.ᛲᛲᛸᲈ(r12), obj2);
                        if (obj3 != null) {
                            r14.ᲁᲈᛳᛸ(r12, obj3);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final Object ᲇᛲᛲᛳ(ᲀᛳᛱᲇ r2) {
        Object obj = this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r2);
        if (obj != null) {
            return obj;
        }
        ᛶᲀᲁᛲ.ᛸᛳᛱᛷ(r2, "Key not present: ", " - consider getOrElse or getOrNull");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0055 A[LOOP:0: B:5:0x001c->B:15:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[EDGE_INSN: B:18:0x0058->B:16:0x0058 BREAK  A[LOOP:0: B:5:0x001c->B:15:0x0055], SYNTHETIC] */
    public final ᛵᲁᛲᲇ ᲈᛵᲇᛶ() {
        ᛵᲁᛲᲇ r0 = new ᛵᲁᛲᲇ();
        r0.ᲁᲈᲁᛶ = this.ᲁᲈᲁᛶ;
        r0.ᛸᛳᛱᛷ = this.ᛸᛳᛱᛷ;
        ᛴᲀᛶᛷ r15 = this.ᛴᛱᛲᛵ;
        Object[] objArr = r15.ᲈᛵᲇᛶ;
        Object[] objArr2 = r15.ᲇᛲᛲᛳ;
        long[] jArr = r15.ᛶᛴᛵᲁ;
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
                            int i4 = (i << 3) + i3;
                            r0.ᛴᛱᛲᛵ.ᲁᲈᛳᛸ(objArr[i4], objArr2[i4]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return r0;
    }
}
