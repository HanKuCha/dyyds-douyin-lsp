package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲀᛲᛱ {
    public final int[] ᛲᛲᛸᲈ;
    public final int[] ᛴᛱᛲᛵ;
    public final byte[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public final int[] ᛸᛳᛱᛷ;
    public final int[] ᲁᲈᲁᛶ;
    public byte ᲇᛲᛲᛳ;
    public final int[][] ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲁᲀᛲᛱ(byte[] bArr, int i, int i2, byte b) {
        int i3 = 0;
        switch (b) {
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1424392088719360L);
                this.ᛶᛴᛵᲁ = bArr;
                this.ᲈᛵᲇᛶ = i;
                this.ᲇᛲᛲᛳ = i2;
                int[][] iArr = new int[256][];
                for (int i4 = 0; i4 < 256; i4++) {
                    int i5 = (i4 << 12) / 256;
                    iArr[i4] = new int[]{i5, i5, i5, 0};
                }
                this.ᲇᛸᛵᛶ = iArr;
                this.ᛴᛱᛲᛵ = new int[256];
                this.ᛲᛲᛸᲈ = new int[256];
                int[] iArr2 = new int[256];
                while (i3 < 256) {
                    iArr2[i3] = 256;
                    i3++;
                }
                this.ᲁᲈᲁᛶ = iArr2;
                this.ᛸᛳᛱᛷ = new int[32];
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1411842194280448L);
                this.ᛶᛴᛵᲁ = bArr;
                this.ᲈᛵᲇᛶ = i;
                this.ᲇᛲᛲᛳ = i2;
                int[][] iArr3 = new int[256][];
                for (int i6 = 0; i6 < 256; i6++) {
                    int i7 = (i6 << 12) / 256;
                    iArr3[i6] = new int[]{i7, i7, i7, 0};
                }
                this.ᲇᛸᛵᛶ = iArr3;
                this.ᛴᛱᛲᛵ = new int[256];
                this.ᛲᛲᛸᲈ = new int[256];
                int[] iArr4 = new int[256];
                while (i3 < 256) {
                    iArr4[i3] = 256;
                    i3++;
                }
                this.ᲁᲈᲁᛶ = iArr4;
                this.ᛸᛳᛱᛷ = new int[32];
                break;
        }
    }

    public final int ᛶᛴᛵᲁ(int i, int i2, int i3) {
        int i4 = this.ᛴᛱᛲᛵ[i2];
        int i5 = i4 - 1;
        int i6 = 1000;
        int i7 = -1;
        while (true) {
            if (i4 >= 256 && i5 < 0) {
                return i7;
            }
            int[][] iArr = this.ᲇᛸᛵᛶ;
            if (i4 < 256) {
                int[] iArr2 = iArr[i4];
                int i8 = iArr2[1] - i2;
                if (i8 >= i6) {
                    i4 = 256;
                } else {
                    i4++;
                    if (i8 < 0) {
                        i8 = -i8;
                    }
                    int i9 = iArr2[0] - i;
                    if (i9 < 0) {
                        i9 = -i9;
                    }
                    int i10 = i8 + i9;
                    if (i10 < i6) {
                        int i11 = iArr2[2] - i3;
                        if (i11 < 0) {
                            i11 = -i11;
                        }
                        int i12 = i10 + i11;
                        if (i12 < i6) {
                            i7 = iArr2[3];
                            i6 = i12;
                        }
                    }
                }
            }
            if (i5 >= 0) {
                int[] iArr3 = iArr[i5];
                int i13 = i2 - iArr3[1];
                if (i13 >= i6) {
                    i5 = -1;
                } else {
                    i5--;
                    if (i13 < 0) {
                        i13 = -i13;
                    }
                    int i14 = iArr3[0] - i;
                    if (i14 < 0) {
                        i14 = -i14;
                    }
                    int i15 = i13 + i14;
                    if (i15 < i6) {
                        int i16 = iArr3[2] - i3;
                        if (i16 < 0) {
                            i16 = -i16;
                        }
                        int i17 = i16 + i15;
                        if (i17 < i6) {
                            i7 = iArr3[3];
                            i6 = i17;
                        }
                    }
                }
            }
        }
    }

    public final byte[] ᲈᛵᲇᛶ() {
        int[] iArr;
        int i;
        int[][] iArr2;
        char c;
        int i2;
        int[] iArr3;
        int i3;
        int[] iArr4;
        int[] iArr5;
        int i4;
        int i5;
        int i6 = 1;
        int i7 = this.ᲈᛵᲇᛶ;
        int i8 = 1509;
        if (i7 < 1509) {
            this.ᲇᛲᛲᛳ = (byte) 1;
        }
        byte b = this.ᲇᛲᛲᛳ;
        char c2 = 3;
        this.ᛸᛲᛵᲁ = ((b - 1) / 3) + 30;
        int i9 = i7 / (b * 3);
        int i10 = i9 / 100;
        int i11 = 0;
        while (true) {
            iArr = this.ᛸᛳᛱᛷ;
            i = 32;
            if (i11 >= 32) {
                break;
            }
            iArr[i11] = (((1024 - (i11 * i11)) << 8) / 1024) << 10;
            i11++;
        }
        if (i7 < 1509) {
            i8 = 3;
        } else if (i7 % 499 != 0) {
            i8 = 1497;
        } else if (i7 % 491 != 0) {
            i8 = 1473;
        } else if (i7 % 487 != 0) {
            i8 = 1461;
        }
        int i12 = 2048;
        int i13 = 1024;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            iArr2 = this.ᲇᛸᛵᛶ;
            c = c2;
            i2 = 4;
            if (i14 >= i9) {
                break;
            }
            int i16 = i6;
            byte[] bArr = this.ᛶᛴᛵᲁ;
            int i17 = (bArr[i15] & 255) << 4;
            int i18 = (bArr[i15 + 1] & 255) << 4;
            int i19 = (bArr[i15 + 2] & 255) << 4;
            int i20 = i8;
            int i21 = i9;
            int i22 = 0;
            int i23 = Integer.MAX_VALUE;
            int i24 = -1;
            int i25 = -1;
            int i26 = Integer.MAX_VALUE;
            while (true) {
                iArr4 = this.ᲁᲈᲁᛶ;
                iArr5 = this.ᛲᛲᛸᲈ;
                if (i22 >= 256) {
                    break;
                }
                int[] iArr6 = iArr2[i22];
                int i27 = i22;
                int i28 = iArr6[0] - i17;
                if (i28 < 0) {
                    i28 = -i28;
                }
                int i29 = i28;
                int i30 = iArr6[i16] - i18;
                if (i30 < 0) {
                    i30 = -i30;
                }
                int i31 = i29 + i30;
                int i32 = iArr6[2] - i19;
                if (i32 < 0) {
                    i32 = -i32;
                }
                int i33 = i31 + i32;
                if (i33 < i23) {
                    i23 = i33;
                    i24 = i27;
                }
                int i34 = i33 - (iArr5[i27] >> 12);
                if (i34 < i26) {
                    i26 = i34;
                    i25 = i27;
                }
                int i35 = iArr4[i27];
                int i36 = i35 >> 10;
                iArr4[i27] = i35 - i36;
                iArr5[i27] = iArr5[i27] + (i36 << 10);
                i22 = i27 + 1;
            }
            iArr4[i24] = iArr4[i24] + 64;
            iArr5[i24] = iArr5[i24] - 65536;
            int[] iArr7 = iArr2[i25];
            int i37 = iArr7[0];
            iArr7[0] = i37 - (((i37 - i17) * i13) / 1024);
            int i38 = iArr7[i16];
            iArr7[i16] = i38 - (((i38 - i18) * i13) / 1024);
            int i39 = iArr7[2];
            iArr7[2] = i39 - (((i39 - i19) * i13) / 1024);
            if (i != 0) {
                int i40 = i25 - i;
                if (i40 < -1) {
                    i40 = -1;
                }
                int i41 = i25 + i;
                if (i41 > 256) {
                    i41 = 256;
                }
                int i42 = i25 + 1;
                int i43 = i25 - 1;
                int i44 = i16;
                while (true) {
                    int i45 = i43;
                    while (true) {
                        if (i42 >= i41 && i45 <= i40) {
                            break;
                        }
                        i4 = i44 + 1;
                        i5 = iArr[i44];
                        if (i42 < i41) {
                            int i46 = i42 + 1;
                            int[] iArr8 = iArr2[i42];
                            try {
                                int i47 = iArr8[0];
                                iArr8[0] = i47 - (((i47 - i17) * i5) / 262144);
                                int i48 = iArr8[i16];
                                iArr8[i16] = i48 - (((i48 - i18) * i5) / 262144);
                                int i49 = iArr8[2];
                                iArr8[2] = i49 - (((i49 - i19) * i5) / 262144);
                            } catch (Exception unused) {
                            }
                            i42 = i46;
                        }
                        if (i45 > i40) {
                            break;
                        }
                        i44 = i4;
                    }
                    i43 = i45 - 1;
                    int[] iArr9 = iArr2[i45];
                    try {
                        int i50 = iArr9[0];
                        iArr9[0] = i50 - (((i50 - i17) * i5) / 262144);
                        int i51 = iArr9[i16];
                        iArr9[i16] = i51 - (((i51 - i18) * i5) / 262144);
                        int i52 = iArr9[2];
                        iArr9[2] = i52 - (((i52 - i19) * i5) / 262144);
                    } catch (Exception unused2) {
                    }
                    i44 = i4;
                }
            }
            i15 += i20;
            if (i15 >= i7) {
                i15 -= i7;
            }
            i14++;
            if (i10 == 0) {
                i10 = i16;
            }
            if (i14 % i10 == 0) {
                i13 -= i13 / this.ᛸᛲᛵᲁ;
                i12 -= i12 / 30;
                int i53 = i12 >> 6;
                i = i53 <= i16 ? 0 : i53;
                int i54 = i * i;
                for (int i55 = 0; i55 < i; i55++) {
                    iArr[i55] = (((i54 - (i55 * i55)) << 8) / i54) * i13;
                }
            }
            c2 = c;
            i8 = i20;
            i9 = i21;
            i6 = 1;
        }
        for (int i56 = 0; i56 < 256; i56++) {
            int[] iArr10 = iArr2[i56];
            iArr10[0] = iArr10[0] >> 4;
            iArr10[1] = iArr10[1] >> 4;
            iArr10[2] = iArr10[2] >> 4;
            iArr10[c] = i56;
        }
        int i57 = 0;
        int i58 = 0;
        int i59 = 0;
        while (true) {
            iArr3 = this.ᛴᛱᛲᛵ;
            int i60 = 256;
            if (i57 >= 256) {
                break;
            }
            int[] iArr11 = iArr2[i57];
            char c3 = 1;
            int i61 = iArr11[1];
            int i62 = i57 + 1;
            int i63 = i57;
            int i64 = i62;
            while (i64 < i60) {
                int i65 = iArr2[i64][c3];
                if (i65 < i61) {
                    i61 = i65;
                    i63 = i64;
                }
                i64++;
                i60 = 256;
                c3 = 1;
            }
            int[] iArr12 = iArr2[i63];
            if (i57 != i63) {
                i3 = i2;
                for (int i66 = 0; i66 < i3; i66++) {
                    int i67 = iArr12[i66];
                    iArr12[i66] = iArr11[i66];
                    iArr11[i66] = i67;
                }
            } else {
                i3 = i2;
            }
            if (i61 != i58) {
                iArr3[i58] = (i59 + i57) >> 1;
                while (true) {
                    i58++;
                    if (i58 >= i61) {
                        break;
                    }
                    iArr3[i58] = i57;
                }
                i59 = i57;
                i58 = i61;
            }
            i57 = i62;
            i2 = i3;
        }
        iArr3[i58] = (i59 + 255) >> 1;
        for (int i68 = i58 + 1; i68 < 256; i68++) {
            iArr3[i68] = 255;
        }
        byte[] bArr2 = new byte[768];
        int[] iArr13 = new int[256];
        for (int i69 = 0; i69 < 256; i69++) {
            iArr13[iArr2[i69][c]] = i69;
        }
        int i70 = 0;
        for (int i71 = 0; i71 < 256; i71++) {
            int[] iArr14 = iArr2[iArr13[i71]];
            bArr2[i70] = (byte) iArr14[0];
            int i72 = i70 + 2;
            bArr2[i70 + 1] = (byte) iArr14[1];
            i70 += 3;
            bArr2[i72] = (byte) iArr14[2];
        }
        return bArr2;
    }
}
