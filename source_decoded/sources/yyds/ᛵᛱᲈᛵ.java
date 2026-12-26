package yyds;

import android.graphics.Bitmap;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲈᛵ {
    public boolean ᛲᛲᛸᲈ;
    public ᲁᲀᛲᛱ ᛶᛲᲁᲀ;
    public final BufferedOutputStream ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public boolean ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public byte[] ᲁᲈᛳᛸ;
    public int ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;
    public boolean ᛴᛱᛲᛵ = true;
    public byte ᲁᲈᲁᛶ = 10;
    public int ᛸᛳᛱᛷ = -1;

    public static void ᲈᛵᲇᛶ(ᛵᛱᲈᛵ r35, List list) {
        int i;
        int[] iArr;
        int i2;
        int[][] iArr2;
        int[] iArr3;
        char c;
        int i3;
        int[] iArr4;
        int[] iArr5;
        if (list.isEmpty()) {
            return;
        }
        int iMin = Math.min(list.size(), Integer.MAX_VALUE);
        int i4 = 1;
        int size = iMin >= list.size() ? 1 : list.size() / iMin;
        ArrayList arrayList = new ArrayList();
        int size2 = list.size() - 1;
        if (size <= 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("Step must be positive, was: "), size, '.'));
            return;
        }
        int i5 = 0;
        int i6 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(0, size2, size);
        int i7 = 255;
        if (i6 >= 0) {
            int i8 = 0;
            while (true) {
                Bitmap bitmap = (Bitmap) list.get(i8);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i9 = width * height;
                int[] iArr6 = new int[i9];
                bitmap.getPixels(iArr6, 0, width, 0, 0, width, height);
                int iMax = Math.max(1, i9 / 10000);
                int i10 = i9 - 1;
                if (iMax <= 0) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("Step must be positive, was: "), iMax, '.'));
                    return;
                }
                int i11 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(i5, i10, iMax);
                if (i11 >= 0) {
                    int i12 = i5;
                    while (true) {
                        int i13 = iArr6[i12];
                        i = i5;
                        if (!r35.ᲀᛵᛵᲁ || ((i13 >>> 24) & 255) >= 128) {
                            arrayList.add(Integer.valueOf(i13));
                        }
                        if (i12 == i11) {
                            break;
                        }
                        i12 += iMax;
                        i5 = i;
                    }
                } else {
                    i = i5;
                }
                if (i8 == i6) {
                    break;
                }
                i8 += size;
                i5 = i;
            }
        } else {
            i = 0;
        }
        if (r35.ᲀᛵᛵᲁ && arrayList.isEmpty()) {
            Iterator it = list.iterator();
            loop2: while (it.hasNext()) {
                Bitmap bitmap2 = (Bitmap) it.next();
                int width2 = bitmap2.getWidth();
                int[] iArr7 = new int[width2];
                int height2 = bitmap2.getHeight();
                int i14 = i;
                while (i14 < height2) {
                    int[] iArr8 = iArr7;
                    int i15 = i14;
                    bitmap2.getPixels(iArr8, 0, bitmap2.getWidth(), 0, i15, bitmap2.getWidth(), 1);
                    for (int i16 = i; i16 < width2; i16++) {
                        int i17 = iArr8[i16];
                        if (((i17 >>> 24) & 255) >= 128) {
                            arrayList.add(Integer.valueOf(i17));
                            if (arrayList.size() >= 10000) {
                                break loop2;
                            }
                        }
                    }
                    i14 = i15 + 1;
                    iArr7 = iArr8;
                }
            }
        }
        if (arrayList.isEmpty()) {
            r35.ᲁᲈᛳᛸ = new byte[768];
            r35.ᛶᛲᲁᲀ = null;
            r35.ᲁᛱᲇᛳ = true;
            return;
        }
        int size3 = arrayList.size() * 3;
        byte[] bArr = new byte[size3];
        int size4 = arrayList.size();
        for (int i18 = i; i18 < size4; i18++) {
            int iIntValue = ((Number) arrayList.get(i18)).intValue();
            int i19 = i18 * 3;
            bArr[i19] = (byte) (iIntValue & 255);
            bArr[i19 + 1] = (byte) ((iIntValue >> 8) & 255);
            bArr[i19 + 2] = (byte) ((iIntValue >> 16) & 255);
        }
        ᲁᲀᛲᛱ r1 = new ᲁᲀᛲᛱ(bArr, size3, r35.ᲁᲈᲁᛶ, (byte) 1);
        int i20 = r1.ᲈᛵᲇᛶ;
        int i21 = 1509;
        if (i20 < 1509) {
            r1.ᲇᛲᛲᛳ = (byte) 1;
        }
        byte b = r1.ᲇᛲᛲᛳ;
        r1.ᛸᛲᛵᲁ = ((b - 1) / 3) + 30;
        int i22 = i20 / (b * 3);
        int i23 = i22 / 100;
        int i24 = i;
        while (true) {
            iArr = r1.ᛸᛳᛱᛷ;
            i2 = 32;
            if (i24 >= 32) {
                break;
            }
            iArr[i24] = (((1024 - (i24 * i24)) << 8) / 1024) << 10;
            i24++;
        }
        if (i20 < 1509) {
            i21 = 3;
        } else if (i20 % 499 != 0) {
            i21 = 1497;
        } else if (i20 % 491 != 0) {
            i21 = 1473;
        } else if (i20 % 487 != 0) {
            i21 = 1461;
        }
        int i25 = 2048;
        int i26 = 1024;
        int i27 = i;
        int i28 = i27;
        while (true) {
            int i29 = 256;
            iArr2 = r1.ᲇᛸᛵᛶ;
            int i30 = i4;
            if (i27 >= i22) {
                break;
            }
            byte[] bArr2 = r1.ᛶᛴᛵᲁ;
            int i31 = (bArr2[i28] & i7) << 4;
            int i32 = (bArr2[i28 + 1] & i7) << 4;
            int i33 = (bArr2[i28 + 2] & i7) << 4;
            int i34 = i;
            int i35 = -1;
            int i36 = -1;
            int i37 = Integer.MAX_VALUE;
            int i38 = Integer.MAX_VALUE;
            while (true) {
                iArr4 = r1.ᲁᲈᲁᛶ;
                iArr5 = r1.ᛲᛲᛸᲈ;
                if (i34 >= i29) {
                    break;
                }
                int[] iArr9 = iArr2[i34];
                int i39 = iArr9[i] - i31;
                if (i39 < 0) {
                    i39 = -i39;
                }
                int i40 = iArr9[i30] - i32;
                if (i40 < 0) {
                    i40 = -i40;
                }
                int i41 = i39 + i40;
                int i42 = iArr9[2] - i33;
                if (i42 < 0) {
                    i42 = -i42;
                }
                int i43 = i41 + i42;
                int i44 = i37;
                if (i43 < i44) {
                    i37 = i43;
                    i35 = i34;
                } else {
                    i37 = i44;
                }
                int i45 = i43 - (iArr5[i34] >> 12);
                int i46 = i38;
                if (i45 < i46) {
                    i38 = i45;
                    i36 = i34;
                } else {
                    i38 = i46;
                }
                int i47 = iArr4[i34];
                int i48 = i47 >> 10;
                iArr4[i34] = i47 - i48;
                iArr5[i34] = iArr5[i34] + (i48 << 10);
                i34++;
                i29 = 256;
            }
            iArr4[i35] = iArr4[i35] + 64;
            iArr5[i35] = iArr5[i35] - 65536;
            int[] iArr10 = iArr2[i36];
            int i49 = iArr10[i];
            iArr10[i] = i49 - (((i49 - i31) * i26) / 1024);
            int i50 = iArr10[i30];
            iArr10[i30] = i50 - (((i50 - i32) * i26) / 1024);
            int i51 = iArr10[2];
            iArr10[2] = i51 - (((i51 - i33) * i26) / 1024);
            if (i2 != 0) {
                int i52 = i36 - i2;
                if (i52 < -1) {
                    i52 = -1;
                }
                int i53 = i36 + i2;
                if (i53 > 256) {
                    i53 = 256;
                }
                int i54 = i36 + 1;
                int i55 = i36 - 1;
                int i56 = i30;
                while (true) {
                    if (i54 >= i53 && i55 <= i52) {
                        break;
                    }
                    i56++;
                    int i57 = iArr[i56];
                    if (i54 < i53) {
                        int i58 = i54 + 1;
                        int[] iArr11 = iArr2[i54];
                        try {
                            int i59 = iArr11[i];
                            iArr11[i] = i59 - (((i59 - i31) * i57) / 262144);
                            int i60 = iArr11[i30];
                            iArr11[i30] = i60 - (((i60 - i32) * i57) / 262144);
                            int i61 = iArr11[2];
                            iArr11[2] = i61 - (((i61 - i33) * i57) / 262144);
                        } catch (Exception unused) {
                        }
                        i54 = i58;
                    }
                    if (i55 > i52) {
                        int i62 = i55 - 1;
                        int[] iArr12 = iArr2[i55];
                        try {
                            int i63 = iArr12[i];
                            iArr12[i] = i63 - (((i63 - i31) * i57) / 262144);
                            int i64 = iArr12[i30];
                            iArr12[i30] = i64 - (((i64 - i32) * i57) / 262144);
                            int i65 = iArr12[2];
                            iArr12[2] = i65 - (((i65 - i33) * i57) / 262144);
                        } catch (Exception unused2) {
                        }
                        i55 = i62;
                    }
                }
            }
            int i66 = i28 + i21;
            if (i66 >= i20) {
                i66 -= i20;
            }
            i28 = i66;
            i27++;
            if (i23 == 0) {
                i23 = i30;
            }
            if (i27 % i23 == 0) {
                i26 -= i26 / r1.ᛸᛲᛵᲁ;
                i25 -= i25 / 30;
                int i67 = i25 >> 6;
                i2 = i67 <= i30 ? i : i67;
                int i68 = i2 * i2;
                for (int i69 = i; i69 < i2; i69++) {
                    iArr[i69] = (((i68 - (i69 * i69)) << 8) / i68) * i26;
                }
            }
            i4 = 1;
            i7 = 255;
        }
        int i70 = 4;
        int i71 = i;
        for (int i72 = 256; i71 < i72; i72 = 256) {
            int[] iArr13 = iArr2[i71];
            iArr13[i] = iArr13[i] >> 4;
            iArr13[1] = iArr13[1] >> 4;
            iArr13[2] = iArr13[2] >> 4;
            iArr13[3] = i71;
            i71++;
        }
        int i73 = i;
        int i74 = i73;
        int i75 = i74;
        while (true) {
            iArr3 = r1.ᛴᛱᛲᛵ;
            int i76 = 256;
            if (i73 >= 256) {
                break;
            }
            int[] iArr14 = iArr2[i73];
            char c2 = 1;
            int i77 = iArr14[1];
            int i78 = i73 + 1;
            int i79 = i73;
            int i80 = i78;
            while (i80 < i76) {
                int i81 = iArr2[i80][c2];
                if (i81 < i77) {
                    i79 = i80;
                    i77 = i81;
                }
                i80++;
                i76 = 256;
                c2 = 1;
            }
            int[] iArr15 = iArr2[i79];
            if (i73 != i79) {
                i3 = i70;
                for (int i82 = i; i82 < i3; i82++) {
                    int i83 = iArr15[i82];
                    iArr15[i82] = iArr14[i82];
                    iArr14[i82] = i83;
                }
            } else {
                i3 = i70;
            }
            if (i77 != i74) {
                iArr3[i74] = (i75 + i73) >> 1;
                while (true) {
                    i74++;
                    if (i74 >= i77) {
                        break;
                    } else {
                        iArr3[i74] = i73;
                    }
                }
                i75 = i73;
                i74 = i77;
            }
            i73 = i78;
            i70 = i3;
        }
        int i84 = 255;
        iArr3[i74] = (i75 + 255) >> 1;
        int i85 = i74 + 1;
        while (i85 < 256) {
            iArr3[i85] = i84;
            i85++;
            i84 = 255;
        }
        byte[] bArr3 = new byte[768];
        int[] iArr16 = new int[256];
        for (int i86 = i; i86 < 256; i86++) {
            iArr16[iArr2[i86][3]] = i86;
        }
        int i87 = i;
        int i88 = i87;
        for (int i89 = 256; i87 < i89; i89 = 256) {
            int[] iArr17 = iArr2[iArr16[i87]];
            bArr3[i88] = (byte) iArr17[i];
            int i90 = i88 + 2;
            bArr3[i88 + 1] = (byte) iArr17[1];
            i88 += 3;
            bArr3[i90] = (byte) iArr17[2];
            i87++;
        }
        char c3 = 767;
        int i91 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(i, 767, 3);
        if (i91 >= 0) {
            int i92 = 0;
            while (true) {
                byte b2 = bArr3[i92];
                int i93 = i92 + 2;
                bArr3[i92] = bArr3[i93];
                bArr3[i93] = b2;
                if (i92 == i91) {
                    break;
                } else {
                    i92 += 3;
                }
            }
        }
        if (r35.ᲀᛵᛵᲁ) {
            int i94 = bArr3[765] & 255;
            int i95 = bArr3[766] & 255;
            int i96 = bArr3[767] & 255;
            int i97 = Integer.MAX_VALUE;
            int i98 = 0;
            int i99 = 0;
            while (i98 < 256) {
                if (i98 != 255) {
                    int i100 = i98 * 3;
                    int i101 = (bArr3[i100] & 255) - i94;
                    c = c3;
                    int i102 = (bArr3[i100 + 1] & 255) - i95;
                    int i103 = (bArr3[i100 + 2] & 255) - i96;
                    int i104 = (i103 * i103) + (i102 * i102) + (i101 * i101);
                    if (i104 < i97) {
                        i99 = i98;
                        i97 = i104;
                    }
                } else {
                    c = c3;
                }
                i98++;
                c3 = c;
            }
            r35.ᛷᲈᛸᲀ = i99;
            bArr3[765] = 0;
            bArr3[766] = 0;
            bArr3[c3] = 0;
        }
        r35.ᲁᲈᛳᛸ = bArr3;
        r35.ᛶᛲᲁᲀ = r1;
        r35.ᲁᛱᲇᛳ = true;
    }

    public final void ᛸᛲᛵᲁ(byte[] bArr) throws IOException {
        int i;
        int[] iArr;
        int i2;
        ᛷᲁᲀᲈ r0 = new ᛷᲁᲀᲈ(bArr, (byte) 1);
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 2511. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final byte[] ᲇᛲᛲᛳ(android.graphics.Bitmap r23) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛵᛱᲈᛵ.ᲇᛲᛲᛳ(android.graphics.Bitmap):byte[]");
    }

    public final void ᲇᛸᛵᛶ(int i) throws IOException {
        BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
        bufferedOutputStream.write(i & 255);
        bufferedOutputStream.write((i >> 8) & 255);
    }

    public ᛵᛱᲈᛵ(BufferedOutputStream bufferedOutputStream) {
        this.ᛶᛴᛵᲁ = bufferedOutputStream;
    }

    public final boolean ᛶᛴᛵᲁ(Bitmap bitmap) {
        int i;
        if (this.ᲇᛸᛵᛶ) {
            try {
                if (!this.ᛲᛲᛸᲈ) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width < 1) {
                        width = 320;
                    }
                    this.ᲈᛵᲇᛶ = width;
                    if (height < 1) {
                        height = 240;
                    }
                    this.ᲇᛲᛲᛳ = height;
                    this.ᛲᛲᛸᲈ = true;
                }
                if (!this.ᲁᛱᲇᛳ) {
                    ᲈᛵᲇᛶ(this, Collections.singletonList(bitmap));
                }
                byte[] bArr = ᲇᛲᛲᛳ(bitmap);
                boolean z = this.ᛴᛱᛲᛵ;
                int i2 = 255;
                BufferedOutputStream bufferedOutputStream = this.ᛶᛴᛵᲁ;
                if (z) {
                    ᲇᛸᛵᛶ(this.ᲈᛵᲇᛶ);
                    ᲇᛸᛵᛶ(this.ᲇᛲᛲᛳ);
                    bufferedOutputStream.write(247);
                    if (this.ᲀᛵᛵᲁ) {
                        i = 255;
                    } else {
                        i = 0;
                    }
                    bufferedOutputStream.write(i);
                    bufferedOutputStream.write(0);
                    byte[] bArr2 = this.ᲁᲈᛳᛸ;
                    if (bArr2 != null) {
                        bufferedOutputStream.write(bArr2, 0, bArr2.length);
                        int length = 768 - bArr2.length;
                        for (int i3 = 0; i3 < length; i3++) {
                            bufferedOutputStream.write(0);
                        }
                    }
                    bufferedOutputStream.write(33);
                    bufferedOutputStream.write(255);
                    bufferedOutputStream.write(11);
                    bufferedOutputStream.write("NETSCAPE2.0".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
                    bufferedOutputStream.write(3);
                    bufferedOutputStream.write(1);
                    ᲇᛸᛵᛶ(0);
                    bufferedOutputStream.write(0);
                }
                bufferedOutputStream.write(33);
                bufferedOutputStream.write(249);
                bufferedOutputStream.write(4);
                int i4 = this.ᛸᛳᛱᛷ;
                int i5 = 2;
                if (i4 < 0) {
                    if (this.ᲀᛵᛵᲁ) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                }
                bufferedOutputStream.write((i4 << 2) | (this.ᲀᛵᛵᲁ ? 1 : 0));
                int i6 = this.ᛸᛲᛵᲁ / 10;
                if (i6 >= 2) {
                    i5 = i6;
                }
                ᲇᛸᛵᛶ(i5);
                if (!this.ᲀᛵᛵᲁ) {
                    i2 = 0;
                }
                bufferedOutputStream.write(i2);
                bufferedOutputStream.write(0);
                bufferedOutputStream.write(44);
                ᲇᛸᛵᛶ(0);
                ᲇᛸᛵᛶ(0);
                ᲇᛸᛵᛶ(this.ᲈᛵᲇᛶ);
                ᲇᛸᛵᛶ(this.ᲇᛲᛲᛳ);
                bufferedOutputStream.write(0);
                ᛸᛲᛵᲁ(bArr);
                this.ᛴᛱᛲᛵ = false;
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Encoder not started. Call start() first.");
        return false;
    }
}
