package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᲇᛸ implements ᛸᛳᛸᛷ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ int ᛸᛲᛵᲁ;
    public final /* synthetic */ ᛷᲈᲁᛱ ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛸᛳᛸᛷ ᲇᛸᛵᛶ;
    public final /* synthetic */ ᛸᛳᛸᛷ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲁᛷᲇᛸ(ᛸᛳᛸᛷ r1, ᛷᲈᲁᛱ r2, int i, ᛸᛳᛸᛷ r4, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = r4;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final Map ᛶᛴᛵᲁ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final ᲀᛸᲁᛱ ᛸᛲᛵᲁ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final int ᲇᛲᛲᛳ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛸᛳᛸᛷ
    public final int ᲇᛸᛵᛶ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[LOOP:0: B:11:0x002f->B:32:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[SYNTHETIC] */
    @Override // yyds.ᛸᛳᛸᛷ
    public final void ᲈᛵᲇᛶ() {
        byte b = this.ᛶᛴᛵᲁ;
        ᛸᛳᛸᛷ r2 = this.ᲇᛸᛵᛶ;
        int i = this.ᛸᛲᛵᲁ;
        ᛷᲈᲁᛱ r0 = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r0.ᛸᛳᛱᛷ = i;
                r2.ᲈᛵᲇᛶ();
                ᛵᲈᛴᛳ r1 = r0.ᛵᛷᛶ;
                ᛴᲀᛶᛷ r3 = r0.ᲇᲈᛱᛵ;
                long[] jArr = r3.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Object obj = r3.ᲈᛵᲇᛶ[i6];
                                    ᲇᛳᛲᛵ r14 = (ᲇᛳᛲᛵ) r3.ᲇᛲᛲᛳ[i6];
                                    int i7 = r1.ᛸᛳᛱᛷ(obj);
                                    if (i7 >= 0) {
                                        if (i7 >= r0.ᛸᛳᛱᛷ) {
                                            Object obj2 = ᛸᲁᲇᛱ.ᛸᛲᛵᲁ;
                                            Object[] objArr = r1.ᛴᛱᛲᛵ;
                                            Object obj3 = objArr[i7];
                                            objArr[i7] = obj2;
                                        } else {
                                            i3 = i3;
                                        }
                                    }
                                    if (r0.ᲁᛱᲇᛳ.ᲈᛵᲇᛶ(obj)) {
                                        r14.ᛶᛴᛵᲁ();
                                    }
                                    r3.ᛷᲈᛸᲀ(i6);
                                } else {
                                    i3 = i3;
                                }
                                j >>= i3;
                                i5++;
                                i3 = i3;
                            }
                            if (i4 == i3) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                r0.ᛸᛲᛵᲁ(r0.ᲁᲈᲁᛶ);
                break;
            default:
                r0.ᲁᲈᲁᛶ = i;
                r2.ᲈᛵᲇᛶ();
                if (r0.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ == null) {
                    r0.ᛸᛲᛵᲁ(r0.ᲁᲈᲁᛶ);
                }
                break;
        }
    }
}
