package yyds;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛶᛳ {
    public final Object ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final Object ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final Object ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛷᲀᛶᛳ(ᛷᛲᛴᛵ r10, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i;
        int i2;
        this.ᛸᛲᛵᲁ = arrayList;
        this.ᲇᛸᛵᛶ = iArr;
        this.ᛴᛱᛲᛵ = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.ᛲᛲᛸᲈ = r10;
        ᲁᲈᛷᛶ r1 = (ᲁᲈᛷᛶ) r10.ᛲᛲᛸᲈ;
        int size = r1.ᛴᛱᛲᛵ.size();
        this.ᛶᛴᛵᲁ = size;
        int size2 = r1.ᛲᛲᛸᲈ.size();
        this.ᲈᛵᲇᛶ = size2;
        this.ᲇᛲᛲᛳ = true;
        ᛲᲈᛸᛷ r4 = arrayList.isEmpty() ? null : (ᛲᲈᛸᛷ) arrayList.get(0);
        if (r4 == null || r4.ᛶᛴᛵᲁ != 0 || r4.ᲈᛵᲇᛶ != 0) {
            arrayList.add(0, new ᛲᲈᛸᛷ(0, 0, 0));
        }
        arrayList.add(new ᛲᲈᛸᛷ(size, size2, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ᛲᲈᛸᛷ r2 = (ᛲᲈᛸᛷ) it.next();
            for (int i3 = 0; i3 < r2.ᲇᛲᛲᛳ; i3++) {
                int i4 = r2.ᛶᛴᛵᲁ + i3;
                int i5 = r2.ᲈᛵᲇᛶ + i3;
                int i6 = r10.ᲇᲈᛱᛵ(i4, i5) ? 1 : 2;
                iArr[i4] = (i5 << 4) | i6;
                iArr2[i5] = (i4 << 4) | i6;
            }
        }
        if (this.ᲇᛲᛲᛳ) {
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                ᛲᲈᛸᛷ r3 = (ᛲᲈᛸᛷ) it2.next();
                while (true) {
                    i = r3.ᛶᛴᛵᲁ;
                    if (i7 < i) {
                        if (iArr[i7] == 0) {
                            int size3 = arrayList.size();
                            int i8 = 0;
                            for (int i9 = 0; i9 < size3; i9++) {
                                ᛲᲈᛸᛷ r6 = (ᛲᲈᛸᛷ) arrayList.get(i9);
                                while (true) {
                                    i2 = r6.ᲈᛵᲇᛶ;
                                    if (i8 < i2) {
                                        if (iArr2[i8] == 0 && r10.ᛵᛷᛶ(i7, i8)) {
                                            int i10 = r10.ᲇᲈᛱᛵ(i7, i8) ? 8 : 4;
                                            iArr[i7] = (i8 << 4) | i10;
                                            iArr2[i8] = (i7 << 4) | i10;
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                i8 = r6.ᲇᛲᛲᛳ + i2;
                            }
                        }
                        i7++;
                    }
                }
                i7 = r3.ᲇᛲᛲᛳ + i;
            }
        }
    }

    public static ᲇᛱᛸᛴ ᛴᛱᛲᛵ(ArrayDeque arrayDeque, int i, boolean z) {
        ᲇᛱᛸᛴ r0;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                r0 = null;
                break;
            }
            r0 = (ᲇᛱᛸᛴ) it.next();
            if (r0.ᛶᛴᛵᲁ == i && r0.ᲇᛲᛲᛳ == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            ᲇᛱᛸᛴ r3 = (ᲇᛱᛸᛴ) it.next();
            if (z) {
                r3.ᲈᛵᲇᛶ--;
            } else {
                r3.ᲈᛵᲇᛶ++;
            }
        }
        return r0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static ᛷᲀᛶᛳ ᛸᛲᛵᲁ(ᛴᛷᛵᲇ r4, int i, ᛵᛴᲈᛲ r6, String str, ᛷᲀᛶᛳ r8) {
        ᛵᛴᲈᛲ r0 = new ᛵᛴᲈᛲ();
        int i2 = i >>> 24;
        if (i2 != 0 && i2 != 1) {
            switch (i2) {
                case 16:
                case 17:
                case 18:
                case 23:
                    r0.ᲇᛸᛵᛶ(i2, (i & 16776960) >> 8);
                    break;
                case 19:
                case 20:
                case 21:
                    r0.ᛲᛲᛸᲈ(i2);
                    break;
                case 22:
                    r0.ᲀᛵᛵᲁ(i >>> 16);
                    break;
                default:
                    switch (i2) {
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            r0.ᲇᛸᛵᛶ(i2, (i & 16776960) >> 8);
                            break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            r0.ᛸᛳᛱᛷ(i);
                            break;
                        default:
                            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                            return null;
                    }
                    break;
            }
        } else {
            r0.ᲀᛵᛵᲁ(i >>> 16);
        }
        if (r6 == null) {
            r0.ᛲᛲᛸᲈ(0);
        } else {
            byte[] bArr = r6.ᲈᛵᲇᛶ;
            int i3 = r6.ᲇᛲᛲᛳ;
            r0.ᲁᲈᲁᛶ(bArr, i3, (bArr[i3] << 1) + 1);
        }
        r0.ᲀᛵᛵᲁ(r4.ᛸᛳᛱᛷ(str));
        r0.ᲀᛵᛵᲁ(0);
        return new ᛷᲀᛶᛳ(r4, true, r0, r8);
    }

    public static void ᛸᛳᛱᛷ(int i, ᛷᲀᛶᛳ[] r7, int i2, ᛵᛴᲈᛲ r9) {
        int i3 = (i2 << 1) + 1;
        for (int i4 = 0; i4 < i2; i4++) {
            ᛷᲀᛶᛳ r4 = r7[i4];
            i3 += r4 == null ? 0 : r4.ᛶᛴᛵᲁ(null) - 8;
        }
        r9.ᲀᛵᛵᲁ(i);
        r9.ᛸᛳᛱᛷ(i3);
        r9.ᛲᛲᛸᲈ(i2);
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = 0;
            ᛷᲀᛶᛳ r5 = null;
            for (ᛷᲀᛶᛳ r0 = r7[i5]; r0 != null; r0 = (ᛷᲀᛶᛳ) r0.ᛴᛱᛲᛵ) {
                r0.ᲁᲈᛳᛸ();
                i6++;
                r5 = r0;
            }
            r9.ᲀᛵᛵᲁ(i6);
            while (r5 != null) {
                ᛵᛴᲈᛲ r1 = (ᛵᛴᲈᛲ) r5.ᲇᛸᛵᛶ;
                r9.ᲁᲈᲁᛶ(r1.ᲈᛵᲇᛶ, 0, r1.ᲇᛲᛲᛳ);
                r5 = (ᛷᲀᛶᛳ) r5.ᛲᛲᛸᲈ;
            }
        }
    }

    public static void ᲁᲈᲁᛶ(ᛴᛷᛵᲇ r1, ᛷᲀᛶᛳ r2, ᛷᲀᛶᛳ r3, ᛷᲀᛶᛳ r4, ᛷᲀᛶᛳ r5, ᛵᛴᲈᛲ r6) {
        if (r2 != null) {
            r2.ᛲᛲᛸᲈ(r1.ᛸᛳᛱᛷ("RuntimeVisibleAnnotations"), r6);
        }
        if (r3 != null) {
            r3.ᛲᛲᛸᲈ(r1.ᛸᛳᛱᛷ("RuntimeInvisibleAnnotations"), r6);
        }
        if (r4 != null) {
            r4.ᛲᛲᛸᲈ(r1.ᛸᛳᛱᛷ("RuntimeVisibleTypeAnnotations"), r6);
        }
        if (r5 != null) {
            r5.ᛲᛲᛸᲈ(r1.ᛸᛳᛱᛷ("RuntimeInvisibleTypeAnnotations"), r6);
        }
    }

    public static int ᲇᛲᛲᛳ(String str, ᛷᲀᛶᛳ[] r5, int i) {
        int i2 = (i << 1) + 7;
        for (int i3 = 0; i3 < i; i3++) {
            ᛷᲀᛶᛳ r3 = r5[i3];
            i2 += r3 == null ? 0 : r3.ᛶᛴᛵᲁ(str) - 8;
        }
        return i2;
    }

    public static ᛷᲀᛶᛳ ᲇᛸᛵᛶ(ᛴᛷᛵᲇ r2, String str, ᛷᲀᛶᛳ r4) {
        ᛵᛴᲈᛲ r0 = new ᛵᛴᲈᛲ();
        r0.ᲀᛵᛵᲁ(r2.ᛸᛳᛱᛷ(str));
        r0.ᲀᛵᛵᲁ(0);
        return new ᛷᲀᛶᛳ(r2, true, r0, r4);
    }

    public static int ᲈᛵᲇᛶ(ᛷᲀᛶᛳ r1, ᛷᲀᛶᛳ r2, ᛷᲀᛶᛳ r3, ᛷᲀᛶᛳ r4) {
        int i = r1 != null ? r1.ᛶᛴᛵᲁ("RuntimeVisibleAnnotations") : 0;
        if (r2 != null) {
            i += r2.ᛶᛴᛵᲁ("RuntimeInvisibleAnnotations");
        }
        if (r3 != null) {
            i += r3.ᛶᛴᛵᲁ("RuntimeVisibleTypeAnnotations");
        }
        return r4 != null ? r4.ᛶᛴᛵᲁ("RuntimeInvisibleTypeAnnotations") + i : i;
    }

    public final void ᛲᛲᛸᲈ(int i, ᛵᛴᲈᛲ r7) {
        int i2 = 2;
        ᛷᲀᛶᛳ r2 = null;
        int i3 = 0;
        while (this != null) {
            this.ᲁᲈᛳᛸ();
            i2 += ((ᛵᛴᲈᛲ) this.ᲇᛸᛵᛶ).ᲇᛲᛲᛳ;
            i3++;
            r2 = this;
            this = (ᛷᲀᛶᛳ) this.ᛴᛱᛲᛵ;
        }
        r7.ᲀᛵᛵᲁ(i);
        r7.ᛸᛳᛱᛷ(i2);
        r7.ᲀᛵᛵᲁ(i3);
        while (r2 != null) {
            ᛵᛴᲈᛲ r5 = (ᛵᛴᲈᛲ) r2.ᲇᛸᛵᛶ;
            r7.ᲁᲈᲁᛶ(r5.ᲈᛵᲇᛶ, 0, r5.ᲇᛲᛲᛳ);
            r2 = (ᛷᲀᛶᛳ) r2.ᛲᛲᛸᲈ;
        }
    }

    public final int ᛶᛴᛵᲁ(String str) {
        if (str != null) {
            ((ᛴᛷᛵᲇ) this.ᛸᛲᛵᲁ).ᛸᛳᛱᛷ(str);
        }
        int i = 8;
        while (this != null) {
            i += ((ᛵᛴᲈᛲ) this.ᲇᛸᛵᛶ).ᲇᛲᛲᛳ;
            this = (ᛷᲀᛶᛳ) this.ᛴᛱᛲᛵ;
        }
        return i;
    }

    public final ᛷᲀᛶᛳ ᛷᲈᛸᲀ(String str) {
        ᛴᛷᛵᲇ r0 = (ᛴᛷᛵᲇ) this.ᛸᛲᛵᲁ;
        ᛵᛴᲈᛲ r1 = (ᛵᛴᲈᛲ) this.ᲇᛸᛵᛶ;
        this.ᲈᛵᲇᛶ++;
        if (this.ᲇᛲᛲᛳ) {
            r1.ᲀᛵᛵᲁ(r0.ᛸᛳᛱᛷ(str));
        }
        r1.ᲇᛸᛵᛶ(91, 0);
        return new ᛷᲀᛶᛳ(r0, false, r1, (ᛷᲀᛶᛳ) null);
    }

    public final void ᲀᛵᛵᲁ(Object obj, String str) {
        ᛴᛷᛵᲇ r0 = (ᛴᛷᛵᲇ) this.ᛸᛲᛵᲁ;
        ᛵᛴᲈᛲ r1 = (ᛵᛴᲈᛲ) this.ᲇᛸᛵᛶ;
        this.ᲈᛵᲇᛶ++;
        if (this.ᲇᛲᛲᛳ) {
            r1.ᲀᛵᛵᲁ(r0.ᛸᛳᛱᛷ(str));
        }
        if (obj instanceof String) {
            r1.ᲇᛸᛵᛶ(115, r0.ᛸᛳᛱᛷ((String) obj));
            return;
        }
        if (obj instanceof Byte) {
            r1.ᲇᛸᛵᛶ(66, r0.ᛸᛲᛵᲁ(3, ((Byte) obj).byteValue()).ᛶᛴᛵᲁ);
            return;
        }
        if (obj instanceof Boolean) {
            r1.ᲇᛸᛵᛶ(90, r0.ᛸᛲᛵᲁ(3, ((Boolean) obj).booleanValue() ? 1 : 0).ᛶᛴᛵᲁ);
            return;
        }
        if (obj instanceof Character) {
            r1.ᲇᛸᛵᛶ(67, r0.ᛸᛲᛵᲁ(3, ((Character) obj).charValue()).ᛶᛴᛵᲁ);
            return;
        }
        if (obj instanceof Short) {
            r1.ᲇᛸᛵᛶ(83, r0.ᛸᛲᛵᲁ(3, ((Short) obj).shortValue()).ᛶᛴᛵᲁ);
            return;
        }
        if (obj instanceof ᛷᲀᛲ) {
            r1.ᲇᛸᛵᛶ(99, r0.ᛸᛳᛱᛷ(((ᛷᲀᛲ) obj).ᛸᛲᛵᲁ()));
            return;
        }
        int i = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            r1.ᲇᛸᛵᛶ(91, bArr.length);
            int length = bArr.length;
            while (i < length) {
                r1.ᲇᛸᛵᛶ(66, r0.ᛸᛲᛵᲁ(3, bArr[i]).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            r1.ᲇᛸᛵᛶ(91, zArr.length);
            int length2 = zArr.length;
            while (i < length2) {
                r1.ᲇᛸᛵᛶ(90, r0.ᛸᛲᛵᲁ(3, zArr[i] ? 1 : 0).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            r1.ᲇᛸᛵᛶ(91, sArr.length);
            int length3 = sArr.length;
            while (i < length3) {
                r1.ᲇᛸᛵᛶ(83, r0.ᛸᛲᛵᲁ(3, sArr[i]).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            r1.ᲇᛸᛵᛶ(91, cArr.length);
            int length4 = cArr.length;
            while (i < length4) {
                r1.ᲇᛸᛵᛶ(67, r0.ᛸᛲᛵᲁ(3, cArr[i]).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            r1.ᲇᛸᛵᛶ(91, iArr.length);
            int length5 = iArr.length;
            while (i < length5) {
                r1.ᲇᛸᛵᛶ(73, r0.ᛸᛲᛵᲁ(3, iArr[i]).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            r1.ᲇᛸᛵᛶ(91, jArr.length);
            int length6 = jArr.length;
            while (i < length6) {
                r1.ᲇᛸᛵᛶ(74, r0.ᲇᛸᛵᛶ(5, jArr[i]).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            r1.ᲇᛸᛵᛶ(91, fArr.length);
            int length7 = fArr.length;
            while (i < length7) {
                r1.ᲇᛸᛵᛶ(70, r0.ᛸᛲᛵᲁ(4, Float.floatToRawIntBits(fArr[i])).ᛶᛴᛵᲁ);
                i++;
            }
            return;
        }
        if (!(obj instanceof double[])) {
            ᲇᲇᛶᛴ r8 = r0.ᲈᛵᲇᛶ(obj);
            r1.ᲇᛸᛵᛶ(".s.IFJDCS".charAt(r8.ᲈᛵᲇᛶ), r8.ᛶᛴᛵᲁ);
            return;
        }
        double[] dArr = (double[]) obj;
        r1.ᲇᛸᛵᛶ(91, dArr.length);
        int length8 = dArr.length;
        while (i < length8) {
            r1.ᲇᛸᛵᛶ(68, r0.ᲇᛸᛵᛶ(6, Double.doubleToRawLongBits(dArr[i])).ᛶᛴᛵᲁ);
            i++;
        }
    }

    public final void ᲁᲈᛳᛸ() {
        int i = this.ᛶᛴᛵᲁ;
        if (i != -1) {
            byte[] bArr = ((ᛵᛴᲈᛲ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ;
            int i2 = this.ᲈᛵᲇᛶ;
            bArr[i] = (byte) (i2 >>> 8);
            bArr[i + 1] = (byte) i2;
        }
    }

    public ᛷᲀᛶᛳ(ᛴᛷᛵᲇ r1, boolean z, ᛵᛴᲈᛲ r3, ᛷᲀᛶᛳ r4) {
        this.ᛸᛲᛵᲁ = r1;
        this.ᲇᛲᛲᛳ = z;
        this.ᲇᛸᛵᛶ = r3;
        int i = r3.ᲇᛲᛲᛳ;
        this.ᛶᛴᛵᲁ = i == 0 ? -1 : i - 2;
        this.ᛴᛱᛲᛵ = r4;
        if (r4 != null) {
            r4.ᛲᛲᛸᲈ = this;
        }
    }
}
