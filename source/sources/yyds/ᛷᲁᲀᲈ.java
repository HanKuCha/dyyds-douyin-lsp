package yyds;

import java.io.BufferedOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᲀᲈ {
    public final int[] ᛲᛲᛸᲈ;
    public final int[] ᛲᛴᲁᛷ;
    public final int[] ᛴᛱᛲᛵ;
    public final byte[] ᛵᛷᛶ;
    public int ᛶᛲᲁᲀ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲇᲈᛱᛵ;
    public final int[] ᲈᛵᲇᛶ;

    public ᛷᲁᲀᲈ(byte[] bArr, byte b) {
        this.ᛶᛴᛵᲁ = b;
        int i = 0;
        switch (b) {
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414938865700864L);
                int length = bArr.length;
                int[] iArr = new int[length];
                while (i < length) {
                    iArr[i] = bArr[i] & 255;
                    i++;
                }
                this.ᲈᛵᲇᛶ = iArr;
                this.ᲇᛲᛲᛳ = 8;
                this.ᛴᛱᛲᛵ = new int[5003];
                this.ᛲᛲᛸᲈ = new int[5003];
                this.ᛲᛴᲁᛷ = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
                this.ᛵᛷᛶ = new byte[256];
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410278826184704L);
                int length2 = bArr.length;
                int[] iArr2 = new int[length2];
                while (i < length2) {
                    iArr2[i] = bArr[i] & 255;
                    i++;
                }
                this.ᲈᛵᲇᛶ = iArr2;
                this.ᲇᛲᛲᛳ = 8;
                this.ᛴᛱᛲᛵ = new int[5003];
                this.ᛲᛲᛸᲈ = new int[5003];
                this.ᛲᛴᲁᛷ = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
                this.ᛵᛷᛶ = new byte[256];
                break;
        }
    }

    public final void ᛶᛴᛵᲁ(int i, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        int[] iArr = this.ᛲᛴᲁᛷ;
        byte[] bArr = this.ᛵᛷᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int i2 = this.ᛶᛲᲁᲀ;
                int i3 = this.ᲁᛱᲇᛳ;
                int i4 = i2 & iArr[i3];
                this.ᛶᛲᲁᲀ = i4;
                this.ᛶᛲᲁᲀ = i3 > 0 ? i4 | (i << i3) : i;
                this.ᲁᛱᲇᛳ = i3 + this.ᛸᛲᛵᲁ;
                while (this.ᲁᛱᲇᛳ >= 8) {
                    byte b2 = (byte) (this.ᛶᛲᲁᲀ & 255);
                    int i5 = this.ᲇᲈᛱᛵ;
                    int i6 = i5 + 1;
                    this.ᲇᲈᛱᛵ = i6;
                    bArr[i5] = b2;
                    if (i6 >= 254 && i6 > 0) {
                        bufferedOutputStream.write(i6);
                        bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                        this.ᲇᲈᛱᛵ = 0;
                    }
                    this.ᛶᛲᲁᲀ >>= 8;
                    this.ᲁᛱᲇᛳ -= 8;
                }
                if (this.ᲁᲈᲁᛶ > this.ᲇᛸᛵᛶ || this.ᛸᛳᛱᛷ) {
                    if (this.ᛸᛳᛱᛷ) {
                        int i7 = this.ᲀᛵᛵᲁ;
                        this.ᛸᛲᛵᲁ = i7;
                        this.ᲇᛸᛵᛶ = (1 << i7) - 1;
                        this.ᛸᛳᛱᛷ = false;
                    } else {
                        int i8 = this.ᛸᛲᛵᲁ + 1;
                        this.ᛸᛲᛵᲁ = i8;
                        this.ᲇᛸᛵᛶ = i8 != 12 ? (1 << i8) - 1 : 4096;
                    }
                }
                if (i == this.ᲁᲈᛳᛸ) {
                    while (this.ᲁᛱᲇᛳ > 0) {
                        byte b3 = (byte) (this.ᛶᛲᲁᲀ & 255);
                        int i9 = this.ᲇᲈᛱᛵ;
                        int i10 = i9 + 1;
                        this.ᲇᲈᛱᛵ = i10;
                        bArr[i9] = b3;
                        if (i10 >= 254 && i10 > 0) {
                            bufferedOutputStream.write(i10);
                            bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                            this.ᲇᲈᛱᛵ = 0;
                        }
                        this.ᛶᛲᲁᲀ >>= 8;
                        this.ᲁᛱᲇᛳ -= 8;
                    }
                    int i11 = this.ᲇᲈᛱᛵ;
                    if (i11 > 0) {
                        bufferedOutputStream.write(i11);
                        bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                        this.ᲇᲈᛱᛵ = 0;
                    }
                }
                break;
            default:
                int i12 = this.ᛶᛲᲁᲀ;
                int i13 = this.ᲁᛱᲇᛳ;
                int i14 = i12 & iArr[i13];
                this.ᛶᛲᲁᲀ = i14;
                this.ᛶᛲᲁᲀ = i13 > 0 ? i14 | (i << i13) : i;
                this.ᲁᛱᲇᛳ = i13 + this.ᛸᛲᛵᲁ;
                while (this.ᲁᛱᲇᛳ >= 8) {
                    byte b4 = (byte) (this.ᛶᛲᲁᲀ & 255);
                    int i15 = this.ᲇᲈᛱᛵ;
                    int i16 = i15 + 1;
                    this.ᲇᲈᛱᛵ = i16;
                    bArr[i15] = b4;
                    if (i16 >= 254 && i16 > 0) {
                        bufferedOutputStream.write(i16);
                        bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                        this.ᲇᲈᛱᛵ = 0;
                    }
                    this.ᛶᛲᲁᲀ >>= 8;
                    this.ᲁᛱᲇᛳ -= 8;
                }
                if (this.ᲁᲈᲁᛶ > this.ᲇᛸᛵᛶ || this.ᛸᛳᛱᛷ) {
                    if (this.ᛸᛳᛱᛷ) {
                        int i17 = this.ᲀᛵᛵᲁ;
                        this.ᛸᛲᛵᲁ = i17;
                        this.ᲇᛸᛵᛶ = (1 << i17) - 1;
                        this.ᛸᛳᛱᛷ = false;
                    } else {
                        int i18 = this.ᛸᛲᛵᲁ + 1;
                        this.ᛸᛲᛵᲁ = i18;
                        this.ᲇᛸᛵᛶ = i18 != 12 ? (1 << i18) - 1 : 4096;
                    }
                }
                if (i == this.ᲁᲈᛳᛸ) {
                    while (this.ᲁᛱᲇᛳ > 0) {
                        byte b5 = (byte) (this.ᛶᛲᲁᲀ & 255);
                        int i19 = this.ᲇᲈᛱᛵ;
                        int i20 = i19 + 1;
                        this.ᲇᲈᛱᛵ = i20;
                        bArr[i19] = b5;
                        if (i20 >= 254 && i20 > 0) {
                            bufferedOutputStream.write(i20);
                            bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                            this.ᲇᲈᛱᛵ = 0;
                        }
                        this.ᛶᛲᲁᲀ >>= 8;
                        this.ᲁᛱᲇᛳ -= 8;
                    }
                    int i21 = this.ᲇᲈᛱᛵ;
                    if (i21 > 0) {
                        bufferedOutputStream.write(i21);
                        bufferedOutputStream.write(bArr, 0, this.ᲇᲈᛱᛵ);
                        this.ᲇᲈᛱᛵ = 0;
                    }
                }
                break;
        }
    }
}
