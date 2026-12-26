package yyds;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛸᛶ {
    public byte[] ᛲᛲᛸᲈ;
    public byte ᛲᛴᲁᛷ;
    public short[] ᛴᛱᛲᛵ;
    public final int ᛵᛷᛶ;
    public Bitmap ᛶᛲᲁᲀ;
    public int[] ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public ByteBuffer ᛸᛲᛵᲁ;
    public byte[] ᛸᛳᛱᛷ;
    public final int ᛸᛳᛶᲁ;
    public final int[] ᲀᛵᛵᲁ;
    public final boolean ᲁᛱᲇᛳ;
    public Boolean ᲁᛵᲀᛵ;
    public ᛸᲁᛴᲈ ᲁᲈᛳᛸ;
    public byte[] ᲁᲈᲁᛶ;
    public final ᛸᛴᲇ ᲇᛲᛲᛳ;
    public byte[] ᲇᛸᛵᛶ;
    public final int ᲇᲈᛱᛵ;
    public final int[] ᲈᛵᲇᛶ = new int[256];
    public Bitmap.Config ᲈᛶᛱᛳ = Bitmap.Config.ARGB_8888;

    public ᲁᛸᛸᛶ(ᛸᛴᲇ r2, ᛸᲁᛴᲈ r3, ByteBuffer byteBuffer, int i) {
        this.ᲇᛲᛲᛳ = r2;
        this.ᲁᲈᛳᛸ = new ᛸᲁᛴᲈ();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                this.ᛲᛴᲁᛷ = (byte) 0;
                this.ᲁᲈᛳᛸ = r3;
                this.ᛷᲈᛸᲀ = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.ᛸᛲᛵᲁ = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.ᛸᛲᛵᲁ.order(ByteOrder.LITTLE_ENDIAN);
                this.ᲁᛱᲇᛳ = false;
                Iterator it = r3.ᲇᛸᛵᛶ.iterator();
                while (it.hasNext()) {
                    if (((ᛶᛷᛸᛲ) it.next()).ᛲᛲᛸᲈ == 3) {
                        this.ᲁᛱᲇᛳ = true;
                        break;
                    }
                }
                this.ᲇᲈᛱᛵ = iHighestOneBit;
                int i2 = r3.ᛴᛱᛲᛵ;
                this.ᛸᛳᛶᲁ = i2 / iHighestOneBit;
                int i3 = r3.ᛲᛲᛸᲈ;
                this.ᛵᛷᛶ = i3 / iHighestOneBit;
                int i4 = i2 * i3;
                ᛶᛸᲀᲀ r4 = (ᛶᛸᲀᲀ) this.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ;
                this.ᛸᛳᛱᛷ = r4 == null ? new byte[i4] : (byte[]) r4.ᲇᛲᛲᛳ(byte[].class, i4);
                ᛸᛴᲇ r5 = this.ᲇᛲᛲᛳ;
                int i5 = this.ᛸᛳᛶᲁ * this.ᛵᛷᛶ;
                ᛶᛸᲀᲀ r6 = (ᛶᛸᲀᲀ) r5.ᲁᲈᲁᛶ;
                this.ᲀᛵᛵᲁ = r6 == null ? new int[i5] : (int[]) r6.ᲇᛲᛲᛳ(int[].class, i5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap ᛶᛴᛵᲁ() {
        Boolean bool = this.ᲁᛵᲀᛵ;
        Bitmap bitmap = ((ᲇᛷᛴᛴ) this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(this.ᛸᛳᛶᲁ, this.ᛵᛷᛶ, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.ᲈᛶᛱᛳ);
        bitmap.setHasAlpha(true);
        return bitmap;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v25, types: [short] */
    /* JADX WARN: Type inference failed for: r8v27 */
    public final Bitmap ᛸᛲᛵᲁ(ᛶᛷᛸᛲ r38, ᛶᛷᛸᛲ r39) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        short s;
        int i7;
        Bitmap bitmap;
        int i8;
        ᛸᛴᲇ r3 = this.ᲇᛲᛲᛳ;
        short s2 = 0;
        int[] iArr2 = this.ᲀᛵᛵᲁ;
        if (r39 == null) {
            Bitmap bitmap2 = this.ᛶᛲᲁᲀ;
            if (bitmap2 != null) {
                ((ᲇᛷᛴᛴ) r3.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ(bitmap2);
            }
            this.ᛶᛲᲁᲀ = null;
            Arrays.fill(iArr2, 0);
        }
        if (r39 != null && r39.ᛲᛲᛸᲈ == 3 && this.ᛶᛲᲁᲀ == null) {
            Arrays.fill(iArr2, 0);
        }
        int i9 = this.ᛸᛳᛶᲁ;
        int i10 = this.ᲇᲈᛱᛵ;
        if (r39 != null && (i7 = r39.ᛲᛲᛸᲈ) > 0) {
            if (i7 == 2) {
                if (r38.ᛴᛱᛲᛵ) {
                    i8 = 0;
                } else {
                    ᛸᲁᛴᲈ r7 = this.ᲁᲈᛳᛸ;
                    i8 = r7.ᛷᲈᛸᲀ;
                    if (r38.ᛷᲈᛸᲀ != null && r7.ᲀᛵᛵᲁ == r38.ᲁᲈᲁᛶ) {
                        i8 = 0;
                    }
                }
                int i11 = r39.ᛸᛲᛵᲁ / i10;
                int i12 = r39.ᲈᛵᲇᛶ / i10;
                int i13 = r39.ᲇᛲᛲᛳ / i10;
                int i14 = (i12 * i9) + (r39.ᛶᛴᛵᲁ / i10);
                int i15 = (i11 * i9) + i14;
                while (i14 < i15) {
                    int i16 = i14 + i13;
                    for (int i17 = i14; i17 < i16; i17++) {
                        iArr2[i17] = i8;
                    }
                    i14 += i9;
                }
            } else if (i7 == 3 && (bitmap = this.ᛶᛲᲁᲀ) != null) {
                int i18 = this.ᛵᛷᛶ;
                int i19 = this.ᛸᛳᛶᲁ;
                bitmap.getPixels(iArr2, 0, i19, 0, 0, i19, i18);
            }
        }
        this.ᛸᛲᛵᲁ.position(r38.ᲀᛵᛵᲁ);
        int i20 = r38.ᲇᛲᛲᛳ * r38.ᛸᛲᛵᲁ;
        byte[] bArr = this.ᛸᛳᛱᛷ;
        if (bArr == null || bArr.length < i20) {
            ᛶᛸᲀᲀ r4 = (ᛶᛸᲀᲀ) r3.ᲁᲈᲁᛶ;
            bArr = r4 == null ? new byte[i20] : (byte[]) r4.ᲇᛲᛲᛳ(byte[].class, i20);
            this.ᛸᛳᛱᛷ = bArr;
        }
        short[] sArr = this.ᛴᛱᛲᛵ;
        if (sArr == null) {
            sArr = new short[4096];
            this.ᛴᛱᛲᛵ = sArr;
        }
        byte[] bArr2 = this.ᛲᛲᛸᲈ;
        if (bArr2 == null) {
            bArr2 = new byte[4096];
            this.ᛲᛲᛸᲈ = bArr2;
        }
        byte[] bArr3 = this.ᲁᲈᲁᛶ;
        if (bArr3 == null) {
            bArr3 = new byte[4097];
            this.ᲁᲈᲁᛶ = bArr3;
        }
        int i21 = this.ᛸᛲᛵᲁ.get() & 255;
        int i22 = 1 << i21;
        int i23 = i22 + 1;
        int i24 = i22 + 2;
        int i25 = i21 + 1;
        int i26 = (1 << i25) - 1;
        int i27 = 0;
        while (i27 < i22) {
            sArr[i27] = s2;
            bArr2[i27] = (byte) i27;
            i27++;
            s2 = 0;
        }
        byte[] bArr4 = this.ᲇᛸᛵᛶ;
        int i28 = i25;
        int i29 = i24;
        int i30 = i26;
        int i31 = 0;
        int i32 = -1;
        int i33 = -1;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        ?? r5 = sArr;
        while (i31 < i20) {
            if (i34 == 0) {
                int i41 = this.ᛸᛲᛵᲁ.get() & 255;
                if (i41 <= 0) {
                    this.ᛲᛴᲁᛷ = (byte) 3;
                    break;
                }
                ByteBuffer byteBuffer = this.ᛸᛲᛵᲁ;
                byteBuffer.get(this.ᲇᛸᛵᛶ, 0, Math.min(i41, byteBuffer.remaining()));
                i34 = i41;
                i35 = 0;
            }
            i37 += (bArr4[i35] & 255) << i36;
            i35++;
            i34--;
            int i42 = i33;
            i36 += 8;
            i29 = i29;
            i28 = i28;
            i39 = i39;
            i31 = i31;
            while (true) {
                i36 = i36;
                if (i36 < i28) {
                    i32 = -1;
                    break;
                }
                int i43 = i37 & i30;
                i37 >>= i28;
                i36 -= i28;
                if (i43 == i22) {
                    i28 = i25;
                    i29 = i24;
                    i30 = i26;
                    i42 = i32;
                    i36 = i36;
                } else {
                    if (i43 == i23) {
                        break;
                    }
                    bArr2 = bArr2;
                    if (i42 == i32) {
                        bArr[i38] = bArr2[i43];
                        i38++;
                        i31++;
                        i42 = i43;
                        i39 = i42;
                    } else {
                        if (i43 >= i29) {
                            bArr3[i40] = (byte) i39;
                            i40++;
                            s = i42;
                        } else {
                            s = i43;
                        }
                        while (s >= i22) {
                            bArr3[i40] = bArr2[s];
                            i40++;
                            s = r5[s];
                        }
                        i39 = bArr2[s] & 255;
                        byte b = (byte) i39;
                        bArr[i38] = b;
                        while (true) {
                            i38++;
                            i31++;
                            if (i40 <= 0) {
                                break;
                            }
                            i40--;
                            bArr[i38] = bArr3[i40];
                        }
                        int i44 = i22;
                        if (i29 < 4096) {
                            r5[i29] = (short) i42;
                            bArr2[i29] = b;
                            i29++;
                            if ((i29 & i30) == 0 && i29 < 4096) {
                                i28++;
                                i30 += i29;
                            }
                        }
                        i42 = i43;
                        i22 = i44;
                    }
                    i32 = -1;
                }
            }
            i33 = i42;
            r5 = r5;
        }
        int[] iArr3 = iArr2;
        Arrays.fill(bArr, i38, i20, (byte) 0);
        boolean z = r38.ᲇᛸᛵᛶ;
        int[] iArr4 = this.ᲀᛵᛵᲁ;
        if (z || i10 != 1) {
            int i45 = r38.ᛸᛲᛵᲁ / i10;
            int i46 = r38.ᲈᛵᲇᛶ / i10;
            int i47 = r38.ᲇᛲᛲᛳ / i10;
            int i48 = r38.ᛶᛴᛵᲁ / i10;
            boolean z2 = this.ᛷᲈᛸᲀ == 0;
            byte[] bArr5 = this.ᛸᛳᛱᛷ;
            int[] iArr5 = this.ᛶᛴᛵᲁ;
            Boolean bool = this.ᲁᛵᲀᛵ;
            int i49 = 8;
            int i50 = 0;
            int i51 = 0;
            int i52 = 1;
            while (i51 < i45) {
                int i53 = i46;
                if (r38.ᲇᛸᛵᛶ) {
                    if (i50 >= i45) {
                        i52++;
                        if (i52 == 2) {
                            i50 = 4;
                        } else if (i52 == 3) {
                            i49 = 4;
                            i50 = 2;
                        } else if (i52 == 4) {
                            i50 = 1;
                            i49 = 2;
                        }
                    }
                    i = i50 + i49;
                } else {
                    i = i50;
                    i50 = i51;
                }
                int i54 = i50 + i53;
                int i55 = i45;
                boolean z3 = i10 == 1;
                if (i54 < this.ᛵᛷᛶ) {
                    int i56 = i54 * i9;
                    int i57 = i56 + i48;
                    int i58 = i57 + i47;
                    int i59 = i56 + i9;
                    if (i59 < i58) {
                        i58 = i59;
                    }
                    i2 = i;
                    int i60 = i51 * i10 * r38.ᲇᛲᛲᛳ;
                    if (z3) {
                        int i61 = i57;
                        while (i61 < i58) {
                            int i62 = i61;
                            int i63 = iArr5[bArr5[i60] & 255];
                            if (i63 != 0) {
                                iArr4[i62] = i63;
                            } else if (z2 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i60 += i10;
                            i61 = i62 + 1;
                        }
                    } else {
                        int i64 = ((i58 - i57) * i10) + i60;
                        Boolean bool2 = bool;
                        int i65 = i60;
                        int i66 = i57;
                        while (i66 < i58) {
                            int i67 = i58;
                            int i68 = r38.ᲇᛲᛲᛳ;
                            int i69 = i47;
                            int i70 = i65;
                            int i71 = 0;
                            int i72 = 0;
                            int i73 = 0;
                            int i74 = 0;
                            int i75 = 0;
                            while (true) {
                                if (i70 >= i65 + i10) {
                                    i5 = i48;
                                    break;
                                }
                                byte[] bArr6 = this.ᛸᛳᛱᛷ;
                                i5 = i48;
                                if (i70 >= bArr6.length || i70 >= i64) {
                                    break;
                                }
                                int i76 = this.ᛶᛴᛵᲁ[bArr6[i70] & 255];
                                if (i76 != 0) {
                                    i71 += (i76 >> 24) & 255;
                                    i72 += (i76 >> 16) & 255;
                                    i73 += (i76 >> 8) & 255;
                                    i74 += i76 & 255;
                                    i75++;
                                }
                                i70++;
                                i48 = i5;
                            }
                            int i77 = i65 + i68;
                            int i78 = i77;
                            while (i78 < i77 + i10) {
                                byte[] bArr7 = this.ᛸᛳᛱᛷ;
                                int i79 = i77;
                                if (i78 >= bArr7.length || i78 >= i64) {
                                    break;
                                }
                                int i80 = this.ᛶᛴᛵᲁ[bArr7[i78] & 255];
                                if (i80 != 0) {
                                    i71 += (i80 >> 24) & 255;
                                    i72 += (i80 >> 16) & 255;
                                    i73 += (i80 >> 8) & 255;
                                    i74 += i80 & 255;
                                    i75++;
                                }
                                i78++;
                                i77 = i79;
                            }
                            int i81 = i75 == 0 ? 0 : ((i71 / i75) << 24) | ((i72 / i75) << 16) | ((i73 / i75) << 8) | (i74 / i75);
                            if (i81 != 0) {
                                iArr4[i66] = i81;
                            } else if (z2 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i65 += i10;
                            i66++;
                            i58 = i67;
                            i47 = i69;
                            i48 = i5;
                        }
                        i4 = i47;
                        i3 = i48;
                        bool = bool2;
                    }
                    i51++;
                    i46 = i53;
                    i45 = i55;
                    i50 = i2;
                    i47 = i4;
                    i48 = i3;
                } else {
                    i2 = i;
                }
                i4 = i47;
                i3 = i48;
                i51++;
                i46 = i53;
                i45 = i55;
                i50 = i2;
                i47 = i4;
                i48 = i3;
            }
            if (this.ᲁᛵᲀᛵ == null) {
                this.ᲁᛵᲀᛵ = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int i82 = r38.ᛸᛲᛵᲁ;
            int i83 = r38.ᲈᛵᲇᛶ;
            int i84 = r38.ᲇᛲᛲᛳ;
            int i85 = r38.ᛶᛴᛵᲁ;
            boolean z4 = this.ᛷᲈᛸᲀ == 0;
            byte[] bArr8 = this.ᛸᛳᛱᛷ;
            int[] iArr6 = this.ᛶᛴᛵᲁ;
            byte b2 = -1;
            for (int i86 = 0; i86 < i82; i86++) {
                int i87 = (i86 + i83) * i9;
                int i88 = i87 + i85;
                int i89 = i88 + i84;
                int i90 = i87 + i9;
                if (i90 < i89) {
                    i89 = i90;
                }
                int i91 = r38.ᲇᛲᛲᛳ * i86;
                while (i88 < i89) {
                    int i92 = i82;
                    byte b3 = bArr8[i91];
                    int[] iArr7 = iArr4;
                    int i93 = b3 & 255;
                    if (i93 != b2) {
                        int i94 = iArr6[i93];
                        if (i94 != 0) {
                            iArr7[i88] = i94;
                        } else {
                            b2 = b3;
                        }
                    }
                    i91++;
                    i88++;
                    i82 = i92;
                    iArr4 = iArr7;
                }
            }
            Boolean bool3 = this.ᲁᛵᲀᛵ;
            this.ᲁᛵᲀᛵ = Boolean.valueOf((bool3 != null && bool3.booleanValue()) || (this.ᲁᛵᲀᛵ == null && z4 && b2 != -1));
        }
        if (this.ᲁᛱᲇᛳ && ((i6 = r38.ᛲᛲᛸᲈ) == 0 || i6 == 1)) {
            Bitmap bitmap3 = this.ᛶᛲᲁᲀ;
            if (bitmap3 == null) {
                bitmap3 = ᛶᛴᛵᲁ();
                this.ᛶᛲᲁᲀ = bitmap3;
            }
            int i95 = this.ᛵᛷᛶ;
            int i96 = this.ᛸᛳᛶᲁ;
            iArr = iArr3;
            bitmap3.setPixels(iArr, 0, i96, 0, 0, i96, i95);
        } else {
            iArr = iArr3;
        }
        Bitmap bitmap4 = ᛶᛴᛵᲁ();
        int i97 = this.ᛵᛷᛶ;
        int i98 = this.ᛸᛳᛶᲁ;
        bitmap4.setPixels(iArr, 0, i98, 0, 0, i98, i97);
        return bitmap4;
    }

    public final void ᲇᛲᛲᛳ(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.ᲈᛶᛱᛳ = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public final synchronized Bitmap ᲈᛵᲇᛶ() {
        if (this.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ <= 0 || this.ᛷᲈᛸᲀ < 0) {
            if (Log.isLoggable("ᲁᛸᛸᛶ", 3)) {
                Log.d("ᲁᛸᛸᛶ", "Unable to decode frame, frameCount=" + this.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ + ", framePointer=" + this.ᛷᲈᛸᲀ);
            }
            this.ᛲᛴᲁᛷ = (byte) 1;
        }
        byte b = this.ᛲᛴᲁᛷ;
        if (b == 1 || b == 2) {
            if (Log.isLoggable("ᲁᛸᛸᛶ", 3)) {
                Log.d("ᲁᛸᛸᛶ", "Unable to decode frame, status=" + ((int) this.ᛲᛴᲁᛷ));
            }
            return null;
        }
        this.ᛲᛴᲁᛷ = (byte) 0;
        if (this.ᲇᛸᛵᛶ == null) {
            ᛶᛸᲀᲀ r2 = (ᛶᛸᲀᲀ) this.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ;
            this.ᲇᛸᛵᛶ = r2 == null ? new byte[255] : (byte[]) r2.ᲇᛲᛲᛳ(byte[].class, 255);
        }
        ᛶᛷᛸᛲ r3 = (ᛶᛷᛸᛲ) this.ᲁᲈᛳᛸ.ᲇᛸᛵᛶ.get(this.ᛷᲈᛸᲀ);
        int i = this.ᛷᲈᛸᲀ - 1;
        ᛶᛷᛸᛲ r7 = i >= 0 ? (ᛶᛷᛸᛲ) this.ᲁᲈᛳᛸ.ᲇᛸᛵᛶ.get(i) : null;
        int[] iArr = r3.ᛷᲈᛸᲀ;
        if (iArr == null) {
            iArr = this.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ;
        }
        this.ᛶᛴᛵᲁ = iArr;
        if (iArr == null) {
            if (Log.isLoggable("ᲁᛸᛸᛶ", 3)) {
                Log.d("ᲁᛸᛸᛶ", "No valid color table found for frame #" + this.ᛷᲈᛸᲀ);
            }
            this.ᛲᛴᲁᛷ = (byte) 1;
            return null;
        }
        if (r3.ᛴᛱᛲᛵ) {
            System.arraycopy(iArr, 0, this.ᲈᛵᲇᛶ, 0, iArr.length);
            int[] iArr2 = this.ᲈᛵᲇᛶ;
            this.ᛶᛴᛵᲁ = iArr2;
            iArr2[r3.ᲁᲈᲁᛶ] = 0;
            if (r3.ᛲᛲᛸᲈ == 2 && this.ᛷᲈᛸᲀ == 0) {
                this.ᲁᛵᲀᛵ = Boolean.TRUE;
            }
        }
        return ᛸᛲᛵᲁ(r3, r7);
    }
}
