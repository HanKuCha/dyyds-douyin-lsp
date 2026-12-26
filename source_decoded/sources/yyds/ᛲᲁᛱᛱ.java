package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛱᛱ {
    public final int ᛲᛲᛸᲈ;
    public final int[] ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final String[] ᛸᛲᛵᲁ;
    public final int[] ᲇᛲᛲᛳ;
    public final ᲁᲁᲇᲀ[] ᲇᛸᛵᛶ;
    public final byte[] ᲈᛵᲇᛶ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public ᛲᲁᛱᛱ(byte[] bArr) {
        this.ᲈᛵᲇᛶ = bArr;
        int i = ᛸᛳᛶᲁ(8);
        this.ᲇᛲᛲᛳ = new int[i];
        this.ᛸᛲᛵᲁ = new String[i];
        int i2 = 10;
        int i3 = 0;
        boolean z = false;
        boolean z2 = false;
        int i4 = 1;
        while (true) {
            int i5 = 4;
            if (i4 >= i) {
                this.ᛲᛲᛸᲈ = i3;
                this.ᛶᛴᛵᲁ = i2;
                int[] iArr = null;
                this.ᲇᛸᛵᛶ = z ? new ᲁᲁᲇᲀ[i] : null;
                if (z2) {
                    char[] cArr = new char[i3];
                    int i6 = ᲈᛵᲇᛶ();
                    for (int i7 = ᛸᛳᛶᲁ(i6 - 2); i7 > 0; i7--) {
                        String str = ᛵᛷᛶ(cArr, i6);
                        int i8 = ᲀᛵᛵᲁ(i6 + 2);
                        int i9 = i6 + 6;
                        if ("BootstrapMethods".equals(str)) {
                            int i10 = ᛸᛳᛶᲁ(i9);
                            int[] iArr2 = new int[i10];
                            int i11 = i6 + 8;
                            for (int i12 = 0; i12 < i10; i12++) {
                                iArr2[i12] = i11;
                                i11 += (ᛸᛳᛶᲁ(i11 + 2) << 1) + 4;
                            }
                            iArr = iArr2;
                        } else {
                            i6 = i9 + i8;
                        }
                    }
                    ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                    throw null;
                }
                this.ᛴᛱᛲᛵ = iArr;
                return;
            }
            int i13 = i4 + 1;
            int i14 = i2 + 1;
            this.ᲇᛲᛲᛳ[i4] = i14;
            switch (bArr[i2]) {
                case 1:
                    i5 = ᛸᛳᛶᲁ(i14) + 3;
                    if (i5 > i3) {
                        i3 = i5;
                    }
                    i4 = i13;
                    i2 += i5;
                    break;
                case 2:
                case 13:
                case 14:
                default:
                    ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                    throw null;
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    i4 = i13;
                    i5 = 5;
                    i2 += i5;
                    break;
                case 5:
                case 6:
                    i4 += 2;
                    i5 = 9;
                    i2 += i5;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    i4 = i13;
                    i5 = 3;
                    i2 += i5;
                    break;
                case 15:
                    i4 = i13;
                    i2 += i5;
                    break;
                case 17:
                    z = true;
                    z2 = true;
                    i4 = i13;
                    i5 = 5;
                    i2 += i5;
                    break;
                case 18:
                    z2 = true;
                    i4 = i13;
                    i5 = 5;
                    i2 += i5;
                    break;
            }
        }
    }

    public static ᲇᲈᲁᛱ ᛶᛴᛵᲁ(int i, ᲇᲈᲁᛱ[] r2) {
        if (r2[i] == null) {
            r2[i] = new ᲇᲈᲁᛱ();
        }
        ᲇᲈᲁᛱ r1 = r2[i];
        r1.ᛶᛴᛵᲁ = (short) (r1.ᛶᛴᛵᲁ & (-2));
        return r1;
    }

    public final Object ᛲᛲᛸᲈ(char[] cArr, int i) {
        int[] iArr = this.ᲇᛲᛲᛳ;
        int i2 = iArr[i];
        byte[] bArr = this.ᲈᛵᲇᛶ;
        byte b = bArr[i2 - 1];
        switch (b) {
            case 3:
                return Integer.valueOf(ᲀᛵᛵᲁ(i2));
            case 4:
                return Float.valueOf(Float.intBitsToFloat(ᲀᛵᛵᲁ(i2)));
            case 5:
                return Long.valueOf(ᛷᲈᛸᲀ(i2));
            case 6:
                return Double.valueOf(Double.longBitsToDouble(ᛷᲈᛸᲀ(i2)));
            case 7:
                String str = ᛵᛷᛶ(cArr, i2);
                return new ᛷᲀᛲ(str.charAt(0) == '[' ? 9 : 12, 0, str.length(), str);
            case 8:
                return ᛵᛷᛶ(cArr, i2);
            default:
                switch (b) {
                    case 15:
                        int i3 = ᲇᛸᛵᛶ(i2);
                        int i4 = iArr[ᛸᛳᛶᲁ(i2 + 1)];
                        int i5 = iArr[ᛸᛳᛶᲁ(i4 + 2)];
                        return new ᲈᛸᛴᛵ(i3, ᲁᛱᲇᛳ(cArr, i4), ᛵᛷᛶ(cArr, i5), ᛵᛷᛶ(cArr, i5 + 2), bArr[i4 - 1] == 11);
                    case 16:
                        String str2 = ᛵᛷᛶ(cArr, i2);
                        return new ᛷᲀᛲ(11, 0, str2.length(), str2);
                    case 17:
                        ᲁᲁᲇᲀ[] r2 = this.ᲇᛸᛵᛶ;
                        ᲁᲁᲇᲀ r3 = r2[i];
                        if (r3 != null) {
                            return r3;
                        }
                        int i6 = iArr[ᛸᛳᛶᲁ(i2 + 2)];
                        String str3 = ᛵᛷᛶ(cArr, i6);
                        String str4 = ᛵᛷᛶ(cArr, i6 + 2);
                        int i7 = this.ᛴᛱᛲᛵ[ᛸᛳᛶᲁ(i2)];
                        ᲈᛸᛴᛵ r5 = (ᲈᛸᛴᛵ) ᛲᛲᛸᲈ(cArr, ᛸᛳᛶᲁ(i7));
                        int i8 = ᛸᛳᛶᲁ(i7 + 2);
                        Object[] objArr = new Object[i8];
                        int i9 = i7 + 4;
                        for (int i10 = 0; i10 < i8; i10++) {
                            objArr[i10] = ᛲᛲᛸᲈ(cArr, ᛸᛳᛶᲁ(i9));
                            i9 += 2;
                        }
                        ᲁᲁᲇᲀ r12 = new ᲁᲁᲇᲀ(str3, str4, r5, objArr);
                        r2[i] = r12;
                        return r12;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                        return null;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    public final int ᛲᛴᲁᛷ(ᛸᛷ r10, int i) {
        int i2;
        int i3;
        int i4 = ᲀᛵᛵᲁ(i);
        int i5 = i4 >>> 24;
        if (i5 != 0 && i5 != 1) {
            switch (i5) {
                case 16:
                case 17:
                case 18:
                case 23:
                    i2 = i4 & (-256);
                    i3 = i + 3;
                    break;
                case 19:
                case 20:
                case 21:
                    i2 = i4 & (-16777216);
                    i3 = i + 1;
                    break;
                case 22:
                    i2 = i4 & (-65536);
                    i3 = i + 2;
                    break;
                default:
                    switch (i5) {
                        case 64:
                        case 65:
                            i2 = i4 & (-16777216);
                            int i6 = ᛸᛳᛶᲁ(i + 1);
                            i3 = i + 3;
                            r10.ᲀᛵᛵᲁ = new ᲇᲈᲁᛱ[i6];
                            r10.ᛷᲈᛸᲀ = new ᲇᲈᲁᛱ[i6];
                            r10.ᲁᲈᛳᛸ = new int[i6];
                            for (int i7 = 0; i7 < i6; i7++) {
                                int i8 = ᛸᛳᛶᲁ(i3);
                                int i9 = ᛸᛳᛶᲁ(i3 + 2);
                                int i10 = ᛸᛳᛶᲁ(i3 + 4);
                                i3 += 6;
                                r10.ᲀᛵᛵᲁ[i7] = ᛶᛴᛵᲁ(i8, r10.ᛲᛲᛸᲈ);
                                r10.ᛷᲈᛸᲀ[i7] = ᛶᛴᛵᲁ(i8 + i9, r10.ᛲᛲᛸᲈ);
                                r10.ᲁᲈᛳᛸ[i7] = i10;
                            }
                            break;
                        case 66:
                            i2 = i4 & (-256);
                            i3 = i + 3;
                            break;
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            i2 = i4 & (-16777216);
                            i3 = i + 3;
                            break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            i2 = i4 & (-16776961);
                            i3 = i + 4;
                            break;
                        default:
                            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                            return 0;
                    }
                    break;
            }
        } else {
            i2 = i4 & (-65536);
            i3 = i + 2;
        }
        r10.ᲁᲈᲁᛶ = i2;
        int i11 = ᲇᛸᛵᛶ(i3);
        r10.ᛸᛳᛱᛷ = i11 == 0 ? null : new ᛵᛴᲈᛲ(i3, this.ᲈᛵᲇᛶ);
        return i3 + 1 + (i11 << 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:167:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:278:0x0636  */
    /* JADX WARN: Code duplicated, block: B:280:0x063e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0652  */
    /* JADX WARN: Code duplicated, block: B:283:0x065e  */
    /* JADX WARN: Code duplicated, block: B:288:0x0679  */
    /* JADX WARN: Code duplicated, block: B:290:0x069e  */
    /* JADX WARN: Code duplicated, block: B:292:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:293:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:302:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:305:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:306:0x0704  */
    /* JADX WARN: Code duplicated, block: B:308:0x0732  */
    /* JADX WARN: Code duplicated, block: B:313:0x0740  */
    /* JADX WARN: Code duplicated, block: B:317:0x0759  */
    /* JADX WARN: Code duplicated, block: B:319:0x076e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0780  */
    /* JADX WARN: Code duplicated, block: B:321:0x078a  */
    /* JADX WARN: Code duplicated, block: B:322:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:324:0x07f3 A[LOOP:15: B:323:0x07f1->B:324:0x07f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:327:0x0827  */
    /* JADX WARN: Code duplicated, block: B:338:0x0850  */
    /* JADX WARN: Code duplicated, block: B:341:0x0860  */
    /* JADX WARN: Code duplicated, block: B:343:0x0896  */
    /* JADX WARN: Code duplicated, block: B:344:0x089b  */
    /* JADX WARN: Code duplicated, block: B:346:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:347:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:351:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:352:0x08bf A[PHI: r1 r10 r12 r13 r37 r39 r40 r42 r46
  0x08bf: PHI (r1v15 yyds.ᛵᛸᛳᛸ) = (r1v14 yyds.ᛵᛸᛳᛸ), (r1v14 yyds.ᛵᛸᛳᛸ), (r1v14 yyds.ᛵᛸᛳᛸ), (r1v14 yyds.ᛵᛸᛳᛸ), (r1v20 yyds.ᛵᛸᛳᛸ) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r10v27 yyds.ᛴᛷᛵᲇ) = (r10v15 yyds.ᛴᛷᛵᲇ), (r10v17 yyds.ᛴᛷᛵᲇ), (r10v23 yyds.ᛴᛷᛵᲇ), (r10v24 yyds.ᛴᛷᛵᲇ), (r10v36 yyds.ᛴᛷᛵᲇ) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r12v20 yyds.ᛵᛴᲈᛲ) = (r12v8 yyds.ᛵᛴᲈᛲ), (r12v10 yyds.ᛵᛴᲈᛲ), (r12v16 yyds.ᛵᛴᲈᛲ), (r12v17 yyds.ᛵᛴᲈᛲ), (r12v21 yyds.ᛵᛴᲈᛲ) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r13v23 byte) = (r13v11 byte), (r13v13 byte), (r13v19 byte), (r13v20 byte), (r13v24 byte) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r37v17 int) = (r37v5 int), (r37v7 int), (r37v13 int), (r37v14 int), (r37v18 int) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r39v17 yyds.ᲇᲈᲁᛱ[]) = (r39v5 yyds.ᲇᲈᲁᛱ[]), (r39v7 yyds.ᲇᲈᲁᛱ[]), (r39v13 yyds.ᲇᲈᲁᛱ[]), (r39v14 yyds.ᲇᲈᲁᛱ[]), (r39v18 yyds.ᲇᲈᲁᛱ[]) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r40v20 int[]) = (r40v8 int[]), (r40v10 int[]), (r40v16 int[]), (r40v17 int[]), (r40v21 int[]) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r42v16 int) = (r42v4 int), (r42v6 int), (r42v12 int), (r42v13 int), (r42v17 int) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]
  0x08bf: PHI (r46v15 int) = (r46v3 int), (r46v5 int), (r46v11 int), (r46v12 int), (r46v16 int) binds: [B:373:0x0a71, B:371:0x0a33, B:365:0x09b6, B:364:0x0998, B:350:0x08ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:353:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:355:0x08f2 A[LOOP:16: B:354:0x08f0->B:355:0x08f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:358:0x092e A[LOOP:17: B:357:0x092c->B:358:0x092e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:360:0x094b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0983 A[LOOP:18: B:361:0x0981->B:362:0x0983, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:364:0x0998  */
    /* JADX WARN: Code duplicated, block: B:365:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:366:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:368:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:371:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:373:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a8c  */
    /* JADX WARN: Code duplicated, block: B:375:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:377:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:381:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:382:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:386:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:388:0x0af7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:519:0x0673 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x0b37 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0b30 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:152:0x038d. Please report as an issue. */
    public final void ᛴᛱᛲᛵ(ᛵᛸᛳᛸ r54, ᛸᛷ r55, int i) {
        byte b;
        int i2;
        ᛵᛸᛳᛸ r1;
        ᛸᲀᲈᛷ r10;
        ᲇᲈᲁᛱ[] r14;
        ᛲᲁᛱᛱ r9;
        int[] iArr;
        String str;
        int[] iArr2;
        int i3;
        int[] iArr3;
        int i4;
        int[] iArr4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ᲇᲈᲁᛱ[] r15;
        int i10;
        int i11;
        int i12;
        int[] iArr5;
        ᲇᲈᲁᛱ[] r5;
        int i13;
        boolean z;
        int i14;
        int i15;
        String str2;
        String str3;
        String str4;
        ᛵᛸᛳᛸ r0;
        boolean z2;
        ᛴᛷᛵᲇ r4;
        int i16;
        Object[] objArr;
        int i17;
        int i18;
        ᲇᲇᛶᛴ r2;
        ᲇᲈᲁᛱ r3;
        ᛴᛷᛵᲇ r6;
        ᛵᛴᲈᛲ r7;
        int i19;
        int i20;
        int i21;
        ᲇᲇᛶᛴ r8;
        ᲇᲈᲁᛱ r11;
        int i22;
        ᲇᲈᲁᛱ r12;
        int i23;
        int i24;
        int i25;
        int[] iArr6;
        int i26;
        int i27;
        int[] iArr7;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        byte b2;
        ᛵᛴᲈᛲ r42;
        ᛴᛷᛵᲇ r37;
        int i34;
        int i35;
        ᛲᲁᛱᛱ r13 = this;
        byte b3 = r54.ᛶᛲᲈᲈ;
        ᛵᛴᲈᛲ r16 = r54.ᲀᛵᛵᲁ;
        ᛴᛷᛵᲇ r17 = r54.ᲈᛵᲇᛶ;
        char[] cArr = r55.ᲇᛲᛲᛳ;
        int i36 = r13.ᛸᛳᛶᲁ(i);
        int i37 = r13.ᛸᛳᛶᲁ(i + 2);
        int i38 = r13.ᲀᛵᛵᲁ(i + 4);
        byte b4 = 8;
        int i39 = i + 8;
        byte[] bArr = r13.ᲈᛵᲇᛶ;
        if (i38 > bArr.length - i39) {
            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
            return;
        }
        int i40 = i39 + i38;
        ᲇᲈᲁᛱ[] r18 = new ᲇᲈᲁᛱ[i38 + 1];
        r55.ᛲᛲᛸᲈ = r18;
        int i41 = i39;
        while (true) {
            byte[] bArr2 = bArr;
            byte b5 = b4;
            boolean z3 = true;
            if (i41 < i40) {
                int i42 = i41 - i39;
                switch (bArr2[i41] & 255) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case 73:
                    case 74:
                    case 75:
                    case 76:
                    case 77:
                    case 78:
                    case 79:
                    case 80:
                    case 81:
                    case 82:
                    case 83:
                    case 84:
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    case 93:
                    case 94:
                    case 95:
                    case 96:
                    case 97:
                    case 98:
                    case 99:
                    case 100:
                    case 101:
                    case 102:
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                    case 110:
                    case 111:
                    case 112:
                    case 113:
                    case 114:
                    case 115:
                    case 116:
                    case 117:
                    case 118:
                    case 119:
                    case 120:
                    case 121:
                    case 122:
                    case 123:
                    case 124:
                    case 125:
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                    case 131:
                    case 133:
                    case 134:
                    case 135:
                    case 136:
                    case 137:
                    case 138:
                    case 139:
                    case 140:
                    case 141:
                    case 142:
                    case 143:
                    case 144:
                    case 145:
                    case 146:
                    case 147:
                    case 148:
                    case 149:
                    case 150:
                    case 151:
                    case 152:
                    case 172:
                    case 173:
                    case 174:
                    case 175:
                    case 176:
                    case 177:
                    case 190:
                    case 191:
                    case 194:
                    case 195:
                        i41++;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 16:
                    case 18:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 169:
                    case 188:
                        i41 += 2;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 17:
                    case 19:
                    case 20:
                    case 132:
                    case 178:
                    case 179:
                    case 180:
                    case 181:
                    case 182:
                    case 183:
                    case 184:
                    case 187:
                    case 189:
                    case 192:
                    case 193:
                        i41 += 3;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 153:
                    case 154:
                    case 155:
                    case 156:
                    case 157:
                    case 158:
                    case 159:
                    case 160:
                    case 161:
                    case 162:
                    case 163:
                    case 164:
                    case 165:
                    case 166:
                    case 167:
                    case 168:
                    case 198:
                    case 199:
                        ᛶᛴᛵᲁ(r13.ᛶᛲᲁᲀ(i41 + 1) + i42, r18);
                        i41 += 3;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 170:
                        int i43 = (4 - (i42 & 3)) + i41;
                        ᛶᛴᛵᲁ(r13.ᲀᛵᛵᲁ(i43) + i42, r18);
                        int i44 = (r13.ᲀᛵᛵᲁ(i43 + 8) - r13.ᲀᛵᛵᲁ(i43 + 4)) + 1;
                        i35 = i43 + 12;
                        while (true) {
                            int i45 = i44 - 1;
                            if (i44 <= 0) {
                                i41 = i35;
                                bArr = bArr2;
                                b4 = b5;
                            } else {
                                ᛶᛴᛵᲁ(r13.ᲀᛵᛵᲁ(i35) + i42, r18);
                                i35 += 4;
                                i44 = i45;
                            }
                            break;
                        }
                        break;
                    case 171:
                        int i46 = (4 - (i42 & 3)) + i41;
                        ᛶᛴᛵᲁ(r13.ᲀᛵᛵᲁ(i46) + i42, r18);
                        int i47 = r13.ᲀᛵᛵᲁ(i46 + 4);
                        i35 = i46 + 8;
                        while (true) {
                            int i48 = i47 - 1;
                            if (i47 <= 0) {
                                i41 = i35;
                                bArr = bArr2;
                                b4 = b5;
                            } else {
                                ᛶᛴᛵᲁ(r13.ᲀᛵᛵᲁ(i35 + 4) + i42, r18);
                                i35 += 8;
                                i47 = i48;
                            }
                            break;
                        }
                        break;
                    case 185:
                    case 186:
                        i41 += 5;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 196:
                        int i49 = bArr2[i41 + 1] & 255;
                        if (i49 != 132) {
                            if (i49 != 169) {
                                switch (i49) {
                                    default:
                                        switch (i49) {
                                            case 54:
                                            case 55:
                                            case 56:
                                            case 57:
                                            case 58:
                                                break;
                                            default:
                                                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                                                return;
                                        }
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                        i41 += 4;
                                        break;
                                }
                            }
                            i41 += 4;
                        } else {
                            i41 += 6;
                        }
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 197:
                        i41 += 4;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 200:
                    case 201:
                    case 220:
                        ᛶᛴᛵᲁ(r13.ᲀᛵᛵᲁ(i41 + 1) + i42, r18);
                        i41 += 5;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    case 202:
                    case 203:
                    case 204:
                    case 205:
                    case 206:
                    case 207:
                    case 208:
                    case 209:
                    case 210:
                    case 211:
                    case 212:
                    case 213:
                    case 214:
                    case 215:
                    case 216:
                    case 217:
                    case 218:
                    case 219:
                        ᛶᛴᛵᲁ(r13.ᛸᛳᛶᲁ(i41 + 1) + i42, r18);
                        i41 += 3;
                        bArr = bArr2;
                        b4 = b5;
                        break;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                        return;
                }
            } else {
                int i50 = 4;
                int i51 = r13.ᛸᛳᛶᲁ(i41);
                int i52 = 2;
                int i53 = i41 + 2;
                while (true) {
                    int i54 = i51 - 1;
                    int i55 = i52;
                    int i56 = i40;
                    int[] iArr8 = r13.ᲇᛲᛲᛳ;
                    if (i51 > 0) {
                        ᲇᲈᲁᛱ r26 = ᛶᛴᛵᲁ(r13.ᛸᛳᛶᲁ(i53), r18);
                        ᲇᲈᲁᛱ r27 = ᛶᛴᛵᲁ(r13.ᛸᛳᛶᲁ(i53 + 2), r18);
                        ᲇᲈᲁᛱ r28 = ᛶᛴᛵᲁ(r13.ᛸᛳᛶᲁ(i53 + 4), r18);
                        String str5 = r13.ᛵᛷᛶ(cArr, iArr8[r13.ᛸᛳᛶᲁ(i53 + 6)]);
                        i53 += 8;
                        ᛲᲁᛴᲁ r25 = new ᛲᲁᛴᲁ(r26, r27, r28, str5 != null ? r17.ᲀᛵᛵᲁ(7, str5).ᛶᛴᛵᲁ : 0, str5);
                        if (r54.ᛷᲈᛸᲀ == null) {
                            r54.ᛷᲈᛸᲀ = r25;
                        } else {
                            r54.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ = r25;
                        }
                        r54.ᲁᲈᛳᛸ = r25;
                        i51 = i54;
                        i52 = i55;
                        i40 = i56;
                    } else {
                        int i57 = r13.ᛸᛳᛶᲁ(i53);
                        int i58 = i53 + 2;
                        boolean z4 = true;
                        ᛸᲀᲈᛷ r19 = null;
                        int i59 = 0;
                        int i60 = 0;
                        int[] iArr9 = null;
                        int[] iArr10 = null;
                        int i61 = 0;
                        int i62 = 0;
                        while (true) {
                            int i63 = i57 - 1;
                            if (i57 <= 0) {
                                byte b6 = b3;
                                ᛵᛴᲈᛲ r43 = r16;
                                ᛴᛷᛵᲇ r38 = r17;
                                int i64 = i39;
                                boolean z5 = (r55.ᲈᛵᲇᛶ & 8) != 0;
                                if (i59 != 0) {
                                    r55.ᛶᛲᲁᲀ = -1;
                                    r55.ᲁᛱᲇᛳ = (byte) 0;
                                    r55.ᛲᛴᲁᛷ = 0;
                                    r55.ᲇᲈᛱᛵ = 0;
                                    Object[] objArr2 = new Object[i37];
                                    r55.ᛵᛷᛶ = objArr2;
                                    r55.ᛸᛳᛶᲁ = 0;
                                    r55.ᲁᛵᲀᛵ = new Object[i36];
                                    if (z5) {
                                        String str6 = r55.ᛴᛱᛲᛵ;
                                        if ((r55.ᛸᛲᛵᲁ & 8) == 0) {
                                            b = 3;
                                            if ("<init>".equals(r55.ᲇᛸᛵᛶ)) {
                                                i2 = 0;
                                                objArr2[0] = 6;
                                            } else {
                                                i2 = 0;
                                                objArr2[0] = r13.ᲁᛱᲇᛳ(r55.ᲇᛲᛲᛳ, r13.ᛶᛴᛵᲁ + 2);
                                            }
                                            i32 = 1;
                                        } else {
                                            b = 3;
                                            i2 = 0;
                                            i32 = 0;
                                        }
                                        int i65 = i32;
                                        int i66 = 1;
                                        while (true) {
                                            int i67 = i66 + 1;
                                            char cCharAt = str6.charAt(i66);
                                            if (cCharAt == 'F') {
                                                i33 = i65 + 1;
                                                objArr2[i65] = Integer.valueOf(i55);
                                            } else if (cCharAt == 'L') {
                                                int i68 = i67;
                                                while (str6.charAt(i68) != ';') {
                                                    i68++;
                                                }
                                                i66 = i68 + 1;
                                                objArr2[i65] = str6.substring(i67, i68);
                                                i65++;
                                            } else if (cCharAt == 'S' || cCharAt == 'I') {
                                                i33 = i65 + 1;
                                                objArr2[i65] = 1;
                                            } else if (cCharAt == 'J') {
                                                i33 = i65 + 1;
                                                objArr2[i65] = 4;
                                            } else if (cCharAt == 'Z') {
                                                i33 = i65 + 1;
                                                objArr2[i65] = 1;
                                            } else if (cCharAt != '[') {
                                                switch (cCharAt) {
                                                    case 'B':
                                                    case 'C':
                                                        i33 = i65 + 1;
                                                        objArr2[i65] = 1;
                                                        break;
                                                    case 'D':
                                                        i33 = i65 + 1;
                                                        objArr2[i65] = Integer.valueOf(b);
                                                        break;
                                                }
                                                r55.ᛲᛴᲁᛷ = i65;
                                            } else {
                                                while (str6.charAt(i67) == '[') {
                                                    i67++;
                                                }
                                                if (str6.charAt(i67) == 'L') {
                                                    do {
                                                        i67++;
                                                    } while (str6.charAt(i67) != ';');
                                                }
                                                i33 = i65 + 1;
                                                i67++;
                                                objArr2[i65] = str6.substring(i66, i67);
                                            }
                                            i65 = i33;
                                            i66 = i67;
                                        }
                                    } else {
                                        b = 3;
                                        i2 = 0;
                                    }
                                    int i69 = i59;
                                    while (i69 < i60 - 2) {
                                        if (bArr2[i69] == b5 && (i31 = r13.ᛸᛳᛶᲁ(i69 + 1)) >= 0 && i31 < i38 && (bArr2[i64 + i31] & 255) == 187) {
                                            ᛶᛴᛵᲁ(i31, r18);
                                        }
                                        i69++;
                                        b5 = 8;
                                    }
                                } else {
                                    b = 3;
                                    i2 = 0;
                                }
                                if (!z5 || (r55.ᲈᛵᲇᛶ & 256) == 0) {
                                    r1 = r54;
                                    r10 = r19;
                                    r14 = r18;
                                } else {
                                    r10 = r19;
                                    r14 = r18;
                                    r1 = r54;
                                    r1.ᛴᛱᛲᛵ(-1, i37, 0, null, null);
                                }
                                int[] iArr11 = iArr9;
                                int i70 = r13.ᲇᛲᛲᛳ(iArr11, i2);
                                int[] iArr12 = iArr10;
                                int i71 = r13.ᲇᛲᛲᛳ(iArr12, i2);
                                int i72 = i2;
                                int i73 = (r55.ᲈᛵᲇᛶ & 256) == 0 ? 33 : i72;
                                int i74 = i70;
                                int i75 = i71;
                                boolean z6 = z5;
                                int i76 = i72;
                                int i77 = i76;
                                int i78 = i77;
                                int i79 = i64;
                                while (i79 < i56) {
                                    int i80 = i79 - i64;
                                    ᲇᲈᲁᛱ r20 = r14[i80];
                                    int i81 = i56;
                                    if (r20 == null) {
                                        iArr2 = iArr11;
                                        i3 = i37;
                                    } else {
                                        int i82 = (r55.ᲈᛵᲇᛶ & 2) == 0 ? 1 : i72;
                                        r1.ᲁᛱᲇᛳ(r20);
                                        if (i82 != 0) {
                                            iArr2 = iArr11;
                                            if ((r20.ᛶᛴᛵᲁ & 128) != 0) {
                                                r1.ᲇᲈᛱᛵ(r20.ᲈᛵᲇᛶ & 65535, r20);
                                                if (r20.ᲇᛲᛲᛳ != null) {
                                                    int i83 = 1;
                                                    while (true) {
                                                        int[] iArr13 = r20.ᲇᛲᛲᛳ;
                                                        i3 = i37;
                                                        if (i83 <= iArr13[i72]) {
                                                            r1.ᲇᲈᛱᛵ(iArr13[i83], r20);
                                                            i83++;
                                                            i37 = i3;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            iArr2 = iArr11;
                                        }
                                        i3 = i37;
                                    }
                                    int i84 = i59;
                                    while (i84 != 0) {
                                        int i85 = r55.ᛶᛲᲁᲀ;
                                        if (i85 == i80 || i85 == -1) {
                                            if (i85 != -1) {
                                                if (!z4 || z6) {
                                                    r54.ᛴᛱᛲᛵ(-1, r55.ᛲᛴᲁᛷ, r55.ᛸᛳᛶᲁ, r55.ᛵᛷᛶ, r55.ᲁᛵᲀᛵ);
                                                } else {
                                                    r1.ᛴᛱᛲᛵ(r55.ᲁᛱᲇᛳ, r55.ᲇᲈᛱᛵ, r55.ᛸᛳᛶᲁ, r55.ᛵᛷᛶ, r55.ᲁᛵᲀᛵ);
                                                }
                                                i26 = i72;
                                            } else {
                                                iArr12 = iArr12;
                                                i79 = i79;
                                                i26 = i76;
                                            }
                                            int i86 = i60;
                                            if (i84 < i86) {
                                                char[] cArr2 = r55.ᲇᛲᛲᛳ;
                                                ᲇᲈᲁᛱ[] r21 = r55.ᛲᛲᛸᲈ;
                                                if (z4) {
                                                    i27 = bArr2[i84] & 255;
                                                    i84++;
                                                } else {
                                                    r55.ᛶᛲᲁᲀ = -1;
                                                    i27 = 255;
                                                }
                                                r55.ᲇᲈᛱᛵ = i72;
                                                if (i27 < 64) {
                                                    r55.ᲁᛱᲇᛳ = b;
                                                    r55.ᛸᛳᛶᲁ = 0;
                                                    i60 = i86;
                                                    i30 = i26;
                                                    i29 = i84;
                                                    iArr7 = iArr12;
                                                } else {
                                                    if (i27 < 128) {
                                                        i28 = i27 - 64;
                                                        i60 = i86;
                                                        int i87 = i84;
                                                        iArr7 = iArr12;
                                                        i29 = ᛵᲇᛴᲇ(i87, r55.ᲁᛵᲀᛵ, 0, cArr2, r21);
                                                        r55.ᲁᛱᲇᛳ = (byte) 4;
                                                        r55.ᛸᛳᛶᲁ = 1;
                                                        i30 = i26;
                                                    } else {
                                                        i60 = i86;
                                                        int i88 = i84;
                                                        iArr7 = iArr12;
                                                        if (i27 < 247) {
                                                            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                                                            return;
                                                        }
                                                        i28 = ᛸᛳᛶᲁ(i88);
                                                        i29 = i88 + 2;
                                                        if (i27 == 247) {
                                                            i30 = i26;
                                                            i29 = ᛵᲇᛴᲇ(i29, r55.ᲁᛵᲀᛵ, 0, cArr2, r21);
                                                            r55.ᲁᛱᲇᛳ = (byte) 4;
                                                            r55.ᛸᛳᛶᲁ = 1;
                                                        } else {
                                                            i30 = i26;
                                                            if (i27 >= 248 && i27 < 251) {
                                                                r55.ᲁᛱᲇᛳ = (byte) 2;
                                                                int i89 = 251 - i27;
                                                                r55.ᲇᲈᛱᛵ = i89;
                                                                r55.ᛲᛴᲁᛷ -= i89;
                                                                r55.ᛸᛳᛶᲁ = 0;
                                                            } else if (i27 == 251) {
                                                                r55.ᲁᛱᲇᛳ = (byte) 3;
                                                                r55.ᛸᛳᛶᲁ = 0;
                                                            } else if (i27 < 255) {
                                                                int i90 = i27 - 251;
                                                                int i91 = z6 ? r55.ᛲᛴᲁᛷ : 0;
                                                                int i92 = i90;
                                                                while (i92 > 0) {
                                                                    i29 = ᛵᲇᛴᲇ(i29, r55.ᛵᛷᛶ, i91, cArr2, r21);
                                                                    i92--;
                                                                    i90 = i90;
                                                                    i91++;
                                                                }
                                                                int i93 = i90;
                                                                r55.ᲁᛱᲇᛳ = (byte) 1;
                                                                r55.ᲇᲈᛱᛵ = i93;
                                                                r55.ᛲᛴᲁᛷ += i93;
                                                                r55.ᛸᛳᛶᲁ = 0;
                                                            } else {
                                                                ᛲᲁᛱᛱ r22 = this;
                                                                int i94 = r22.ᛸᛳᛶᲁ(i29);
                                                                int i95 = i88 + 4;
                                                                r55.ᲁᛱᲇᛳ = (byte) 0;
                                                                r55.ᲇᲈᛱᛵ = i94;
                                                                r55.ᛲᛴᲁᛷ = i94;
                                                                for (int i96 = 0; i96 < i94; i96++) {
                                                                    i95 = r22.ᛵᲇᛴᲇ(i95, r55.ᛵᛷᛶ, i96, cArr2, r21);
                                                                }
                                                                int i97 = r22.ᛸᛳᛶᲁ(i95);
                                                                i29 = i95 + 2;
                                                                r55.ᛸᛳᛶᲁ = i97;
                                                                int i98 = 0;
                                                                while (i98 < i97) {
                                                                    i29 = r22.ᛵᲇᛴᲇ(i29, r55.ᲁᛵᲀᛵ, i98, cArr2, r21);
                                                                    i98++;
                                                                    r22 = this;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i27 = i28;
                                                }
                                                int i99 = i27 + 1 + r55.ᛶᛲᲁᲀ;
                                                r55.ᛶᛲᲁᲀ = i99;
                                                ᛶᛴᛵᲁ(i99, r21);
                                                iArr12 = iArr7;
                                                i76 = i30;
                                                b = 3;
                                                i72 = 0;
                                                i84 = i29;
                                            } else {
                                                iArr12 = iArr12;
                                                i60 = i86;
                                                i76 = i26;
                                                i84 = 0;
                                                b = 3;
                                                i72 = 0;
                                            }
                                            r1 = r54;
                                        } else {
                                            iArr3 = iArr12;
                                            i4 = i79;
                                            iArr4 = iArr2;
                                            if (i76 != 0) {
                                                if ((r55.ᲈᛵᲇᛶ & 8) != 0) {
                                                    r54.ᛴᛱᛲᛵ(256, 0, 0, null, null);
                                                    r1 = r54;
                                                } else {
                                                    r1 = r54;
                                                }
                                                i5 = 0;
                                            } else {
                                                r1 = r54;
                                                i84 = i84;
                                                r10 = r10;
                                                this = this;
                                                iArr3 = iArr3;
                                                i5 = i76;
                                            }
                                            i6 = bArr2[i4] & 255;
                                            switch (i6) {
                                                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 46:
                                                case 47:
                                                case 48:
                                                case 49:
                                                case 50:
                                                case 51:
                                                case 52:
                                                case 53:
                                                case 79:
                                                case 80:
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 84:
                                                case 85:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case 89:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case 93:
                                                case 94:
                                                case 95:
                                                case 96:
                                                case 97:
                                                case 98:
                                                case 99:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case 112:
                                                case 113:
                                                case 114:
                                                case 115:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case 123:
                                                case 124:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 133:
                                                case 134:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                case 140:
                                                case 141:
                                                case 142:
                                                case 143:
                                                case 144:
                                                case 145:
                                                case 146:
                                                case 147:
                                                case 148:
                                                case 149:
                                                case 150:
                                                case 151:
                                                case 152:
                                                case 172:
                                                case 173:
                                                case 174:
                                                case 175:
                                                case 176:
                                                case 177:
                                                case 190:
                                                case 191:
                                                case 194:
                                                case 195:
                                                    r1.ᲀᛵᛵᲁ(i6);
                                                    i7 = i4 + 1;
                                                    i20 = i5;
                                                    while (iArr4 != null && i77 < iArr4.length && i74 <= i80) {
                                                        if (i74 == i80) {
                                                            int i100 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i100), true), i100 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                        }
                                                        iArr6 = iArr3;
                                                        if (i24 < iArr6.length || i25 > i80) {
                                                        }
                                                        if (i25 == i80) {
                                                            int i102 = this.ᛲᛴᲁᛷ(r55, iArr6[i24]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i102), false), i102 + 2, true, cArr);
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 16:
                                                case 188:
                                                    r1.ᲁᲈᛳᛸ(i6, bArr2[i4 + 1]);
                                                    i7 = i4 + 2;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i103 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i103), true), i103 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i104 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i104;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 17:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    r1.ᲁᲈᛳᛸ(i6, this.ᛶᛲᲁᲀ(i4 + 1));
                                                    i7 = i4 + 3;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i105 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i105), true), i105 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i106 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i106;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 18:
                                                    r1.ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ(cArr, bArr2[i4 + 1] & 255));
                                                    i7 = i4 + 2;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i107 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i107), true), i107 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i108 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i108;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 19:
                                                case 20:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    r1.ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i4 + 1)));
                                                    i7 = i4 + 3;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i109 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i109), true), i109 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1010 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1010;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 54:
                                                case 55:
                                                case 56:
                                                case 57:
                                                case 58:
                                                case 169:
                                                    r1.ᲈᛴᛱᲇ(i6, bArr2[i4 + 1] & 255);
                                                    i7 = i4 + 2;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i1011 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011), true), i1011 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1012 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1012;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case 32:
                                                case 33:
                                                case 34:
                                                case 35:
                                                case 36:
                                                case 37:
                                                case 38:
                                                case 39:
                                                case 40:
                                                case 41:
                                                case 42:
                                                case 43:
                                                case 44:
                                                case 45:
                                                    int i110 = i6 - 26;
                                                    r1.ᲈᛴᛱᲇ((i110 >> 2) + 21, i110 & 3);
                                                    i7 = i4 + 1;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i1013 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1013), true), i1013 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1014 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1014;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 59:
                                                case 60:
                                                case 61:
                                                case 62:
                                                case 63:
                                                case 64:
                                                case 65:
                                                case 66:
                                                case 67:
                                                case 68:
                                                case 69:
                                                case 70:
                                                case 71:
                                                case 72:
                                                case 73:
                                                case 74:
                                                case 75:
                                                case 76:
                                                case 77:
                                                case 78:
                                                    int i111 = i6 - 59;
                                                    r1.ᲈᛴᛱᲇ((i111 >> 2) + 54, i111 & 3);
                                                    i7 = i4 + 1;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i1015 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1015), true), i1015 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1016 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1016;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 132:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    r1.ᛸᛳᛱᛷ(bArr2[i4 + 1] & 255, bArr2[i4 + 2]);
                                                    i7 = i4 + 3;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i1017 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1017), true), i1017 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1018 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1018;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 153:
                                                case 154:
                                                case 155:
                                                case 156:
                                                case 157:
                                                case 158:
                                                case 159:
                                                case 160:
                                                case 161:
                                                case 162:
                                                case 163:
                                                case 164:
                                                case 165:
                                                case 166:
                                                case 167:
                                                case 168:
                                                case 198:
                                                case 199:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    r1.ᛶᛲᲁᲀ(i6, r14[this.ᛶᛲᲁᲀ(i4 + 1) + i80]);
                                                    i7 = i4 + 3;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i1019 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1019), true), i1019 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i10110 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i10110;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 170:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    int i112 = (4 - (i80 & 3)) + i4;
                                                    ᲇᲈᲁᛱ r23 = r14[this.ᲀᛵᛵᲁ(i112) + i80];
                                                    int i113 = this.ᲀᛵᛵᲁ(i112 + 4);
                                                    int i114 = this.ᲀᛵᛵᲁ(i112 + 8);
                                                    i8 = i112 + 12;
                                                    i9 = (i114 - i113) + 1;
                                                    r15 = new ᲇᲈᲁᛱ[i9];
                                                    for (i10 = 0; i10 < i9; i10++) {
                                                        r15[i10] = r14[this.ᲀᛵᛵᲁ(i8) + i80];
                                                        i8 += 4;
                                                    }
                                                    r1.ᛵᲇᛴᲇ(i113, i114, r23, r15);
                                                    i7 = i8;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i10111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111), true), i10111 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i10112 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i10112;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 171:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    r43 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    int i115 = (4 - (i80 & 3)) + i4;
                                                    ᲇᲈᲁᛱ r24 = r14[this.ᲀᛵᛵᲁ(i115) + i80];
                                                    i11 = this.ᲀᛵᛵᲁ(i115 + 4);
                                                    i12 = i115 + 8;
                                                    iArr5 = new int[i11];
                                                    r5 = new ᲇᲈᲁᛱ[i11];
                                                    for (i13 = 0; i13 < i11; i13++) {
                                                        iArr5[i13] = this.ᲀᛵᛵᲁ(i12);
                                                        r5[i13] = r14[this.ᲀᛵᛵᲁ(i12 + 4) + i80];
                                                        i12 += 8;
                                                    }
                                                    r1.ᲇᛳᛸᛱ = r43.ᲇᛲᛲᛳ;
                                                    r43.ᛲᛲᛸᲈ(171);
                                                    int i116 = i12;
                                                    r43.ᲁᲈᲁᛶ(null, 0, (4 - (r43.ᲇᛲᛲᛳ % 4)) % 4);
                                                    z = true;
                                                    r24.ᛸᛲᛵᲁ(r43, r1.ᲇᛳᛸᛱ, true);
                                                    r43.ᛸᛳᛱᛷ(i11);
                                                    i14 = 0;
                                                    while (i14 < i11) {
                                                        r43.ᛸᛳᛱᛷ(iArr5[i14]);
                                                        r5[i14].ᛸᛲᛵᲁ(r43, r1.ᲇᛳᛸᛱ, z);
                                                        i14++;
                                                        z = true;
                                                    }
                                                    r1.ᲈᛶᛱᛳ(r24, r5);
                                                    i7 = i116;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i10113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10113), true), i10113 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i10114 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i10114;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 178:
                                                case 179:
                                                case 180:
                                                case 181:
                                                case 182:
                                                case 183:
                                                case 184:
                                                case 185:
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    r38 = r38;
                                                    ᛵᛴᲈᛲ r29 = r43;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    i15 = iArr8[this.ᛸᛳᛶᲁ(i4 + 1)];
                                                    int i117 = iArr8[this.ᛸᛳᛶᲁ(i15 + 2)];
                                                    str2 = this.ᲁᛱᲇᛳ(cArr, i15);
                                                    r43 = r29;
                                                    str3 = this.ᛵᛷᛶ(cArr, i117);
                                                    str4 = this.ᛵᛷᛶ(cArr, i117 + 2);
                                                    if (i6 < 182) {
                                                        r1.ᲇᛸᛵᛶ(i6, str2, str3, str4);
                                                        r38 = r38;
                                                    } else {
                                                        if (bArr2[i15 - 1] == 11) {
                                                            r0 = r1;
                                                            z2 = true;
                                                        } else {
                                                            r0 = r1;
                                                            z2 = false;
                                                        }
                                                        r0.ᲁᛵᲀᛵ(i6, str2, str3, str4, z2);
                                                        r1 = r0;
                                                        i6 = i6;
                                                    }
                                                    if (i6 == 185) {
                                                        i7 = i4 + 5;
                                                    } else {
                                                        i7 = i4 + 3;
                                                    }
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i10115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10115), true), i10115 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i10116 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i10116;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 186:
                                                    r4 = r38;
                                                    ᛵᛴᲈᛲ r30 = r43;
                                                    i38 = i38;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    int i118 = iArr8[this.ᛸᛳᛶᲁ(i4 + 1)];
                                                    int i119 = iArr8[this.ᛸᛳᛶᲁ(i118 + 2)];
                                                    String str7 = this.ᛵᛷᛶ(cArr, i119);
                                                    String str8 = this.ᛵᛷᛶ(cArr, i119 + 2);
                                                    int i120 = this.ᛴᛱᛲᛵ[this.ᛸᛳᛶᲁ(i118)];
                                                    ᲈᛸᛴᛵ r110 = (ᲈᛸᛴᛵ) this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i120));
                                                    i16 = this.ᛸᛳᛶᲁ(i120 + 2);
                                                    i73 = i73;
                                                    objArr = new Object[i16];
                                                    iArr3 = iArr3;
                                                    i17 = i120 + 4;
                                                    i36 = i36;
                                                    i18 = 0;
                                                    while (i18 < i16) {
                                                        objArr[i18] = this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i17));
                                                        i17 += 2;
                                                        i18++;
                                                        i16 = i16;
                                                    }
                                                    r1.ᲇᛳᛸᛱ = r30.ᲇᛲᛲᛳ;
                                                    r2 = r4.ᲇᛲᛲᛳ(18, r4.ᛶᛴᛵᲁ(r110, objArr).ᛶᛴᛵᲁ, str7, str8);
                                                    r30.ᲇᛸᛵᛶ(186, r2.ᛶᛴᛵᲁ);
                                                    r30.ᲀᛵᛵᲁ(0);
                                                    r3 = r1.ᛶᛵ;
                                                    if (r3 != null) {
                                                        if (b6 != 4 || b6 == 3) {
                                                            r3.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(186, 0, r2, r4);
                                                        } else {
                                                            int i121 = r2.ᛲᛲᛸᲈ;
                                                            if (i121 == 0) {
                                                                i121 = ᛷᲀᛲ.ᲇᛲᛲᛳ(r2.ᲇᛸᛵᛶ);
                                                                r2.ᛲᛲᛸᲈ = i121;
                                                            }
                                                            int i122 = r1.ᛴᛸᲁᛷ + ((i121 & 3) - (i121 >> 2)) + 1;
                                                            if (i122 > r1.ᛳᲁᲇ) {
                                                                r1.ᛳᲁᲇ = i122;
                                                            }
                                                            r1.ᛴᛸᲁᛷ = i122;
                                                        }
                                                    }
                                                    i7 = i4 + 5;
                                                    r43 = r30;
                                                    r38 = r4;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i10117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10117), true), i10117 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i10118 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i10118;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 187:
                                                case 189:
                                                case 192:
                                                case 193:
                                                    r6 = r38;
                                                    r7 = r43;
                                                    i38 = i38;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    r1.ᛸᛴᲈᛳ(i6, this.ᲁᛱᲇᛳ(cArr, i4 + 1));
                                                    i7 = i4 + 3;
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    i73 = i73;
                                                    r43 = r7;
                                                    r38 = r6;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i10119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10119), true), i10119 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101110 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101110;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 196:
                                                    r6 = r38;
                                                    r7 = r43;
                                                    i38 = i38;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    i19 = bArr2[i4 + 1] & 255;
                                                    if (i19 == 132) {
                                                        r1.ᛸᛳᛱᛷ(this.ᛸᛳᛶᲁ(i4 + 2), this.ᛶᛲᲁᲀ(i4 + 4));
                                                        i7 = i4 + 6;
                                                    } else {
                                                        r1.ᲈᛴᛱᲇ(i19, this.ᛸᛳᛶᲁ(i4 + 2));
                                                        i7 = i4 + 4;
                                                    }
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    i73 = i73;
                                                    r43 = r7;
                                                    r38 = r6;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i101111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111), true), i101111 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101112 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101112;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 197:
                                                    String str9 = this.ᲁᛱᲇᛳ(cArr, i4 + 1);
                                                    i21 = bArr2[i4 + 3] & 255;
                                                    r7 = r43;
                                                    r1.ᲇᛳᛸᛱ = r7.ᲇᛲᛲᛳ;
                                                    r6 = r38;
                                                    r8 = r6.ᲀᛵᛵᲁ(7, str9);
                                                    i38 = i38;
                                                    r7.ᲇᛸᛵᛶ(197, r8.ᛶᛴᛵᲁ);
                                                    r7.ᛲᛲᛸᲈ(i21);
                                                    r11 = r1.ᛶᛵ;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    if (r11 != null) {
                                                        if (b6 != 4 || b6 == 3) {
                                                            r11.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(197, i21, r8, r6);
                                                        } else {
                                                            r1.ᛴᛸᲁᛷ = (1 - i21) + r1.ᛴᛸᲁᛷ;
                                                        }
                                                    }
                                                    i7 = i4 + 4;
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    i73 = i73;
                                                    r43 = r7;
                                                    r38 = r6;
                                                    i20 = i5;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i101113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101113), true), i101113 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101114 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101114;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 200:
                                                case 201:
                                                    r1.ᛶᛲᲁᲀ(i6 - i73, r14[this.ᲀᛵᛵᲁ(i4 + 1) + i80]);
                                                    i7 = i4 + 5;
                                                    i20 = i5;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i101115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101115), true), i101115 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101116 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101116;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 202:
                                                case 203:
                                                case 204:
                                                case 205:
                                                case 206:
                                                case 207:
                                                case 208:
                                                case 209:
                                                case 210:
                                                case 211:
                                                case 212:
                                                case 213:
                                                case 214:
                                                case 215:
                                                case 216:
                                                case 217:
                                                case 218:
                                                case 219:
                                                    if (i6 < 218) {
                                                        i22 = i6 - 49;
                                                    } else {
                                                        i22 = i6 - 20;
                                                    }
                                                    r12 = r14[this.ᛸᛳᛶᲁ(i4 + 1) + i80];
                                                    if (i22 != 167 || i22 == 168) {
                                                        r1.ᛶᛲᲁᲀ(i22 + 33, r12);
                                                        i23 = i5;
                                                    } else {
                                                        r1.ᛶᛲᲁᲀ(i22 < 167 ? ((i22 + 1) ^ 1) - 1 : i22 ^ 1, ᛶᛴᛵᲁ(i80 + 3, r14));
                                                        r1.ᛶᛲᲁᲀ(200, r12);
                                                        i23 = 1;
                                                    }
                                                    i7 = i4 + 3;
                                                    i20 = i23;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i101117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101117), true), i101117 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i101118 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i101118;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                case 220:
                                                    r1.ᛶᛲᲁᲀ(200, r14[this.ᲀᛵᛵᲁ(i4 + 1) + i80]);
                                                    i7 = i4 + 5;
                                                    iArr3 = iArr3;
                                                    i36 = i36;
                                                    i77 = i77;
                                                    i74 = i74;
                                                    i20 = 1;
                                                    i38 = i38;
                                                    i73 = i73;
                                                    b6 = b6;
                                                    r14 = r14;
                                                    while (iArr4 != null) {
                                                        if (i74 == i80) {
                                                            int i101119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                            this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101119), true), i101119 + 2, true, cArr);
                                                        }
                                                        i77++;
                                                        i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                        i7 = i7;
                                                    }
                                                    int i1011110 = i7;
                                                    i24 = i78;
                                                    i25 = i75;
                                                    while (true) {
                                                        if (iArr3 == null) {
                                                            iArr6 = iArr3;
                                                            if (i24 < iArr6.length) {
                                                            }
                                                        } else {
                                                            iArr6 = iArr3;
                                                        }
                                                        i24++;
                                                        i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                        iArr3 = iArr6;
                                                        i77 = i77;
                                                        i20 = i20;
                                                        break;
                                                    }
                                                    r13 = this;
                                                    i76 = i20;
                                                    i56 = i81;
                                                    i59 = i84;
                                                    i37 = i3;
                                                    i73 = i73;
                                                    b = 3;
                                                    i72 = 0;
                                                    i75 = i25;
                                                    iArr11 = iArr4;
                                                    r43 = r43;
                                                    i79 = i1011110;
                                                    i77 = i77;
                                                    i36 = i36;
                                                    i78 = i24;
                                                    i74 = i74;
                                                    iArr12 = iArr6;
                                                    r14 = r14;
                                                    b6 = b6;
                                                    i38 = i38;
                                                    r38 = r38;
                                                    r10 = r10;
                                                    break;
                                                default:
                                                    throw new AssertionError();
                                            }
                                        }
                                    }
                                    iArr3 = iArr12;
                                    i4 = i79;
                                    iArr4 = iArr2;
                                    if (i76 != 0) {
                                        if ((r55.ᲈᛵᲇᛶ & 8) != 0) {
                                            r54.ᛴᛱᛲᛵ(256, 0, 0, null, null);
                                            r1 = r54;
                                        } else {
                                            r1 = r54;
                                        }
                                        i5 = 0;
                                    } else {
                                        r1 = r54;
                                        i84 = i84;
                                        r10 = r10;
                                        this = this;
                                        iArr3 = iArr3;
                                        i5 = i76;
                                    }
                                    i6 = bArr2[i4] & 255;
                                    switch (i6) {
                                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                        case 140:
                                        case 141:
                                        case 142:
                                        case 143:
                                        case 144:
                                        case 145:
                                        case 146:
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        case 151:
                                        case 152:
                                        case 172:
                                        case 173:
                                        case 174:
                                        case 175:
                                        case 176:
                                        case 177:
                                        case 190:
                                        case 191:
                                        case 194:
                                        case 195:
                                            r1.ᲀᛵᛵᲁ(i6);
                                            i7 = i4 + 1;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111), true), i1011111 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011112 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011112;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 16:
                                        case 188:
                                            r1.ᲁᲈᛳᛸ(i6, bArr2[i4 + 1]);
                                            i7 = i4 + 2;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011113), true), i1011113 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011114 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011114;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 17:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            r1.ᲁᲈᛳᛸ(i6, this.ᛶᛲᲁᲀ(i4 + 1));
                                            i7 = i4 + 3;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011115), true), i1011115 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011116 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011116;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 18:
                                            r1.ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ(cArr, bArr2[i4 + 1] & 255));
                                            i7 = i4 + 2;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011117), true), i1011117 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011118 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011118;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 19:
                                        case 20:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            r1.ᛲᛴᲁᛷ(this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i4 + 1)));
                                            i7 = i4 + 3;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011119), true), i1011119 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111110 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111110;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 169:
                                            r1.ᲈᛴᛱᲇ(i6, bArr2[i4 + 1] & 255);
                                            i7 = i4 + 2;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i10111111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111111), true), i10111111 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111112 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111112;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                            int i1110 = i6 - 26;
                                            r1.ᲈᛴᛱᲇ((i1110 >> 2) + 21, i1110 & 3);
                                            i7 = i4 + 1;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i10111113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111113), true), i10111113 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111114 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111114;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                            int i1111 = i6 - 59;
                                            r1.ᲈᛴᛱᲇ((i1111 >> 2) + 54, i1111 & 3);
                                            i7 = i4 + 1;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i10111115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111115), true), i10111115 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111116 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111116;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 132:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            r1.ᛸᛳᛱᛷ(bArr2[i4 + 1] & 255, bArr2[i4 + 2]);
                                            i7 = i4 + 3;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i10111117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111117), true), i10111117 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111118 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111118;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                        case 160:
                                        case 161:
                                        case 162:
                                        case 163:
                                        case 164:
                                        case 165:
                                        case 166:
                                        case 167:
                                        case 168:
                                        case 198:
                                        case 199:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            r1.ᛶᛲᲁᲀ(i6, r14[this.ᛶᛲᲁᲀ(i4 + 1) + i80]);
                                            i7 = i4 + 3;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i10111119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i10111119), true), i10111119 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i101111110 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i101111110;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 170:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            int i1112 = (4 - (i80 & 3)) + i4;
                                            ᲇᲈᲁᛱ r210 = r14[this.ᲀᛵᛵᲁ(i1112) + i80];
                                            int i1113 = this.ᲀᛵᛵᲁ(i1112 + 4);
                                            int i1114 = this.ᲀᛵᛵᲁ(i1112 + 8);
                                            i8 = i1112 + 12;
                                            i9 = (i1114 - i1113) + 1;
                                            r15 = new ᲇᲈᲁᛱ[i9];
                                            while (i10 < i9) {
                                                r15[i10] = r14[this.ᲀᛵᛵᲁ(i8) + i80];
                                                i8 += 4;
                                            }
                                            r1.ᛵᲇᛴᲇ(i1113, i1114, r210, r15);
                                            i7 = i8;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i101111111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111111), true), i101111111 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i101111112 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i101111112;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 171:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            r43 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            int i1115 = (4 - (i80 & 3)) + i4;
                                            ᲇᲈᲁᛱ r211 = r14[this.ᲀᛵᛵᲁ(i1115) + i80];
                                            i11 = this.ᲀᛵᛵᲁ(i1115 + 4);
                                            i12 = i1115 + 8;
                                            iArr5 = new int[i11];
                                            r5 = new ᲇᲈᲁᛱ[i11];
                                            while (i13 < i11) {
                                                iArr5[i13] = this.ᲀᛵᛵᲁ(i12);
                                                r5[i13] = r14[this.ᲀᛵᛵᲁ(i12 + 4) + i80];
                                                i12 += 8;
                                            }
                                            r1.ᲇᛳᛸᛱ = r43.ᲇᛲᛲᛳ;
                                            r43.ᛲᛲᛸᲈ(171);
                                            int i1116 = i12;
                                            r43.ᲁᲈᲁᛶ(null, 0, (4 - (r43.ᲇᛲᛲᛳ % 4)) % 4);
                                            z = true;
                                            r211.ᛸᛲᛵᲁ(r43, r1.ᲇᛳᛸᛱ, true);
                                            r43.ᛸᛳᛱᛷ(i11);
                                            i14 = 0;
                                            while (i14 < i11) {
                                                r43.ᛸᛳᛱᛷ(iArr5[i14]);
                                                r5[i14].ᛸᛲᛵᲁ(r43, r1.ᲇᛳᛸᛱ, z);
                                                i14++;
                                                z = true;
                                            }
                                            r1.ᲈᛶᛱᛳ(r211, r5);
                                            i7 = i1116;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i101111113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111113), true), i101111113 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i101111114 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i101111114;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 178:
                                        case 179:
                                        case 180:
                                        case 181:
                                        case 182:
                                        case 183:
                                        case 184:
                                        case 185:
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            r38 = r38;
                                            ᛵᛴᲈᛲ r212 = r43;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            i15 = iArr8[this.ᛸᛳᛶᲁ(i4 + 1)];
                                            int i1117 = iArr8[this.ᛸᛳᛶᲁ(i15 + 2)];
                                            str2 = this.ᲁᛱᲇᛳ(cArr, i15);
                                            r43 = r212;
                                            str3 = this.ᛵᛷᛶ(cArr, i1117);
                                            str4 = this.ᛵᛷᛶ(cArr, i1117 + 2);
                                            if (i6 < 182) {
                                                r1.ᲇᛸᛵᛶ(i6, str2, str3, str4);
                                                r38 = r38;
                                            } else {
                                                if (bArr2[i15 - 1] == 11) {
                                                    r0 = r1;
                                                    z2 = true;
                                                } else {
                                                    r0 = r1;
                                                    z2 = false;
                                                }
                                                r0.ᲁᛵᲀᛵ(i6, str2, str3, str4, z2);
                                                r1 = r0;
                                                i6 = i6;
                                            }
                                            if (i6 == 185) {
                                                i7 = i4 + 5;
                                            } else {
                                                i7 = i4 + 3;
                                            }
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i101111115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111115), true), i101111115 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i101111116 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i101111116;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 186:
                                            r4 = r38;
                                            ᛵᛴᲈᛲ r31 = r43;
                                            i38 = i38;
                                            b6 = b6;
                                            r14 = r14;
                                            int i1118 = iArr8[this.ᛸᛳᛶᲁ(i4 + 1)];
                                            int i1119 = iArr8[this.ᛸᛳᛶᲁ(i1118 + 2)];
                                            String str10 = this.ᛵᛷᛶ(cArr, i1119);
                                            String str11 = this.ᛵᛷᛶ(cArr, i1119 + 2);
                                            int i123 = this.ᛴᛱᛲᛵ[this.ᛸᛳᛶᲁ(i1118)];
                                            ᲈᛸᛴᛵ r111 = (ᲈᛸᛴᛵ) this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i123));
                                            i16 = this.ᛸᛳᛶᲁ(i123 + 2);
                                            i73 = i73;
                                            objArr = new Object[i16];
                                            iArr3 = iArr3;
                                            i17 = i123 + 4;
                                            i36 = i36;
                                            i18 = 0;
                                            while (i18 < i16) {
                                                objArr[i18] = this.ᛲᛲᛸᲈ(cArr, this.ᛸᛳᛶᲁ(i17));
                                                i17 += 2;
                                                i18++;
                                                i16 = i16;
                                            }
                                            r1.ᲇᛳᛸᛱ = r31.ᲇᛲᛲᛳ;
                                            r2 = r4.ᲇᛲᛲᛳ(18, r4.ᛶᛴᛵᲁ(r111, objArr).ᛶᛴᛵᲁ, str10, str11);
                                            r31.ᲇᛸᛵᛶ(186, r2.ᛶᛴᛵᲁ);
                                            r31.ᲀᛵᛵᲁ(0);
                                            r3 = r1.ᛶᛵ;
                                            if (r3 != null) {
                                                if (b6 != 4) {
                                                    r3.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(186, 0, r2, r4);
                                                } else {
                                                    r3.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(186, 0, r2, r4);
                                                }
                                            }
                                            i7 = i4 + 5;
                                            r43 = r31;
                                            r38 = r4;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i101111117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111117), true), i101111117 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i101111118 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i101111118;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 187:
                                        case 189:
                                        case 192:
                                        case 193:
                                            r6 = r38;
                                            r7 = r43;
                                            i38 = i38;
                                            b6 = b6;
                                            r14 = r14;
                                            r1.ᛸᛴᲈᛳ(i6, this.ᲁᛱᲇᛳ(cArr, i4 + 1));
                                            i7 = i4 + 3;
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            i73 = i73;
                                            r43 = r7;
                                            r38 = r6;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i101111119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i101111119), true), i101111119 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011111110 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011111110;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 196:
                                            r6 = r38;
                                            r7 = r43;
                                            i38 = i38;
                                            b6 = b6;
                                            r14 = r14;
                                            i19 = bArr2[i4 + 1] & 255;
                                            if (i19 == 132) {
                                                r1.ᛸᛳᛱᛷ(this.ᛸᛳᛶᲁ(i4 + 2), this.ᛶᛲᲁᲀ(i4 + 4));
                                                i7 = i4 + 6;
                                            } else {
                                                r1.ᲈᛴᛱᲇ(i19, this.ᛸᛳᛶᲁ(i4 + 2));
                                                i7 = i4 + 4;
                                            }
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            i73 = i73;
                                            r43 = r7;
                                            r38 = r6;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111111 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111111), true), i1011111111 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011111112 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011111112;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 197:
                                            String str12 = this.ᲁᛱᲇᛳ(cArr, i4 + 1);
                                            i21 = bArr2[i4 + 3] & 255;
                                            r7 = r43;
                                            r1.ᲇᛳᛸᛱ = r7.ᲇᛲᛲᛳ;
                                            r6 = r38;
                                            r8 = r6.ᲀᛵᛵᲁ(7, str12);
                                            i38 = i38;
                                            r7.ᲇᛸᛵᛶ(197, r8.ᛶᛴᛵᲁ);
                                            r7.ᛲᛲᛸᲈ(i21);
                                            r11 = r1.ᛶᛵ;
                                            b6 = b6;
                                            r14 = r14;
                                            if (r11 != null) {
                                                if (b6 != 4) {
                                                    r11.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(197, i21, r8, r6);
                                                } else {
                                                    r11.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(197, i21, r8, r6);
                                                }
                                            }
                                            i7 = i4 + 4;
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            i73 = i73;
                                            r43 = r7;
                                            r38 = r6;
                                            i20 = i5;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111113 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111113), true), i1011111113 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011111114 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011111114;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 200:
                                        case 201:
                                            r1.ᛶᛲᲁᲀ(i6 - i73, r14[this.ᲀᛵᛵᲁ(i4 + 1) + i80]);
                                            i7 = i4 + 5;
                                            i20 = i5;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111115 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111115), true), i1011111115 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011111116 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011111116;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 202:
                                        case 203:
                                        case 204:
                                        case 205:
                                        case 206:
                                        case 207:
                                        case 208:
                                        case 209:
                                        case 210:
                                        case 211:
                                        case 212:
                                        case 213:
                                        case 214:
                                        case 215:
                                        case 216:
                                        case 217:
                                        case 218:
                                        case 219:
                                            if (i6 < 218) {
                                                i22 = i6 - 49;
                                            } else {
                                                i22 = i6 - 20;
                                            }
                                            r12 = r14[this.ᛸᛳᛶᲁ(i4 + 1) + i80];
                                            if (i22 != 167) {
                                                r1.ᛶᛲᲁᲀ(i22 + 33, r12);
                                                i23 = i5;
                                            } else {
                                                r1.ᛶᛲᲁᲀ(i22 + 33, r12);
                                                i23 = i5;
                                            }
                                            i7 = i4 + 3;
                                            i20 = i23;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111117 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111117), true), i1011111117 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i1011111118 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i1011111118;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        case 220:
                                            r1.ᛶᛲᲁᲀ(200, r14[this.ᲀᛵᛵᲁ(i4 + 1) + i80]);
                                            i7 = i4 + 5;
                                            iArr3 = iArr3;
                                            i36 = i36;
                                            i77 = i77;
                                            i74 = i74;
                                            i20 = 1;
                                            i38 = i38;
                                            i73 = i73;
                                            b6 = b6;
                                            r14 = r14;
                                            while (iArr4 != null) {
                                                if (i74 == i80) {
                                                    int i1011111119 = this.ᛲᛴᲁᛷ(r55, iArr4[i77]);
                                                    this.ᛸᛳᛱᛷ(r1.ᛷᲈᛸᲀ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, this.ᛵᛷᛶ(cArr, i1011111119), true), i1011111119 + 2, true, cArr);
                                                }
                                                i77++;
                                                i74 = this.ᲇᛲᛲᛳ(iArr4, i77);
                                                i7 = i7;
                                            }
                                            int i10111111110 = i7;
                                            i24 = i78;
                                            i25 = i75;
                                            while (true) {
                                                if (iArr3 == null) {
                                                    iArr6 = iArr3;
                                                    if (i24 < iArr6.length) {
                                                    }
                                                } else {
                                                    iArr6 = iArr3;
                                                }
                                                i24++;
                                                i25 = this.ᲇᛲᛲᛳ(iArr6, i24);
                                                iArr3 = iArr6;
                                                i77 = i77;
                                                i20 = i20;
                                                break;
                                            }
                                            r13 = this;
                                            i76 = i20;
                                            i56 = i81;
                                            i59 = i84;
                                            i37 = i3;
                                            i73 = i73;
                                            b = 3;
                                            i72 = 0;
                                            i75 = i25;
                                            iArr11 = iArr4;
                                            r43 = r43;
                                            i79 = i10111111110;
                                            i77 = i77;
                                            i36 = i36;
                                            i78 = i24;
                                            i74 = i74;
                                            iArr12 = iArr6;
                                            r14 = r14;
                                            b6 = b6;
                                            i38 = i38;
                                            r38 = r38;
                                            r10 = r10;
                                            break;
                                        default:
                                            throw new AssertionError();
                                    }
                                }
                                ᛲᲁᛱᛱ r32 = r13;
                                int[] iArr14 = iArr11;
                                int i124 = i37;
                                ᛸᲀᲈᛷ r35 = r10;
                                int i125 = i36;
                                ᛴᛷᛵᲇ r112 = r38;
                                int i126 = i38;
                                byte b7 = b6;
                                ᲇᲈᲁᛱ[] r39 = r14;
                                int[] iArr15 = iArr12;
                                ᲇᲈᲁᛱ r33 = r39[i126];
                                if (r33 != null) {
                                    r1.ᲁᛱᲇᛳ(r33);
                                }
                                int i127 = i61;
                                if (i127 != 0 && (r55.ᲈᛵᲇᛶ & 2) == 0) {
                                    int i128 = i62;
                                    if (i128 != 0) {
                                        int i129 = r32.ᛸᛳᛶᲁ(i128) * 3;
                                        int[] iArr16 = new int[i129];
                                        int i130 = i128 + 2;
                                        while (i129 > 0) {
                                            iArr16[i129 - 1] = i130 + 6;
                                            iArr16[i129 - 2] = r32.ᛸᛳᛶᲁ(i130 + 8);
                                            i129 -= 3;
                                            iArr16[i129] = r32.ᛸᛳᛶᲁ(i130);
                                            i130 += 10;
                                        }
                                        iArr = iArr16;
                                    } else {
                                        iArr = null;
                                    }
                                    int i131 = r32.ᛸᛳᛶᲁ(i127);
                                    int i132 = i127 + 2;
                                    while (true) {
                                        int i133 = i131 - 1;
                                        if (i131 > 0) {
                                            int i134 = r32.ᛸᛳᛶᲁ(i132);
                                            int i135 = r32.ᛸᛳᛶᲁ(i132 + 2);
                                            String str13 = r32.ᛵᛷᛶ(cArr, i132 + 4);
                                            String str14 = r32.ᛵᛷᛶ(cArr, i132 + 6);
                                            int i136 = r32.ᛸᛳᛶᲁ(i132 + 8);
                                            int i137 = i132 + 10;
                                            if (iArr != null) {
                                                int i138 = 0;
                                                while (true) {
                                                    if (i138 >= iArr.length) {
                                                        str = null;
                                                    } else if (iArr[i138] == i134 && iArr[i138 + 1] == i136) {
                                                        str = r32.ᛵᛷᛶ(cArr, iArr[i138 + 2]);
                                                    } else {
                                                        i138 += 3;
                                                    }
                                                }
                                            } else {
                                                str = null;
                                            }
                                            ᲇᲈᲁᛱ r34 = r39[i134];
                                            ᲇᲈᲁᛱ r36 = r39[i134 + i135];
                                            if (str != null) {
                                                ᛵᛴᲈᛲ r40 = r1.ᛸᛳᛶᲁ;
                                                if (r40 == null) {
                                                    r40 = new ᛵᛴᲈᛲ();
                                                    r1.ᛸᛳᛶᲁ = r40;
                                                }
                                                r1.ᛵᛷᛶ++;
                                                r40.ᲀᛵᛵᲁ(r34.ᛸᛲᛵᲁ);
                                                r40.ᲀᛵᛵᲁ(r36.ᛸᛲᛵᲁ - r34.ᛸᛲᛵᲁ);
                                                r40.ᲀᛵᛵᲁ(r112.ᛸᛳᛱᛷ(str13));
                                                r40.ᲀᛵᛵᲁ(r112.ᛸᛳᛱᛷ(str));
                                                r40.ᲀᛵᛵᲁ(i136);
                                            }
                                            ᛵᛴᲈᛲ r41 = r1.ᲇᲈᛱᛵ;
                                            if (r41 == null) {
                                                r41 = new ᛵᛴᲈᛲ();
                                                r1.ᲇᲈᛱᛵ = r41;
                                            }
                                            r1.ᛲᛴᲁᛷ++;
                                            r41.ᲀᛵᛵᲁ(r34.ᛸᛲᛵᲁ);
                                            r41.ᲀᛵᛵᲁ(r36.ᛸᛲᛵᲁ - r34.ᛸᛲᛵᲁ);
                                            r41.ᲀᛵᛵᲁ(r112.ᛸᛳᛱᛷ(str13));
                                            r41.ᲀᛵᛵᲁ(r112.ᛸᛳᛱᛷ(str14));
                                            r41.ᲀᛵᛵᲁ(i136);
                                            if (b7 != 0) {
                                                char cCharAt2 = str14.charAt(0);
                                                int i139 = i136 + ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
                                                if (i139 > r1.ᛸᛳᛱᛷ) {
                                                    r1.ᛸᛳᛱᛷ = i139;
                                                }
                                            }
                                            i132 = i137;
                                            i131 = i133;
                                            iArr = iArr;
                                        }
                                    }
                                }
                                int i140 = 65;
                                if (iArr14 != null) {
                                    int length = iArr14.length;
                                    int i141 = 0;
                                    while (i141 < length) {
                                        int i142 = iArr14[i141];
                                        int i143 = r32.ᲇᛸᛵᛶ(i142);
                                        if (i143 == 64 || i143 == 65) {
                                            int i144 = r32.ᛲᛴᲁᛷ(r55, i142);
                                            r9 = this;
                                            r9.ᛸᛳᛱᛷ(r54.ᛵᛷᛶ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, r55.ᲀᛵᛵᲁ, r55.ᛷᲈᛸᲀ, r55.ᲁᲈᛳᛸ, r32.ᛵᛷᛶ(cArr, i144), true), i144 + 2, true, cArr);
                                        } else {
                                            r9 = r32;
                                        }
                                        i141++;
                                        r32 = r9;
                                        iArr14 = iArr14;
                                        i124 = i124;
                                    }
                                }
                                ᛲᲁᛱᛱ r44 = r32;
                                int i145 = i124;
                                if (iArr15 != null) {
                                    int length2 = iArr15.length;
                                    int i146 = 0;
                                    while (i146 < length2) {
                                        int i147 = iArr15[i146];
                                        int i148 = r44.ᲇᛸᛵᛶ(i147);
                                        if (i148 == 64 || i148 == i140) {
                                            int i149 = r44.ᛲᛴᲁᛷ(r55, i147);
                                            r44.ᛸᛳᛱᛷ(r54.ᛵᛷᛶ(r55.ᲁᲈᲁᛶ, r55.ᛸᛳᛱᛷ, r55.ᲀᛵᛵᲁ, r55.ᛷᲈᛸᲀ, r55.ᲁᲈᛳᛸ, r44.ᛵᛷᛶ(cArr, i149), false), i149 + 2, true, cArr);
                                        }
                                        i146++;
                                        i140 = 65;
                                    }
                                }
                                ᛸᲀᲈᛷ r45 = r35;
                                while (r45 != null) {
                                    ᛸᲀᲈᛷ r46 = (ᛸᲀᲈᛷ) r45.ᛸᛳᛱᛷ;
                                    r45.ᛸᛳᛱᛷ = r54.ᛵᛱᛲᛴ;
                                    r54.ᛵᛱᛲᛴ = r45;
                                    r45 = r46;
                                }
                                r54.ᛸᛳᛶᲁ(i125, i145);
                                return;
                            }
                            String str15 = r13.ᛵᛷᛶ(cArr, i58);
                            int i150 = 0;
                            int i151 = r13.ᲀᛵᛵᲁ(i58 + 2);
                            int i152 = i58;
                            int i153 = i152 + 6;
                            int i154 = i39;
                            if ("LocalVariableTable".equals(str15)) {
                                if ((r55.ᲈᛵᲇᛶ & 2) == 0) {
                                    int i155 = r13.ᛸᛳᛶᲁ(i153);
                                    int i156 = i152 + 8;
                                    while (true) {
                                        int i157 = i155 - 1;
                                        if (i155 > 0) {
                                            int i158 = r13.ᛸᛳᛶᲁ(i156);
                                            ᲇᲈᲁᛱ r310 = r18[i158];
                                            if (r310 == null) {
                                                if (r310 == null) {
                                                    r18[i158] = new ᲇᲈᲁᛱ();
                                                }
                                                i34 = i158;
                                                ᲇᲈᲁᛱ r113 = r18[i34];
                                                r113.ᛶᛴᛵᲁ = (short) (r113.ᛶᛴᛵᲁ | 1);
                                            } else {
                                                i34 = i158;
                                            }
                                            int i159 = r13.ᛸᛳᛶᲁ(i156 + 2) + i34;
                                            ᲇᲈᲁᛱ r114 = r18[i159];
                                            if (r114 == null) {
                                                if (r114 == null) {
                                                    r18[i159] = new ᲇᲈᲁᛱ();
                                                }
                                                ᲇᲈᲁᛱ r115 = r18[i159];
                                                r115.ᛶᛴᛵᲁ = (short) (r115.ᛶᛴᛵᲁ | 1);
                                            }
                                            i156 += 10;
                                            i155 = i157;
                                        } else {
                                            i61 = i153;
                                        }
                                    }
                                }
                            } else if ("LocalVariableTypeTable".equals(str15)) {
                                i62 = i153;
                            } else {
                                if (!"LineNumberTable".equals(str15)) {
                                    b2 = b3;
                                    r42 = r16;
                                    r37 = r17;
                                    if ("RuntimeVisibleTypeAnnotations".equals(str15)) {
                                        iArr9 = r13.ᲇᲈᛱᛵ(r54, r55, i153, z3);
                                    } else if ("RuntimeInvisibleTypeAnnotations".equals(str15)) {
                                        iArr10 = r13.ᲇᲈᛱᛵ(r54, r55, i153, false);
                                    } else if ("StackMapTable".equals(str15)) {
                                        if ((r55.ᲈᛵᲇᛶ & 4) == 0) {
                                            i59 = i152 + 8;
                                            i60 = i153 + i151;
                                        }
                                    } else if (!"StackMap".equals(str15)) {
                                        ᛸᲀᲈᛷ r47 = r13.ᛸᛲᛵᲁ(r55.ᛶᛴᛵᲁ, str15, i153, i151);
                                        r47.ᛸᛳᛱᛷ = r19;
                                        r19 = r47;
                                    } else if ((r55.ᲈᛵᲇᛶ & 4) == 0) {
                                        i59 = i152 + 8;
                                        i60 = i153 + i151;
                                        z4 = false;
                                    }
                                } else if ((r55.ᲈᛵᲇᛶ & 2) == 0) {
                                    int i160 = r13.ᛸᛳᛶᲁ(i153);
                                    int i161 = i152 + 8;
                                    while (true) {
                                        int i162 = i160 - 1;
                                        if (i160 > 0) {
                                            int i163 = r13.ᛸᛳᛶᲁ(i161);
                                            int i164 = r13.ᛸᛳᛶᲁ(i161 + 2);
                                            int i165 = i161 + 4;
                                            ᲇᲈᲁᛱ r311 = r18[i163];
                                            if (r311 == null) {
                                                if (r311 == null) {
                                                    r18[i163] = new ᲇᲈᲁᛱ();
                                                }
                                                ᲇᲈᲁᛱ r116 = r18[i163];
                                                r116.ᛶᛴᛵᲁ = (short) (r116.ᛶᛴᛵᲁ | 1);
                                            }
                                            ᲇᲈᲁᛱ r48 = r18[i163];
                                            short s = r48.ᛶᛴᛵᲁ;
                                            ᛴᛷᛵᲇ r312 = r17;
                                            if ((s & 128) == 0) {
                                                r48.ᛶᛴᛵᲁ = (short) (s | 128);
                                                r48.ᲈᛵᲇᛶ = (short) i164;
                                                r16 = r16;
                                            } else {
                                                int[] iArr17 = r48.ᲇᛲᛲᛳ;
                                                int i166 = i50;
                                                if (iArr17 == null) {
                                                    iArr17 = new int[i166];
                                                    r48.ᲇᛲᛲᛳ = iArr17;
                                                }
                                                int i167 = iArr17[i150] + 1;
                                                iArr17[i150] = i167;
                                                if (i167 >= iArr17.length) {
                                                    int[] iArr18 = new int[iArr17.length + 4];
                                                    int i168 = i150;
                                                    System.arraycopy(iArr17, i168, iArr18, i168, iArr17.length);
                                                    r48.ᲇᛲᛲᛳ = iArr18;
                                                    iArr17 = iArr18;
                                                }
                                                iArr17[i167] = i164;
                                            }
                                            i160 = i162;
                                            r17 = r312;
                                            i161 = i165;
                                            b3 = b3;
                                            r16 = r16;
                                            i50 = 4;
                                            i150 = 0;
                                        }
                                    }
                                }
                                i58 = i153 + i151;
                                i57 = i63;
                                i39 = i154;
                                r17 = r37;
                                b3 = b2;
                                r16 = r42;
                                z3 = true;
                                i50 = 4;
                            }
                            b2 = b3;
                            r42 = r16;
                            r37 = r17;
                            i58 = i153 + i151;
                            i57 = i63;
                            i39 = i154;
                            r17 = r37;
                            b3 = b2;
                            r16 = r42;
                            z3 = true;
                            i50 = 4;
                        }
                    }
                }
            }
        }
    }

    public final String ᛵᛷᛶ(char[] cArr, int i) {
        int i2 = ᛸᛳᛶᲁ(i);
        if (i == 0 || i2 == 0) {
            return null;
        }
        return ᲁᛵᲀᛵ(cArr, i2);
    }

    public final int ᛵᲇᛴᲇ(int i, Object[] objArr, int i2, char[] cArr, ᲇᲈᲁᛱ[] r9) {
        int i3 = i + 1;
        switch (this.ᲈᛵᲇᛶ[i] & 255) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                objArr[i2] = 0;
                return i3;
            case 1:
                objArr[i2] = 1;
                return i3;
            case 2:
                objArr[i2] = 2;
                return i3;
            case 3:
                objArr[i2] = 3;
                return i3;
            case 4:
                objArr[i2] = 4;
                return i3;
            case 5:
                objArr[i2] = 5;
                return i3;
            case 6:
                objArr[i2] = 6;
                return i3;
            case 7:
                objArr[i2] = ᲁᛱᲇᛳ(cArr, i3);
                break;
            case 8:
                objArr[i2] = ᛶᛴᛵᲁ(ᛸᛳᛶᲁ(i3), r9);
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return 0;
        }
        return i + 3;
    }

    public final short ᛶᛲᲁᲀ(int i) {
        byte[] bArr = this.ᲈᛵᲇᛶ;
        return (short) (((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
    }

    public final long ᛷᲈᛸᲀ(int i) {
        return (((long) ᲀᛵᛵᲁ(i)) << 32) | (((long) ᲀᛵᛵᲁ(i + 4)) & 4294967295L);
    }

    public final ᛸᲀᲈᛷ ᛸᛲᛵᲁ(ᛸᲀᲈᛷ[] r7, String str, int i, int i2) {
        int length = r7.length;
        int i3 = 0;
        while (true) {
            byte[] bArr = this.ᲈᛵᲇᛶ;
            if (i3 >= length) {
                ᛸᲀᲈᛷ r6 = new ᛸᲀᲈᛷ(str);
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                ᛵᛴᲈᛲ r8 = new ᛵᛴᲈᛲ(false);
                r8.ᲈᛵᲇᛶ = bArr2;
                r8.ᲇᛲᛲᛳ = i2;
                r6.ᛲᛲᛸᲈ = r8;
                return r6;
            }
            ᛸᲀᲈᛷ r4 = r7[i3];
            if (((String) r4.ᲁᲈᲁᛶ).equals(str)) {
                ᛸᲀᲈᛷ r9 = new ᛸᲀᲈᛷ((String) r4.ᲁᲈᲁᛶ);
                byte[] bArr3 = new byte[i2];
                System.arraycopy(bArr, i, bArr3, 0, i2);
                ᛵᛴᲈᛲ r10 = new ᛵᛴᲈᛲ(false);
                r10.ᲈᛵᲇᛶ = bArr3;
                r10.ᲇᛲᛲᛳ = i2;
                r9.ᛲᛲᛸᲈ = r10;
                return r9;
            }
            i3++;
        }
    }

    public final int ᛸᛳᛱᛷ(ᛷᲀᛶᛳ r2, int i, boolean z, char[] cArr) {
        int i2 = ᛸᛳᛶᲁ(i);
        int i3 = i + 2;
        if (!z) {
            while (true) {
                int i4 = i2 - 1;
                if (i2 <= 0) {
                    break;
                }
                i3 = ᲁᲈᲁᛶ(r2, i3, null, cArr);
                i2 = i4;
            }
        } else {
            while (true) {
                int i5 = i2 - 1;
                if (i2 <= 0) {
                    break;
                }
                i3 = ᲁᲈᲁᛶ(r2, i3 + 2, ᛵᛷᛶ(cArr, i3), cArr);
                i2 = i5;
            }
        }
        if (r2 != null) {
            r2.ᲁᲈᛳᛸ();
        }
        return i3;
    }

    public final int ᛸᛳᛶᲁ(int i) {
        byte[] bArr = this.ᲈᛵᲇᛶ;
        return ((bArr[i] & 255) << 8) | (bArr[i + 1] & 255);
    }

    public final int ᲀᛵᛵᲁ(int i) {
        byte[] bArr = this.ᲈᛵᲇᛶ;
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public final String ᲁᛱᲇᛳ(char[] cArr, int i) {
        return ᛵᛷᛶ(cArr, this.ᲇᛲᛲᛳ[ᛸᛳᛶᲁ(i)]);
    }

    public final String ᲁᛵᲀᛵ(char[] cArr, int i) {
        String[] strArr = this.ᛸᛲᛵᲁ;
        String str = strArr[i];
        if (str != null) {
            return str;
        }
        int i2 = this.ᲇᛲᛲᛳ[i];
        String str2 = ᲈᛶᛱᛳ(cArr, i2 + 2, ᛸᛳᛶᲁ(i2));
        strArr[i] = str2;
        return str2;
    }

    public final void ᲁᲈᛳᛸ(ᛵᛸᛳᛸ r8, ᛸᛷ r9, int i, boolean z) {
        ᛷᲀᛶᛳ r2;
        int i2 = i + 1;
        int i3 = this.ᲈᛵᲇᛶ[i] & 255;
        if (z) {
            r8.ᲁᛵᛵᛶ = i3;
        } else {
            r8.ᛱᛸᛷᛸ = i3;
        }
        char[] cArr = r9.ᲇᛲᛲᛳ;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = ᛸᛳᛶᲁ(i2);
            i2 += 2;
            while (true) {
                int i6 = i5 - 1;
                if (i5 > 0) {
                    String str = ᛵᛷᛶ(cArr, i2);
                    int i7 = i2 + 2;
                    ᛴᛷᛵᲇ r4 = r8.ᲈᛵᲇᛶ;
                    String str2 = r8.ᛲᛲᛸᲈ;
                    if (z) {
                        ᛷᲀᛶᛳ[] r6 = r8.ᲇᲀᛴᛸ;
                        if (r6 == null) {
                            r6 = new ᛷᲀᛶᛳ[ᛷᲀᛲ.ᲈᛵᲇᛶ(str2)];
                            r8.ᲇᲀᛴᛸ = r6;
                        }
                        r2 = ᛷᲀᛶᛳ.ᲇᛸᛵᛶ(r4, str, r6[i4]);
                        r6[i4] = r2;
                    } else {
                        ᛷᲀᛶᛳ[] r7 = r8.ᲇᛵᲀᛷ;
                        if (r7 == null) {
                            r7 = new ᛷᲀᛶᛳ[ᛷᲀᛲ.ᲈᛵᲇᛶ(str2)];
                            r8.ᲇᛵᲀᛷ = r7;
                        }
                        r2 = ᛷᲀᛶᛳ.ᲇᛸᛵᛶ(r4, str, r7[i4]);
                        r7[i4] = r2;
                    }
                    i2 = ᛸᛳᛱᛷ(r2, i7, true, cArr);
                    i5 = i6;
                }
            }
        }
    }

    public final int ᲁᲈᲁᛶ(ᛷᲀᛶᛳ r18, int i, String str, char[] cArr) {
        int i2 = 0;
        byte[] bArr = this.ᲈᛵᲇᛶ;
        if (r18 == null) {
            int i3 = bArr[i] & 255;
            if (i3 == 64) {
                return ᛸᛳᛱᛷ(null, i + 3, true, cArr);
            }
            if (i3 != 91) {
                return i3 != 101 ? i + 3 : i + 5;
            }
            return ᛸᛳᛱᛷ(null, i + 1, false, cArr);
        }
        boolean z = r18.ᲇᛲᛲᛳ;
        ᛴᛷᛵᲇ r12 = (ᛴᛷᛵᲇ) r18.ᛸᛲᛵᲁ;
        ᛵᛴᲈᛲ r13 = (ᛵᛴᲈᛲ) r18.ᲇᛸᛵᛶ;
        int i4 = i + 1;
        int i5 = bArr[i] & 255;
        if (i5 == 64) {
            String str2 = ᛵᛷᛶ(cArr, i4);
            r18.ᲈᛵᲇᛶ++;
            if (z) {
                r13.ᲀᛵᛵᲁ(r12.ᛸᛳᛱᛷ(str));
            }
            r13.ᲇᛸᛵᛶ(64, r12.ᛸᛳᛱᛷ(str2));
            r13.ᲀᛵᛵᲁ(0);
            return ᛸᛳᛱᛷ(new ᛷᲀᛶᛳ(r12, true, r13, (ᛷᲀᛶᛳ) null), i + 3, true, cArr);
        }
        if (i5 != 70) {
            int[] iArr = this.ᲇᛲᛲᛳ;
            if (i5 == 83) {
                r18.ᲀᛵᛵᲁ(Short.valueOf((short) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i4)])), str);
                return i + 3;
            }
            if (i5 == 99) {
                String str3 = ᛵᛷᛶ(cArr, i4);
                r18.ᲀᛵᛵᲁ(ᛷᲀᛲ.ᲁᲈᲁᛶ(str3, 0, str3.length()), str);
                return i + 3;
            }
            if (i5 == 101) {
                String str4 = ᛵᛷᛶ(cArr, i4);
                String str5 = ᛵᛷᛶ(cArr, i + 3);
                r18.ᲈᛵᲇᛶ++;
                if (z) {
                    r13.ᲀᛵᛵᲁ(r12.ᛸᛳᛱᛷ(str));
                }
                r13.ᲇᛸᛵᛶ(101, r12.ᛸᛳᛱᛷ(str4));
                r13.ᲀᛵᛵᲁ(r12.ᛸᛳᛱᛷ(str5));
                return i + 5;
            }
            if (i5 == 115) {
                r18.ᲀᛵᛵᲁ(ᛵᛷᛶ(cArr, i4), str);
                return i + 3;
            }
            if (i5 != 73 && i5 != 74) {
                if (i5 == 90) {
                    r18.ᲀᛵᛵᲁ(ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i4)]) == 0 ? Boolean.FALSE : Boolean.TRUE, str);
                    return i + 3;
                }
                if (i5 == 91) {
                    int i6 = ᛸᛳᛶᲁ(i4);
                    int i7 = i + 3;
                    if (i6 == 0) {
                        return ᛸᛳᛱᛷ(r18.ᛷᲈᛸᲀ(str), i4, false, cArr);
                    }
                    int i8 = bArr[i7] & 255;
                    if (i8 == 70) {
                        float[] fArr = new float[i6];
                        while (i2 < i6) {
                            fArr[i2] = Float.intBitsToFloat(ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]));
                            i7 += 3;
                            i2++;
                        }
                        r18.ᲀᛵᛵᲁ(fArr, str);
                        return i7;
                    }
                    if (i8 == 83) {
                        short[] sArr = new short[i6];
                        while (i2 < i6) {
                            sArr[i2] = (short) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]);
                            i7 += 3;
                            i2++;
                        }
                        r18.ᲀᛵᛵᲁ(sArr, str);
                        return i7;
                    }
                    if (i8 == 90) {
                        boolean[] zArr = new boolean[i6];
                        for (int i9 = 0; i9 < i6; i9++) {
                            zArr[i9] = ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]) != 0;
                            i7 += 3;
                        }
                        r18.ᲀᛵᛵᲁ(zArr, str);
                        return i7;
                    }
                    if (i8 == 73) {
                        int[] iArr2 = new int[i6];
                        while (i2 < i6) {
                            iArr2[i2] = ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]);
                            i7 += 3;
                            i2++;
                        }
                        r18.ᲀᛵᛵᲁ(iArr2, str);
                        return i7;
                    }
                    if (i8 == 74) {
                        long[] jArr = new long[i6];
                        while (i2 < i6) {
                            jArr[i2] = ᛷᲈᛸᲀ(iArr[ᛸᛳᛶᲁ(i7 + 1)]);
                            i7 += 3;
                            i2++;
                        }
                        r18.ᲀᛵᛵᲁ(jArr, str);
                        return i7;
                    }
                    switch (i8) {
                        case 66:
                            byte[] bArr2 = new byte[i6];
                            while (i2 < i6) {
                                bArr2[i2] = (byte) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]);
                                i7 += 3;
                                i2++;
                            }
                            r18.ᲀᛵᛵᲁ(bArr2, str);
                            return i7;
                        case 67:
                            char[] cArr2 = new char[i6];
                            while (i2 < i6) {
                                cArr2[i2] = (char) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i7 + 1)]);
                                i7 += 3;
                                i2++;
                            }
                            r18.ᲀᛵᛵᲁ(cArr2, str);
                            return i7;
                        case 68:
                            double[] dArr = new double[i6];
                            while (i2 < i6) {
                                dArr[i2] = Double.longBitsToDouble(ᛷᲈᛸᲀ(iArr[ᛸᛳᛶᲁ(i7 + 1)]));
                                i7 += 3;
                                i2++;
                            }
                            r18.ᲀᛵᛵᲁ(dArr, str);
                            return i7;
                        default:
                            return ᛸᛳᛱᛷ(r18.ᛷᲈᛸᲀ(str), i4, false, cArr);
                    }
                }
                switch (i5) {
                    case 66:
                        r18.ᲀᛵᛵᲁ(Byte.valueOf((byte) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i4)])), str);
                        return i + 3;
                    case 67:
                        r18.ᲀᛵᛵᲁ(Character.valueOf((char) ᲀᛵᛵᲁ(iArr[ᛸᛳᛶᲁ(i4)])), str);
                        return i + 3;
                    case 68:
                        break;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                        return 0;
                }
            }
        }
        r18.ᲀᛵᛵᲁ(ᛲᛲᛸᲈ(cArr, ᛸᛳᛶᲁ(i4)), str);
        return i + 3;
    }

    public final int ᲇᛲᛲᛳ(int[] iArr, int i) {
        if (iArr == null || i >= iArr.length || ᲇᛸᛵᛶ(iArr[i]) < 67) {
            return -1;
        }
        return ᛸᛳᛶᲁ(iArr[i] + 1);
    }

    public final int ᲇᛸᛵᛶ(int i) {
        return this.ᲈᛵᲇᛶ[i] & 255;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c A[FALL_THROUGH] */
    public final int[] ᲇᲈᛱᛵ(ᛵᛸᛳᛸ r12, ᛸᛷ r13, int i, boolean z) {
        int i2;
        ᛷᲀᛶᛳ r14;
        char[] cArr = r13.ᲇᛲᛲᛳ;
        int i3 = ᛸᛳᛶᲁ(i);
        int[] iArr = new int[i3];
        int i4 = i + 2;
        for (int i5 = 0; i5 < i3; i5++) {
            iArr[i5] = i4;
            int i6 = ᲀᛵᛵᲁ(i4);
            int i7 = i6 >>> 24;
            if (i7 != 23) {
                switch (i7) {
                    default:
                        switch (i7) {
                            case 64:
                            case 65:
                                int i8 = ᛸᛳᛶᲁ(i4 + 1);
                                i2 = i4 + 3;
                                while (true) {
                                    int i9 = i8 - 1;
                                    if (i8 > 0) {
                                        int i10 = ᛸᛳᛶᲁ(i2);
                                        int i11 = ᛸᛳᛶᲁ(i2 + 2);
                                        i2 += 6;
                                        ᛶᛴᛵᲁ(i10, r13.ᛲᛲᛸᲈ);
                                        ᛶᛴᛵᲁ(i10 + i11, r13.ᛲᛲᛸᲈ);
                                        i8 = i9;
                                    }
                                    break;
                                }
                                break;
                            case 66:
                            case 67:
                            case 68:
                            case 69:
                            case 70:
                                break;
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                                i2 = i4 + 4;
                                break;
                            default:
                                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                                return null;
                        }
                    case 16:
                    case 17:
                    case 18:
                        i2 = i4 + 3;
                        break;
                }
            } else {
                i2 = i4 + 3;
            }
            int i12 = ᲇᛸᛵᛶ(i2);
            if (i7 == 66) {
                ᛵᛴᲈᛲ r7 = i12 != 0 ? new ᛵᛴᲈᛲ(i2, this.ᲈᛵᲇᛶ) : null;
                int i13 = (i12 << 1) + 1 + i2;
                String str = ᛵᛷᛶ(cArr, i13);
                int i14 = i13 + 2;
                int i15 = i6 & (-256);
                ᛴᛷᛵᲇ r5 = r12.ᲈᛵᲇᛶ;
                if (z) {
                    r14 = ᛷᲀᛶᛳ.ᛸᛲᛵᲁ(r5, i15, r7, str, r12.ᛵᲇᛴᲇ);
                    r12.ᛵᲇᛴᲇ = r14;
                } else {
                    r14 = ᛷᲀᛶᛳ.ᛸᛲᛵᲁ(r5, i15, r7, str, r12.ᛸᛴᲈᛳ);
                    r12.ᛸᛴᲈᛳ = r14;
                }
                i4 = ᛸᛳᛱᛷ(r14, i14, true, cArr);
            } else {
                i4 = ᛸᛳᛱᛷ(null, (i12 << 1) + 3 + i2, true, cArr);
            }
        }
        return iArr;
    }

    public final int ᲈᛵᲇᛶ() {
        int i = this.ᛶᛴᛵᲁ;
        int i2 = i + 8 + (ᛸᛳᛶᲁ(i + 6) << 1);
        int i3 = ᛸᛳᛶᲁ(i2);
        int i4 = i2 + 2;
        while (true) {
            int i5 = i3 - 1;
            if (i3 <= 0) {
                break;
            }
            int i6 = ᛸᛳᛶᲁ(i4 + 6);
            i4 += 8;
            while (true) {
                int i7 = i6 - 1;
                if (i6 > 0) {
                    i4 += ᲀᛵᛵᲁ(i4 + 2) + 6;
                    i6 = i7;
                }
            }
            i3 = i5;
        }
        int i8 = ᛸᛳᛶᲁ(i4);
        int i9 = i4 + 2;
        while (true) {
            int i10 = i8 - 1;
            if (i8 <= 0) {
                return i9 + 2;
            }
            int i11 = ᛸᛳᛶᲁ(i9 + 6);
            i9 += 8;
            while (true) {
                int i12 = i11 - 1;
                if (i11 > 0) {
                    i9 += ᲀᛵᛵᲁ(i9 + 2) + 6;
                    i11 = i12;
                }
            }
            i8 = i10;
        }
    }

    public final String ᲈᛶᛱᛳ(char[] cArr, int i, int i2) {
        int i3;
        int i4 = i2 + i;
        int i5 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte[] bArr = this.ᲈᛵᲇᛶ;
            byte b = bArr[i];
            if ((b & 128) == 0) {
                cArr[i5] = (char) (b & 127);
                i5++;
                i = i6;
            } else {
                if ((b & 224) == 192) {
                    i3 = i5 + 1;
                    i += 2;
                    cArr[i5] = (char) (((b & 31) << 6) + (bArr[i6] & 63));
                } else {
                    i3 = i5 + 1;
                    int i7 = i + 2;
                    i += 3;
                    cArr[i5] = (char) (((b & 15) << 12) + ((bArr[i6] & 63) << 6) + (bArr[i7] & 63));
                }
                i5 = i3;
            }
        }
        return new String(cArr, 0, i5);
    }
}
