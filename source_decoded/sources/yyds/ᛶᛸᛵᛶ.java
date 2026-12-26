package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛸᛵᛶ {
    public static final ᲀᛷᲇᛵ ᛸᛲᛵᲁ;
    public static final ᛲᛸᛲᲈ ᲇᛲᛲᛳ;
    public static final ᛸᛲᲈᛴ ᛶᛴᛵᲁ = new ᛸᛲᲈᛴ("CLOSED", 1);
    public static final ᲀᛷᲇᛵ ᲈᛵᲇᛶ = new ᲀᛷᲇᛵ(5);
    public static final ᲇᛱᛳᛶ ᲇᛸᛵᛶ = new ᲇᛱᛳᛶ((Object) new ᲈᛲᲀᲇ(26), (Object) new ᛵᲈᛵᛷ((byte) 22), (byte) 16);

    static {
        byte b = 4;
        ᲇᛲᛲᛳ = new ᛲᛸᛲᲈ(b);
        ᛸᛲᛵᲁ = new ᲀᛷᲇᛵ(b);
    }

    public static boolean ᛱᛸᛷᛸ(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final boolean ᛲᛲᛸᲈ(ᛳᛷᲈᛴ r1) {
        return !r1.ᲁᲈᲁᛶ && r1.ᛸᛲᛵᲁ;
    }

    public static final boolean ᛲᛴᲁᛷ(long j, long j2) {
        return j == j2;
    }

    public static final boolean ᛲᲀᛳᛶ(ᛸᛷᛶᲈ r6) {
        long j = r6.ᲇᛸᛵᛶ;
        return (j >>> 32) == (4294967295L & j) && j == r6.ᛴᛱᛲᛵ && j == r6.ᛲᛲᛸᲈ && j == r6.ᲁᲈᲁᛶ;
    }

    public static boolean ᛳᲈᲁᛲ(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'n') {
            return str.equals("null");
        }
        if (cCharAt == 't') {
            return str.equals("true");
        }
        if (cCharAt == 'f') {
            return str.equals("false");
        }
        if (cCharAt == 'N') {
            return str.equals("NaN");
        }
        return false;
    }

    public static void ᛴᛱᛲᛵ(int i, Object obj) {
        if (obj == null || ᲇᲈᛷᲈ(i, obj)) {
            return;
        }
        ᛷᲀᛴᛱ(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static String ᛵᛱᛲᛴ(long j) {
        return "PointerId(value=" + j + ')';
    }

    public static int ᛵᛷᛶ(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            ColorStateList colorStateList = resourceId != 0 ? ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, resourceId) : typedArrayObtainStyledAttributes.getColorStateList(0);
            typedArrayObtainStyledAttributes.recycle();
            if (colorStateList != null) {
                return colorStateList.getDefaultColor();
            }
            return 0;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static final void ᛵᛸᛵᛴ(ᲁᲁᲁᛷ r3, boolean z) {
        Button button = (Button) r3.ᛸᛳᛱᛷ;
        boolean z2 = !z;
        button.setEnabled(z2);
        ((Button) r3.ᲁᲈᲁᛶ).setEnabled(z2);
        ((RadioButton) r3.ᛶᛲᲁᲀ).setEnabled(z2);
        ((RadioButton) r3.ᲁᲈᛳᛸ).setEnabled(z2);
        ((EditText) r3.ᲀᛵᛵᲁ).setEnabled(z2);
        button.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -372460108648448L : -372481583484928L));
    }

    public static boolean ᛵᲇᛴᲇ(int i, int i2, int i3, ᲀᛸᲁᛱ r9) {
        float fMax = 0.0f;
        float fMin = 1.0f;
        for (int i4 = 0; i4 < 5; i4++) {
            ᛲᲀᛳ r4 = (ᛲᲀᛳ) r9.ᲁᲈᲁᛶ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((i2 * i4) + i, 0, i3 - 1)));
            fMax = Math.max(fMax, r4.ᲈᛵᲇᛶ);
            fMin = Math.min(fMin, r4.ᛶᛴᛵᲁ);
        }
        return fMax >= 48.0f && fMin < 0.85f;
    }

    public static boolean ᛶᛱᛳᛸ(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    public static ᲇᲀᛶᛲ ᛶᛲᲁᲀ(int i, ᲀᛸᲁᛱ r8, ᛶᲀᲇᲁ r9) {
        float f = i;
        int i2 = (int) (0.4f * f);
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = ᛶᲈᛸ(i, i2, true, r8);
        int i4 = ᛶᲈᛸ(i, i2, false, r8);
        int i5 = ᛶᛵᲈ.ᲇᛵᲀᛷ(0.03f * f);
        if (i5 < 2) {
            i5 = 2;
        }
        if (i3 < i5 || i4 < i5) {
            return null;
        }
        if (Math.abs(i3 - i4) > Math.max(4, Math.max(ᛶᛵᲈ.ᲇᛵᲀᛷ(0.02f * f), ᛶᛵᲈ.ᲇᛵᲀᛷ(Math.max(i3, i4) * 0.08f)))) {
            return null;
        }
        int i6 = i - i4;
        if (i6 - i3 >= f * 0.2f && ᛵᲇᛴᲇ(i3, 1, i, r8) && ᛵᲇᛴᲇ(i6 - 1, -1, i, r8) && ((Boolean) r9.ᛴᛱᛲᛵ(Integer.valueOf(i3), Integer.valueOf(i6))).booleanValue()) {
            return new ᲇᲀᛶᛲ(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return null;
    }

    public static ᲁᲈᛶᛴ ᛶᛲᲈᲈ(int i, String str) {
        return new ᲁᲈᛶᛴ(new ᛵᲀᛶᛸ(0, 0, 0, 0), str);
    }

    public static final ᛱᛷᛳᛸ ᛶᛴᛵᲁ(String str) {
        return new ᛱᛷᛳᛸ(Collections.singleton(str));
    }

    public static int ᛶᲈᛸ(int i, int i2, boolean z, ᲀᛸᲁᛱ r9) {
        if (((ᛲᲀᛳ) r9.ᲁᲈᲁᛶ(Integer.valueOf(z ? 0 : i - 1))).ᛶᛴᛵᲁ < 0.97f) {
            return 0;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((ᛲᲀᛳ) r9.ᲁᲈᲁᛶ(Integer.valueOf(z ? i5 : (i - 1) - i5))).ᛶᛴᛵᲁ < 0.97f) {
                i3++;
                if (i3 > 2) {
                    break;
                }
            } else {
                i4 = i5 + 1;
                i3 = 0;
            }
        }
        return i4;
    }

    public static void ᛷᲀᛴᛱ(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        ᛸᲁᛴᛵ.ᛵᛸᛵᛴ(classCastException, ᛶᛸᛵᛶ.class.getName());
        throw classCastException;
    }

    public static ᛷᛷᛴᛵ ᛷᲈᛸᲀ(ᛶᲁᲀᲁ r4) {
        View view = (View) r4.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲇᛸᛵᛶ);
        ᛷᛷᛴᛵ r1 = ᲁᛵᲀᛵ(view);
        boolean z = r4.ᲁᲈᲁᛶ(r1) | r4.ᲁᲈᲁᛶ(view);
        Object obj = r4.ᛶᛲᲈᲈ();
        if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj = new ᛲᛳᛱ((Object) r1, (Object) view, (byte) 15);
            r4.ᲇᛴᲈᲈ(obj);
        }
        ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r1, (ᲀᛸᲁᛱ) obj, r4);
        return r1;
    }

    public static Map ᛸᛲᛵᲁ(Object obj) {
        if ((obj instanceof ᛸᛱᛳᛸ) && !(obj instanceof ᲇᛵᛲᛵ)) {
            ᛷᲀᛴᛱ(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            ᛸᲁᛴᛵ.ᛵᛸᛵᛴ(e, ᛶᛸᛵᛶ.class.getName());
            throw e;
        }
    }

    public static final void ᛸᛳᛱᛷ(int i) {
        if (i >= 1) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Expected positive parallelism level, but got "));
    }

    public static final float ᛸᛳᛶᲁ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static boolean ᛸᛴᲈᛳ(ᛷᲈᛲ r13, ᲀᛷᛳᛲ r14) {
        if (r13.ᲇᛲᛲᛳ() > 0 && r13.ᲈᛵᲇᛶ() > 0) {
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < 11; i3++) {
                int i4 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i3 + 0.5f) * r13.ᲈᛵᲇᛶ()) / 11.0f), 0, r13.ᲈᛵᲇᛶ() - 1) + r13.ᲈᛵᲇᛶ;
                for (int i5 = 0; i5 < 11; i5++) {
                    int iIntValue = ((Number) r14.ᛴᛱᛲᛵ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i5 + 0.5f) * r13.ᲇᛲᛲᛳ()) / 11.0f), 0, r13.ᲇᛲᛲᛳ() - 1) + r13.ᛶᛴᛵᲁ), Integer.valueOf(i4))).intValue();
                    if (((((iIntValue & 255) * 19) + ((((iIntValue >>> 8) & 255) * 183) + (((iIntValue >>> 16) & 255) * 54))) >>> 8) > 40) {
                        i++;
                    }
                    i2++;
                }
            }
            if (i >= i2 * 0.15f) {
                return true;
            }
        }
        return false;
    }

    public static void ᲀᛵᛵᲁ(int i) {
        if (2 > i || i >= 37) {
            ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᛵᛷᛶ("radix ", i, " was not in valid range "), new ᲁᛴᛲᲇ(2, 36, 1));
        }
    }

    public static final long ᲀᲈᛳᲁ(ᛳᛷᲈᛴ r6, int i, ᲀᛳᛸᲇ r8) {
        float fIntBitsToFloat;
        if (i == 0) {
            return r6.ᲇᛲᛲᛳ;
        }
        int i2 = r8.ᛶᛴᛵᲁ;
        if (i2 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (r6.ᲇᛲᛲᛳ >> 32));
        } else {
            if (i2 != 2) {
                return r6.ᲇᛲᛲᛳ;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (r6.ᲇᛲᛲᛳ & 4294967295L));
        }
        return i == 2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
    }

    public static final void ᲁᛱᲀᲈ(ᲁᲁᲁᛷ r4) {
        boolean zIsChecked = ((RadioButton) r4.ᲁᲈᛳᛸ).isChecked();
        ((EditText) r4.ᲀᛵᛵᲁ).setHint(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(zIsChecked ? -372284014989312L : -372309784793088L));
        ((TextView) r4.ᛷᲈᛸᲀ).setText(zIsChecked ? "将精确匹配抖音号后打开主页" : "直接使用 UID 打开主页");
    }

    public static final boolean ᲁᛱᲇᛳ(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean ᲁᛵᛵᛶ(char c) {
        return c == '{' || c == '[' || c == ',' || c == '}' || c == ']' || c == ':' || c == '\'' || c == '\"';
    }

    public static ᛷᛷᛴᛵ ᲁᛵᲀᛵ(View view) {
        ᛷᛷᛴᛵ r1;
        WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
        synchronized (weakHashMap) {
            Object obj = weakHashMap.get(view);
            if (obj == null) {
                obj = new ᛷᛷᛴᛵ(view);
                weakHashMap.put(view, obj);
            }
            r1 = (ᛷᛷᛴᛵ) obj;
        }
        return r1;
    }

    public static final boolean ᲁᲈᲁᛶ(ᛳᛷᲈᛴ r1) {
        return r1.ᲁᲈᲁᛶ && !r1.ᛸᛲᛵᲁ;
    }

    public static final void ᲇᛲᛲᛳ(ᛸᛴᲀᲈ r13, ᛳᛷᲈᛴ r14, int i, ᲀᛳᛸᲇ r16, ᛳᲇᲈᛲ r17, long j) {
        float fIntBitsToFloat;
        ᛸᛱᛴᛸ r2 = (ᛸᛱᛴᛸ) r17.ᲇᛲᛲᛳ;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (r14.ᲇᛲᛲᛳ >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (r14.ᲇᛲᛲᛳ & 4294967295L));
        if (ᛲᛲᛸᲈ(r14)) {
            r17.ᲈᛵᲇᛶ = 0;
            r2.ᛸᛲᛵᲁ();
        }
        if (!ᲁᲈᲁᛶ(r14) && !ᛲᛲᛸᲈ(r14)) {
            if (r2.ᲈᛵᲇᛶ == 3) {
                int i2 = r17.ᲈᛵᲇᛶ;
                r17.ᲈᛵᲇᛶ = i2 + 1;
                r2.ᲁᛱᲇᛳ(i2, r14);
            } else {
                r2.ᛶᛴᛵᲁ(r14);
            }
            if (r17.ᲈᛵᲇᛶ == 3) {
                r17.ᲈᛵᲇᛶ = 0;
            }
            Object[] objArr = r2.ᛶᛴᛵᲁ;
            int i3 = r2.ᲈᛵᲇᛶ;
            float fIntBitsToFloat4 = 0.0f;
            float fIntBitsToFloat5 = 0.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((ᛳᛷᲈᛴ) objArr[i4]).ᲇᛲᛲᛳ >> 32));
            }
            int i5 = r2.ᲈᛵᲇᛶ;
            fIntBitsToFloat2 = fIntBitsToFloat5 / i5;
            Object[] objArr2 = r2.ᛶᛴᛵᲁ;
            for (int i6 = 0; i6 < i5; i6++) {
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((ᛳᛷᲈᛴ) objArr2[i6]).ᲇᛲᛲᛳ & 4294967295L));
            }
            fIntBitsToFloat3 = fIntBitsToFloat4 / r2.ᲈᛵᲇᛶ;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (i != 0) {
            int i7 = r16.ᛶᛴᛵᲁ;
            if (i7 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i7 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = i == 2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
        }
        ((ᛵᲈᲈᛷ) r13.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(r14.ᲈᛵᲇᛶ, ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(jFloatToRawIntBits, j));
    }

    public static final long ᲇᛵᲀᛷ(ᛳᛷᲈᛴ r8, int i, ᲀᛳᛸᲇ r10, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits = r8.ᛲᛲᛸᲈ;
        if (i != 0) {
            int i2 = r10.ᛶᛴᛵᲁ;
            if (i2 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i2 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = i == 2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
        }
        long j = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(ᲀᲈᛳᲁ(r8, i, r10), jFloatToRawIntBits);
        if (z || !r8.ᛸᛳᛱᛷ) {
            return j;
        }
        return 0L;
    }

    public static ᛷᛸᛷᲈ ᲇᛸᛵᛶ() throws InterruptedException {
        ᛳᲇᲈᛲ r0 = ᛷᛸᛷᲈ.ᲁᲈᲁᛶ;
        ᛷᛸᛷᲈ r1 = ((ᛷᛸᛷᲈ[]) r0.ᲇᛲᛲᛳ)[1];
        if (r1 == null) {
            long jNanoTime = System.nanoTime();
            ᛷᛸᛷᲈ.ᛷᲈᛸᲀ.await(ᛷᛸᛷᲈ.ᲁᲈᛳᛸ, TimeUnit.MILLISECONDS);
            if (((ᛷᛸᛷᲈ[]) r0.ᲇᛲᛲᛳ)[1] != null || System.nanoTime() - jNanoTime < ᛷᛸᛷᲈ.ᛶᛲᲁᲀ) {
                return null;
            }
            return ᛷᛸᛷᲈ.ᛸᛳᛱᛷ;
        }
        long jNanoTime2 = r1.ᛲᛲᛸᲈ - System.nanoTime();
        if (jNanoTime2 > 0) {
            ᛷᛸᛷᲈ.ᛷᲈᛸᲀ.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        r0.ᲁᲈᛳᛸ(r1);
        r1.ᲇᛸᛵᛶ = (byte) 2;
        return r1;
    }

    public static boolean ᲇᲀᛴᛸ(char c) {
        if (c >= 0 && c <= 31) {
            return true;
        }
        if (c < 127 || c > 159) {
            return c >= 8192 && c <= 8447;
        }
        return true;
    }

    public static final Object ᲇᲈᛱᛵ(ᛱᲁᲇᛱ r6, long j, ᛶᲀᲇᲁ r9) {
        Unsafe unsafe;
        long j2;
        while (true) {
            ᛱᲁᲇᛱ r1 = r6;
            while (true) {
                if (r1.ᛸᛲᛵᲁ >= j && !r1.ᛸᛲᛵᲁ()) {
                    return r1;
                }
                Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r1, ᲁᛵᛳᲁ.ᛶᛴᛵᲁ);
                ᛸᛲᲈᛴ r0 = ᛶᛴᛵᲁ;
                if (objectVolatile == r0) {
                    return r0;
                }
                r6 = (ᛱᲁᲇᛱ) ((ᲁᛵᛳᲁ) objectVolatile);
                if (r6 == null) {
                    ᛱᲁᲇᛱ r5 = (ᛱᲁᲇᛱ) r9.ᛴᛱᛲᛵ(Long.valueOf(r1.ᛸᛲᛵᲁ + 1), r1);
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        j2 = ᲁᛵᛳᲁ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r1, j2, (Object) null, r5)) {
                            if (r1.ᛸᛲᛵᲁ()) {
                                r1.ᲇᛸᛵᛶ();
                            }
                            r1 = r5;
                            break;
                        }
                    } while (unsafe.getObjectVolatile(r1, j2) == null);
                }
            }
        }
    }

    public static boolean ᲇᲈᛷᲈ(int i, Object obj) {
        int i2;
        if (obj instanceof ᛵᛲᛱᛴ) {
            if (obj instanceof ᛸᛳᛲᲈ) {
                i2 = ((ᛸᛳᛲᲈ) obj).ᲇᛲᛲᛳ();
            } else if (obj instanceof ᛷᛲᲁᛶ) {
                i2 = 0;
            } else if (obj instanceof ᲀᛸᲁᛱ) {
                i2 = 1;
            } else if (obj instanceof ᛶᲀᲇᲁ) {
                i2 = 2;
            } else if (obj instanceof ᛱᲀᛶᲁ) {
                i2 = 3;
            } else if (obj instanceof ᛴᲇᛷᲁ) {
                i2 = 4;
            } else if (obj instanceof ᲈᛴᛱᛷ) {
                i2 = 5;
            } else if (obj instanceof ᲀᛵᛴᛴ) {
                i2 = 6;
            } else if (obj instanceof ᛳᛲᲇᛲ) {
                i2 = 7;
            } else if (obj instanceof ᛴᛳᲈᛵ) {
                i2 = 8;
            } else if (obj instanceof ᲀᛱᛷᛱ) {
                i2 = 9;
            } else if (obj instanceof ᛸᛳᛷᲀ) {
                i2 = 10;
            } else if (obj instanceof ᲀᛴᛱᛲ) {
                i2 = 11;
            } else if (obj instanceof ᛱᲈᲈᲇ) {
                i2 = 13;
            } else if (obj instanceof ᛶᛱᛲᛸ) {
                i2 = 14;
            } else if (obj instanceof ᛷᛱᲇᛳ) {
                i2 = 15;
            } else if (obj instanceof ᛵᛱᛴᲁ) {
                i2 = 16;
            } else if (obj instanceof ᲈᛲᛲᲀ) {
                i2 = 17;
            } else if (obj instanceof ᛵᛱᛴᲈ) {
                i2 = 18;
            } else if (obj instanceof ᛸᛴᛳ) {
                i2 = 19;
            } else if (obj instanceof ᛷᲁᛷ) {
                i2 = 20;
            } else {
                i2 = obj instanceof ᛱᛱᛸᛷ ? 21 : -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static void ᲈᛴᛱᲇ(ᛷᛸᛷᲈ r8) {
        if (ᛷᛸᛷᲈ.ᛸᛳᛱᛷ == null) {
            ᛷᛸᛷᲈ.ᛸᛳᛱᛷ = new ᛷᛸᛷᲈ();
            ᲁᲁᛳᛳ r0 = new ᲁᲁᛳᛳ("Okio Watchdog");
            r0.setDaemon(true);
            r0.start();
        }
        long jNanoTime = System.nanoTime();
        long j = r8.ᲇᛲᛲᛳ;
        boolean z = r8.ᛶᛴᛵᲁ;
        if (j != 0) {
            if (z) {
                r8.ᛲᛲᛸᲈ = Math.min(j, r8.ᲇᛲᛲᛳ() - jNanoTime) + jNanoTime;
            } else {
                r8.ᛲᛲᛸᲈ = jNanoTime + j;
            }
        } else {
            if (!z) {
                throw new AssertionError();
            }
            r8.ᛲᛲᛸᲈ = r8.ᲇᛲᛲᛳ();
        }
        ᛳᲇᲈᛲ r1 = ᛷᛸᛷᲈ.ᲁᲈᲁᛶ;
        int i = r1.ᲈᛵᲇᛶ + 1;
        r1.ᲈᛵᲇᛶ = i;
        ᛷᛸᛷᲈ[] r3 = (ᛷᛸᛷᲈ[]) r1.ᲇᛲᛲᛳ;
        if (i == r3.length) {
            ᛷᛸᛷᲈ[] r4 = new ᛷᛸᛷᲈ[i << 1];
            ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, 0, 14, r3, r4);
            r1.ᲇᛲᛲᛳ = r4;
        }
        r1.ᛲᛲᛸᲈ(i, r8);
        if (r8.ᛴᛱᛲᛵ == 1) {
            ᛷᛸᛷᲈ.ᛷᲈᛸᲀ.signal();
        }
    }

    public static final ᛸᛷᛶᲈ ᲈᛵᲇᛶ(float f, float f2, float f3, float f4, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        return new ᛸᛷᛶᲈ(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final float ᲈᛶᛱᛳ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static ᛷᲈᛲ ᲁᲈᛳᛸ(int i, int i2, final ᲀᛷᛳᛲ r12) {
        Object obj = null;
        if (i < 24 || i2 < 24) {
            return null;
        }
        final ᛶᲀᛳᛲ r1 = new ᛶᲀᛳᛲ();
        final byte b = 0;
        r1.ᛴᛱᛲᛵ = new ᛷᲈᛲ(0, 0, i, i2);
        ᲇᲀᛶᛲ r2 = ᛶᛲᲁᲀ(i2, new ᲀᛸᲁᛱ() { // from class: yyds.ᛷᛴᛸᛶ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj2) {
                byte b2 = b;
                long j = 0;
                ᲀᛷᛳᛲ r8 = r12;
                ᛶᲀᛳᛲ r14 = r1;
                Integer num = (Integer) obj2;
                num.getClass();
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᲈᛲ r15 = (ᛷᲈᛲ) r14.ᛴᛱᛲᛵ;
                        int i3 = r15.ᛶᛴᛵᲁ;
                        int i4 = r15.ᲇᛲᛲᛳ - i3;
                        int iMin = Math.min(i4, 96);
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        int i5 = 0;
                        for (int i6 = 0; i6 < iMin; i6++) {
                            int iIntValue = ((Number) r8.ᛴᛱᛲᛵ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i6 + 0.5f) * i4) / iMin), 0, i4 - 1) + i3), num)).intValue();
                            int i7 = ((iIntValue >>> 8) & 255) * 183;
                            int i8 = (((iIntValue & 255) * 19) + (i7 + (((iIntValue >>> 16) & 255) * 54))) >>> 8;
                            if (i8 <= 24) {
                                i5++;
                            }
                            j += (long) i8;
                        }
                        float f = iMin;
                        return new ᛲᲀᛳ(i5 / f, j / f);
                    default:
                        ᛷᲈᛲ r16 = (ᛷᲈᛲ) r14.ᛴᛱᛲᛵ;
                        int i9 = r16.ᲈᛵᲇᛶ;
                        int i10 = r16.ᛸᛲᛵᲁ - i9;
                        int iMin2 = Math.min(i10, 96);
                        if (iMin2 < 1) {
                            iMin2 = 1;
                        }
                        int i11 = 0;
                        for (int i12 = 0; i12 < iMin2; i12++) {
                            int iIntValue2 = ((Number) r8.ᛴᛱᛲᛵ(num, Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i12 + 0.5f) * i10) / iMin2), 0, i10 - 1) + i9))).intValue();
                            int i13 = ((iIntValue2 >>> 8) & 255) * 183;
                            int i14 = (((iIntValue2 & 255) * 19) + (i13 + (((iIntValue2 >>> 16) & 255) * 54))) >>> 8;
                            if (i14 <= 24) {
                                i11++;
                            }
                            j += (long) i14;
                        }
                        float f2 = iMin2;
                        return new ᛲᲀᛳ(i11 / f2, j / f2);
                }
            }
        }, new ᛶᲀᲇᲁ() { // from class: yyds.ᛴᛴᛳᲁ
            @Override // yyds.ᛶᲀᲇᲁ
            public final Object ᛴᛱᛲᛵ(Object obj2, Object obj3) {
                boolean z;
                byte b2 = b;
                ᲀᛷᛳᛲ r3 = r12;
                ᛶᲀᛳᛲ r4 = r1;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᲈᛲ r5 = (ᛷᲈᛲ) r4.ᛴᛱᛲᛵ;
                        z = ᛶᛸᛵᛶ.ᛸᛴᲈᛳ(new ᛷᲈᛲ(r5.ᛶᛴᛵᲁ, iIntValue, r5.ᲇᛲᛲᛳ, iIntValue2), r3);
                        break;
                    default:
                        ᛷᲈᛲ r6 = (ᛷᲈᛲ) r4.ᛴᛱᛲᛵ;
                        z = ᛶᛸᛵᛶ.ᛸᛴᲈᛳ(new ᛷᲈᛲ(iIntValue, r6.ᲈᛵᲇᛶ, iIntValue2, r6.ᛸᛲᛵᲁ), r3);
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        if (r2 != null) {
            r1.ᛴᛱᛲᛵ = ᛷᲈᛲ.ᛶᛴᛵᲁ((ᛷᲈᛲ) r1.ᛴᛱᛲᛵ, 0, ((Number) r2.ᛴᛱᛲᛵ).intValue(), 0, i2 - ((Number) r2.ᛲᛲᛸᲈ).intValue(), 5);
        }
        final byte b2 = 1;
        ᲇᲀᛶᛲ r13 = ᛶᛲᲁᲀ(i, new ᲀᛸᲁᛱ() { // from class: yyds.ᛷᛴᛸᛶ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj2) {
                byte b3 = b2;
                long j = 0;
                ᲀᛷᛳᛲ r8 = r12;
                ᛶᲀᛳᛲ r14 = r1;
                Integer num = (Integer) obj2;
                num.getClass();
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᲈᛲ r15 = (ᛷᲈᛲ) r14.ᛴᛱᛲᛵ;
                        int i3 = r15.ᛶᛴᛵᲁ;
                        int i4 = r15.ᲇᛲᛲᛳ - i3;
                        int iMin = Math.min(i4, 96);
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        int i5 = 0;
                        for (int i6 = 0; i6 < iMin; i6++) {
                            int iIntValue = ((Number) r8.ᛴᛱᛲᛵ(Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i6 + 0.5f) * i4) / iMin), 0, i4 - 1) + i3), num)).intValue();
                            int i7 = ((iIntValue >>> 8) & 255) * 183;
                            int i8 = (((iIntValue & 255) * 19) + (i7 + (((iIntValue >>> 16) & 255) * 54))) >>> 8;
                            if (i8 <= 24) {
                                i5++;
                            }
                            j += (long) i8;
                        }
                        float f = iMin;
                        return new ᛲᲀᛳ(i5 / f, j / f);
                    default:
                        ᛷᲈᛲ r16 = (ᛷᲈᛲ) r14.ᛴᛱᛲᛵ;
                        int i9 = r16.ᲈᛵᲇᛶ;
                        int i10 = r16.ᛸᛲᛵᲁ - i9;
                        int iMin2 = Math.min(i10, 96);
                        if (iMin2 < 1) {
                            iMin2 = 1;
                        }
                        int i11 = 0;
                        for (int i12 = 0; i12 < iMin2; i12++) {
                            int iIntValue2 = ((Number) r8.ᛴᛱᛲᛵ(num, Integer.valueOf(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((i12 + 0.5f) * i10) / iMin2), 0, i10 - 1) + i9))).intValue();
                            int i13 = ((iIntValue2 >>> 8) & 255) * 183;
                            int i14 = (((iIntValue2 & 255) * 19) + (i13 + (((iIntValue2 >>> 16) & 255) * 54))) >>> 8;
                            if (i14 <= 24) {
                                i11++;
                            }
                            j += (long) i14;
                        }
                        float f2 = iMin2;
                        return new ᛲᲀᛳ(i11 / f2, j / f2);
                }
            }
        }, new ᛶᲀᲇᲁ() { // from class: yyds.ᛴᛴᛳᲁ
            @Override // yyds.ᛶᲀᲇᲁ
            public final Object ᛴᛱᛲᛵ(Object obj2, Object obj3) {
                boolean z;
                byte b3 = b2;
                ᲀᛷᛳᛲ r3 = r12;
                ᛶᲀᛳᛲ r4 = r1;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᲈᛲ r5 = (ᛷᲈᛲ) r4.ᛴᛱᛲᛵ;
                        z = ᛶᛸᛵᛶ.ᛸᛴᲈᛳ(new ᛷᲈᛲ(r5.ᛶᛴᛵᲁ, iIntValue, r5.ᲇᛲᛲᛳ, iIntValue2), r3);
                        break;
                    default:
                        ᛷᲈᛲ r6 = (ᛷᲈᛲ) r4.ᛴᛱᛲᛵ;
                        z = ᛶᛸᛵᛶ.ᛸᛴᲈᛳ(new ᛷᲈᛲ(iIntValue, r6.ᲈᛵᲇᛶ, iIntValue2, r6.ᛸᛲᛵᲁ), r3);
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        if (r13 != null) {
            r1.ᛴᛱᛲᛵ = ᛷᲈᛲ.ᛶᛴᛵᲁ((ᛷᲈᛲ) r1.ᛴᛱᛲᛵ, ((Number) r13.ᛴᛱᛲᛵ).intValue(), 0, i - ((Number) r13.ᛲᛲᛸᲈ).intValue(), 0, 10);
        }
        Object obj2 = r1.ᛴᛱᛲᛵ;
        ᛷᲈᛲ r3 = (ᛷᲈᛲ) obj2;
        if (r3.ᛶᛴᛵᲁ > 0 || r3.ᲈᛵᲇᛶ > 0 || r3.ᲇᛲᛲᛳ < i || r3.ᛸᛲᛵᲁ < i2) {
            obj = obj2;
        }
        return (ᛷᲈᛲ) obj;
    }
}
