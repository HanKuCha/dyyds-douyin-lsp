package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Gainmap;
import android.os.Build;
import android.os.IBinder;
import android.os.Trace;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.parsers.ParserConfigurationException;
import org.simpleframework.xml.stream.InputNode;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛵᲀᛸ {
    public static final ᛸᛲᲈᛴ ᛶᛴᛵᲁ = new ᛸᛲᲈᛴ("RESUME_TOKEN", (byte) 1);
    public static final ᛷᲇᲇᛲ ᲈᛵᲇᛶ = new ᛷᲇᲇᛲ();
    public static final int[] ᲇᛲᛲᛳ = {1711538364};
    public static final int[] ᛸᛲᛵᲁ = {1711538366};

    public static ᛷᛲᛴᛵ ᛱᛸᛷᛸ(Object obj) {
        byte b = 25;
        if (obj instanceof ᛱᛲᛸᲁ) {
            return new ᛷᛲᛴᛵ(new ᛷᛵᲁᛶ(obj, ((ᛱᛲᛸᲁ) obj).ᛶᛴᛵᲁ()), b);
        }
        return obj instanceof Class ? new ᛷᛲᛴᛵ(new ᛷᛵᲁᛶ(obj, (Class) obj), b) : new ᛷᛲᛴᛵ(new ᛷᛵᲁᛶ(obj, obj.getClass()), b);
    }

    public static final void ᛲᛲᛸᲈ(ᛴᲀᛶᛷ r4, Object obj, Object obj2) {
        int i = r4.ᛴᛱᛲᛵ(obj);
        boolean z = i < 0;
        Object obj3 = z ? null : r4.ᲇᛲᛲᛳ[i];
        if (obj3 != null) {
            if (obj3 instanceof ᛷᛲᛱᲇ) {
                ((ᛷᛲᛱᲇ) obj3).ᛶᛴᛵᲁ(obj2);
            } else if (obj3 != obj2) {
                ᛷᛲᛱᲇ r3 = new ᛷᛲᛱᲇ();
                r3.ᛶᛴᛵᲁ(obj3);
                r3.ᛶᛴᛵᲁ(obj2);
                obj2 = r3;
            }
            obj2 = obj3;
        }
        if (!z) {
            r4.ᲇᛲᛲᛳ[i] = obj2;
            return;
        }
        int i2 = ~i;
        r4.ᲈᛵᲇᛶ[i2] = obj;
        r4.ᲇᛲᛲᛳ[i2] = obj2;
    }

    public static final ᛷᲈᛱᲈ ᛲᛴᲁᛷ(ᛶᲁᲀᲁ r1) {
        return new ᛲᛶᛴᲀ(r1.ᛶᛱᛸᛲ);
    }

    public static final void ᛲᲀᛳᛶ(ᛴᲀᛶᛷ r13, Object obj) {
        boolean z;
        long[] jArr = r13.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = r13.ᲈᛵᲇᛶ[i4];
                        Object obj3 = r13.ᲇᛲᛲᛳ[i4];
                        if (obj3 instanceof ᛷᛲᛱᲇ) {
                            ᛷᛲᛱᲇ r10 = (ᛷᛲᛱᲇ) obj3;
                            r10.ᛷᲈᛸᲀ(obj);
                            z = r10.ᛲᛲᛸᲈ();
                        } else {
                            z = obj3 == obj;
                        }
                        if (z) {
                            r13.ᛷᲈᛸᲀ(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final boolean ᛳᲈᲁᛲ(ᛴᲀᛶᛷ r3, Object obj, Object obj2) {
        Object obj3 = r3.ᛲᛲᛸᲈ(obj);
        if (obj3 == null) {
            return false;
        }
        if (!(obj3 instanceof ᛷᛲᛱᲇ)) {
            if (!obj3.equals(obj2)) {
                return false;
            }
            r3.ᲀᛵᛵᲁ(obj);
            return true;
        }
        ᛷᛲᛱᲇ r0 = (ᛷᛲᛱᲇ) obj3;
        boolean z = r0.ᛷᲈᛸᲀ(obj2);
        if (z && r0.ᛲᛲᛸᲈ()) {
            r3.ᲀᛵᛵᲁ(obj);
        }
        return z;
    }

    public static final void ᛴᛱᛲᛵ(String str, final ᛷᛲᲁᛶ r24, final ᛶᲁᛵᛸ r25, boolean z, float f, float f2, float f3, ᛲᲁᛵᛲ r30, ᛸᲈᛲᛶ r31, ᲁᛸᲁᛸ r32, ᛶᲁᲀᲁ r33, final int i) {
        String str2;
        final boolean z2;
        final float f4;
        final float f5;
        final float f6;
        final ᛲᲁᛵᛲ r9;
        final ᛸᲈᛲᛶ r10;
        final ᲁᛸᲁᛸ r11;
        float f7;
        ᛲᲁᛵᛲ r13;
        ᛸᲈᛲᛶ r1;
        float f8;
        float f9;
        ᲁᛸᲁᛸ r8;
        int i2;
        boolean z3;
        r33.ᲇᛳᛸᛱ(-1553744989);
        int i3 = i | (r33.ᛴᛱᛲᛵ(r25) ? 256 : 128) | 911961088;
        if (r33.ᛶᛵ(i3 & 1, (306783379 & i3) != 306783378)) {
            r33.ᛶᛷᛷᛶ();
            int i4 = i & 1;
            ᛴᛶᛲᲀ r2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (i4 == 0 || r33.ᲇᲈᛷᲈ()) {
                ᛸᲈᛲᛶ r3 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                ᲈᲈᲀ r4 = ᛶᛶᛷᛶ.ᛶᛴᛵᲁ;
                long j = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r33.ᲀᛵᛵᲁ(r4)).ᛸᛳᛶᲁ.getValue()).ᛶᛴᛵᲁ;
                long j2 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r33.ᲀᛵᛵᲁ(r4)).ᛸᛴᲈᛳ.getValue()).ᛶᛴᛵᲁ;
                long j3 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r33.ᲀᛵᛵᲁ(r4)).ᲁᛵᲀᛵ.getValue()).ᛶᛴᛵᲁ;
                long j4 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r33.ᲀᛵᛵᲁ(r4)).ᲈᛴᛱᲇ.getValue()).ᛶᛴᛵᲁ;
                boolean z4 = r33.ᲇᛸᛵᛶ(j) | r33.ᲇᛸᛵᛶ(j2) | r33.ᲇᛸᛵᛶ(j3) | r33.ᲇᛸᛵᛶ(j4);
                Object obj = r33.ᛶᛲᲈᲈ();
                if (z4 || obj == r2) {
                    obj = new ᛲᲁᛵᛲ(j, j2, j3, j4);
                    r33.ᲇᛴᲈᲈ(obj);
                }
                f7 = 16.0f;
                r13 = (ᛲᲁᛵᛲ) obj;
                r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                f8 = 58.0f;
                f9 = 40.0f;
                r8 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                i2 = i3 & (-29360129);
                z3 = true;
            } else {
                r33.ᛶᛱᛸᛲ();
                f7 = f;
                f8 = f2;
                f9 = f3;
                r13 = r30;
                r1 = r31;
                r8 = r32;
                i2 = i3 & (-29360129);
                z3 = z;
            }
            r33.ᛵᛷᛶ();
            boolean z5 = r33.ᛴᛱᛲᛵ(r13);
            Object obj2 = r33.ᛶᛲᲈᲈ();
            if (z5 || obj2 == r2) {
                ᛳᲇᛲᛴ r14 = new ᛳᲇᛲᛴ(r13.ᛶᛴᛵᲁ, r13.ᲈᛵᲇᛶ, r13.ᲇᛲᛲᛳ, r13.ᛸᛲᛵᲁ);
                r33.ᲇᛴᲈᲈ(r14);
                obj2 = r14;
            }
            str2 = str;
            float f10 = f8;
            boolean z6 = z3;
            float f11 = f7;
            ᛸᲈᛲᛶ r7 = r1;
            ᛶᛴᛵᲁ(r24, r25, z6, f11, f10, f9, (ᛳᲇᛲᛴ) obj2, r7, r8, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1403877259, new ᲁᛵᛲᛸ(str2, (byte) 1), r33), r33, (i2 >> 3) & 264765438, 0);
            f4 = f11;
            r10 = r7;
            r11 = r8;
            r9 = r13;
            f5 = f10;
            f6 = f9;
            z2 = z6;
        } else {
            str2 = str;
            r33.ᛶᛱᛸᛲ();
            z2 = z;
            f4 = f;
            f5 = f2;
            f6 = f3;
            r9 = r30;
            r10 = r31;
            r11 = r32;
        }
        ᛸᛳᲇᲇ r0 = r33.ᛸᛳᛶᲁ();
        if (r0 != null) {
            final String str3 = str2;
            r0.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(str3, r24, r25, z2, f4, f5, f6, r9, r10, r11, i) { // from class: yyds.ᛲᛷᛱᛷ
                public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
                public final /* synthetic */ ᲁᛸᲁᛸ ᛲᛴᲁᛷ;
                public final /* synthetic */ String ᛴᛱᛲᛵ;
                public final /* synthetic */ ᛲᲁᛵᛲ ᛶᛲᲁᲀ;
                public final /* synthetic */ float ᛷᲈᛸᲀ;
                public final /* synthetic */ boolean ᛸᛳᛱᛷ;
                public final /* synthetic */ float ᲀᛵᛵᲁ;
                public final /* synthetic */ ᛸᲈᛲᛶ ᲁᛱᲇᛳ;
                public final /* synthetic */ float ᲁᲈᛳᛸ;
                public final /* synthetic */ ᛶᲁᛵᛸ ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int i5 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(55);
                    ᛱᛵᲀᛸ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, (ᛶᲁᲀᲁ) obj3, i5);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final boolean ᛵᛷᛶ(ᛵᛶᲀᛶ r2) {
        ᛱᛴᛲᛷ r3;
        ᛲᛴᛵᲈ r4 = r2.ᲇᛲᛲᛳ;
        ᛲᛴᛲᲇ r0 = (r4 == null || (r3 = r4.ᛶᛴᛵᲁ) == null) ? null : new ᛲᛴᛲᲇ(r3.ᲈᛵᲇᛶ);
        boolean z = false;
        if (r0 != null && r0.ᛶᛴᛵᲁ == 1) {
            z = true;
        }
        return !z;
    }

    public static void ᛵᛸᛵᛴ(boolean z) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᛴᛱᛲᛵ()) {
            return;
        }
        View decorView = ActivityStack.getTopActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        SeekBar seekBar = viewGroup != null ? (SeekBar) ᛴᛵᛲᲈ.ᲇᛸᛵᛶ(viewGroup) : null;
        if (seekBar != null) {
            if ((ᛴᲀᛷᛱ.ᲇᛸᛵᛶ || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), "视频进度条", false)) && z) {
                seekBar.setVisibility(4);
            } else {
                seekBar.setVisibility(0);
            }
        }
    }

    public static final void ᛵᲇᛴᲇ(float[] fArr, ᛱᲈᛲᲀ r25) {
        if (fArr.length < 16) {
            return;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[3];
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[7];
        float f7 = fArr[12];
        float f8 = fArr[13];
        float f9 = fArr[15];
        float f10 = r25.ᛶᛴᛵᲁ;
        float f11 = r25.ᲈᛵᲇᛶ;
        float f12 = r25.ᲇᛲᛲᛳ;
        float f13 = r25.ᛸᛲᛵᲁ;
        float f14 = f3 * f10;
        float f15 = f6 * f11;
        float f16 = 1.0f / ((f14 + f15) + f9);
        if ((Float.floatToRawIntBits(f16) & Integer.MAX_VALUE) >= 2139095040) {
            f16 = 0.0f;
        }
        float f17 = f * f10;
        float f18 = f4 * f11;
        float f19 = (f17 + f18 + f7) * f16;
        float f20 = f10 * f2;
        float f21 = f11 * f5;
        float f22 = (f20 + f21 + f8) * f16;
        float f23 = f6 * f13;
        float f24 = 1.0f / ((f14 + f23) + f9);
        if ((Float.floatToRawIntBits(f24) & Integer.MAX_VALUE) >= 2139095040) {
            f24 = 0.0f;
        }
        float f25 = f4 * f13;
        float f26 = (f17 + f25 + f7) * f24;
        float f27 = f5 * f13;
        float f28 = (f20 + f27 + f8) * f24;
        float f29 = f3 * f12;
        float f30 = 1.0f / ((f15 + f29) + f9);
        if ((Float.floatToRawIntBits(f30) & Integer.MAX_VALUE) >= 2139095040) {
            f30 = 0.0f;
        }
        float f31 = f * f12;
        float f32 = (f31 + f18 + f7) * f30;
        float f33 = f12 * f2;
        float f34 = (f21 + f33 + f8) * f30;
        float f35 = 1.0f / ((f29 + f23) + f9);
        float f36 = (Float.floatToRawIntBits(f35) & Integer.MAX_VALUE) < 2139095040 ? f35 : 0.0f;
        float f37 = (f31 + f25 + f7) * f36;
        float f38 = (f33 + f27 + f8) * f36;
        r25.ᛶᛴᛵᲁ = Math.min(f19, Math.min(f26, Math.min(f32, f37)));
        r25.ᲈᛵᲇᛶ = Math.min(f22, Math.min(f28, Math.min(f34, f38)));
        r25.ᲇᛲᛲᛳ = Math.max(f19, Math.max(f26, Math.max(f32, f37)));
        r25.ᛸᛲᛵᲁ = Math.max(f22, Math.max(f28, Math.max(f34, f38)));
    }

    public static ᛶᲁᛵᛸ ᛶᛱᛳᛸ(ᛶᲁᛵᛸ r1, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return r1.ᲇᛲᛲᛳ(new ᛸᛷᛱᲀ(0.0f, f, 0.0f, f2));
    }

    public static ᛴᲀᛶᛷ ᛶᛲᲁᲀ() {
        long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        return new ᛴᲀᛶᛷ();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0120  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:111:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:114:0x0155  */
    /* JADX WARN: Code duplicated, block: B:116:0x015c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x016a  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0173  */
    /* JADX WARN: Code duplicated, block: B:126:0x0188  */
    /* JADX WARN: Code duplicated, block: B:129:0x0199  */
    /* JADX WARN: Code duplicated, block: B:130:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:155:0x0215  */
    /* JADX WARN: Code duplicated, block: B:157:0x021f  */
    /* JADX WARN: Code duplicated, block: B:159:0x024c  */
    /* JADX WARN: Code duplicated, block: B:162:0x025d  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final void ᛶᛴᛵᲁ(final ᛷᛲᲁᛶ r23, final ᛶᲁᛵᛸ r24, boolean z, float f, float f2, float f3, final ᛳᲇᛲᛴ r29, ᛸᲈᛲᛶ r30, ᲁᛸᲁᛸ r31, ᲁᛷᛷᛴ r32, ᛶᲁᲀᲁ r33, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        float f4;
        int i5;
        int i6;
        float f5;
        int i7;
        int i8;
        float f6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        ᲁᛷᛷᛴ r3;
        final ᛸᲈᛲᛶ r8;
        final ᲁᛸᲁᛸ r9;
        final float f7;
        final float f8;
        ᛸᛳᲇᲇ r14;
        ᛸᲈᛲᛶ r1;
        int i14;
        ᛸᲈᛲᛶ r6;
        int i15;
        boolean z4;
        Object obj;
        ᛴᛶᛲᲀ r15;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj2;
        Object obj3;
        long j;
        long j2;
        int i16;
        int i17;
        r33.ᲇᛳᛸᛱ(70795902);
        if ((i & 6) == 0) {
            i3 = (r33.ᲁᲈᲁᛶ(r23) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= r33.ᛴᛱᛲᛵ(r24) ? 32 : 16;
        }
        int i18 = i2 & 4;
        if (i18 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= r33.ᛲᛲᛸᲈ(z2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f4 = f;
                    if (r33.ᲇᛲᛲᛳ(f4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        f5 = f2;
                        if (r33.ᲇᛲᛲᛳ(f5)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                        f6 = f3;
                    } else {
                        f6 = f3;
                        if ((i & 196608) == 0) {
                            if (r33.ᲇᛲᛲᛳ(f6)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i & 1572864) == 0) {
                        if (r33.ᛴᛱᛲᛵ(r29)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i3 |= i17;
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (r33.ᛴᛱᛲᛵ(r30)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    if ((i2 & 256) != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (r33.ᛴᛱᛲᛵ(null)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i3 |= i12;
                    }
                    if ((i & 805306368) == 0) {
                        if ((i2 & 512) == 0 || !r33.ᛴᛱᛲᛵ(r31)) {
                            i16 = 268435456;
                        } else {
                            i16 = 536870912;
                        }
                        i3 |= i16;
                    }
                    i13 = i3;
                    if ((i3 & 306783379) == 306783378) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (r33.ᛶᛵ(i13 & 1, z3)) {
                        r33.ᛶᛷᛷᛶ();
                        if ((i & 1) != 0 || r33.ᲇᲈᛷᲈ()) {
                            if (i18 != 0) {
                                z2 = true;
                            }
                            if (i4 != 0) {
                                ᛸᲈᛲᛶ r2 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                                f4 = 16.0f;
                            }
                            if (i6 != 0) {
                                ᛸᲈᛲᛶ r4 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                                f5 = 58.0f;
                            }
                            if (i8 != 0) {
                                ᛸᲈᛲᛶ r5 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                                f6 = 40.0f;
                            }
                            if (i10 != 0) {
                                r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            } else {
                                r1 = r30;
                            }
                            if ((i2 & 512) != 0) {
                                i14 = i13 & (-1879048193);
                                r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                            } else {
                                r31 = r31;
                                i14 = i13;
                            }
                            r6 = r1;
                            f4 = f4;
                            i15 = 16384;
                        } else {
                            r33.ᛶᛱᛸᛲ();
                            i14 = (i2 & 512) != 0 ? i13 & (-1879048193) : i13;
                            i15 = 16384;
                            r6 = r30;
                        }
                        r33.ᛵᛷᛶ();
                        if ((i14 & 7168) == 2048) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        obj = r33.ᛶᛲᲈᲈ();
                        r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                        if (z4 || obj == r15) {
                            ᲇᛲᲇᛵ r12 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                            ᛷᛲᛲ r13 = new ᛷᛲᛲ(f4);
                            obj = new ᲇᛲᲇᛵ(r13, r13, r13, r13);
                            r33.ᲇᛴᲈᲈ(obj);
                        }
                        ᲇᛲᲇᛵ r16 = (ᲇᛲᲇᛵ) obj;
                        if ((57344 & i14) == i15) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if ((458752 & i14) == 131072) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                        obj2 = r33.ᛶᛲᲈᲈ();
                        if (z7 || obj2 == r15) {
                            obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                            r33.ᲇᛴᲈᲈ(obj2);
                        }
                        ᛶᲁᛵᛸ r17 = (ᛶᲁᛵᛸ) obj2;
                        obj3 = r33.ᛶᛲᲈᲈ();
                        if (obj3 == r15) {
                            obj3 = new ᛱᲇᲇᲀ((byte) 11);
                            r33.ᲇᛴᲈᲈ(obj3);
                        }
                        AtomicInteger atomicInteger = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                        ᛶᲁᛵᛸ r11 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                        if (z2) {
                            j = r29.ᛶᛴᛵᲁ;
                            j2 = r29.ᲇᛲᛲᛳ;
                        } else {
                            j = r29.ᲈᛵᲇᛶ;
                            j2 = r29.ᛸᛲᛵᲁ;
                        }
                        r3 = r32;
                        ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r11, z2, r16, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r17, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                        f6 = f6;
                        r8 = r6;
                        z2 = z2;
                        r9 = r31;
                        f8 = f5;
                        f7 = f4;
                    } else {
                        r3 = r32;
                        r33.ᛶᛱᛸᛲ();
                        r8 = r30;
                        r9 = r31;
                        f7 = f4;
                        f8 = f5;
                    }
                    r14 = r33.ᛸᛳᛶᲁ();
                    if (r14 != null) {
                        final ᲁᛷᛷᛴ r10 = r3;
                        final boolean z8 = z2;
                        final float f9 = f6;
                        r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                            @Override // yyds.ᛶᲀᲇᲁ
                            public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                                ((Integer) obj5).getClass();
                                ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z8, f7, f8, f9, r29, r8, r9, r10, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                        };
                    }
                }
                i3 |= 24576;
                f5 = f2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    f6 = f3;
                } else {
                    f6 = f3;
                    if ((i & 196608) == 0) {
                        if (r33.ᲇᛲᛲᛳ(f6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 1572864) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r29)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i3 |= i17;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r30)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i2 & 256) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (r33.ᛴᛱᛲᛵ(null)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        i16 = 268435456;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                i13 = i3;
                if ((i3 & 306783379) == 306783378) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (r33.ᛶᛵ(i13 & 1, z3)) {
                    r33.ᛶᛷᛷᛶ();
                    if ((i & 1) != 0) {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r7 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r18 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r19 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    } else {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r20 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    }
                    r33.ᛵᛷᛶ();
                    if ((i14 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    obj = r33.ᛶᛲᲈᲈ();
                    r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z4) {
                        ᲇᛲᲇᛵ r112 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r113 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r113, r113, r113, r113);
                        r33.ᲇᛴᲈᲈ(obj);
                    } else {
                        ᲇᛲᲇᛵ r114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r115 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r115, r115, r115, r115);
                        r33.ᲇᛴᲈᲈ(obj);
                    }
                    ᲇᛲᲇᛵ r116 = (ᲇᛲᲇᛵ) obj;
                    if ((57344 & i14) == i15) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((458752 & i14) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                    obj2 = r33.ᛶᛲᲈᲈ();
                    if (z7) {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    } else {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    }
                    ᛶᲁᛵᛸ r117 = (ᛶᲁᛵᛸ) obj2;
                    obj3 = r33.ᛶᛲᲈᲈ();
                    if (obj3 == r15) {
                        obj3 = new ᛱᲇᲇᲀ((byte) 11);
                        r33.ᲇᛴᲈᲈ(obj3);
                    }
                    AtomicInteger atomicInteger2 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                    ᛶᲁᛵᛸ r118 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                    if (z2) {
                        j = r29.ᛶᛴᛵᲁ;
                        j2 = r29.ᲇᛲᛲᛳ;
                    } else {
                        j = r29.ᲈᛵᲇᛶ;
                        j2 = r29.ᛸᛲᛵᲁ;
                    }
                    r3 = r32;
                    ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r118, z2, r116, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r117, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                    f6 = f6;
                    r8 = r6;
                    z2 = z2;
                    r9 = r31;
                    f8 = f5;
                    f7 = f4;
                } else {
                    r3 = r32;
                    r33.ᛶᛱᛸᛲ();
                    r8 = r30;
                    r9 = r31;
                    f7 = f4;
                    f8 = f5;
                }
                r14 = r33.ᛸᛳᛶᲁ();
                if (r14 != null) {
                    final ᲁᛷᛷᛴ r119 = r3;
                    final boolean z9 = z2;
                    final float f10 = f6;
                    r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                        @Override // yyds.ᛶᲀᲇᲁ
                        public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z9, f7, f8, f10, r29, r8, r9, r119, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                }
            }
            i3 |= 3072;
            f4 = f;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f5 = f2;
                    if (r33.ᲇᛲᛲᛳ(f5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    f6 = f3;
                } else {
                    f6 = f3;
                    if ((i & 196608) == 0) {
                        if (r33.ᲇᛲᛲᛳ(f6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 1572864) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r29)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i3 |= i17;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r30)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i2 & 256) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (r33.ᛴᛱᛲᛵ(null)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        i16 = 268435456;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                i13 = i3;
                if ((i3 & 306783379) == 306783378) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (r33.ᛶᛵ(i13 & 1, z3)) {
                    r33.ᛶᛷᛷᛶ();
                    if ((i & 1) != 0) {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r21 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r1110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r1111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    } else {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r22 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r1112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r1113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    }
                    r33.ᛵᛷᛶ();
                    if ((i14 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    obj = r33.ᛶᛲᲈᲈ();
                    r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z4) {
                        ᲇᛲᲇᛵ r1114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r1115 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r1115, r1115, r1115, r1115);
                        r33.ᲇᛴᲈᲈ(obj);
                    } else {
                        ᲇᛲᲇᛵ r1116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r1117 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r1117, r1117, r1117, r1117);
                        r33.ᲇᛴᲈᲈ(obj);
                    }
                    ᲇᛲᲇᛵ r1118 = (ᲇᛲᲇᛵ) obj;
                    if ((57344 & i14) == i15) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((458752 & i14) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                    obj2 = r33.ᛶᛲᲈᲈ();
                    if (z7) {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    } else {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    }
                    ᛶᲁᛵᛸ r1119 = (ᛶᲁᛵᛸ) obj2;
                    obj3 = r33.ᛶᛲᲈᲈ();
                    if (obj3 == r15) {
                        obj3 = new ᛱᲇᲇᲀ((byte) 11);
                        r33.ᲇᛴᲈᲈ(obj3);
                    }
                    AtomicInteger atomicInteger3 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                    ᛶᲁᛵᛸ r1120 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                    if (z2) {
                        j = r29.ᛶᛴᛵᲁ;
                        j2 = r29.ᲇᛲᛲᛳ;
                    } else {
                        j = r29.ᲈᛵᲇᛶ;
                        j2 = r29.ᛸᛲᛵᲁ;
                    }
                    r3 = r32;
                    ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r1120, z2, r1118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r1119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                    f6 = f6;
                    r8 = r6;
                    z2 = z2;
                    r9 = r31;
                    f8 = f5;
                    f7 = f4;
                } else {
                    r3 = r32;
                    r33.ᛶᛱᛸᛲ();
                    r8 = r30;
                    r9 = r31;
                    f7 = f4;
                    f8 = f5;
                }
                r14 = r33.ᛸᛳᛶᲁ();
                if (r14 != null) {
                    final ᲁᛷᛷᛴ r1121 = r3;
                    final boolean z10 = z2;
                    final float f11 = f6;
                    r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                        @Override // yyds.ᛶᲀᲇᲁ
                        public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z10, f7, f8, f11, r29, r8, r9, r1121, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                }
            }
            i3 |= 24576;
            f5 = f2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                f6 = f3;
            } else {
                f6 = f3;
                if ((i & 196608) == 0) {
                    if (r33.ᲇᛲᛲᛳ(f6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 1572864) == 0) {
                if (r33.ᛴᛱᛲᛵ(r29)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i3 |= i17;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (r33.ᛴᛱᛲᛵ(r30)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (r33.ᛴᛱᛲᛵ(null)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i3 |= i12;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    i16 = 268435456;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            i13 = i3;
            if ((i3 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (r33.ᛶᛵ(i13 & 1, z3)) {
                r33.ᛶᛷᛷᛶ();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r25 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r11110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r11111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                } else {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r26 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r11112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r11113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                }
                r33.ᛵᛷᛶ();
                if ((i14 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                obj = r33.ᛶᛲᲈᲈ();
                r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                if (z4) {
                    ᲇᛲᲇᛵ r11114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r11115 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r11115, r11115, r11115, r11115);
                    r33.ᲇᛴᲈᲈ(obj);
                } else {
                    ᲇᛲᲇᛵ r11116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r11117 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r11117, r11117, r11117, r11117);
                    r33.ᲇᛴᲈᲈ(obj);
                }
                ᲇᛲᲇᛵ r11118 = (ᲇᛲᲇᛵ) obj;
                if ((57344 & i14) == i15) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i14) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                obj2 = r33.ᛶᛲᲈᲈ();
                if (z7) {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                } else {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                }
                ᛶᲁᛵᛸ r11119 = (ᛶᲁᛵᛸ) obj2;
                obj3 = r33.ᛶᛲᲈᲈ();
                if (obj3 == r15) {
                    obj3 = new ᛱᲇᲇᲀ((byte) 11);
                    r33.ᲇᛴᲈᲈ(obj3);
                }
                AtomicInteger atomicInteger4 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                ᛶᲁᛵᛸ r1122 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                if (z2) {
                    j = r29.ᛶᛴᛵᲁ;
                    j2 = r29.ᲇᛲᛲᛳ;
                } else {
                    j = r29.ᲈᛵᲇᛶ;
                    j2 = r29.ᛸᛲᛵᲁ;
                }
                r3 = r32;
                ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r1122, z2, r11118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r11119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                f6 = f6;
                r8 = r6;
                z2 = z2;
                r9 = r31;
                f8 = f5;
                f7 = f4;
            } else {
                r3 = r32;
                r33.ᛶᛱᛸᛲ();
                r8 = r30;
                r9 = r31;
                f7 = f4;
                f8 = f5;
            }
            r14 = r33.ᛸᛳᛶᲁ();
            if (r14 != null) {
                final ᲁᛷᛷᛴ r1123 = r3;
                final boolean z11 = z2;
                final float f12 = f6;
                r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z11, f7, f8, f12, r29, r8, r9, r1123, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f4 = f;
                if (r33.ᲇᛲᛲᛳ(f4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f5 = f2;
                    if (r33.ᲇᛲᛲᛳ(f5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    f6 = f3;
                } else {
                    f6 = f3;
                    if ((i & 196608) == 0) {
                        if (r33.ᲇᛲᛲᛳ(f6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 1572864) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r29)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i3 |= i17;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (r33.ᛴᛱᛲᛵ(r30)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i2 & 256) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (r33.ᛴᛱᛲᛵ(null)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        i16 = 268435456;
                    } else {
                        i16 = 268435456;
                    }
                    i3 |= i16;
                }
                i13 = i3;
                if ((i3 & 306783379) == 306783378) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (r33.ᛶᛵ(i13 & 1, z3)) {
                    r33.ᛶᛷᛷᛶ();
                    if ((i & 1) != 0) {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r27 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r111110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r111111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    } else {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            ᛸᲈᛲᛶ r28 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f4 = 16.0f;
                        }
                        if (i6 != 0) {
                            ᛸᲈᛲᛶ r111112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f5 = 58.0f;
                        }
                        if (i8 != 0) {
                            ᛸᲈᛲᛶ r111113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                            f6 = 40.0f;
                        }
                        if (i10 != 0) {
                            r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        } else {
                            r1 = r30;
                        }
                        if ((i2 & 512) != 0) {
                            i14 = i13 & (-1879048193);
                            r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                        } else {
                            r31 = r31;
                            i14 = i13;
                        }
                        r6 = r1;
                        f4 = f4;
                        i15 = 16384;
                    }
                    r33.ᛵᛷᛶ();
                    if ((i14 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    obj = r33.ᛶᛲᲈᲈ();
                    r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z4) {
                        ᲇᛲᲇᛵ r111114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r111115 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r111115, r111115, r111115, r111115);
                        r33.ᲇᛴᲈᲈ(obj);
                    } else {
                        ᲇᛲᲇᛵ r111116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                        ᛷᛲᛲ r111117 = new ᛷᛲᛲ(f4);
                        obj = new ᲇᛲᲇᛵ(r111117, r111117, r111117, r111117);
                        r33.ᲇᛴᲈᲈ(obj);
                    }
                    ᲇᛲᲇᛵ r111118 = (ᲇᛲᲇᛵ) obj;
                    if ((57344 & i14) == i15) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((458752 & i14) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                    obj2 = r33.ᛶᛲᲈᲈ();
                    if (z7) {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    } else {
                        obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                        r33.ᲇᛴᲈᲈ(obj2);
                    }
                    ᛶᲁᛵᛸ r111119 = (ᛶᲁᛵᛸ) obj2;
                    obj3 = r33.ᛶᛲᲈᲈ();
                    if (obj3 == r15) {
                        obj3 = new ᛱᲇᲇᲀ((byte) 11);
                        r33.ᲇᛴᲈᲈ(obj3);
                    }
                    AtomicInteger atomicInteger5 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                    ᛶᲁᛵᛸ r1124 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                    if (z2) {
                        j = r29.ᛶᛴᛵᲁ;
                        j2 = r29.ᲇᛲᛲᛳ;
                    } else {
                        j = r29.ᲈᛵᲇᛶ;
                        j2 = r29.ᛸᛲᛵᲁ;
                    }
                    r3 = r32;
                    ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r1124, z2, r111118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r111119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                    f6 = f6;
                    r8 = r6;
                    z2 = z2;
                    r9 = r31;
                    f8 = f5;
                    f7 = f4;
                } else {
                    r3 = r32;
                    r33.ᛶᛱᛸᛲ();
                    r8 = r30;
                    r9 = r31;
                    f7 = f4;
                    f8 = f5;
                }
                r14 = r33.ᛸᛳᛶᲁ();
                if (r14 != null) {
                    final ᲁᛷᛷᛴ r1125 = r3;
                    final boolean z12 = z2;
                    final float f13 = f6;
                    r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                        @Override // yyds.ᛶᲀᲇᲁ
                        public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z12, f7, f8, f13, r29, r8, r9, r1125, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                }
            }
            i3 |= 24576;
            f5 = f2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                f6 = f3;
            } else {
                f6 = f3;
                if ((i & 196608) == 0) {
                    if (r33.ᲇᛲᛲᛳ(f6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 1572864) == 0) {
                if (r33.ᛴᛱᛲᛵ(r29)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i3 |= i17;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (r33.ᛴᛱᛲᛵ(r30)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (r33.ᛴᛱᛲᛵ(null)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i3 |= i12;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    i16 = 268435456;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            i13 = i3;
            if ((i3 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (r33.ᛶᛵ(i13 & 1, z3)) {
                r33.ᛶᛷᛷᛶ();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r210 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r1111110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r1111111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                } else {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r211 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r1111112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r1111113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                }
                r33.ᛵᛷᛶ();
                if ((i14 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                obj = r33.ᛶᛲᲈᲈ();
                r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                if (z4) {
                    ᲇᛲᲇᛵ r1111114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r1111115 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r1111115, r1111115, r1111115, r1111115);
                    r33.ᲇᛴᲈᲈ(obj);
                } else {
                    ᲇᛲᲇᛵ r1111116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r1111117 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r1111117, r1111117, r1111117, r1111117);
                    r33.ᲇᛴᲈᲈ(obj);
                }
                ᲇᛲᲇᛵ r1111118 = (ᲇᛲᲇᛵ) obj;
                if ((57344 & i14) == i15) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i14) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                obj2 = r33.ᛶᛲᲈᲈ();
                if (z7) {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                } else {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                }
                ᛶᲁᛵᛸ r1111119 = (ᛶᲁᛵᛸ) obj2;
                obj3 = r33.ᛶᛲᲈᲈ();
                if (obj3 == r15) {
                    obj3 = new ᛱᲇᲇᲀ((byte) 11);
                    r33.ᲇᛴᲈᲈ(obj3);
                }
                AtomicInteger atomicInteger6 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                ᛶᲁᛵᛸ r1126 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                if (z2) {
                    j = r29.ᛶᛴᛵᲁ;
                    j2 = r29.ᲇᛲᛲᛳ;
                } else {
                    j = r29.ᲈᛵᲇᛶ;
                    j2 = r29.ᛸᛲᛵᲁ;
                }
                r3 = r32;
                ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r1126, z2, r1111118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r1111119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                f6 = f6;
                r8 = r6;
                z2 = z2;
                r9 = r31;
                f8 = f5;
                f7 = f4;
            } else {
                r3 = r32;
                r33.ᛶᛱᛸᛲ();
                r8 = r30;
                r9 = r31;
                f7 = f4;
                f8 = f5;
            }
            r14 = r33.ᛸᛳᛶᲁ();
            if (r14 != null) {
                final ᲁᛷᛷᛴ r1127 = r3;
                final boolean z13 = z2;
                final float f14 = f6;
                r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z13, f7, f8, f14, r29, r8, r9, r1127, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
            }
        }
        i3 |= 3072;
        f4 = f;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                f5 = f2;
                if (r33.ᲇᛲᛲᛳ(f5)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                f6 = f3;
            } else {
                f6 = f3;
                if ((i & 196608) == 0) {
                    if (r33.ᲇᛲᛲᛳ(f6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 1572864) == 0) {
                if (r33.ᛴᛱᛲᛵ(r29)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i3 |= i17;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (r33.ᛴᛱᛲᛵ(r30)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (r33.ᛴᛱᛲᛵ(null)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i3 |= i12;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    i16 = 268435456;
                } else {
                    i16 = 268435456;
                }
                i3 |= i16;
            }
            i13 = i3;
            if ((i3 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (r33.ᛶᛵ(i13 & 1, z3)) {
                r33.ᛶᛷᛷᛶ();
                if ((i & 1) != 0) {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r212 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r11111110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r11111111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                } else {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        ᛸᲈᛲᛶ r213 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f4 = 16.0f;
                    }
                    if (i6 != 0) {
                        ᛸᲈᛲᛶ r11111112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f5 = 58.0f;
                    }
                    if (i8 != 0) {
                        ᛸᲈᛲᛶ r11111113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                        f6 = 40.0f;
                    }
                    if (i10 != 0) {
                        r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    } else {
                        r1 = r30;
                    }
                    if ((i2 & 512) != 0) {
                        i14 = i13 & (-1879048193);
                        r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                    } else {
                        r31 = r31;
                        i14 = i13;
                    }
                    r6 = r1;
                    f4 = f4;
                    i15 = 16384;
                }
                r33.ᛵᛷᛶ();
                if ((i14 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                obj = r33.ᛶᛲᲈᲈ();
                r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                if (z4) {
                    ᲇᛲᲇᛵ r11111114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r11111115 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r11111115, r11111115, r11111115, r11111115);
                    r33.ᲇᛴᲈᲈ(obj);
                } else {
                    ᲇᛲᲇᛵ r11111116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                    ᛷᛲᛲ r11111117 = new ᛷᛲᛲ(f4);
                    obj = new ᲇᛲᲇᛵ(r11111117, r11111117, r11111117, r11111117);
                    r33.ᲇᛴᲈᲈ(obj);
                }
                ᲇᛲᲇᛵ r11111118 = (ᲇᛲᲇᛵ) obj;
                if ((57344 & i14) == i15) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i14) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6 | ((29360128 & i14) == 8388608);
                obj2 = r33.ᛶᛲᲈᲈ();
                if (z7) {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                } else {
                    obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                    r33.ᲇᛴᲈᲈ(obj2);
                }
                ᛶᲁᛵᛸ r11111119 = (ᛶᲁᛵᛸ) obj2;
                obj3 = r33.ᛶᛲᲈᲈ();
                if (obj3 == r15) {
                    obj3 = new ᛱᲇᲇᲀ((byte) 11);
                    r33.ᲇᛴᲈᲈ(obj3);
                }
                AtomicInteger atomicInteger7 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
                ᛶᲁᛵᛸ r1128 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
                if (z2) {
                    j = r29.ᛶᛴᛵᲁ;
                    j2 = r29.ᲇᛲᛲᛳ;
                } else {
                    j = r29.ᲈᛵᲇᛶ;
                    j2 = r29.ᛸᛲᛵᲁ;
                }
                r3 = r32;
                ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r1128, z2, r11111118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r11111119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
                f6 = f6;
                r8 = r6;
                z2 = z2;
                r9 = r31;
                f8 = f5;
                f7 = f4;
            } else {
                r3 = r32;
                r33.ᛶᛱᛸᛲ();
                r8 = r30;
                r9 = r31;
                f7 = f4;
                f8 = f5;
            }
            r14 = r33.ᛸᛳᛶᲁ();
            if (r14 != null) {
                final ᲁᛷᛷᛴ r1129 = r3;
                final boolean z14 = z2;
                final float f15 = f6;
                r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z14, f7, f8, f15, r29, r8, r9, r1129, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
            }
        }
        i3 |= 24576;
        f5 = f2;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            f6 = f3;
        } else {
            f6 = f3;
            if ((i & 196608) == 0) {
                if (r33.ᲇᛲᛲᛳ(f6)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i & 1572864) == 0) {
            if (r33.ᛴᛱᛲᛵ(r29)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i3 |= i17;
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (r33.ᛴᛱᛲᛵ(r30)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (r33.ᛴᛱᛲᛵ(null)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i3 |= i12;
        }
        if ((i & 805306368) == 0) {
            if ((i2 & 512) == 0) {
                i16 = 268435456;
            } else {
                i16 = 268435456;
            }
            i3 |= i16;
        }
        i13 = i3;
        if ((i3 & 306783379) == 306783378) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (r33.ᛶᛵ(i13 & 1, z3)) {
            r33.ᛶᛷᛷᛶ();
            if ((i & 1) != 0) {
                if (i18 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    ᛸᲈᛲᛶ r214 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f4 = 16.0f;
                }
                if (i6 != 0) {
                    ᛸᲈᛲᛶ r111111110 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f5 = 58.0f;
                }
                if (i8 != 0) {
                    ᛸᲈᛲᛶ r111111111 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f6 = 40.0f;
                }
                if (i10 != 0) {
                    r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                } else {
                    r1 = r30;
                }
                if ((i2 & 512) != 0) {
                    i14 = i13 & (-1879048193);
                    r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                } else {
                    r31 = r31;
                    i14 = i13;
                }
                r6 = r1;
                f4 = f4;
                i15 = 16384;
            } else {
                if (i18 != 0) {
                    z2 = true;
                }
                if (i4 != 0) {
                    ᛸᲈᛲᛶ r215 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f4 = 16.0f;
                }
                if (i6 != 0) {
                    ᛸᲈᛲᛶ r111111112 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f5 = 58.0f;
                }
                if (i8 != 0) {
                    ᛸᲈᛲᛶ r111111113 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    f6 = 40.0f;
                }
                if (i10 != 0) {
                    r1 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                } else {
                    r1 = r30;
                }
                if ((i2 & 512) != 0) {
                    i14 = i13 & (-1879048193);
                    r31 = (ᲁᛸᲁᛸ) r33.ᲀᛵᛵᲁ(ᛲᛶᲁᛳ.ᛶᛴᛵᲁ);
                } else {
                    r31 = r31;
                    i14 = i13;
                }
                r6 = r1;
                f4 = f4;
                i15 = 16384;
            }
            r33.ᛵᛷᛶ();
            if ((i14 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj = r33.ᛶᛲᲈᲈ();
            r15 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z4) {
                ᲇᛲᲇᛵ r111111114 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                ᛷᛲᛲ r111111115 = new ᛷᛲᛲ(f4);
                obj = new ᲇᛲᲇᛵ(r111111115, r111111115, r111111115, r111111115);
                r33.ᲇᛴᲈᲈ(obj);
            } else {
                ᲇᛲᲇᛵ r111111116 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                ᛷᛲᛲ r111111117 = new ᛷᛲᛲ(f4);
                obj = new ᲇᛲᲇᛵ(r111111117, r111111117, r111111117, r111111117);
                r33.ᲇᛴᲈᲈ(obj);
            }
            ᲇᛲᲇᛵ r111111118 = (ᲇᛲᲇᛵ) obj;
            if ((57344 & i14) == i15) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((458752 & i14) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z5 | z6 | ((29360128 & i14) == 8388608);
            obj2 = r33.ᛶᛲᲈᲈ();
            if (z7) {
                obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                r33.ᲇᛴᲈᲈ(obj2);
            } else {
                obj2 = ᛷᛴᛱᲀ.ᛷᲈᛸᲀ(f5, f6).ᲇᛲᛲᛳ(new ᲀᲈᲀᛸ(r6));
                r33.ᲇᛴᲈᲈ(obj2);
            }
            ᛶᲁᛵᛸ r111111119 = (ᛶᲁᛵᛸ) obj2;
            obj3 = r33.ᛶᛲᲈᲈ();
            if (obj3 == r15) {
                obj3 = new ᛱᲇᲇᲀ((byte) 11);
                r33.ᲇᛴᲈᲈ(obj3);
            }
            AtomicInteger atomicInteger8 = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
            ᛶᲁᛵᛸ r11210 = r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj3));
            if (z2) {
                j = r29.ᛶᛴᛵᲁ;
                j2 = r29.ᲇᛲᛲᛳ;
            } else {
                j = r29.ᲈᛵᲇᛶ;
                j2 = r29.ᛸᛲᛵᲁ;
            }
            r3 = r32;
            ᛳᛴᛱᛸ.ᛶᛴᛵᲁ(r23, r11210, z2, r111111118, j, j2, r31, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-7460151, new ᛲᲀᛳᛶ((Object) r111111119, (Object) r3, (byte) 3), r33), r33, i14 & 2113930126);
            f6 = f6;
            r8 = r6;
            z2 = z2;
            r9 = r31;
            f8 = f5;
            f7 = f4;
        } else {
            r3 = r32;
            r33.ᛶᛱᛸᛲ();
            r8 = r30;
            r9 = r31;
            f7 = f4;
            f8 = f5;
        }
        r14 = r33.ᛸᛳᛶᲁ();
        if (r14 != null) {
            final ᲁᛷᛷᛴ r11211 = r3;
            final boolean z15 = z2;
            final float f16 = f6;
            r14.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲁᲀᛷ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r23, r24, z15, f7, f8, f16, r29, r8, r9, r11211, (ᛶᲁᲀᲁ) obj4, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1), i2);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static void ᛷᲈᛸᲀ(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (zHasValue) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The style on this component requires your app theme to be ", str, " (or a descendant)."));
    }

    public static final void ᛸᛲᛵᲁ(Object obj, ᛶᲀᲇᲁ r3, ᛶᲁᲀᲁ r4) {
        ᲁᲇᛷᛱ r0 = r4.ᛶᛱᛸᛲ;
        boolean z = r4.ᛴᛱᛲᛵ(obj);
        Object obj2 = r4.ᛶᛲᲈᲈ();
        if (z || obj2 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj2 = new ᛲᛶᛳᛱ(r0, r3);
            r4.ᲇᛴᲈᲈ(obj2);
        }
    }

    public static final boolean ᛸᛳᛶᲁ(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static long ᛸᛴᲈᛳ(long j) {
        short s = (short) (j & 65535);
        short s2 = (short) ((j >>> 16) & 65535);
        short s3 = (short) (s + s2);
        short s4 = (short) (s2 ^ s);
        return (((((long) ((short) (((short) ((s3 << 9) | (s3 >>> 23))) + s))) << 16) | ((long) ((short) ((s4 << 10) | (s4 >>> 22))))) << 16) | ((long) ((short) (((short) (((short) ((s << 13) | (s >>> 19))) ^ s4)) ^ (s4 << 5))));
    }

    public static void ᲀᛵᛵᲁ(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static void ᲀᲈᛳᲁ(int i) {
        TextView textView;
        Window window;
        View decorView;
        int i2 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
        ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
        Activity topActivity = ActivityStack.getTopActivity();
        ViewGroup viewGroup = null;
        IBinder windowToken = (topActivity == null || (window = topActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
        ᛵᛸᛶᛳ r3 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
        ᲁᛱᲀᲈ r4 = new ᲁᛱᲀᲈ((Object) r0, (Object) windowToken, (byte) 10);
        r3.getClass();
        ᛵᛸᛶᛳ.ᛲᛴᲁᛷ(r4);
        ViewGroup viewGroup2 = (ViewGroup) r0.ᛴᛱᛲᛵ;
        if (viewGroup2 != null && (viewGroup = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup2)) == null) {
            viewGroup = viewGroup2;
        }
        ViewGroup viewGroup3 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(viewGroup);
        if (viewGroup3 == null || (textView = (TextView) viewGroup3.findViewById(1711867403)) == null) {
            return;
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (!ᛷᛸᛵᛴ.ᲇᛸᛶᲈ()) {
            i = 8;
        } else if (ᛷᛸᛵᛴ.ᲇᛸᛵᛶ()) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public static float[] ᲁᛱᲇᛳ() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final void ᲁᛵᛵᛶ(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 1.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static boolean ᲁᛵᲀᛵ(ᛸᲀᲈᛷ r4) throws Throwable {
        try {
            boolean z = r4.ᲇᲈᛷᲈ();
            if (Log.isLoggable("GlideBitmapFactory", 2)) {
                Log.v("GlideBitmapFactory", "isLikelyToContainGainmap=" + z);
            }
            return z;
        } catch (IOException e) {
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return false;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap failed", e);
            return false;
        }
    }

    public static int ᲁᲈᛳᛸ(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final void ᲇᛲᛲᛳ(Object obj, Object obj2, ᛶᲀᲇᲁ r3, ᛶᲁᲀᲁ r4) {
        ᲁᲇᛷᛱ r0 = r4.ᛶᛱᛸᛲ;
        boolean z = r4.ᛴᛱᛲᛵ(obj) | r4.ᛴᛱᛲᛵ(obj2);
        Object obj3 = r4.ᛶᛲᲈᲈ();
        if (z || obj3 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj3 = new ᛲᛶᛳᛱ(r0, r3);
            r4.ᲇᛴᲈᲈ(obj3);
        }
    }

    public static Bitmap ᲇᛵᲀᛷ(Bitmap bitmap) {
        Gainmap gainmap = bitmap.getGainmap();
        if (gainmap != null && gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8) {
            bitmap.setGainmap(ᛶᛵᲈᛳ.ᛶᛴᛵᲁ(gainmap));
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }

    public static final void ᲇᛸᛵᛶ(ᛷᛲᲁᛶ r1, ᛶᲁᲀᲁ r2) {
        ᛸᛳᛶᛶ r3 = r2.ᲇᛱᲈᛵ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
        r3.ᛶᛲᲈᲈ(ᛳᛴᲇᛶ.ᲇᛲᛲᛳ);
        ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r3, 0, r1);
    }

    public static ᛷᛲᛴᛵ ᲇᲀᛴᛸ(Class cls) {
        return new ᛷᛲᛴᛵ((Object) new ᛷᛵᲁᛶ(null, cls), (byte) 25);
    }

    public static Bitmap ᲇᲈᛱᛵ(InputStream inputStream, BitmapFactory.Options options, ᛸᲀᲈᛷ r5) throws Throwable {
        Bitmap bitmap = null;
        if (Build.VERSION.SDK_INT != 34 || !ᛳᛴᛱᛸ.ᛸᛴᲈᛳ(options) || !ᲁᛵᲀᛵ(r5)) {
            return BitmapFactory.decodeStream(inputStream, null, options);
        }
        Bitmap.Config config = options.inPreferredConfig;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("", config == config2);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmapDecodeStream == null) {
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                options.inPreferredConfig = config2;
                return null;
            }
            try {
                Bitmap bitmap2 = ᲇᛵᲀᛷ(bitmapDecodeStream);
                bitmapDecodeStream.recycle();
                options.inPreferredConfig = config2;
                return bitmap2;
            } catch (Throwable th) {
                th = th;
                bitmap = bitmapDecodeStream;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Element ᲇᲈᛷᲈ(InputNode inputNode) {
        String reference = inputNode.getReference();
        String name = inputNode.getName();
        String prefix = inputNode.getPrefix();
        if (name == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Local part not allowed to be null");
            return null;
        }
        if (reference == null) {
            reference = "";
        }
        if (prefix == null) {
            prefix = "";
        }
        try {
            Element elementCreateElementNS = ᛵᲁᛵᛵ.ᲈᛵᲇᛶ.newDocumentBuilder().newDocument().createElementNS(reference, prefix + ":" + name);
            elementCreateElementNS.setTextContent(inputNode.getValue());
            return elementCreateElementNS;
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static final ᛶᲁᛵᛸ ᲈᛴᛱᲇ(ᛶᲁᛵᛸ r1, float f, float f2) {
        return r1.ᲇᛲᛲᛳ(new ᛸᛷᛱᲀ(f, f2, f, f2));
    }

    public static final void ᲈᛵᲇᛶ(Object obj, ᲀᛸᲁᛱ r2, ᛶᲁᲀᲁ r3) {
        boolean z = r3.ᛴᛱᛲᛵ(obj);
        Object obj2 = r3.ᛶᛲᲈᲈ();
        if (z || obj2 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj2 = new ᛱᛶᛸᛴ(r2);
            r3.ᲇᛴᲈᲈ(obj2);
        }
    }

    public static final long ᲈᛶᛱᛳ(float[] fArr, long j) {
        if (fArr.length < 16) {
            return j;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[3];
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[7];
        float f7 = fArr[12];
        float f8 = fArr[13];
        float f9 = fArr[15];
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float f10 = 1.0f / (((f6 * fIntBitsToFloat2) + (f3 * fIntBitsToFloat)) + f9);
        if ((Float.floatToRawIntBits(f10) & Integer.MAX_VALUE) >= 2139095040) {
            f10 = 0.0f;
        }
        float f11 = ((f5 * fIntBitsToFloat2) + (f2 * fIntBitsToFloat) + f8) * f10;
        return (((long) Float.floatToRawIntBits((((f4 * fIntBitsToFloat2) + (f * fIntBitsToFloat)) + f7) * f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    public static void ᛶᲈᛸ(TextView textView) {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᲇᛸᛶᲈ()) {
            if (ᛷᛸᛵᛴ.ᲇᛸᛵᛶ()) {
                textView.setVisibility(0);
                return;
            } else if (ᛴᲀᛷᛱ.ᲇᛸᛵᛶ) {
                textView.setVisibility(8);
                return;
            } else {
                textView.setVisibility(0);
                return;
            }
        }
        textView.setVisibility(8);
    }

    public static void ᛸᛳᛱᛷ(TextView textView) {
        if (textView instanceof ᛶᛳᛴᛴ) {
            ᛶᛳᛴᛴ r3 = (ᛶᛳᛴᛴ) textView;
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            r3.ᛲᛲᛸᲈ = ᛷᛸᛵᛴ.ᛲᛸᛱᛷ();
            r3.ᲈᛵᲇᛶ();
            return;
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        textView.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛷᛸᛵᛴ.ᛲᛸᛱᛷ(), 0, 100) / 100.0f);
    }

    public static void ᲁᲈᲁᛶ(TextView textView) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams == null) {
            return;
        }
        int i = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        layoutParams.setMarginStart(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(ᛷᛸᛵᛴ.ᛷᛵᲈᛱ()));
        layoutParams.bottomMargin = ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(ᛷᛸᛵᛴ.ᲇᲀᛵᛴ());
        textView.setLayoutParams(layoutParams);
    }
}
