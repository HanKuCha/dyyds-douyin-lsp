package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᛵᲇ {
    public ᛲᛸᛱᲇ[] ᛶᛲᲁᲀ;
    public final ᛴᛵᛸᛷ ᛶᛴᛵᲁ;
    public ᲇᲇᛶᛴ[] ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public ᛵᛴᲈᛲ ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public ᛲᛸᛱᲇ[] ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public String ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;
    public ᲇᲇᛶᛴ[] ᲇᛸᛵᛶ = new ᲇᲇᛶᛴ[256];
    public int ᛴᛱᛲᛵ = 1;
    public final ᛵᛴᲈᛲ ᛲᛲᛸᲈ = new ᛵᛴᲈᛲ();

    public ᛴᛷᛵᲇ(ᛴᛵᛸᛷ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final ᲇᲇᛶᛴ ᛲᛲᛸᲈ(int i, String str, String str2, String str3, boolean z) {
        int i2 = (i <= 4 || !z) ? i : i << 8;
        int iHashCode = ((str3.hashCode() * str2.hashCode() * str.hashCode() * i2) + 15) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r2 = ᲁᛱᲇᛳ(iHashCode); r2 != null; r2 = r2.ᛸᛳᛱᛷ) {
            if (r2.ᲈᛵᲇᛶ == 15 && r2.ᲁᲈᲁᛶ == iHashCode && r2.ᛴᛱᛲᛵ == i2 && r2.ᲇᛲᛲᛳ.equals(str) && r2.ᛸᛲᛵᲁ.equals(str2) && r2.ᲇᛸᛵᛶ.equals(str3)) {
                return r2;
            }
        }
        ᛵᛴᲈᛲ r3 = this.ᛲᛲᛸᲈ;
        if (i <= 4) {
            r3.ᛸᛲᛵᲁ(i, ᛴᛱᛲᛵ(9, str, str2, str3).ᛶᛴᛵᲁ);
        } else {
            r3.ᛸᛲᛵᲁ(i, ᛴᛱᛲᛵ(z ? 11 : 10, str, str2, str3).ᛶᛴᛵᲁ);
        }
        int i3 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i3 + 1;
        ᲇᲇᛶᛴ r0 = new ᲇᲇᛶᛴ(i3, 15, str, str2, str3, i2, iHashCode);
        ᛲᛴᲁᛷ(r0);
        return r0;
    }

    public final void ᛲᛴᲁᛷ(ᲇᲇᛶᛴ r8) {
        int i = this.ᛸᛲᛵᲁ;
        ᲇᲇᛶᛴ[] r1 = this.ᲇᛸᛵᛶ;
        if (i > (r1.length * 3) / 4) {
            int length = r1.length;
            int i2 = (length << 1) + 1;
            ᲇᲇᛶᛴ[] r2 = new ᲇᲇᛶᛴ[i2];
            for (int i3 = length - 1; i3 >= 0; i3--) {
                ᲇᲇᛶᛴ r3 = this.ᲇᛸᛵᛶ[i3];
                while (r3 != null) {
                    int i4 = r3.ᲁᲈᲁᛶ % i2;
                    ᲇᲇᛶᛴ r5 = r3.ᛸᛳᛱᛷ;
                    r3.ᛸᛳᛱᛷ = r2[i4];
                    r2[i4] = r3;
                    r3 = r5;
                }
            }
            this.ᲇᛸᛵᛶ = r2;
            r1 = r2;
        }
        this.ᛸᛲᛵᲁ++;
        int length2 = r8.ᲁᲈᲁᛶ % r1.length;
        r8.ᛸᛳᛱᛷ = r1[length2];
        r1[length2] = r8;
    }

    public final ᲇᲇᛶᛴ ᛴᛱᛲᛵ(int i, String str, String str2, String str3) {
        int iHashCode = ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r0 = ᲁᛱᲇᛳ(iHashCode); r0 != null; r0 = r0.ᛸᛳᛱᛷ) {
            if (r0.ᲈᛵᲇᛶ == i && r0.ᲁᲈᲁᛶ == iHashCode && r0.ᲇᛲᛲᛳ.equals(str) && r0.ᛸᛲᛵᲁ.equals(str2) && r0.ᲇᛸᛵᛶ.equals(str3)) {
                return r0;
            }
        }
        this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(i, ᲀᛵᛵᲁ(7, str).ᛶᛴᛵᲁ, ᲁᲈᲁᛶ(str2, str3));
        int i2 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i2 + 1;
        ᲇᲇᛶᛴ r2 = new ᲇᲇᛶᛴ(i2, i, str, str2, str3, 0L, iHashCode);
        ᛲᛴᲁᛷ(r2);
        return r2;
    }

    public final int ᛶᛲᲁᲀ(int i, String str) {
        int iHashCode = (str.hashCode() + 129 + i) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r0 = ᲁᛱᲇᛳ(iHashCode); r0 != null; r0 = r0.ᛸᛳᛱᛷ) {
            if (r0.ᲈᛵᲇᛶ == 129 && r0.ᲁᲈᲁᛶ == iHashCode && r0.ᛴᛱᛲᛵ == i && r0.ᲇᛸᛵᛶ.equals(str)) {
                return r0.ᛶᛴᛵᲁ;
            }
        }
        return ᲁᲈᛳᛸ(new ᲇᲇᛶᛴ(this.ᲀᛵᛵᲁ, 129, str, i, iHashCode));
    }

    public final ᲇᲇᛶᛴ ᛶᛴᛵᲁ(ᲈᛸᛴᛵ r13, Object... objArr) {
        ᛵᛴᲈᛲ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = new ᛵᛴᲈᛲ();
            this.ᛸᛳᛱᛷ = r0;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ᲈᛵᲇᛶ(objArr[i]).ᛶᛴᛵᲁ;
        }
        int i2 = r0.ᲇᛲᛲᛳ;
        r0.ᲀᛵᛵᲁ(ᛲᛲᛸᲈ(r13.ᛶᛴᛵᲁ, r13.ᲈᛵᲇᛶ, r13.ᲇᛲᛲᛳ, r13.ᛸᛲᛵᲁ, r13.ᲇᛸᛵᛶ).ᛶᛴᛵᲁ);
        r0.ᲀᛵᛵᲁ(length);
        for (int i3 = 0; i3 < length; i3++) {
            r0.ᲀᛵᛵᲁ(iArr[i3]);
        }
        int i4 = r0.ᲇᛲᛲᛳ - i2;
        int iHashCode = r13.hashCode();
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
        }
        int i5 = iHashCode & Integer.MAX_VALUE;
        byte[] bArr = this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ;
        for (ᲇᲇᛶᛴ r14 = ᲁᛱᲇᛳ(i5); r14 != null; r14 = r14.ᛸᛳᛱᛷ) {
            if (r14.ᲈᛵᲇᛶ == 64 && r14.ᲁᲈᲁᛶ == i5) {
                int i6 = (int) r14.ᛴᛱᛲᛵ;
                int i7 = 0;
                while (true) {
                    if (i7 >= i4) {
                        this.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ = i2;
                        return r14;
                    }
                    if (bArr[i2 + i7] != bArr[i6 + i7]) {
                        break;
                    }
                    i7++;
                }
            }
        }
        int i8 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i8 + 1;
        ᲇᲇᛶᛴ r6 = new ᲇᲇᛶᛴ(i8, 64, i2, i5);
        ᛲᛴᲁᛷ(r6);
        return r6;
    }

    public final int ᛷᲈᛸᲀ(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r2 = ᲁᛱᲇᛳ(iHashCode); r2 != null; r2 = r2.ᛸᛳᛱᛷ) {
            if (r2.ᲈᛵᲇᛶ == 128 && r2.ᲁᲈᲁᛶ == iHashCode && r2.ᲇᛸᛵᛶ.equals(str)) {
                return r2.ᛶᛴᛵᲁ;
            }
        }
        return ᲁᲈᛳᛸ(new ᲇᲇᛶᛴ(this.ᲀᛵᛵᲁ, 128, iHashCode, str));
    }

    public final ᲇᲇᛶᛴ ᛸᛲᛵᲁ(int i, int i2) {
        int i3 = (i + i2) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r0 = ᲁᛱᲇᛳ(i3); r0 != null; r0 = r0.ᛸᛳᛱᛷ) {
            if (r0.ᲈᛵᲇᛶ == i && r0.ᲁᲈᲁᛶ == i3 && r0.ᛴᛱᛲᛵ == i2) {
                return r0;
            }
        }
        ᛵᛴᲈᛲ r1 = this.ᛲᛲᛸᲈ;
        r1.ᛲᛲᛸᲈ(i);
        r1.ᛸᛳᛱᛷ(i2);
        int i4 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i4 + 1;
        ᲇᲇᛶᛴ r2 = new ᲇᲇᛶᛴ(i4, i, i2, i3);
        ᛲᛴᲁᛷ(r2);
        return r2;
    }

    public final int ᛸᛳᛱᛷ(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r2 = ᲁᛱᲇᛳ(iHashCode); r2 != null; r2 = r2.ᛸᛳᛱᛷ) {
            if (r2.ᲈᛵᲇᛶ == 1 && r2.ᲁᲈᲁᛶ == iHashCode && r2.ᲇᛸᛵᛶ.equals(str)) {
                return r2.ᛶᛴᛵᲁ;
            }
        }
        ᛵᛴᲈᛲ r3 = this.ᛲᛲᛸᲈ;
        r3.ᛲᛲᛸᲈ(1);
        int length = str.length();
        int i = 0;
        if (length > 65535) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("UTF8 string too large");
            return 0;
        }
        int i2 = r3.ᲇᛲᛲᛳ;
        int i3 = i2 + 2;
        if (i3 + length > r3.ᲈᛵᲇᛶ.length) {
            r3.ᲈᛵᲇᛶ(length + 2);
        }
        byte[] bArr = r3.ᲈᛵᲇᛶ;
        bArr[i2] = (byte) (length >>> 8);
        bArr[i2 + 1] = (byte) length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 1 || cCharAt > 127) {
                r3.ᲇᛲᛲᛳ = i3;
                r3.ᛶᛴᛵᲁ(str, i, 65535);
                int i4 = this.ᛴᛱᛲᛵ;
                this.ᛴᛱᛲᛵ = i4 + 1;
                ᛲᛴᲁᛷ(new ᲇᲇᛶᛴ(i4, 1, iHashCode, str));
                return i4;
            }
            bArr[i3] = (byte) cCharAt;
            i++;
            i3++;
        }
        r3.ᲇᛲᛲᛳ = i3;
        int i5 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i5 + 1;
        ᛲᛴᲁᛷ(new ᲇᲇᛶᛴ(i5, 1, iHashCode, str));
        return i5;
    }

    public final ᲇᲇᛶᛴ ᲀᛵᛵᲁ(int i, String str) {
        int iHashCode = (str.hashCode() + i) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r1 = ᲁᛱᲇᛳ(iHashCode); r1 != null; r1 = r1.ᛸᛳᛱᛷ) {
            if (r1.ᲈᛵᲇᛶ == i && r1.ᲁᲈᲁᛶ == iHashCode && r1.ᲇᛸᛵᛶ.equals(str)) {
                return r1;
            }
        }
        this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ(i, ᛸᛳᛱᛷ(str));
        int i2 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i2 + 1;
        ᲇᲇᛶᛴ r2 = new ᲇᲇᛶᛴ(i2, i, iHashCode, str);
        ᛲᛴᲁᛷ(r2);
        return r2;
    }

    public final ᲇᲇᛶᛴ ᲁᛱᲇᛳ(int i) {
        ᲇᲇᛶᛴ[] r1 = this.ᲇᛸᛵᛶ;
        return r1[i % r1.length];
    }

    public final int ᲁᲈᛳᛸ(ᲇᲇᛶᛴ r5) {
        ᲇᲇᛶᛴ[] r0 = this.ᛷᲈᛸᲀ;
        if (r0 == null) {
            r0 = new ᲇᲇᛶᛴ[16];
            this.ᛷᲈᛸᲀ = r0;
        }
        if (this.ᲀᛵᛵᲁ == r0.length) {
            ᲇᲇᛶᛴ[] r1 = new ᲇᲇᛶᛴ[r0.length << 1];
            System.arraycopy(r0, 0, r1, 0, r0.length);
            this.ᛷᲈᛸᲀ = r1;
            r0 = r1;
        }
        int i = this.ᲀᛵᛵᲁ;
        this.ᲀᛵᛵᲁ = i + 1;
        r0[i] = r5;
        ᛲᛴᲁᛷ(r5);
        return r5.ᛶᛴᛵᲁ;
    }

    public final int ᲁᲈᲁᛶ(String str, String str2) {
        int iHashCode = ((str2.hashCode() * str.hashCode()) + 12) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r2 = ᲁᛱᲇᛳ(iHashCode); r2 != null; r2 = r2.ᛸᛳᛱᛷ) {
            if (r2.ᲈᛵᲇᛶ == 12 && r2.ᲁᲈᲁᛶ == iHashCode && r2.ᛸᛲᛵᲁ.equals(str) && r2.ᲇᛸᛵᛶ.equals(str2)) {
                return r2.ᛶᛴᛵᲁ;
            }
        }
        this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(12, ᛸᛳᛱᛷ(str), ᛸᛳᛱᛷ(str2));
        int i = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i + 1;
        ᛲᛴᲁᛷ(new ᲇᲇᛶᛴ(i, iHashCode, str, str2));
        return i;
    }

    public final ᲇᲇᛶᛴ ᲇᛲᛲᛳ(int i, int i2, String str, String str2) {
        int iHashCode = (((i2 + 1) * str2.hashCode() * str.hashCode()) + i) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r0 = ᲁᛱᲇᛳ(iHashCode); r0 != null; r0 = r0.ᛸᛳᛱᛷ) {
            if (r0.ᲈᛵᲇᛶ == i && r0.ᲁᲈᲁᛶ == iHashCode && r0.ᛴᛱᛲᛵ == i2 && r0.ᛸᛲᛵᲁ.equals(str) && r0.ᲇᛸᛵᛶ.equals(str2)) {
                return r0;
            }
        }
        this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(i, i2, ᲁᲈᲁᛶ(str, str2));
        int i3 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i3 + 1;
        ᲇᲇᛶᛴ r2 = new ᲇᲇᛶᛴ(i3, i, null, str, str2, i2, iHashCode);
        ᛲᛴᲁᛷ(r2);
        return r2;
    }

    public final ᲇᲇᛶᛴ ᲇᛸᛵᛶ(int i, long j) {
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        int i4 = (i + i2 + i3) & Integer.MAX_VALUE;
        for (ᲇᲇᛶᛴ r1 = ᲁᛱᲇᛳ(i4); r1 != null; r1 = r1.ᛸᛳᛱᛷ) {
            if (r1.ᲈᛵᲇᛶ == i && r1.ᲁᲈᲁᛶ == i4 && r1.ᛴᛱᛲᛵ == j) {
                return r1;
            }
        }
        int i5 = this.ᛴᛱᛲᛵ;
        ᛵᛴᲈᛲ r2 = this.ᛲᛲᛸᲈ;
        r2.ᛲᛲᛸᲈ(i);
        int i6 = r2.ᲇᛲᛲᛳ;
        int i7 = i6 + 8;
        if (i7 > r2.ᲈᛵᲇᛶ.length) {
            r2.ᲈᛵᲇᛶ(8);
        }
        byte[] bArr = r2.ᲈᛵᲇᛶ;
        bArr[i6] = (byte) (i3 >>> 24);
        bArr[i6 + 1] = (byte) (i3 >>> 16);
        bArr[i6 + 2] = (byte) (i3 >>> 8);
        bArr[i6 + 3] = (byte) i3;
        bArr[i6 + 4] = (byte) (i2 >>> 24);
        bArr[i6 + 5] = (byte) (i2 >>> 16);
        bArr[i6 + 6] = (byte) (i2 >>> 8);
        bArr[i6 + 7] = (byte) i2;
        r2.ᲇᛲᛲᛳ = i7;
        this.ᛴᛱᛲᛵ += 2;
        ᲇᲇᛶᛴ r4 = new ᲇᲇᛶᛴ(i5, i, j, i4);
        ᛲᛴᲁᛷ(r4);
        return r4;
    }

    public final ᲇᲇᛶᛴ ᲈᛵᲇᛶ(Object obj) {
        if (obj instanceof Integer) {
            return ᛸᛲᛵᲁ(3, ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return ᛸᛲᛵᲁ(3, ((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return ᛸᛲᛵᲁ(3, ((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return ᛸᛲᛵᲁ(3, ((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return ᛸᛲᛵᲁ(3, ((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return ᛸᛲᛵᲁ(4, Float.floatToRawIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return ᲇᛸᛵᛶ(5, ((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return ᲇᛸᛵᛶ(6, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof String) {
            return ᲀᛵᛵᲁ(8, (String) obj);
        }
        if (obj instanceof ᛷᲀᛲ) {
            ᛷᲀᛲ r7 = (ᛷᲀᛲ) obj;
            byte b = r7.ᛶᛴᛵᲁ;
            if (b == 12) {
                b = 10;
            }
            if (b == 10) {
                return ᲀᛵᛵᲁ(7, r7.ᲈᛵᲇᛶ.substring(r7.ᲇᛲᛲᛳ, r7.ᛸᛲᛵᲁ));
            }
            return b == 11 ? ᲀᛵᛵᲁ(16, r7.ᛸᛲᛵᲁ()) : ᲀᛵᛵᲁ(7, r7.ᛸᛲᛵᲁ());
        }
        if (obj instanceof ᲈᛸᛴᛵ) {
            ᲈᛸᛴᛵ r8 = (ᲈᛸᛴᛵ) obj;
            return ᛲᛲᛸᲈ(r8.ᛶᛴᛵᲁ, r8.ᲈᛵᲇᛶ, r8.ᲇᛲᛲᛳ, r8.ᛸᛲᛵᲁ, r8.ᲇᛸᛵᛶ);
        }
        if (obj instanceof ᲁᲁᲇᲀ) {
            ᲁᲁᲇᲀ r9 = (ᲁᲁᲇᲀ) obj;
            return ᲇᛲᛲᛳ(17, ᛶᛴᛵᲁ(r9.ᲇᛲᛲᛳ, r9.ᛸᛲᛵᲁ).ᛶᛴᛵᲁ, r9.ᛶᛴᛵᲁ, r9.ᲈᛵᲇᛶ);
        }
        ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(obj, "value ");
        return null;
    }
}
