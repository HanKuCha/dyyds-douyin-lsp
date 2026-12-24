package yyds;

import android.R;
import android.content.Context;
import android.os.Build;
import android.widget.Button;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛴᛸᛳᛶ {
    public static boolean ᛴᛱᛲᛵ;
    public static final float[] ᛶᛴᛵᲁ = new float[91];
    public static final ᛸᛲᲈᛴ ᲈᛵᲇᛶ = new ᛸᛲᲈᛴ("UNDEFINED", (byte) 1);
    public static final ᛸᛲᲈᛴ ᲇᛲᛲᛳ = new ᛸᛲᲈᛴ("REUSABLE_CLAIMED", (byte) 1);
    public static final ᛸᛲᲈᛴ ᛸᛲᛵᲁ = new ᛸᛲᲈᛴ("NO_OWNER", (byte) 1);
    public static final Object ᲇᛸᛵᛶ = new Object();

    public static final boolean ᛲᛲᛸᲈ(ᲀᛸᛶᲀ r2, int i, ᛵᛵᛴ r4, boolean z) {
        boolean z2;
        synchronized (ᲇᛸᛵᛶ) {
            int i2 = r2.ᛸᛲᛵᲁ;
            if (i2 == i) {
                r2.ᲇᛲᛲᛳ = r4;
                z2 = true;
                if (z) {
                    r2.ᲇᛸᛵᛶ++;
                }
                r2.ᛸᛲᛵᲁ = i2 + 1;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public static final boolean ᛲᛴᲁᛷ(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
            fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
            fArr2[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
            fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
            float f31 = -f5;
            fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
            fArr2[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
            float f32 = -f13;
            fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
            fArr2[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
            fArr2[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
            fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
            fArr2[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
            fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
            fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
            fArr2[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
            fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
            fArr2[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        }
        return !(f29 == 0.0f);
    }

    public static final ᲀᛷᛱᛱ ᛲᲀᛳᛶ(ᛲᛲᛷ r2, ᲁᲇᛷᛱ r3, Object obj) {
        ᲀᛷᛱᛱ r1 = null;
        if ((r2 instanceof ᛵᲇᲀᛱ) && r3.ᛳᲈᲁᛲ(ᲇᛷᛷᛴ.ᛸᛳᛱᛷ) != null) {
            ᛵᲇᲀᛱ r4 = (ᛵᲇᲀᛱ) r2;
            while (!(r4 instanceof ᲈᛸᛱᲈ) && (r4 = r4.ᛲᛲᛸᲈ()) != null) {
                if (r4 instanceof ᲀᛷᛱᛱ) {
                    r1 = (ᲀᛷᛱᛱ) r4;
                    break;
                }
            }
            if (r1 != null) {
                r1.ᛱᲀᛲᲀ(r3, obj);
            }
        }
        return r1;
    }

    public static String ᛳᲈᲁᛲ(int i) {
        if (i == 0) {
            return "Clear";
        }
        if (i == 1) {
            return "Src";
        }
        if (i == 2) {
            return "Dst";
        }
        if (i == 3) {
            return "SrcOver";
        }
        if (i == 4) {
            return "DstOver";
        }
        if (i == 5) {
            return "SrcIn";
        }
        if (i == 6) {
            return "DstIn";
        }
        if (i == 7) {
            return "SrcOut";
        }
        if (i == 8) {
            return "DstOut";
        }
        if (i == 9) {
            return "SrcAtop";
        }
        if (i == 10) {
            return "DstAtop";
        }
        if (i == 11) {
            return "Xor";
        }
        if (i == 12) {
            return "Plus";
        }
        if (i == 13) {
            return "Modulate";
        }
        if (i == 14) {
            return "Screen";
        }
        if (i == 15) {
            return "Overlay";
        }
        if (i == 16) {
            return "Darken";
        }
        if (i == 17) {
            return "Lighten";
        }
        if (i == 18) {
            return "ColorDodge";
        }
        if (i == 19) {
            return "ColorBurn";
        }
        if (i == 20) {
            return "HardLight";
        }
        if (i == 21) {
            return "Softlight";
        }
        if (i == 22) {
            return "Difference";
        }
        if (i == 23) {
            return "Exclusion";
        }
        if (i == 24) {
            return "Multiply";
        }
        if (i == 25) {
            return "Hue";
        }
        if (i == 26) {
            return "Saturation";
        }
        if (i == 27) {
            return "Color";
        }
        return i == 28 ? "Luminosity" : "Unknown";
    }

    public static final void ᛴᛱᛲᛵ(ᛸᛴᲀᲈ r16, ᲈᛱᛴᲀ r17, long j) {
        ᛵᲈᲈᛷ r1 = (ᛵᲈᲈᛷ) r16.ᛲᛲᛸᲈ;
        ᛳᛸᛷᛷ r4 = (ᛳᛸᛷᛷ) r1.ᲇᛲᛲᛳ;
        ᛳᛸᛷᛷ r5 = (ᛳᛸᛷᛷ) r1.ᲈᛵᲇᛶ;
        boolean z = ᛱᛶᲀᲁ.ᛴᛱᛲᛵ(r17);
        long j2 = r17.ᲈᛵᲇᛶ;
        if (z) {
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r5.ᲈᛵᲇᛶ);
            r5.ᲇᛲᛲᛳ = 0;
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r4.ᲈᛵᲇᛶ);
            r4.ᲇᛲᛲᛳ = 0;
            r1.ᛶᛴᛵᲁ = 0L;
        }
        if (!ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r17)) {
            List list = r17.ᛶᛲᲁᲀ;
            if (list == null) {
                list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            }
            int i = 0;
            for (int size = list.size(); i < size; size = size) {
                ᛷᲈᛳᛱ r14 = (ᛷᲈᛳᛱ) list.get(i);
                r1.ᛶᛴᛵᲁ(r14.ᛶᛴᛵᲁ, ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(r14.ᲇᛸᛵᛶ, j));
                i++;
            }
            r1.ᛶᛴᛵᲁ(j2, ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(r17.ᲁᛱᲇᛳ, j));
        }
        if (ᛱᛶᲀᲁ.ᲁᲈᲁᛶ(r17) && j2 - r1.ᛶᛴᛵᲁ > 40) {
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r5.ᲈᛵᲇᛶ);
            r5.ᲇᛲᛲᛳ = 0;
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r4.ᲈᛵᲇᛶ);
            r4.ᲇᛲᛲᛳ = 0;
            r1.ᛶᛴᛵᲁ = 0L;
        }
        r1.ᛶᛴᛵᲁ = j2;
    }

    public static final ᲁᲇᛷᛱ ᛵᛷᛶ(ᛷᲈᛱᲈ r1, ᲁᲇᛷᛱ r2) {
        ᲁᲇᛷᛱ r3 = ᛶᛲᲁᲀ(r1.ᛸᛳᛱᛷ(), r2, true);
        ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return (r3 == r4 || r3.ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᲁᛶ) != null) ? r3 : r3.ᲇᲀᛴᛸ(r4);
    }

    public static final void ᛵᲇᛴᲇ(Object obj, ᛲᛲᛷ r10) {
        if (!(r10 instanceof ᛴᛷᛴᛸ)) {
            r10.ᛷᲈᛸᲀ(obj);
            return;
        }
        ᛴᛷᛴᛸ r11 = (ᛴᛷᛴᛸ) r10;
        ᛴᛶᛲᛳ r0 = r11.ᛸᛳᛱᛷ;
        ᲀᛶᛲᲀ r1 = r11.ᲀᛵᛵᲁ;
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        Object obj2 = th == null ? obj : new ᲈᛸᛷᛶ(th, false);
        if (r0.ᲇᛵᲀᛷ(r1.ᛶᛴᛵᲁ())) {
            r11.ᛷᲈᛸᲀ = obj2;
            r11.ᲁᲈᲁᛶ = 1;
            r0.ᛱᛸᛷᛸ(r1.ᛶᛴᛵᲁ(), r11);
            return;
        }
        ᛵᛵᛱᲁ r2 = ᛶᛳᲇᲁ.ᛶᛴᛵᲁ();
        if (r2.ᛲᛲᛸᲈ >= 4294967296L) {
            r11.ᛷᲈᛸᲀ = obj2;
            r11.ᲁᲈᲁᛶ = 1;
            r2.ᛵᛸᛵᛴ(r11);
            return;
        }
        r2.ᲇᛱᲈᛵ(true);
        try {
            ᛵᛳᛵᛶ r3 = (ᛵᛳᛵᛶ) r1.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
            if (r3 == null || r3.ᲈᛵᲇᛶ()) {
                Object obj3 = r11.ᲁᲈᛳᛸ;
                ᲁᲇᛷᛱ r4 = r1.ᛶᛴᛵᲁ();
                Object obj4 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r4, obj3);
                ᲀᛷᛱᛱ r5 = obj4 != ᛲᛸᛸᛲ.ᛸᛲᛵᲁ ? ᛲᲀᛳᛶ(r1, r4, obj4) : null;
                try {
                    r1.ᛷᲈᛸᲀ(obj);
                    if (r5 == null || r5.ᛳᛵᲀᛶ()) {
                        ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r4, obj4);
                    }
                } catch (Throwable th2) {
                    if (r5 == null || r5.ᛳᛵᲀᛶ()) {
                        ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r4, obj4);
                    }
                    throw th2;
                }
            } else {
                r11.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(r3.ᛵᛷᛶ()));
            }
            while (r2.ᛴᛸᲁᛷ()) {
            }
        } catch (Throwable th3) {
            try {
                r11.ᲁᲈᲁᛶ(th3);
            } finally {
                r2.ᛶᲈᛸ(true);
            }
        }
    }

    public static final long ᛶᛱᛳᛸ(int i, ᛵᲀᲈᲈ r3) {
        if (r3.compareTo(ᛵᲀᲈᲈ.ᛸᛳᛱᛷ) > 0) {
            return ᲇᲈᛷᲈ(i, r3);
        }
        long jConvert = TimeUnit.NANOSECONDS.convert(i, r3.ᛴᛱᛲᛵ);
        ᛴᛳᛳᛵ r0 = ᛱᲀᲈᛵ.ᛴᛱᛲᛵ;
        long j = jConvert << 1;
        int i2 = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
        return j;
    }

    public static final ᲁᲇᛷᛱ ᛶᛲᲁᲀ(ᲁᲇᛷᛱ r3, ᲁᲇᛷᛱ r4, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r3.ᲇᛸᛵᛶ(bool, new ᛴᛶᲈᛱ((byte) 22))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) r4.ᲇᛸᛵᛶ(bool, new ᛴᛶᲈᛱ((byte) 22))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return r3.ᲇᲀᛴᛸ(r4);
        }
        ᛴᛶᲈᛱ r0 = new ᛴᛶᲈᛱ((byte) 23);
        ᛲᛲᲈᛶ r1 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        ᲁᲇᛷᛱ r5 = (ᲁᲇᛷᛱ) r3.ᲇᛸᛵᛶ(r1, r0);
        Object obj = r4;
        if (zBooleanValue2) {
            obj = r4.ᲇᛸᛵᛶ(r1, new ᛴᛶᲈᛱ((byte) 24));
        }
        return r5.ᲇᲀᛴᛸ((ᲁᲇᛷᛱ) obj);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0160  */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:104:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x016c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x0179  */
    /* JADX WARN: Code duplicated, block: B:111:0x017b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x018a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0197  */
    /* JADX WARN: Code duplicated, block: B:121:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0117  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0120  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x014c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    public static final long ᛶᛴᛵᲁ(float f, float f2, float f3, float f4, ᛶᛵᛴᲀ r25) {
        int i;
        int i2;
        short s;
        float f5;
        float f6;
        int iFloatToRawIntBits;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        int i9;
        float f7;
        float f8;
        int iFloatToRawIntBits2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        short s3;
        int i16;
        float f9;
        if (r25.ᲇᛲᛲᛳ()) {
            float f10 = f4 < 0.0f ? 0.0f : f4;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            int i17 = ((int) ((f10 * 255.0f) + 0.5f)) << 24;
            float f11 = f < 0.0f ? 0.0f : f;
            if (f11 > 1.0f) {
                f11 = 1.0f;
            }
            int i18 = i17 | (((int) ((f11 * 255.0f) + 0.5f)) << 16);
            float f12 = f2 < 0.0f ? 0.0f : f2;
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            int i19 = i18 | (((int) ((f12 * 255.0f) + 0.5f)) << 8);
            f9 = f3 >= 0.0f ? f3 : 0.0f;
            long j = ((long) (i19 | ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i20 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
            return j;
        }
        int i21 = r25.ᲇᛲᛲᛳ;
        if (i21 == -1) {
            ᲀᲀᲀᛴ.ᛶᛴᛵᲁ("Unknown color space, please use a color space in ColorSpaces");
        }
        int i22 = 0;
        float f13 = r25.ᲈᛵᲇᛶ(0);
        float f14 = r25.ᛶᛴᛵᲁ(0);
        if (f >= f13) {
            f13 = f;
        }
        if (f13 <= f14) {
            f14 = f13;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f14);
        int i23 = iFloatToRawIntBits3 >>> 31;
        int i24 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i25 = iFloatToRawIntBits3 & 8388607;
        if (i24 == 255) {
            i2 = i25 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i24 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else {
                if (i > 0) {
                    int i26 = i25 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        s = (short) ((((i << 10) | i26) + 1) | (i23 << 15));
                    } else {
                        i2 = i26;
                    }
                    f5 = r25.ᲈᛵᲇᛶ(1);
                    f6 = r25.ᛶᛴᛵᲁ(1);
                    if (f2 >= f5) {
                        f5 = f2;
                    }
                    if (f5 <= f6) {
                        f6 = f5;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(f6);
                    i3 = iFloatToRawIntBits >>> 31;
                    i4 = (iFloatToRawIntBits >>> 23) & 255;
                    i5 = iFloatToRawIntBits & 8388607;
                    if (i4 == 255) {
                        if (i5 != 0) {
                            i8 = 512;
                        } else {
                            i8 = 0;
                        }
                        i6 = 31;
                    } else {
                        i6 = i4 - 112;
                        if (i6 >= 31) {
                            i8 = 0;
                            i6 = 49;
                        } else {
                            if (i6 <= 0) {
                                i7 = i5 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                                } else {
                                    i8 = i7;
                                }
                                f7 = r25.ᲈᛵᲇᛶ(2);
                                f8 = r25.ᛶᛴᛵᲁ(2);
                                if (f3 >= f7) {
                                    f7 = f3;
                                }
                                if (f7 <= f8) {
                                    f8 = f7;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                                i10 = iFloatToRawIntBits2 >>> 31;
                                i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i12 = 8388607 & iFloatToRawIntBits2;
                                if (i11 == 255) {
                                    i15 = i12 != 0 ? 512 : 0;
                                    i22 = 31;
                                } else {
                                    i13 = i11 - 112;
                                    if (i13 >= 31) {
                                        i15 = 0;
                                        i22 = 49;
                                    } else {
                                        if (i13 <= 0) {
                                            i14 = i12 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                            } else {
                                                i15 = i14;
                                                i22 = i13;
                                            }
                                            f9 = f4 >= 0.0f ? f4 : 0.0f;
                                            long j2 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                            int i27 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                                            return j2;
                                        }
                                        if (i13 >= -10) {
                                            i16 = (i12 | 8388608) >> (1 - i13);
                                            if ((i16 & 4096) != 0) {
                                                i16 += 8192;
                                            }
                                            i15 = i16 >> 13;
                                        } else {
                                            i15 = 0;
                                        }
                                    }
                                }
                                s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                                if (f4 >= 0.0f) {
                                }
                                long j3 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i28 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                                return j3;
                            }
                            if (i6 >= -10) {
                                i9 = (i5 | 8388608) >> (1 - i6);
                                if ((i9 & 4096) != 0) {
                                    i9 += 8192;
                                }
                                i8 = i9 >> 13;
                                i6 = 0;
                            } else {
                                i8 = 0;
                                i6 = 0;
                            }
                        }
                    }
                    s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
                    f7 = r25.ᲈᛵᲇᛶ(2);
                    f8 = r25.ᛶᛴᛵᲁ(2);
                    if (f3 >= f7) {
                        f7 = f3;
                    }
                    if (f7 <= f8) {
                        f8 = f7;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i22 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i22 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i22 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                long j4 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i29 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                                return j4;
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    long j5 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i210 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                    return j5;
                }
                if (i >= -10) {
                    int i30 = (i25 | 8388608) >> (1 - i);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i2 = i30 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        s = (short) ((i23 << 15) | (i << 10) | i2);
        f5 = r25.ᲈᛵᲇᛶ(1);
        f6 = r25.ᛶᛴᛵᲁ(1);
        if (f2 >= f5) {
            f5 = f2;
        }
        if (f5 <= f6) {
            f6 = f5;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(f6);
        i3 = iFloatToRawIntBits >>> 31;
        i4 = (iFloatToRawIntBits >>> 23) & 255;
        i5 = iFloatToRawIntBits & 8388607;
        if (i4 == 255) {
            if (i5 != 0) {
                i8 = 512;
            } else {
                i8 = 0;
            }
            i6 = 31;
        } else {
            i6 = i4 - 112;
            if (i6 >= 31) {
                i8 = 0;
                i6 = 49;
            } else {
                if (i6 <= 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                    } else {
                        i8 = i7;
                    }
                    f7 = r25.ᲈᛵᲇᛶ(2);
                    f8 = r25.ᛶᛴᛵᲁ(2);
                    if (f3 >= f7) {
                        f7 = f3;
                    }
                    if (f7 <= f8) {
                        f8 = f7;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i22 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i22 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i22 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                long j6 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i211 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                                return j6;
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    long j7 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i212 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                    return j7;
                }
                if (i6 >= -10) {
                    i9 = (i5 | 8388608) >> (1 - i6);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i8 = i9 >> 13;
                    i6 = 0;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
            }
        }
        s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
        f7 = r25.ᲈᛵᲇᛶ(2);
        f8 = r25.ᛶᛴᛵᲁ(2);
        if (f3 >= f7) {
            f7 = f3;
        }
        if (f7 <= f8) {
            f8 = f7;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f8);
        i10 = iFloatToRawIntBits2 >>> 31;
        i11 = (iFloatToRawIntBits2 >>> 23) & 255;
        i12 = 8388607 & iFloatToRawIntBits2;
        if (i11 == 255) {
            i15 = i12 != 0 ? 512 : 0;
            i22 = 31;
        } else {
            i13 = i11 - 112;
            if (i13 >= 31) {
                i15 = 0;
                i22 = 49;
            } else {
                if (i13 <= 0) {
                    i14 = i12 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                    } else {
                        i15 = i14;
                        i22 = i13;
                    }
                    if (f4 >= 0.0f) {
                    }
                    long j8 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i213 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
                    return j8;
                }
                if (i13 >= -10) {
                    i16 = (i12 | 8388608) >> (1 - i13);
                    if ((i16 & 4096) != 0) {
                        i16 += 8192;
                    }
                    i15 = i16 >> 13;
                } else {
                    i15 = 0;
                }
            }
        }
        s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
        if (f4 >= 0.0f) {
        }
        long j9 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f9 <= 1.0f ? f9 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
        int i214 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return j9;
    }

    public static final float ᛷᲈᛸᲀ(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final long ᛸᛲᛵᲁ(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : ᛲᛸᛸᛲ.ᲇᛸᛵᛶ(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0044 A[RETURN] */
    public static final int ᛸᛳᛱᛷ(ᛷᛱᲁᛵ r5, String str) {
        int columnCount = r5.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(r5.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String str2 = "`" + str + '`';
        int columnCount2 = r5.getColumnCount();
        while (i < columnCount2) {
            if (str2.equals(r5.getColumnName(i))) {
                if (i >= 0) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static final ᲁᛱᛵᲁ ᛸᛳᛶᲁ(ᛳᲈᲀᛳ r2, int i) {
        ᲁᛱᛵᲁ r3 = ((ᲁᛱᛵᲁ) r2).ᛴᛱᛲᛵ.ᛷᲈᛸᲀ;
        if (r3 == null || (r3.ᛸᛳᛱᛷ & i) == 0) {
            return null;
        }
        while (r3 != null) {
            int i2 = r3.ᲁᲈᲁᛶ;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return r3;
            }
            r3 = r3.ᛷᲈᛸᲀ;
        }
        return null;
    }

    public static final void ᛸᛴᲈᛳ(ᛶᲀᛳᛲ r9, ᲀᛱᛷ r10, ᛲᛷᛷᲈ r11, ᲇᲇᛱᛱ r12, ᛶᛷᛳᲀ r13) {
        int i;
        String str;
        r9.ᛴᛱᛲᛵ = r13;
        List list = r13.ᛶᛴᛵᲁ;
        boolean z = r13.ᲈᛵᲇᛶ;
        LinkedHashMap linkedHashMap = r10.ᲇᛸᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100584383844352L);
        ArrayList arrayList = r10.ᲇᛲᛲᛳ;
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it.next()));
        }
        ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it2.next()));
        }
        if (arrayList2.equals(arrayList3)) {
            ᲁᛴᛲᲇ r2 = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList);
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = r2.iterator();
            while (true) {
                ᲈᲈᛵᛱ r5 = (ᲈᲈᛵᛱ) it3;
                if (!r5.ᲁᲈᲁᛶ) {
                    break;
                }
                Object next = r5.next();
                int iIntValue = ((Number) next).intValue();
                if (arrayList.get(iIntValue) != list.get(iIntValue)) {
                    arrayList4.add(next);
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    int iIntValue2 = ((Number) it4.next()).intValue();
                    arrayList.set(iIntValue2, list.get(iIntValue2));
                    linkedHashMap.remove(arrayList3.get(iIntValue2));
                }
                r10.ᛷᲈᛸᲀ(arrayList.size(), arrayList4);
                r10.ᛸᛳᛱᛷ();
            }
        } else {
            int size = arrayList.size();
            if (list.size() > size) {
                Iterable iterable = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList2);
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it5 = iterable.iterator();
                    while (true) {
                        ᲈᲈᛵᛱ r6 = (ᲈᲈᛵᛱ) it5;
                        if (r6.ᲁᲈᲁᛶ) {
                            int iNextInt = r6.nextInt();
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(arrayList2.get(iNextInt), arrayList3.get(iNextInt))) {
                                arrayList.clear();
                                arrayList.addAll(list);
                                HashSet hashSet = new HashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 12)));
                                ᲈᛴᛱᛵ.ᲈᲇᛱᲀ(arrayList3, hashSet);
                                r10.ᛸᛲᛵᲁ.retainAll(hashSet);
                                linkedHashMap.clear();
                                r10.ᲇᛲᛲᛳ();
                                r10.ᛸᛳᛱᛷ();
                            }
                        }
                    }
                }
                ᲁᛴᛲᲇ r4 = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList2);
                ArrayList arrayList5 = new ArrayList();
                Iterator it6 = r4.iterator();
                while (true) {
                    ᲈᲈᛵᛱ r7 = (ᲈᲈᛵᛱ) it6;
                    if (!r7.ᲁᲈᲁᛶ) {
                        break;
                    }
                    Object next2 = r7.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (arrayList.get(iIntValue3) != list.get(iIntValue3)) {
                        arrayList5.add(next2);
                    }
                }
                Iterator it7 = arrayList5.iterator();
                while (it7.hasNext()) {
                    int iIntValue4 = ((Number) it7.next()).intValue();
                    arrayList.set(iIntValue4, list.get(iIntValue4));
                    linkedHashMap.remove(arrayList2.get(iIntValue4));
                }
                r10.ᛷᲈᛸᲀ(size, arrayList5);
                arrayList.addAll(list.subList(size, list.size()));
                r10.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(size, list.size() - size);
                r10.ᛸᛳᛱᛷ();
            } else {
                arrayList.clear();
                arrayList.addAll(list);
                HashSet hashSet2 = new HashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 12)));
                ᲈᛴᛱᛵ.ᲈᲇᛱᲀ(arrayList3, hashSet2);
                r10.ᛸᛲᛵᲁ.retainAll(hashSet2);
                linkedHashMap.clear();
                r10.ᲇᛲᛲᛳ();
                r10.ᛸᛳᛱᛷ();
            }
        }
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it8 = arrayList.iterator();
            i = 0;
            while (it8.hasNext()) {
                if (r10.ᲁᲈᲁᛶ((Aweme) it8.next()) && (i = i + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        TextView textView = (TextView) r11.ᛷᲈᛸᲀ;
        Button button = (Button) r11.ᛸᛳᛱᛷ;
        if (r12.ᛴᛱᛲᛵ) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357075535794176L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357127075401728L);
        } else if (z) {
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357148550238208L));
            sb.append(list.size());
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357170025074688L));
            sb.append(i);
            str = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-357187204943872L, sb);
        } else {
            StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357243039518720L));
            sb2.append(list.size());
            sb2.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-357255924420608L));
            sb2.append(i);
            str = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-357273104289792L, sb2);
        }
        textView.setText(str);
        button.setVisibility(z ? 0 : 8);
        button.setEnabled(!r12.ᛴᛱᛲᛵ);
        button.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r12.ᛴᛱᛲᛵ ? -357337528799232L : -357359003635712L));
    }

    public static final ᛷᲇᲀᲈ ᲀᛵᛵᲁ(Context context) {
        ᛴᛶᛲᲀ r1 = new ᛴᛶᛲᲀ((byte) 16);
        context.getApplicationContext();
        return new ᛷᲇᲀᲈ(r1, new ᛶᛵᲁᛶ(Build.VERSION.SDK_INT >= 31 ? ᛲᛸᲇᛴ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context) : 0));
    }

    public static final long ᲁᛱᲇᛳ(int i) {
        return ᲁᛵᲀᛵ(4294967296L, i);
    }

    public static final void ᲁᛵᛵᛶ(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    public static final long ᲁᛵᲀᛵ(long j, float f) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        ᛲᛴᲈᛶ[] r6 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        return jFloatToRawIntBits;
    }

    public static final long ᲁᲈᛳᛸ(long j) {
        long j2 = (j << 1) + 1;
        ᛱᲀᲈᛵ.ᛴᛱᛲᛵ.getClass();
        int i = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
        return j2;
    }

    public static final int ᲁᲈᲁᛶ(long j, long[] jArr) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final long ᲇᛲᛲᛳ(long j) {
        long j2 = j << 32;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return j2;
    }

    public static final void ᲇᛸᛵᛶ(ᛴᛲᲈᲇ r4, ᛵᛲᛸ r5) {
        ᛵᲁᛲᲇ r0 = r5.ᛸᛲᛵᲁ;
        ᛴᲀᛶᛷ r1 = r0.ᛴᛱᛲᛵ;
        Object obj = r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᛱᛳᛸ);
        if (obj == null) {
            obj = null;
        }
        if (ᛳᛲᛵᲁ.ᲇᛸᛵᛶ(r5)) {
            Object obj2 = r1.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲈᛴᛱᲇ);
            if (obj2 == null) {
                obj2 = null;
            }
            ᛵᲈᛲᛴ r6 = (ᛵᲈᛲᛴ) obj2;
            if (r6 != null) {
                r4.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, R.id.accessibilityActionPageUp, r6.ᛶᛴᛵᲁ, null));
            }
            Object obj3 = r1.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᲈᛷᲈ);
            if (obj3 == null) {
                obj3 = null;
            }
            ᛵᲈᛲᛴ r7 = (ᛵᲈᛲᛴ) obj3;
            if (r7 != null) {
                r4.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, R.id.accessibilityActionPageDown, r7.ᛶᛴᛵᲁ, null));
            }
            Object obj4 = r1.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛶᛱᛳᛸ);
            if (obj4 == null) {
                obj4 = null;
            }
            ᛵᲈᛲᛴ r8 = (ᛵᲈᛲᛴ) obj4;
            if (r8 != null) {
                r4.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, R.id.accessibilityActionPageLeft, r8.ᛶᛴᛵᲁ, null));
            }
            Object obj5 = r1.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛳᲈᲁᛲ);
            if (obj5 == null) {
                obj5 = null;
            }
            ᛵᲈᛲᛴ r9 = (ᛵᲈᛲᛴ) obj5;
            if (r9 != null) {
                r4.ᲈᛵᲇᛶ(new ᛵᛸᲈᲀ(null, R.id.accessibilityActionPageRight, r9.ᛶᛴᛵᲁ, null));
            }
        }
    }

    public static final boolean ᲇᲈᛱᛵ(ᛱᲀᲀᲈ r7, ᲀᛸᲁᛱ r8) {
        int i;
        ᛵᛵᛴ r1;
        Object obj;
        ᛷᛳᲇᛲ r5;
        boolean z;
        do {
            synchronized (ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r7.ᛴᛱᛲᛵ);
                i = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            ᲁᛳᲈᛱ r0 = r1.ᲇᛸᛵᛶ();
            obj = r8.ᲁᲈᲁᛶ(r0);
            ᛵᛵᛴ r3 = r0.ᲇᛲᛲᛳ();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r1)) {
                break;
            }
            ᲀᛸᛶᲀ r4 = r7.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r5 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r4, r7, r5), i, r3, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r5, r7);
        } while (!z);
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009d A[PHI: r4
  0x009d: PHI (r4v4 long) = (r4v3 long), (r4v5 long), (r4v5 long), (r4v5 long), (r4v5 long) binds: [B:31:0x006b, B:45:0x0096, B:47:0x009b, B:40:0x0082, B:35:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    public static final long ᲇᲈᛷᲈ(long j, ᛵᲀᲈᲈ r10) {
        long j2;
        TimeUnit timeUnit = r10.ᛴᛱᛲᛵ;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            long jConvert2 = timeUnit2.convert(j, timeUnit);
            ᛴᛳᛳᛵ r11 = ᛱᲀᲈᛵ.ᛴᛱᛲᛵ;
            long j3 = jConvert2 << 1;
            int i = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
            return j3;
        }
        if (r10.compareTo(ᛵᲀᲈᲈ.ᲁᲈᲁᛶ) < 0) {
            return ᲁᲈᛳᛸ(ᛲᛸᛸᛲ.ᲇᛸᛵᛶ(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        long jAbs = Math.abs(j);
        int iOrdinal = r10.ordinal();
        long j4 = 0;
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r10, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (jAbs != 0) {
            j4 = 4611686018427387903L;
            if (jAbs == 1) {
                if (j2 <= 4611686018427387903L) {
                    jAbs = j2;
                } else {
                    jAbs = j4;
                }
            } else if (j2 != 1) {
                int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(jAbs)) - Long.numberOfLeadingZeros(j2);
                if (iNumberOfLeadingZeros < 63) {
                    jAbs *= j2;
                } else if (iNumberOfLeadingZeros <= 63) {
                    jAbs *= j2;
                    if (jAbs > 4611686018427387903L) {
                        jAbs = j4;
                    }
                } else {
                    jAbs = j4;
                }
            } else if (jAbs > 4611686018427387903L) {
                jAbs = j4;
            }
        } else {
            jAbs = j4;
        }
        return ᲁᲈᛳᛸ(jSignum * jAbs);
    }

    public static final int ᲈᛴᛱᲇ(long j) {
        float[] fArr = ᲇᛲᲀᲇ.ᛶᛴᛵᲁ;
        return (int) (ᲀᛷᛳᲇ.ᛶᛴᛵᲁ(j, ᲇᛲᲀᲇ.ᲇᛸᛵᛶ) >>> 32);
    }

    public static final long ᲈᛵᲇᛶ(int i) {
        long j = ((long) i) << 32;
        int i2 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return j;
    }

    public static final void ᲈᛶᛱᛳ(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            System.arraycopy(fArr4[i9], 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float f = ᛷᲈᛸᲀ(fArr7, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr8[i11] * f);
                }
            }
            float fSqrt = (float) Math.sqrt(ᛷᲈᛸᲀ(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f2 = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f2;
            }
            float[] fArr9 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < i9 ? 0.0f : ᛷᲈᛸᲀ(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float f3 = ᛷᲈᛸᲀ(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    f3 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = f3 / fArr10[i14];
        }
    }
}
