package yyds;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛶᲇ extends ᲈᲇᛱᲈ {
    public final transient int[] ᛷᲈᛸᲀ;
    public final transient byte[][] ᲀᛵᛵᲁ;

    public ᛵᛱᛶᲇ(byte[][] bArr, int[] iArr) {
        super(ᲈᲇᛱᲈ.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ);
        this.ᲀᛵᛵᲁ = bArr;
        this.ᛷᲈᛸᲀ = iArr;
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲈᲇᛱᲈ)) {
            return false;
        }
        ᲈᲇᛱᲈ r3 = (ᲈᲇᛱᲈ) obj;
        return r3.ᲈᛵᲇᛶ() == ᲈᛵᲇᛶ() && ᛲᛲᛸᲈ(r3, ᲈᛵᲇᛶ());
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final int hashCode() {
        int i = this.ᛲᛲᛸᲈ;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.ᲀᛵᛵᲁ;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.ᛷᲈᛸᲀ;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.ᛲᛲᛸᲈ = i3;
        return i3;
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final String toString() {
        return new ᲈᲇᛱᲈ(ᛶᛲᲁᲀ()).toString();
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final boolean ᛲᛲᛸᲈ(ᲈᲇᛱᲈ r10, int i) {
        if (ᲈᛵᲇᛶ() - i >= 0) {
            int i2 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, 0);
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                int[] iArr = this.ᛷᲈᛸᲀ;
                int i5 = i2 == 0 ? 0 : iArr[i2 - 1];
                int i6 = iArr[i2] - i5;
                byte[][] bArr = this.ᲀᛵᛵᲁ;
                int i7 = iArr[bArr.length + i2];
                int iMin = Math.min(i, i6 + i5) - i3;
                if (r10.ᛴᛱᛲᛵ(i4, (i3 - i5) + i7, iMin, bArr[i2])) {
                    i4 += iMin;
                    i3 += iMin;
                    i2++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final boolean ᛴᛱᛲᛵ(int i, int i2, int i3, byte[] bArr) {
        if (i >= 0 && i <= ᲈᛵᲇᛶ() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int i5 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, i);
            while (i < i4) {
                int[] iArr = this.ᛷᲈᛸᲀ;
                int i6 = i5 == 0 ? 0 : iArr[i5 - 1];
                int i7 = iArr[i5] - i6;
                byte[][] bArr2 = this.ᲀᛵᛵᲁ;
                int i8 = iArr[bArr2.length + i5];
                int iMin = Math.min(i4, i7 + i6) - i;
                int i9 = (i - i6) + i8;
                byte[] bArr3 = bArr2[i5];
                for (int i10 = 0; i10 < iMin; i10++) {
                    if (bArr3[i10 + i9] == bArr[i10 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                i5++;
            }
            return true;
        }
        return false;
    }

    public final byte[] ᛶᛲᲁᲀ() {
        byte[] bArr = new byte[ᲈᛵᲇᛶ()];
        byte[][] bArr2 = this.ᲀᛵᛵᲁ;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.ᛷᲈᛸᲀ;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            ᲁᲇᲁᲈ.ᲇᛱᲈᛵ(bArr2[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final String ᛶᛴᛵᲁ() {
        return new ᲈᲇᛱᲈ(ᛶᛲᲁᲀ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final byte[] ᛸᛲᛵᲁ() {
        return ᛶᛲᲁᲀ();
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final ᲈᲇᛱᲈ ᛸᛳᛱᛷ(int i, int i2) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("beginIndex=", i, " < 0"));
            return null;
        }
        if (i2 > ᲈᛵᲇᛶ()) {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("endIndex=", i2, " > length(");
            sb.append(ᲈᛵᲇᛶ());
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == ᲈᛵᲇᛶ()) {
            return this;
        }
        if (i == i2) {
            return ᲈᲇᛱᲈ.ᛸᛳᛱᛷ;
        }
        int i4 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, i);
        int i5 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, i2 - 1);
        byte[][] bArr = this.ᲀᛵᛵᲁ;
        byte[][] bArr2 = (byte[][]) ᲁᲇᲁᲈ.ᛸᛲᲁᲀ(bArr, i4, i5 + 1);
        int[] iArr = new int[bArr2.length << 1];
        int[] iArr2 = this.ᛷᲈᛸᲀ;
        if (i4 <= i5) {
            int i6 = i4;
            int i7 = 0;
            while (true) {
                iArr[i7] = Math.min(iArr2[i6] - i, i3);
                int i8 = i7 + 1;
                iArr[i7 + bArr2.length] = iArr2[bArr.length + i6];
                if (i6 == i5) {
                    break;
                }
                i6++;
                i7 = i8;
            }
        }
        int i9 = i4 != 0 ? iArr2[i4 - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i9) + iArr[length];
        return new ᛵᛱᛶᲇ(bArr2, iArr);
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final ᲈᲇᛱᲈ ᲀᛵᛵᲁ() {
        return new ᲈᲇᛱᲈ(ᛶᛲᲁᲀ()).ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final void ᲁᲈᛳᛸ(ᲀᛷᛴᛴ r10, int i) {
        int i2 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, 0);
        int i3 = 0;
        while (i3 < i) {
            int[] iArr = this.ᛷᲈᛸᲀ;
            int i4 = i2 == 0 ? 0 : iArr[i2 - 1];
            int i5 = iArr[i2] - i4;
            byte[][] bArr = this.ᲀᛵᛵᲁ;
            int i6 = iArr[bArr.length + i2];
            int iMin = Math.min(i, i5 + i4) - i3;
            int i7 = (i3 - i4) + i6;
            ᛶᛳᲁ r6 = new ᛶᛳᲁ(bArr[i2], i7, i7 + iMin, true);
            ᛶᛳᲁ r3 = r10.ᛴᛱᛲᛵ;
            if (r3 == null) {
                r6.ᛲᛲᛸᲈ = r6;
                r6.ᛴᛱᛲᛵ = r6;
                r10.ᛴᛱᛲᛵ = r6;
            } else {
                r3.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r6);
            }
            i3 += iMin;
            i2++;
        }
        r10.ᛲᛲᛸᲈ += (long) i;
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final String ᲁᲈᲁᛶ(Charset charset) {
        return new String(ᛶᛲᲁᲀ(), charset);
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final String ᲇᛲᛲᛳ() {
        byte[] bArr = ᛶᛲᲁᲀ();
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = ᲀᛵᛴᛶ.ᛸᛲᛵᲁ;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final byte ᲇᛸᛵᛶ(int i) {
        byte[][] bArr = this.ᲀᛵᛵᲁ;
        int length = bArr.length - 1;
        int[] iArr = this.ᛷᲈᛸᲀ;
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(iArr[length], i, 1L);
        int i2 = ᛷᛵᛷᛳ.ᛸᛴᲈᛳ(this, i);
        return bArr[i2][(i - (i2 == 0 ? 0 : iArr[i2 - 1])) + iArr[bArr.length + i2]];
    }

    @Override // yyds.ᲈᲇᛱᲈ
    public final int ᲈᛵᲇᛶ() {
        return this.ᛷᲈᛸᲀ[this.ᲀᛵᛵᲁ.length - 1];
    }
}
