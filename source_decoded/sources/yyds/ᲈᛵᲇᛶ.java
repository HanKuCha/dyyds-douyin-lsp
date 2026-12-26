package yyds;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛵᲇᛶ {
    public static final byte[] ᛶᛴᛵᲁ = "0123456789abcdef".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
    public static final long[] ᲈᛵᲇᛶ = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    public static final String ᛶᛴᛵᲁ(long j, ᲀᛷᛴᛴ r8) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (r8.ᲇᛲᛲᛳ(j2) == 13) {
                String str = r8.ᛵᛷᛶ(j2, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                r8.ᛸᛴᲈᛳ(2L);
                return str;
            }
        }
        String str2 = r8.ᛵᛷᛶ(j, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        r8.ᛸᛴᲈᛳ(1L);
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[LOOP:0: B:7:0x0018->B:46:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0091 A[SYNTHETIC] */
    public static final int ᲈᛵᲇᛶ(ᲀᛷᛴᛴ r16, ᛶᲈᛳ r17, boolean z) {
        int i;
        int i2;
        int i3;
        ᛶᛳᲁ r7;
        int i4;
        ᛶᛳᲁ r0 = r16.ᛴᛱᛲᛵ;
        if (r0 == null) {
            return !z ? -1 : -2;
        }
        byte[] bArr = r0.ᛶᛴᛵᲁ;
        int i5 = r0.ᲈᛵᲇᛶ;
        int i6 = r0.ᲇᛲᛲᛳ;
        int[] iArr = r17.ᛲᛲᛸᲈ;
        ᛶᛳᲁ r8 = r0;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (r8 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            r8 = r8.ᛴᛱᛲᛵ;
                            int i16 = r8.ᲈᛵᲇᛶ;
                            byte[] bArr2 = r8.ᛶᛴᛵᲁ;
                            i2 = r8.ᲇᛲᛲᛳ;
                            if (r8 == r0) {
                                i3 = i16;
                                bArr = bArr2;
                                r8 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        ᛶᛳᲁ r2 = r8.ᛴᛱᛲᛵ;
                        i3 = r2.ᲈᛵᲇᛶ;
                        byte[] bArr3 = r2.ᛶᛴᛵᲁ;
                        i4 = r2.ᲇᛲᛲᛳ;
                        if (r2 != r0) {
                            r7 = r2;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            r7 = null;
                        }
                    } else {
                        r7 = r8;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        r8 = r7;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    r8 = r7;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
