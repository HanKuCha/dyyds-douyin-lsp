package yyds;

import android.graphics.Bitmap;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲈᛷᲈ {
    public boolean ᛲᛲᛸᲈ;
    public ᲁᲀᛲᛱ ᛲᛴᲁᛷ;
    public boolean ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public final BufferedOutputStream ᛶᛴᛵᲁ;
    public boolean ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public byte ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public byte[] ᲁᛱᲇᛳ;
    public short ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public boolean ᲇᲈᛱᛵ;
    public int ᲈᛵᲇᛶ;

    public ᲁᲈᛷᲈ(BufferedOutputStream bufferedOutputStream) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410321775857664L);
        this.ᛶᛴᛵᲁ = bufferedOutputStream;
        this.ᛸᛲᛵᲁ = -1;
        this.ᛲᛲᛸᲈ = true;
        this.ᛸᛳᛱᛷ = (byte) 10;
        this.ᲀᛵᛵᲁ = -1;
    }

    public static void ᲈᛵᲇᛶ(ᲁᲈᛷᲈ r20, ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410338955726848L);
        if (arrayList.isEmpty()) {
            return;
        }
        int iMin = Math.min(arrayList.size(), Integer.MAX_VALUE);
        int size = iMin >= arrayList.size() ? 1 : arrayList.size() / iMin;
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size() - 1;
        if (size <= 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410369020497920L)), size, '.'));
            return;
        }
        int i = 0;
        int i2 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(0, size2, size);
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                Bitmap bitmap = (Bitmap) arrayList.get(i3);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i4 = width * height;
                int[] iArr = new int[i4];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                int iMax = Math.max(1, i4 / 10000);
                int i5 = i4 - 1;
                if (iMax <= 0) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410493574549504L)), iMax, '.'));
                    return;
                }
                int i6 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(i, i5, iMax);
                if (i6 >= 0) {
                    int i7 = i;
                    while (true) {
                        int i8 = iArr[i7];
                        int i9 = (i8 >> 24) & 255;
                        if (!r20.ᛷᲈᛸᲀ || i9 >= 128) {
                            arrayList2.add(Integer.valueOf(i8));
                        }
                        if (i7 == i6) {
                            break;
                        } else {
                            i7 += iMax;
                        }
                    }
                }
                if (i3 == i2) {
                    break;
                }
                i3 += size;
                i = 0;
            }
        }
        if (arrayList2.isEmpty()) {
            r20.ᲁᛱᲇᛳ = new byte[768];
            r20.ᛲᛴᲁᛷ = null;
            r20.ᲇᲈᛱᛵ = true;
            return;
        }
        byte[] bArr = new byte[arrayList2.size() * 3];
        int size3 = arrayList2.size();
        for (int i10 = 0; i10 < size3; i10++) {
            int iIntValue = ((Number) arrayList2.get(i10)).intValue();
            int i11 = i10 * 3;
            bArr[i11] = (byte) (iIntValue & 255);
            bArr[i11 + 1] = (byte) ((iIntValue >> 8) & 255);
            bArr[i11 + 2] = (byte) ((iIntValue >> 16) & 255);
        }
        ᲁᲀᛲᛱ r6 = new ᲁᲀᛲᛱ(bArr, arrayList2.size() * 3, r20.ᛸᛳᛱᛷ, (byte) 0);
        byte[] bArr2 = r6.ᲈᛵᲇᛶ();
        ᲇᛳᲇᛸ r2 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, 768), 3);
        int i12 = r2.ᛴᛱᛲᛵ;
        int i13 = r2.ᛲᛲᛸᲈ;
        int i14 = r2.ᲁᲈᲁᛶ;
        if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
            while (true) {
                byte b = bArr2[i12];
                int i15 = i12 + 2;
                bArr2[i12] = bArr2[i15];
                bArr2[i15] = b;
                if (i12 == i13) {
                    break;
                } else {
                    i12 += i14;
                }
            }
        }
        if (r20.ᛷᲈᛸᲀ) {
            r20.ᲁᲈᛳᛸ = (short) 255;
            int i16 = bArr2[765] & 255;
            int i17 = bArr2[766] & 255;
            int i18 = bArr2[767] & 255;
            int i19 = Integer.MAX_VALUE;
            int i20 = 0;
            for (int i21 = 0; i21 < 256; i21++) {
                if (i21 != 255) {
                    int i22 = i21 * 3;
                    int i23 = (bArr2[i22] & 255) - i16;
                    int i24 = (bArr2[i22 + 1] & 255) - i17;
                    int i25 = (bArr2[i22 + 2] & 255) - i18;
                    int i26 = (i25 * i25) + (i24 * i24) + (i23 * i23);
                    if (i26 < i19) {
                        i20 = i21;
                        i19 = i26;
                    }
                }
            }
            r20.ᛶᛲᲁᲀ = i20;
            int i27 = r20.ᲁᲈᛳᛸ * 3;
            bArr2[i27] = 0;
            bArr2[i27 + 1] = 0;
            bArr2[i27 + 2] = 0;
        }
        r20.ᲁᛱᲇᛳ = bArr2;
        r20.ᛲᛴᲁᛷ = r6;
        r20.ᲇᲈᛱᛵ = true;
    }

    public final void ᛲᛲᛸᲈ(int i) throws IOException {
        BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
        bufferedOutputStream.write(i & 255);
        bufferedOutputStream.write((i >> 8) & 255);
    }

    public final void ᛴᛱᛲᛵ(byte[] bArr) throws IOException {
        int i;
        int[] iArr;
        int i2;
        ᛷᲁᲀᲈ r0 = new ᛷᲁᲀᲈ(bArr, (byte) 0);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410308890955776L);
        BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
        int i3 = r0.ᲇᛲᛲᛳ;
        bufferedOutputStream.write(i3);
        int i4 = i3 + 1;
        r0.ᲀᛵᛵᲁ = i4;
        r0.ᛸᛳᛱᛷ = false;
        r0.ᛸᛲᛵᲁ = i4;
        r0.ᲇᛸᛵᛶ = (1 << i4) - 1;
        int i5 = 1 << i3;
        r0.ᛷᲈᛸᲀ = i5;
        r0.ᲁᲈᛳᛸ = i5 + 1;
        r0.ᲁᲈᲁᛶ = i5 + 2;
        r0.ᲇᲈᛱᛵ = 0;
        int[] iArr2 = r0.ᲈᛵᲇᛶ;
        if (iArr2.length == 0) {
            r0.ᛶᛴᛵᲁ(i5, bufferedOutputStream);
            r0.ᛶᛴᛵᲁ(r0.ᲁᲈᛳᛸ, bufferedOutputStream);
        } else {
            int i6 = iArr2[0];
            int i7 = 0;
            for (int i8 = 5003; i8 < 65536; i8 <<= 1) {
                i7++;
            }
            int i9 = 8 - i7;
            int i10 = 0;
            while (true) {
                i = -1;
                iArr = r0.ᛴᛱᛲᛵ;
                if (i10 >= 5003) {
                    break;
                }
                iArr[i10] = -1;
                i10++;
            }
            r0.ᛶᛴᛵᲁ(r0.ᛷᲈᛸᲀ, bufferedOutputStream);
            int length = iArr2.length;
            int i11 = 1;
            while (i11 < length) {
                int i12 = iArr2[i11];
                int i13 = (i12 << 12) + i6;
                int i14 = (i12 << i9) ^ i6;
                int i15 = iArr[i14];
                int[] iArr3 = r0.ᛲᛲᛸᲈ;
                if (i15 == i13) {
                    i6 = iArr3[i14];
                    i2 = i;
                } else {
                    if (i15 >= 0) {
                        int i16 = 5003 - i14;
                        if (i14 == 0) {
                            i16 = 1;
                        }
                        while (true) {
                            i14 -= i16;
                            if (i14 < 0) {
                                i14 += 5003;
                            }
                            i2 = i;
                            int i17 = iArr[i14];
                            if (i17 == i13) {
                                i6 = iArr3[i14];
                            } else if (i17 >= 0) {
                                i = i2;
                            }
                        }
                    } else {
                        i2 = i;
                    }
                    r0.ᛶᛴᛵᲁ(i6, bufferedOutputStream);
                    i6 = iArr2[i11];
                    int i18 = r0.ᲁᲈᲁᛶ;
                    if (i18 < 4096) {
                        r0.ᲁᲈᲁᛶ = i18 + 1;
                        iArr3[i14] = i18;
                        iArr[i14] = i13;
                    } else {
                        for (int i19 = 0; i19 < 5003; i19++) {
                            iArr[i19] = i2;
                        }
                        int i20 = r0.ᛷᲈᛸᲀ;
                        r0.ᲁᲈᲁᛶ = i20 + 2;
                        r0.ᛸᛳᛱᛷ = true;
                        r0.ᛶᛴᛵᲁ(i20, bufferedOutputStream);
                    }
                }
                i11++;
                i = i2;
            }
            r0.ᛶᛴᛵᲁ(i6, bufferedOutputStream);
            r0.ᛶᛴᛵᲁ(r0.ᲁᲈᛳᛸ, bufferedOutputStream);
        }
        bufferedOutputStream.write(0);
    }

    public final void ᛶᛴᛵᲁ(Bitmap bitmap) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410708322914304L);
        if (this.ᛴᛱᛲᛵ) {
            try {
                if (!this.ᲁᲈᲁᛶ) {
                    this.ᲈᛵᲇᛶ = bitmap.getWidth();
                    this.ᲇᛲᛲᛳ = bitmap.getHeight();
                    this.ᲁᲈᲁᛶ = true;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int[] iArr = new int[width * height];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                byte[] bArr = ᲇᛲᛲᛳ(iArr);
                boolean z = this.ᛲᛲᛸᲈ;
                BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
                if (z) {
                    ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ);
                    ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ);
                    bufferedOutputStream.write(247);
                    bufferedOutputStream.write(0);
                    bufferedOutputStream.write(0);
                    byte[] bArr2 = this.ᲁᛱᲇᛳ;
                    if (bArr2 != null) {
                        bufferedOutputStream.write(bArr2, 0, bArr2.length);
                        int length = 768 - bArr2.length;
                        for (int i = 0; i < length; i++) {
                            bufferedOutputStream.write(0);
                        }
                    }
                    if (this.ᛸᛲᛵᲁ >= 0) {
                        bufferedOutputStream.write(33);
                        bufferedOutputStream.write(255);
                        bufferedOutputStream.write(11);
                        byte[] bytes = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410738387685376L).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410789927292928L);
                        bufferedOutputStream.write(bytes);
                        bufferedOutputStream.write(3);
                        bufferedOutputStream.write(1);
                        ᛲᛲᛸᲈ(this.ᛸᛲᛵᲁ);
                        bufferedOutputStream.write(0);
                    }
                }
                ᲇᛸᛵᛶ();
                bufferedOutputStream.write(44);
                ᛲᛲᛸᲈ(0);
                ᛲᛲᛸᲈ(0);
                ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ);
                ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ);
                bufferedOutputStream.write(0);
                ᛴᛱᛲᛵ(bArr);
                this.ᛲᛲᛸᲈ = false;
            } catch (Exception unused) {
            }
        }
    }

    public final void ᛸᛲᛵᲁ() {
        try {
            BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
            byte[] bytes = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410618128601088L).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1410648193372160L);
            bufferedOutputStream.write(bytes);
            this.ᛴᛱᛲᛵ = true;
        } catch (Exception unused) {
            this.ᛴᛱᛲᛵ = false;
        }
    }

    public final byte[] ᲇᛲᛲᛳ(int[] iArr) {
        int length = iArr.length;
        byte[] bArr = new byte[length];
        ᲁᲀᛲᛱ r2 = this.ᛲᛴᲁᛷ;
        int i = 0;
        if (r2 != null) {
            if (!this.ᲇᲈᛱᛵ) {
                byte[] bArr2 = new byte[length];
                int i2 = length * 3;
                byte[] bArr3 = new byte[i2];
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = iArr[i3];
                    int i5 = i3 * 3;
                    bArr3[i5] = (byte) (i4 & 255);
                    bArr3[i5 + 1] = (byte) ((i4 >> 8) & 255);
                    bArr3[i5 + 2] = (byte) ((i4 >> 16) & 255);
                }
                ᲁᲀᛲᛱ r5 = new ᲁᲀᛲᛱ(bArr3, i2, this.ᛸᛳᛱᛷ, (byte) 0);
                byte[] bArr4 = r5.ᲈᛵᲇᛶ();
                ᲇᛳᲇᛸ r4 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, 768), 3);
                int i6 = r4.ᛴᛱᛲᛵ;
                int i7 = r4.ᛲᛲᛸᲈ;
                int i8 = r4.ᲁᲈᲁᛶ;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        byte b = bArr4[i6];
                        int i9 = i6 + 2;
                        bArr4[i6] = bArr4[i9];
                        bArr4[i9] = b;
                        if (i6 == i7) {
                            break;
                        }
                        i6 += i8;
                    }
                }
                this.ᲁᛱᲇᛳ = bArr4;
                while (i < length) {
                    int i10 = iArr[i];
                    bArr2[i] = (byte) r5.ᛶᛴᛵᲁ(i10 & 255, (i10 >> 8) & 255, (i10 >> 16) & 255);
                    i++;
                }
                return bArr2;
            }
            while (i < length) {
                int i11 = iArr[i];
                int i12 = (i11 >> 24) & 255;
                if (!this.ᛷᲈᛸᲀ || i12 >= 128) {
                    int i13 = r2.ᛶᛴᛵᲁ(i11 & 255, (i11 >> 8) & 255, (i11 >> 16) & 255);
                    if (this.ᛷᲈᛸᲀ && i13 == this.ᲁᲈᛳᛸ) {
                        i13 = this.ᛶᛲᲁᲀ;
                    }
                    bArr[i] = (byte) i13;
                } else {
                    bArr[i] = (byte) this.ᲁᲈᛳᛸ;
                }
                i++;
            }
        } else if (this.ᛷᲈᛸᲀ) {
            while (i < length) {
                bArr[i] = (byte) this.ᲁᲈᛳᛸ;
                i++;
            }
        }
        return bArr;
    }

    public final void ᲇᛸᛵᛶ() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
        bufferedOutputStream.write(33);
        bufferedOutputStream.write(249);
        bufferedOutputStream.write(4);
        int i = this.ᲀᛵᛵᲁ;
        if (i < 0) {
            i = this.ᛷᲈᛸᲀ ? 2 : 0;
        }
        bufferedOutputStream.write((i << 2) | (this.ᛷᲈᛸᲀ ? 1 : 0));
        int i2 = this.ᲇᛸᛵᛶ / 10;
        ᛲᛲᛸᲈ(i2 >= 2 ? i2 : 2);
        bufferedOutputStream.write(this.ᛷᲈᛸᲀ ? this.ᲁᲈᛳᛸ : (short) 0);
        bufferedOutputStream.write(0);
    }
}
