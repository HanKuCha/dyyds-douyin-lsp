package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲁᛱ {
    public static final ᲇᲈᲁᛱ ᲁᛱᲇᛳ = new ᲇᲈᲁᛱ();
    public short ᛲᛲᛸᲈ;
    public short ᛴᛱᛲᛵ;
    public ᲇᲈᲁᛱ ᛶᛲᲁᲀ;
    public short ᛶᛴᛵᲁ;
    public ᲇᲈᲁᛱ ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public short ᛸᛳᛱᛷ;
    public ᛷᛵᛷ ᲀᛵᛵᲁ;
    public ᛲᛸᛱᲇ ᲁᲈᛳᛸ;
    public short ᲁᲈᲁᛶ;
    public int[] ᲇᛲᛲᛳ;
    public int[] ᲇᛸᛵᛶ;
    public short ᲈᛵᲇᛶ;

    public final String toString() {
        return ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(System.identityHashCode(this), "L");
    }

    public final void ᛶᛴᛵᲁ(int i, int i2, int i3) {
        int[] iArr = this.ᲇᛸᛵᛶ;
        if (iArr == null) {
            iArr = new int[6];
            this.ᲇᛸᛵᛶ = iArr;
        }
        int i4 = iArr[0];
        int i5 = i4 + 2;
        if (i5 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.ᲇᛸᛵᛶ = iArr2;
            iArr = iArr2;
        }
        iArr[i4 + 1] = i;
        iArr[i5] = i2 | i3;
        iArr[0] = i5;
    }

    public final void ᛸᛲᛵᲁ(ᛵᛴᲈᛲ r3, int i, boolean z) {
        if ((this.ᛶᛴᛵᲁ & 4) != 0) {
            int i2 = this.ᛸᛲᛵᲁ - i;
            if (z) {
                r3.ᛸᛳᛱᛷ(i2);
                return;
            } else {
                r3.ᲀᛵᛵᲁ(i2);
                return;
            }
        }
        int i3 = r3.ᲇᛲᛲᛳ;
        if (z) {
            ᛶᛴᛵᲁ(i, 536870912, i3);
            r3.ᛸᛳᛱᛷ(-1);
        } else {
            ᛶᛴᛵᲁ(i, 268435456, i3);
            r3.ᲀᛵᛵᲁ(-1);
        }
    }

    public final ᲇᲈᲁᛱ ᲇᛲᛲᛳ(ᲇᲈᲁᛱ r4) {
        for (ᛲᛸᛱᲇ r0 = this.ᲁᲈᛳᛸ; r0 != null; r0 = (ᛲᛸᛱᲇ) r0.ᛸᛲᛵᲁ) {
            if ((this.ᛶᛴᛵᲁ & 16) == 0 || r0 != ((ᛲᛸᛱᲇ) this.ᲁᲈᛳᛸ.ᛸᛲᛵᲁ)) {
                ᲇᲈᲁᛱ r1 = (ᲇᲈᲁᛱ) r0.ᲇᛲᛲᛳ;
                if (r1.ᛶᛲᲁᲀ == null) {
                    r1.ᛶᛲᲁᲀ = r4;
                    r4 = r1;
                }
            }
        }
        return r4;
    }

    public final boolean ᲇᛸᛵᛶ(byte[] bArr, ᛵᛴᲈᛲ r9, int i) {
        this.ᛶᛴᛵᲁ = (short) (this.ᛶᛴᛵᲁ | 4);
        this.ᛸᛲᛵᲁ = i;
        int[] iArr = this.ᲇᛸᛵᛶ;
        boolean z = false;
        if (iArr == null) {
            return false;
        }
        for (int i2 = iArr[0]; i2 > 0; i2 -= 2) {
            int[] iArr2 = this.ᲇᛸᛵᛶ;
            int i3 = iArr2[i2 - 1];
            int i4 = iArr2[i2];
            int i5 = i - i3;
            int i6 = 268435455 & i4;
            int i7 = i4 & (-268435456);
            if (i7 == 268435456) {
                if (i5 < -32768 || i5 > 32767) {
                    int i8 = bArr[i3] & 255;
                    if (i8 < 198) {
                        bArr[i3] = (byte) (i8 + 49);
                    } else {
                        bArr[i3] = (byte) (i8 + 20);
                    }
                    z = true;
                }
                bArr[i6] = (byte) (i5 >>> 8);
                bArr[i6 + 1] = (byte) i5;
            } else if (i7 == 536870912) {
                bArr[i6] = (byte) (i5 >>> 24);
                bArr[i6 + 1] = (byte) (i5 >>> 16);
                bArr[i6 + 2] = (byte) (i5 >>> 8);
                bArr[i6 + 3] = (byte) i5;
            } else {
                byte[] bArr2 = r9.ᲈᛵᲇᛶ;
                bArr2[i6] = (byte) (i >>> 8);
                bArr2[i6 + 1] = (byte) i;
            }
        }
        return z;
    }

    public final ᲇᲈᲁᛱ ᲈᛵᲇᛶ() {
        ᛷᛵᛷ r0 = this.ᲀᛵᛵᲁ;
        return r0 == null ? this : r0.ᛶᛴᛵᲁ;
    }
}
