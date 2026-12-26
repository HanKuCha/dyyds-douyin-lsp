package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛷᛵᛷ {
    public short ᛲᛲᛸᲈ;
    public short ᛴᛱᛲᛵ;
    public ᲇᲈᲁᛱ ᛶᛴᛵᲁ;
    public int[] ᛸᛲᛵᲁ;
    public int[] ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;
    public int[] ᲇᛲᛲᛳ;
    public int[] ᲇᛸᛵᛶ;
    public int[] ᲈᛵᲇᛶ;

    public ᛷᛵᛷ(ᲇᲈᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public static int ᛸᛲᛵᲁ(ᛴᛷᛵᲇ r17, String str, int i) {
        int i2;
        char cCharAt = str.charAt(i);
        if (cCharAt == 'F') {
            return 4194306;
        }
        if (cCharAt == 'L') {
            return r17.ᛷᲈᛸᲀ(str.substring(i + 1, str.length() - 1)) | 8388608;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return 4194308;
                }
                if (cCharAt != 'Z') {
                    if (cCharAt == '[') {
                        int i3 = i + 1;
                        while (str.charAt(i3) == '[') {
                            i3++;
                        }
                        char cCharAt2 = str.charAt(i3);
                        if (cCharAt2 == 'F') {
                            i2 = 4194306;
                        } else if (cCharAt2 == 'L') {
                            i2 = r17.ᛷᲈᛸᲀ(str.substring(i3 + 1, str.length() - 1)) | 8388608;
                        } else if (cCharAt2 == 'S') {
                            i2 = 4194316;
                        } else if (cCharAt2 == 'Z') {
                            i2 = 4194313;
                        } else if (cCharAt2 == 'I') {
                            i2 = 4194305;
                        } else if (cCharAt2 != 'J') {
                            switch (cCharAt2) {
                                case 'B':
                                    i2 = 4194314;
                                    break;
                                case 'C':
                                    i2 = 4194315;
                                    break;
                                case 'D':
                                    i2 = 4194307;
                                    break;
                                default:
                                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Invalid descriptor fragment: ".concat(str.substring(i3)));
                                    return 0;
                            }
                        } else {
                            i2 = 4194308;
                        }
                        return ((i3 - i) << 26) | i2;
                    }
                    switch (cCharAt) {
                        case 'B':
                        case 'C':
                            break;
                        case 'D':
                            return 4194307;
                        default:
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Invalid descriptor: ".concat(str.substring(i)));
                            return 0;
                    }
                }
            }
        }
        return 4194305;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0045  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x011f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x007d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0107, code lost:
    
        if (r1 == 8388608) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean ᲁᲈᲁᛶ(ᛴᛷᛵᲇ r19, int i, int[] iArr, int i2) {
        int i3;
        int i4;
        String strReplace;
        int i5;
        int i6;
        int iMin;
        int i7;
        int i8;
        int i9;
        long j;
        long j2;
        long j3;
        int i10;
        ᲇᲇᛶᛴ r8;
        String str;
        String str2;
        Class<?> cls;
        Class<?> cls2;
        int i11;
        int i12 = i;
        int i13 = iArr[i2];
        if (i13 != i12) {
            if ((67108863 & i12) != 4194309) {
                if (i13 == 0) {
                    iArr[i2] = i12;
                    return true;
                }
                i3 = i13 & (-67108864);
                i4 = 4194304;
                if (i3 == 0 || (i13 & 62914560) == 8388608) {
                    if (i12 != 4194309) {
                        strReplace = "java/lang/Object";
                        if ((i12 & (-4194304)) != ((-4194304) & i13)) {
                            i5 = i12 & (-67108864);
                            i6 = i12 & 62914560;
                            if (i5 != 0) {
                                if (i6 != 8388608) {
                                    i5 -= 67108864;
                                }
                            }
                            if (i3 != 0 && (62914560 & i13) != 8388608) {
                                i3 -= 67108864;
                            }
                            iMin = Math.min(i5, i3) | 8388608;
                            i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                            i4 = iMin | i7;
                        } else if ((62914560 & i13) == 8388608) {
                            int i14 = ((-67108864) & i12) | 8388608;
                            i8 = i12 & 1048575;
                            i9 = 1048575 & i13;
                            r19.getClass();
                            if (i8 < i9) {
                                j = i8;
                                j2 = i9;
                            } else {
                                j = i9;
                                j2 = i8;
                            }
                            j3 = j | (j2 << 32);
                            i10 = (i8 + i9 + 131) & Integer.MAX_VALUE;
                            r8 = r19.ᲁᛱᲇᛳ(i10);
                            while (true) {
                                if (r8 == null) {
                                    ᲇᲇᛶᛴ[] r9 = r19.ᛷᲈᛸᲀ;
                                    str = r9[i8].ᲇᛸᛵᛶ;
                                    str2 = r9[i9].ᲇᛸᛵᛶ;
                                    ClassLoader classLoader = ᛴᛵᛸᛷ.class.getClassLoader();
                                    try {
                                        cls = Class.forName(str.replace('/', '.'), false, classLoader);
                                        try {
                                            cls2 = Class.forName(str2.replace('/', '.'), false, classLoader);
                                            if (cls.isAssignableFrom(cls2)) {
                                                strReplace = str;
                                            } else if (cls2.isAssignableFrom(cls)) {
                                                strReplace = str2;
                                            } else if (!cls.isInterface() && !cls2.isInterface()) {
                                                do {
                                                    cls = cls.getSuperclass();
                                                } while (!cls.isAssignableFrom(cls2));
                                                strReplace = cls.getName().replace('.', '/');
                                            }
                                            int i15 = r19.ᛷᲈᛸᲀ(strReplace);
                                            ᲇᲇᛶᛴ r13 = new ᲇᲇᛶᛴ(r19.ᲀᛵᛵᲁ, 131, j3, i10);
                                            r19.ᛲᛴᲁᛷ(r13);
                                            r13.ᛲᛲᛸᲈ = i15;
                                            i11 = i15;
                                            break;
                                        } catch (ClassNotFoundException e) {
                                            throw new TypeNotPresentException(str2, e);
                                        }
                                    } catch (ClassNotFoundException e2) {
                                        throw new TypeNotPresentException(str, e2);
                                    }
                                }
                                if (r8.ᲈᛵᲇᛶ != 131 && r8.ᲁᲈᲁᛶ == i10 && r8.ᛴᛱᛲᛵ == j3) {
                                    i11 = r8.ᛲᛲᛸᲈ;
                                    break;
                                }
                                r8 = r8.ᛸᛳᛱᛷ;
                            }
                            i4 = i14 | i11;
                        } else {
                            iMin = ((i12 & (-67108864)) - 67108864) | 8388608;
                            i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                            i4 = iMin | i7;
                        }
                    }
                } else if (i13 == 4194309) {
                    if (((-67108864) & i12) == 0 && (62914560 & i12) != 8388608) {
                        i12 = 4194304;
                    }
                    i4 = i12;
                }
                if (i4 != i13) {
                    iArr[i2] = i4;
                    return true;
                }
            } else if (i13 != 4194309) {
                i12 = 4194309;
                if (i13 == 0) {
                    iArr[i2] = i12;
                    return true;
                }
                i3 = i13 & (-67108864);
                i4 = 4194304;
                if (i3 == 0) {
                    if (i12 != 4194309) {
                        strReplace = "java/lang/Object";
                        if ((i12 & (-4194304)) != ((-4194304) & i13)) {
                            i5 = i12 & (-67108864);
                            i6 = i12 & 62914560;
                            if (i5 != 0) {
                                if (i6 != 8388608) {
                                    i5 -= 67108864;
                                }
                            }
                            if (i3 != 0) {
                                i3 -= 67108864;
                            }
                            iMin = Math.min(i5, i3) | 8388608;
                            i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                            i4 = iMin | i7;
                        } else if ((62914560 & i13) == 8388608) {
                            int i16 = ((-67108864) & i12) | 8388608;
                            i8 = i12 & 1048575;
                            i9 = 1048575 & i13;
                            r19.getClass();
                            if (i8 < i9) {
                                j = i8;
                                j2 = i9;
                            } else {
                                j = i9;
                                j2 = i8;
                            }
                            j3 = j | (j2 << 32);
                            i10 = (i8 + i9 + 131) & Integer.MAX_VALUE;
                            r8 = r19.ᲁᛱᲇᛳ(i10);
                            while (true) {
                                if (r8 == null) {
                                    ᲇᲇᛶᛴ[] r10 = r19.ᛷᲈᛸᲀ;
                                    str = r10[i8].ᲇᛸᛵᛶ;
                                    str2 = r10[i9].ᲇᛸᛵᛶ;
                                    ClassLoader classLoader2 = ᛴᛵᛸᛷ.class.getClassLoader();
                                    cls = Class.forName(str.replace('/', '.'), false, classLoader2);
                                    cls2 = Class.forName(str2.replace('/', '.'), false, classLoader2);
                                    if (cls.isAssignableFrom(cls2)) {
                                        strReplace = str;
                                    } else if (cls2.isAssignableFrom(cls)) {
                                        strReplace = str2;
                                    } else if (!cls.isInterface()) {
                                        do {
                                            cls = cls.getSuperclass();
                                        } while (!cls.isAssignableFrom(cls2));
                                        strReplace = cls.getName().replace('.', '/');
                                    }
                                    int i17 = r19.ᛷᲈᛸᲀ(strReplace);
                                    ᲇᲇᛶᛴ r14 = new ᲇᲇᛶᛴ(r19.ᲀᛵᛵᲁ, 131, j3, i10);
                                    r19.ᛲᛴᲁᛷ(r14);
                                    r14.ᛲᛲᛸᲈ = i17;
                                    i11 = i17;
                                    break;
                                }
                                if (r8.ᲈᛵᲇᛶ != 131) {
                                }
                                r8 = r8.ᛸᛳᛱᛷ;
                            }
                            i4 = i16 | i11;
                        } else {
                            iMin = ((i12 & (-67108864)) - 67108864) | 8388608;
                            i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                            i4 = iMin | i7;
                        }
                        if (i4 != i13) {
                            iArr[i2] = i4;
                            return true;
                        }
                    }
                } else if (i12 != 4194309) {
                    strReplace = "java/lang/Object";
                    if ((i12 & (-4194304)) != ((-4194304) & i13)) {
                        i5 = i12 & (-67108864);
                        i6 = i12 & 62914560;
                        if (i5 != 0) {
                            if (i6 != 8388608) {
                                i5 -= 67108864;
                            }
                        }
                        if (i3 != 0) {
                            i3 -= 67108864;
                        }
                        iMin = Math.min(i5, i3) | 8388608;
                        i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                        i4 = iMin | i7;
                    } else if ((62914560 & i13) == 8388608) {
                        int i18 = ((-67108864) & i12) | 8388608;
                        i8 = i12 & 1048575;
                        i9 = 1048575 & i13;
                        r19.getClass();
                        if (i8 < i9) {
                            j = i8;
                            j2 = i9;
                        } else {
                            j = i9;
                            j2 = i8;
                        }
                        j3 = j | (j2 << 32);
                        i10 = (i8 + i9 + 131) & Integer.MAX_VALUE;
                        r8 = r19.ᲁᛱᲇᛳ(i10);
                        while (true) {
                            if (r8 == null) {
                                ᲇᲇᛶᛴ[] r11 = r19.ᛷᲈᛸᲀ;
                                str = r11[i8].ᲇᛸᛵᛶ;
                                str2 = r11[i9].ᲇᛸᛵᛶ;
                                ClassLoader classLoader3 = ᛴᛵᛸᛷ.class.getClassLoader();
                                cls = Class.forName(str.replace('/', '.'), false, classLoader3);
                                cls2 = Class.forName(str2.replace('/', '.'), false, classLoader3);
                                if (cls.isAssignableFrom(cls2)) {
                                    strReplace = str;
                                } else if (cls2.isAssignableFrom(cls)) {
                                    strReplace = str2;
                                } else if (!cls.isInterface()) {
                                    do {
                                        cls = cls.getSuperclass();
                                    } while (!cls.isAssignableFrom(cls2));
                                    strReplace = cls.getName().replace('.', '/');
                                }
                                int i19 = r19.ᛷᲈᛸᲀ(strReplace);
                                ᲇᲇᛶᛴ r15 = new ᲇᲇᛶᛴ(r19.ᲀᛵᛵᲁ, 131, j3, i10);
                                r19.ᛲᛴᲁᛷ(r15);
                                r15.ᛲᛲᛸᲈ = i19;
                                i11 = i19;
                                break;
                            }
                            if (r8.ᲈᛵᲇᛶ != 131) {
                            }
                            r8 = r8.ᛸᛳᛱᛷ;
                        }
                        i4 = i18 | i11;
                    } else {
                        iMin = ((i12 & (-67108864)) - 67108864) | 8388608;
                        i7 = r19.ᛷᲈᛸᲀ("java/lang/Object");
                        i4 = iMin | i7;
                    }
                    if (i4 != i13) {
                        iArr[i2] = i4;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int ᲇᛲᛲᛳ(ᛴᛷᛵᲇ r10, Object obj) {
        int iIntValue;
        int i;
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
            i = 4194304;
        } else {
            if (obj instanceof String) {
                String str = (String) obj;
                char c = str.charAt(0) == '[' ? '\t' : '\f';
                int length = str.length();
                return ᛸᛲᛵᲁ(r10, c == '\n' ? str.substring(0 - 1, length + 1) : c == '\f' ? ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("L", str.substring(0, length), ";") : str.substring(0, length), 0);
            }
            ᲇᲈᲁᛱ r11 = (ᲇᲈᲁᛱ) obj;
            if ((r11.ᛶᛴᛵᲁ & 4) != 0) {
                iIntValue = r10.ᛶᛲᲁᲀ(r11.ᛸᛲᛵᲁ, "");
                i = 12582912;
            } else {
                if (r10.ᲁᛱᲇᛳ == null) {
                    r10.ᲁᛱᲇᛳ = new ᛲᛸᛱᲇ[16];
                    r10.ᛶᛲᲁᲀ = new ᛲᛸᛱᲇ[16];
                }
                int iIdentityHashCode = System.identityHashCode(r11);
                ᛲᛸᛱᲇ[] r3 = r10.ᲁᛱᲇᛳ;
                ᛲᛸᛱᲇ r4 = r3[iIdentityHashCode % r3.length];
                while (true) {
                    if (r4 == null) {
                        int i2 = r10.ᲁᲈᛳᛸ;
                        ᛲᛸᛱᲇ[] r5 = r10.ᲁᛱᲇᛳ;
                        if (i2 > (r5.length * 3) / 4) {
                            int length2 = (r5.length << 1) + 1;
                            ᛲᛸᛱᲇ[] r6 = new ᛲᛸᛱᲇ[length2];
                            for (int i3 = r3 - 1; i3 >= 0; i3--) {
                                ᛲᛸᛱᲇ r7 = r10.ᲁᛱᲇᛳ[i3];
                                while (r7 != null) {
                                    int iIdentityHashCode2 = System.identityHashCode((ᲇᲈᲁᛱ) r7.ᲇᛲᛲᛳ) % length2;
                                    ᛲᛸᛱᲇ r8 = (ᛲᛸᛱᲇ) r7.ᛸᛲᛵᲁ;
                                    r7.ᛸᛲᛵᲁ = r6[iIdentityHashCode2];
                                    r6[iIdentityHashCode2] = r7;
                                    r7 = r8;
                                }
                            }
                            r10.ᲁᛱᲇᛳ = r6;
                        }
                        int i4 = r10.ᲁᲈᛳᛸ;
                        ᛲᛸᛱᲇ[] r9 = r10.ᛶᛲᲁᲀ;
                        if (i4 == r9.length) {
                            ᛲᛸᛱᲇ[] r1 = new ᛲᛸᛱᲇ[r9.length << 1];
                            System.arraycopy(r9, 0, r1, 0, r9.length);
                            r10.ᛶᛲᲁᲀ = r1;
                            r9 = r1;
                        }
                        int i5 = r10.ᲁᲈᛳᛸ;
                        r4 = new ᛲᛸᛱᲇ(i5, r11);
                        ᛲᛸᛱᲇ[] r12 = r10.ᲁᛱᲇᛳ;
                        int length3 = iIdentityHashCode % r12.length;
                        r4.ᛸᛲᛵᲁ = r12[length3];
                        r12[length3] = r4;
                        r10.ᲁᲈᛳᛸ = i5 + 1;
                        r9[i5] = r4;
                        break;
                    }
                    if (((ᲇᲈᲁᛱ) r4.ᲇᛲᛲᛳ) == r11) {
                        break;
                    }
                    r4 = (ᛲᛸᛱᲇ) r4.ᛸᛲᛵᲁ;
                }
                int i6 = r4.ᲈᛵᲇᛶ;
                int i7 = (130 + i6) & Integer.MAX_VALUE;
                ᲇᲇᛶᛴ r0 = r10.ᲁᛱᲇᛳ(i7);
                while (true) {
                    if (r0 == null) {
                        iIntValue = r10.ᲁᲈᛳᛸ(new ᲇᲇᛶᛴ(r10.ᲀᛵᛵᲁ, 130, "", i6, i7));
                        break;
                    }
                    if (r0.ᲈᛵᲇᛶ == 130 && r0.ᲁᲈᲁᛶ == i7 && r0.ᛴᛱᛲᛵ == i6 && r0.ᲇᛸᛵᛶ.equals("")) {
                        iIntValue = r0.ᛶᛴᛵᲁ;
                        break;
                    }
                    r0 = r0.ᛸᛳᛱᛷ;
                }
                i = 16777216;
            }
        }
        return iIntValue | i;
    }

    public final int ᛲᛲᛸᲈ(int i) {
        int[] iArr = this.ᛸᛲᛵᲁ;
        if (iArr == null || i >= iArr.length) {
            return i | 20971520;
        }
        int i2 = iArr[i];
        if (i2 != 0) {
            return i2;
        }
        int i3 = 20971520 | i;
        iArr[i] = i3;
        return i3;
    }

    public final void ᛲᛴᲁᛷ(ᛴᛷᛵᲇ r10, int i, String str, int i2) {
        int i3;
        int[] iArr = new int[i2];
        this.ᲈᛵᲇᛶ = iArr;
        this.ᲇᛲᛲᛳ = new int[0];
        if ((i & 8) == 0) {
            if ((i & 262144) == 0) {
                iArr[0] = r10.ᛷᲈᛸᲀ(r10.ᲇᛲᛲᛳ) | 8388608;
            } else {
                iArr[0] = 4194310;
            }
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i4 = ᛷᲀᛲ.ᲈᛵᲇᛶ(str);
        ᛷᲀᛲ[] r2 = new ᛷᲀᛲ[i4];
        int i5 = 0;
        int i6 = 1;
        while (str.charAt(i6) != ')') {
            int i7 = i6;
            while (str.charAt(i7) == '[') {
                i7++;
            }
            int iMax = i7 + 1;
            if (str.charAt(i7) == 'L') {
                iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
            }
            r2[i5] = ᛷᲀᛲ.ᲁᲈᲁᛶ(str, i6, iMax);
            i5++;
            i6 = iMax;
        }
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = ᛸᛲᛵᲁ(r10, r2[i8].ᛸᛲᛵᲁ(), 0);
            int[] iArr2 = this.ᲈᛵᲇᛶ;
            int i10 = i3 + 1;
            iArr2[i3] = i9;
            if (i9 == 4194308 || i9 == 4194307) {
                i3 += 2;
                iArr2[i10] = 4194304;
            } else {
                i3 = i10;
            }
        }
        while (i3 < i2) {
            this.ᲈᛵᲇᛶ[i3] = 4194304;
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[LOOP:0: B:9:0x0011->B:25:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x003b A[SYNTHETIC] */
    public final int ᛴᛱᛲᛵ(ᛴᛷᛵᲇ r9, int i) {
        int i2;
        int i3;
        int i4;
        if (i == 4194310 || (i4 = (-4194304) & i) == 12582912 || i4 == 16777216) {
            for (int i5 = 0; i5 < this.ᲁᲈᲁᛶ; i5++) {
                int i6 = this.ᛸᛳᛱᛷ[i5];
                int i7 = (-67108864) & i6;
                int i8 = 62914560 & i6;
                int i9 = i6 & 1048575;
                if (i8 == 20971520) {
                    i2 = this.ᲈᛵᲇᛶ[i9];
                } else {
                    if (i8 == 25165824) {
                        int[] iArr = this.ᲇᛲᛲᛳ;
                        i2 = iArr[iArr.length - i9];
                    }
                    if (i == i6) {
                        if (i == 4194310) {
                            i3 = r9.ᛷᲈᛸᲀ(r9.ᲇᛲᛲᛳ);
                        } else {
                            i3 = r9.ᛷᲈᛸᲀ(r9.ᛷᲈᛸᲀ[i & 1048575].ᲇᛸᛵᛶ);
                        }
                        return i3 | 8388608;
                    }
                }
                i6 = i2 + i7;
                if (i == i6) {
                    if (i == 4194310) {
                        i3 = r9.ᛷᲈᛸᲀ(r9.ᲇᛲᛲᛳ);
                    } else {
                        i3 = r9.ᛷᲈᛸᲀ(r9.ᛷᲈᛸᲀ[i & 1048575].ᲇᛸᛵᛶ);
                    }
                    return i3 | 8388608;
                }
            }
        }
        return i;
    }

    public final void ᛶᛲᲁᲀ(int i) {
        int[] iArr = this.ᲇᛸᛵᛶ;
        if (iArr == null) {
            iArr = new int[10];
            this.ᲇᛸᛵᛶ = iArr;
        }
        int length = iArr.length;
        short s = this.ᛲᛲᛸᲈ;
        if (s >= length) {
            iArr = new int[Math.max(s + 1, length << 1)];
            System.arraycopy(this.ᲇᛸᛵᛶ, 0, iArr, 0, length);
            this.ᲇᛸᛵᛶ = iArr;
        }
        short s2 = this.ᛲᛲᛸᲈ;
        short s3 = (short) (s2 + 1);
        this.ᛲᛲᛸᲈ = s3;
        iArr[s2] = i;
        short s4 = (short) (this.ᛴᛱᛲᛵ + s3);
        ᲇᲈᲁᛱ r4 = this.ᛶᛴᛵᲁ;
        if (s4 > r4.ᲁᲈᲁᛶ) {
            r4.ᲁᲈᲁᛶ = s4;
        }
    }

    public final void ᛶᛴᛵᲁ(ᛵᛸᛳᛸ r14) {
        int[] iArr = this.ᲈᛵᲇᛶ;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i2 >= iArr.length) {
                break;
            }
            int i6 = iArr[i2];
            if (i6 != 4194308 && i6 != 4194307) {
                i5 = 1;
            }
            i2 += i5;
            i4++;
            if (i6 != 4194304) {
                i3 += i4;
                i4 = 0;
            }
        }
        int[] iArr2 = this.ᲇᛲᛲᛳ;
        int i7 = 0;
        int i8 = 0;
        while (i7 < iArr2.length) {
            int i9 = iArr2[i7];
            i7 += (i9 == 4194308 || i9 == 4194307) ? 2 : 1;
            i8++;
        }
        r14.ᲁᲈᲁᛶ(this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ, i3, i8);
        int i10 = 3;
        int i11 = 0;
        while (true) {
            int i12 = i3 - 1;
            if (i3 <= 0) {
                break;
            }
            int i13 = iArr[i11];
            i11 += (i13 == 4194308 || i13 == 4194307) ? 2 : 1;
            r14.ᲀᛱᛶ[i10] = i13;
            i3 = i12;
            i10++;
        }
        while (true) {
            int i14 = i8 - 1;
            if (i8 <= 0) {
                r14.ᛲᛲᛸᲈ();
                return;
            }
            int i15 = iArr2[i];
            i += (i15 == 4194308 || i15 == 4194307) ? 2 : 1;
            r14.ᲀᛱᛶ[i10] = i15;
            i8 = i14;
            i10++;
        }
    }

    public final void ᛷᲈᛸᲀ(int i) {
        short s = this.ᛲᛲᛸᲈ;
        if (s >= i) {
            this.ᛲᛲᛸᲈ = (short) (s - i);
        } else {
            this.ᛴᛱᛲᛵ = (short) (this.ᛴᛱᛲᛵ - (i - s));
            this.ᛲᛲᛸᲈ = (short) 0;
        }
    }

    public final boolean ᛸᛳᛱᛷ(ᛴᛷᛵᲇ r9, ᛷᛵᛷ r10, int i) {
        boolean z;
        int i2;
        int length = this.ᲈᛵᲇᛶ.length;
        int length2 = this.ᲇᛲᛲᛳ.length;
        boolean z2 = true;
        if (r10.ᲈᛵᲇᛶ == null) {
            r10.ᲈᛵᲇᛶ = new int[length];
            z = true;
        } else {
            z = false;
        }
        int i3 = 0;
        while (i3 < length) {
            int[] iArr = this.ᛸᛲᛵᲁ;
            int i4 = (iArr == null || i3 >= iArr.length || (i2 = iArr[i3]) == 0) ? this.ᲈᛵᲇᛶ[i3] : ᲇᛸᛵᛶ(i2, length2);
            if (this.ᛸᛳᛱᛷ != null) {
                i4 = ᛴᛱᛲᛵ(r9, i4);
            }
            z |= ᲁᲈᲁᛶ(r9, i4, r10.ᲈᛵᲇᛶ, i3);
            i3++;
        }
        if (i > 0) {
            for (int i5 = 0; i5 < length; i5++) {
                z |= ᲁᲈᲁᛶ(r9, this.ᲈᛵᲇᛶ[i5], r10.ᲈᛵᲇᛶ, i5);
            }
            int[] iArr2 = r10.ᲇᛲᛲᛳ;
            if (iArr2 == null) {
                iArr2 = new int[1];
                r10.ᲇᛲᛲᛳ = iArr2;
            } else {
                z2 = z;
            }
            return z2 | ᲁᲈᲁᛶ(r9, i, iArr2, 0);
        }
        int length3 = this.ᲇᛲᛲᛳ.length + this.ᛴᛱᛲᛵ;
        if (r10.ᲇᛲᛲᛳ == null) {
            r10.ᲇᛲᛲᛳ = new int[this.ᛲᛲᛸᲈ + length3];
        } else {
            z2 = z;
        }
        for (int i6 = 0; i6 < length3; i6++) {
            int i7 = this.ᲇᛲᛲᛳ[i6];
            if (this.ᛸᛳᛱᛷ != null) {
                i7 = ᛴᛱᛲᛵ(r9, i7);
            }
            z2 |= ᲁᲈᲁᛶ(r9, i7, r10.ᲇᛲᛲᛳ, i6);
        }
        for (int i8 = 0; i8 < this.ᛲᛲᛸᲈ; i8++) {
            int i9 = ᲇᛸᛵᛶ(this.ᲇᛸᛵᛶ[i8], length2);
            if (this.ᛸᛳᛱᛷ != null) {
                i9 = ᛴᛱᛲᛵ(r9, i9);
            }
            z2 |= ᲁᲈᲁᛶ(r9, i9, r10.ᲇᛲᛲᛳ, length3 + i8);
        }
        return z2;
    }

    public final int ᲀᛵᛵᲁ() {
        short s = this.ᛲᛲᛸᲈ;
        if (s <= 0) {
            short s2 = (short) (this.ᛴᛱᛲᛵ - 1);
            this.ᛴᛱᛲᛵ = s2;
            return (-s2) | 25165824;
        }
        int[] iArr = this.ᲇᛸᛵᛶ;
        short s3 = (short) (s - 1);
        this.ᛲᛲᛸᲈ = s3;
        return iArr[s3];
    }

    public final void ᲁᛱᲇᛳ(ᛴᛷᛵᲇ r5, String str) {
        int i = 0;
        if (str.charAt(0) == '(') {
            int iMax = 1;
            while (str.charAt(iMax) != ')') {
                while (str.charAt(iMax) == '[') {
                    iMax++;
                }
                int i2 = iMax + 1;
                iMax = str.charAt(iMax) == 'L' ? Math.max(i2, str.indexOf(59, i2) + 1) : i2;
            }
            i = 1 + iMax;
        }
        int i3 = ᛸᛲᛵᲁ(r5, str, i);
        if (i3 != 0) {
            ᛶᛲᲁᲀ(i3);
            if (i3 == 4194308 || i3 == 4194307) {
                ᛶᛲᲁᲀ(4194304);
            }
        }
    }

    public final void ᲁᲈᛳᛸ(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            ᛷᲈᛸᲀ((ᛷᲀᛲ.ᲇᛲᛲᛳ(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            ᛷᲈᛸᲀ(2);
        } else {
            ᛷᲈᛸᲀ(1);
        }
    }

    public final int ᲇᛸᛵᛶ(int i, int i2) {
        int i3 = (-67108864) & i;
        int i4 = 62914560 & i;
        if (i4 == 20971520) {
            int i5 = i3 + this.ᲈᛵᲇᛶ[1048575 & i];
            if ((i & 1048576) == 0 || !(i5 == 4194308 || i5 == 4194307)) {
                return i5;
            }
            return 4194304;
        }
        if (i4 != 25165824) {
            return i;
        }
        int i6 = i3 + this.ᲇᛲᛲᛳ[i2 - (1048575 & i)];
        if ((i & 1048576) == 0 || !(i6 == 4194308 || i6 == 4194307)) {
            return i6;
        }
        return 4194304;
    }

    public final void ᲇᲈᛱᛵ(int i, int i2) {
        int[] iArr = this.ᛸᛲᛵᲁ;
        if (iArr == null) {
            iArr = new int[10];
            this.ᛸᛲᛵᲁ = iArr;
        }
        int length = iArr.length;
        if (i >= length) {
            iArr = new int[Math.max(i + 1, length << 1)];
            System.arraycopy(this.ᛸᛲᛵᲁ, 0, iArr, 0, length);
            this.ᛸᛲᛵᲁ = iArr;
        }
        iArr[i] = i2;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0295  */
    /* JADX WARN: Code duplicated, block: B:146:0x029f  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:177:0x031b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0322  */
    /* JADX WARN: Code duplicated, block: B:181:0x0326  */
    /* JADX WARN: Code duplicated, block: B:183:0x032d  */
    public void ᲈᛵᲇᛶ(int i, int i2, ᲇᲇᛶᛴ r21, ᛴᛷᛵᲇ r22) {
        switch (i) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            case 1:
                ᛶᛲᲁᲀ(4194309);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
                ᛶᛲᲁᲀ(4194305);
                return;
            case 9:
            case 10:
                ᛶᛲᲁᲀ(4194308);
                ᛶᛲᲁᲀ(4194304);
                return;
            case 11:
            case 12:
            case 13:
                ᛶᛲᲁᲀ(4194306);
                return;
            case 14:
            case 15:
                ᛶᛲᲁᲀ(4194307);
                ᛶᛲᲁᲀ(4194304);
                return;
            case 18:
                int i3 = r21.ᲈᛵᲇᛶ;
                switch (i3) {
                    case 3:
                        ᛶᛲᲁᲀ(4194305);
                        return;
                    case 4:
                        ᛶᛲᲁᲀ(4194306);
                        return;
                    case 5:
                        ᛶᛲᲁᲀ(4194308);
                        ᛶᛲᲁᲀ(4194304);
                        return;
                    case 6:
                        ᛶᛲᲁᲀ(4194307);
                        ᛶᛲᲁᲀ(4194304);
                        return;
                    case 7:
                        ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ("java/lang/Class") | 8388608);
                        return;
                    case 8:
                        ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ("java/lang/String") | 8388608);
                        return;
                    default:
                        switch (i3) {
                            case 15:
                                ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ("java/lang/invoke/MethodHandle") | 8388608);
                                return;
                            case 16:
                                ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ("java/lang/invoke/MethodType") | 8388608);
                                return;
                            case 17:
                                ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                return;
                            default:
                                throw new AssertionError();
                        }
                }
            default:
                switch (i) {
                    case 21:
                        ᛶᛲᲁᲀ(4194305);
                        return;
                    case 22:
                        ᛶᛲᲁᲀ(4194308);
                        ᛶᛲᲁᲀ(4194304);
                        return;
                    case 23:
                        ᛶᛲᲁᲀ(4194306);
                        return;
                    case 24:
                        ᛶᛲᲁᲀ(4194307);
                        ᛶᛲᲁᲀ(4194304);
                        return;
                    case 25:
                        ᛶᛲᲁᲀ(ᛲᛲᛸᲈ(i2));
                        return;
                    default:
                        switch (i) {
                            case 46:
                            case 51:
                            case 52:
                            case 53:
                                ᛷᲈᛸᲀ(2);
                                ᛶᛲᲁᲀ(4194305);
                                return;
                            case 47:
                                ᛷᲈᛸᲀ(2);
                                ᛶᛲᲁᲀ(4194308);
                                ᛶᛲᲁᲀ(4194304);
                                return;
                            case 48:
                                ᛷᲈᛸᲀ(2);
                                ᛶᛲᲁᲀ(4194306);
                                return;
                            case 49:
                                ᛷᲈᛸᲀ(2);
                                ᛶᛲᲁᲀ(4194307);
                                ᛶᛲᲁᲀ(4194304);
                                return;
                            case 50:
                                ᛷᲈᛸᲀ(1);
                                int i4 = ᲀᛵᛵᲁ();
                                if (i4 != 4194309) {
                                    i4 -= 67108864;
                                }
                                ᛶᛲᲁᲀ(i4);
                                return;
                            case 54:
                            case 56:
                            case 58:
                                ᲇᲈᛱᛵ(i2, ᲀᛵᛵᲁ());
                                if (i2 > 0) {
                                    int i5 = i2 - 1;
                                    int i6 = ᛲᛲᛸᲈ(i5);
                                    if (i6 == 4194308 || i6 == 4194307) {
                                        ᲇᲈᛱᛵ(i5, 4194304);
                                        return;
                                    }
                                    int i7 = 62914560 & i6;
                                    if (i7 == 20971520 || i7 == 25165824) {
                                        ᲇᲈᛱᛵ(i5, i6 | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 55:
                            case 57:
                                ᛷᲈᛸᲀ(1);
                                ᲇᲈᛱᛵ(i2, ᲀᛵᛵᲁ());
                                ᲇᲈᛱᛵ(i2 + 1, 4194304);
                                if (i2 > 0) {
                                    int i8 = i2 - 1;
                                    int i9 = ᛲᛲᛸᲈ(i8);
                                    if (i9 == 4194308 || i9 == 4194307) {
                                        ᲇᲈᛱᛵ(i8, 4194304);
                                        return;
                                    }
                                    int i10 = 62914560 & i9;
                                    if (i10 == 20971520 || i10 == 25165824) {
                                        ᲇᲈᛱᛵ(i8, i9 | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                switch (i) {
                                    case 79:
                                    case 81:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                        ᛷᲈᛸᲀ(3);
                                        return;
                                    case 80:
                                    case 82:
                                        ᛷᲈᛸᲀ(4);
                                        return;
                                    case 87:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case 174:
                                    case 176:
                                    case 191:
                                    case 194:
                                    case 195:
                                        break;
                                    case 88:
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case 173:
                                    case 175:
                                        ᛷᲈᛸᲀ(2);
                                        return;
                                    case 89:
                                        int i11 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i11);
                                        ᛶᛲᲁᲀ(i11);
                                        return;
                                    case 90:
                                        int i12 = ᲀᛵᛵᲁ();
                                        int i13 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i12);
                                        ᛶᛲᲁᲀ(i13);
                                        ᛶᛲᲁᲀ(i12);
                                        return;
                                    case 91:
                                        int i14 = ᲀᛵᛵᲁ();
                                        int i15 = ᲀᛵᛵᲁ();
                                        int i16 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i14);
                                        ᛶᛲᲁᲀ(i16);
                                        ᛶᛲᲁᲀ(i15);
                                        ᛶᛲᲁᲀ(i14);
                                        return;
                                    case 92:
                                        int i17 = ᲀᛵᛵᲁ();
                                        int i18 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i18);
                                        ᛶᛲᲁᲀ(i17);
                                        ᛶᛲᲁᲀ(i18);
                                        ᛶᛲᲁᲀ(i17);
                                        return;
                                    case 93:
                                        int i19 = ᲀᛵᛵᲁ();
                                        int i20 = ᲀᛵᛵᲁ();
                                        int i21 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i20);
                                        ᛶᛲᲁᲀ(i19);
                                        ᛶᛲᲁᲀ(i21);
                                        ᛶᛲᲁᲀ(i20);
                                        ᛶᛲᲁᲀ(i19);
                                        return;
                                    case 94:
                                        int i22 = ᲀᛵᛵᲁ();
                                        int i23 = ᲀᛵᛵᲁ();
                                        int i24 = ᲀᛵᛵᲁ();
                                        int i25 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i23);
                                        ᛶᛲᲁᲀ(i22);
                                        ᛶᛲᲁᲀ(i25);
                                        ᛶᛲᲁᲀ(i24);
                                        ᛶᛲᲁᲀ(i23);
                                        ᛶᛲᲁᲀ(i22);
                                        return;
                                    case 95:
                                        int i26 = ᲀᛵᛵᲁ();
                                        int i27 = ᲀᛵᛵᲁ();
                                        ᛶᛲᲁᲀ(i26);
                                        ᛶᛲᲁᲀ(i27);
                                        return;
                                    case 96:
                                    case 100:
                                    case 104:
                                    case 108:
                                    case 112:
                                    case 120:
                                    case 122:
                                    case 124:
                                    case 126:
                                    case 128:
                                    case 130:
                                    case 136:
                                    case 142:
                                    case 149:
                                    case 150:
                                        ᛷᲈᛸᲀ(2);
                                        ᛶᛲᲁᲀ(4194305);
                                        return;
                                    case 97:
                                    case 101:
                                    case 105:
                                    case 109:
                                    case 113:
                                    case 127:
                                    case 129:
                                    case 131:
                                        ᛷᲈᛸᲀ(4);
                                        ᛶᛲᲁᲀ(4194308);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 98:
                                    case 102:
                                    case 106:
                                    case 110:
                                    case 114:
                                    case 137:
                                    case 144:
                                        ᛷᲈᛸᲀ(2);
                                        ᛶᛲᲁᲀ(4194306);
                                        return;
                                    case 99:
                                    case 103:
                                    case 107:
                                    case 111:
                                    case 115:
                                        ᛷᲈᛸᲀ(4);
                                        ᛶᛲᲁᲀ(4194307);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 167:
                                    case 177:
                                        return;
                                    case 121:
                                    case 123:
                                    case 125:
                                        ᛷᲈᛸᲀ(3);
                                        ᛶᛲᲁᲀ(4194308);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 132:
                                        ᲇᲈᛱᛵ(i2, 4194305);
                                        return;
                                    case 133:
                                    case 140:
                                        ᛷᲈᛸᲀ(1);
                                        ᛶᛲᲁᲀ(4194308);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 134:
                                        ᛷᲈᛸᲀ(1);
                                        ᛶᛲᲁᲀ(4194306);
                                        return;
                                    case 135:
                                    case 141:
                                        ᛷᲈᛸᲀ(1);
                                        ᛶᛲᲁᲀ(4194307);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 138:
                                        ᛷᲈᛸᲀ(2);
                                        ᛶᛲᲁᲀ(4194307);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 139:
                                    case 190:
                                    case 193:
                                        ᛷᲈᛸᲀ(1);
                                        ᛶᛲᲁᲀ(4194305);
                                        return;
                                    case 143:
                                        ᛷᲈᛸᲀ(2);
                                        ᛶᛲᲁᲀ(4194308);
                                        ᛶᛲᲁᲀ(4194304);
                                        return;
                                    case 148:
                                    case 151:
                                    case 152:
                                        ᛷᲈᛸᲀ(4);
                                        ᛶᛲᲁᲀ(4194305);
                                        return;
                                    case 168:
                                    case 169:
                                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("JSR/RET are not supported with computeFrames option");
                                        return;
                                    case 178:
                                        ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                        return;
                                    case 179:
                                        ᲁᲈᛳᛸ(r21.ᲇᛸᛵᛶ);
                                        return;
                                    case 180:
                                        ᛷᲈᛸᲀ(1);
                                        ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                        return;
                                    case 181:
                                        ᲁᲈᛳᛸ(r21.ᲇᛸᛵᛶ);
                                        ᲀᛵᛵᲁ();
                                        return;
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                        ᲁᲈᛳᛸ(r21.ᲇᛸᛵᛶ);
                                        if (i != 184) {
                                            int i28 = ᲀᛵᛵᲁ();
                                            if (i == 183 && r21.ᛸᛲᛵᲁ.charAt(0) == '<') {
                                                int[] iArr = this.ᛸᛳᛱᛷ;
                                                if (iArr == null) {
                                                    iArr = new int[2];
                                                    this.ᛸᛳᛱᛷ = iArr;
                                                }
                                                int length = iArr.length;
                                                int i29 = this.ᲁᲈᲁᛶ;
                                                if (i29 >= length) {
                                                    iArr = new int[Math.max(i29 + 1, length << 1)];
                                                    System.arraycopy(this.ᛸᛳᛱᛷ, 0, iArr, 0, length);
                                                    this.ᛸᛳᛱᛷ = iArr;
                                                }
                                                int i30 = this.ᲁᲈᲁᛶ;
                                                this.ᲁᲈᲁᛶ = i30 + 1;
                                                iArr[i30] = i28;
                                            }
                                        }
                                        ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                        return;
                                    case 186:
                                        ᲁᲈᛳᛸ(r21.ᲇᛸᛵᛶ);
                                        ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                        return;
                                    case 187:
                                        ᛶᛲᲁᲀ(r22.ᛶᛲᲁᲀ(i2, r21.ᲇᛸᛵᛶ) | 12582912);
                                        return;
                                    case 188:
                                        ᲀᛵᛵᲁ();
                                        switch (i2) {
                                            case 4:
                                                ᛶᛲᲁᲀ(71303177);
                                                return;
                                            case 5:
                                                ᛶᛲᲁᲀ(71303179);
                                                return;
                                            case 6:
                                                ᛶᛲᲁᲀ(71303170);
                                                return;
                                            case 7:
                                                ᛶᛲᲁᲀ(71303171);
                                                return;
                                            case 8:
                                                ᛶᛲᲁᲀ(71303178);
                                                return;
                                            case 9:
                                                ᛶᛲᲁᲀ(71303180);
                                                return;
                                            case 10:
                                                ᛶᛲᲁᲀ(71303169);
                                                return;
                                            case 11:
                                                ᛶᛲᲁᲀ(71303172);
                                                return;
                                            default:
                                                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                                                return;
                                        }
                                    case 189:
                                        String str = r21.ᲇᛸᛵᛶ;
                                        ᲀᛵᛵᲁ();
                                        if (str.charAt(0) == '[') {
                                            ᲁᛱᲇᛳ(r22, "[".concat(str));
                                            return;
                                        } else {
                                            ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ(str) | 75497472);
                                            return;
                                        }
                                    case 192:
                                        String str2 = r21.ᲇᛸᛵᛶ;
                                        ᲀᛵᛵᲁ();
                                        if (str2.charAt(0) == '[') {
                                            ᲁᛱᲇᛳ(r22, str2);
                                            return;
                                        } else {
                                            ᛶᛲᲁᲀ(r22.ᛷᲈᛸᲀ(str2) | 8388608);
                                            return;
                                        }
                                    default:
                                        switch (i) {
                                            case 197:
                                                ᛷᲈᛸᲀ(i2);
                                                ᲁᛱᲇᛳ(r22, r21.ᲇᛸᛵᛶ);
                                                return;
                                            case 198:
                                            case 199:
                                                break;
                                            default:
                                                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                                                return;
                                        }
                                        break;
                                }
                                ᛷᲈᛸᲀ(1);
                                return;
                        }
                }
        }
    }
}
