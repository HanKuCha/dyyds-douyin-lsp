package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EdgeEffect;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.awemes.WardDatabase;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛸᛴᛷᛷ {
    public static final long ᲁᲈᲁᛶ = Long.MIN_VALUE;
    public static final float[][] ᛶᛴᛵᲁ = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] ᲈᛵᲇᛶ = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] ᲇᛲᛲᛳ = {95.047f, 100.0f, 108.883f};
    public static final float[][] ᛸᛲᛵᲁ = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final String[] ᲇᛸᛵᛶ = {"standard", "accelerate", "decelerate", "linear"};
    public static final boolean[] ᛴᛱᛲᛵ = new boolean[3];
    public static final StackTraceElement[] ᛲᛲᛸᲈ = new StackTraceElement[0];

    public static final Bundle ᛲᛲᛸᲈ(ᲇᲀᛶᛲ... r9) {
        Bundle bundle = new Bundle(r9.length);
        for (ᲇᲀᛶᛲ r3 : r9) {
            String str = (String) r3.ᛴᛱᛲᛵ;
            Object obj = r3.ᛲᛲᛸᲈ;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + "\"");
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + "\"");
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static double[] ᛲᛴᲁᛷ(double[] dArr, double[][] dArr2) {
        double d = dArr[0];
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = (dArr3[1] * d3) + d2;
        double d5 = dArr[2];
        double d6 = (dArr3[2] * d5) + d4;
        double[] dArr4 = dArr2[1];
        double d7 = (dArr4[2] * d5) + (dArr4[1] * d3) + (dArr4[0] * d);
        double[] dArr5 = dArr2[2];
        return new double[]{d6, d7, (d5 * dArr5[2]) + (d3 * dArr5[1]) + (d * dArr5[0])};
    }

    public static void ᛲᲀᛳᛶ(Context context, Aweme aweme, ᲀᛳᛱᲈ r17) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391692972199936L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391727331938304L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391753101742080L);
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062569, (ViewGroup) null, false);
        int i = 1711867405;
        if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867405)) != null) {
            i = 1711867406;
            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867406);
            if (textView != null) {
                i = 1711867407;
                TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867407);
                if (textView2 != null) {
                    i = 1711867408;
                    TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867408);
                    if (textView3 != null) {
                        i = 1711867409;
                        if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867409)) != null) {
                            i = 1711867410;
                            ProgressBar progressBar = (ProgressBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867410);
                            if (progressBar != null) {
                                i = 1711867411;
                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867411);
                                if (linearLayout != null) {
                                    i = 1711867412;
                                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867412);
                                    if (horizontalScrollView != null) {
                                        i = 1711867413;
                                        LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867413);
                                        if (linearLayout2 != null) {
                                            LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                            i = 1711867415;
                                            Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867415);
                                            if (button != null) {
                                                i = 1711867416;
                                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867416);
                                                if (textView4 != null) {
                                                    ᛱᲀᲀᲇ r1 = new ᛱᲀᲀᲇ(linearLayout3, textView, textView2, textView3, progressBar, linearLayout, horizontalScrollView, linearLayout2, button, textView4);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391791756447744L);
                                                    ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout3);
                                                    ᛱᛷᲇᛸ r6 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                                    r6.ᛳᛱᲈᛳ = 1;
                                                    r6.ᛶᛷᛷᛶ();
                                                    r6.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391847591022592L);
                                                    r6.ᛶᛷᛷᛶ();
                                                    r6.ᲇᲀᛴᛸ = new ᲈᲀᛶ(r1, context, aweme, r17, (byte) 5);
                                                    r6.ᛶᛷᛷᛶ();
                                                    r6.ᛷᲀᛸᛶ(context);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1432642720894976L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final void ᛳᲈᲁᛲ(ᛸᛳᛶᛶ r3, int i, Object obj, int i2, Object obj2) {
        int i3 = r3.ᲀᛵᛵᲁ - r3.ᲇᛸᛵᛶ[r3.ᛴᛱᛲᛵ - 1].ᲈᛵᲇᛶ;
        Object[] objArr = r3.ᛸᛳᛱᛷ;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static void ᛴᛱᛲᛵ(Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = true;
        int iMin = (Math.min(width, height) - 1) / 2;
        int i9 = 10 > iMin ? iMin : 10;
        if (i9 < 1) {
            return;
        }
        int i10 = width * height;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        int i11 = 0;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i12 = (i9 << 1) + 1;
        int i13 = 0;
        while (i13 < height) {
            int i14 = i13 * width;
            int i15 = -i9;
            if (i15 <= i9) {
                i5 = i11;
                i6 = i5;
                i7 = i6;
                i8 = i7;
                while (true) {
                    int i16 = iArr[ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i15, i11, width - 1) + i14];
                    i5 += i16 >>> 24;
                    z = z2;
                    i6 += (i16 >>> 16) & 255;
                    i7 += (i16 >>> 8) & 255;
                    i8 += i16 & 255;
                    if (i15 == i9) {
                        break;
                    }
                    i15++;
                    z2 = z;
                }
            } else {
                z = z2;
                i5 = i11;
                i6 = i5;
                i7 = i6;
                i8 = i7;
            }
            int i17 = i11;
            while (i17 < width) {
                iArr2[i14 + i17] = ((i5 / i12) << 24) | ((i6 / i12) << 16) | ((i7 / i12) << 8) | (i8 / i12);
                int i18 = width - 1;
                int i19 = iArr[ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i17 - i9, i11, i18) + i14];
                int i20 = i12;
                int i21 = iArr[ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i17 + i9 + 1, i11, i18) + i14];
                i5 += (i21 >>> 24) - (i19 >>> 24);
                i6 += ((i21 >>> 16) & 255) - ((i19 >>> 16) & 255);
                i7 += ((i21 >>> 8) & 255) - ((i19 >>> 8) & 255);
                i8 += (i21 & 255) - (i19 & 255);
                i17++;
                i12 = i20;
                i11 = 0;
            }
            i13++;
            z2 = z;
            i11 = 0;
        }
        int i22 = i12;
        for (int i23 = 0; i23 < width; i23++) {
            int i24 = -i9;
            if (i24 <= i9) {
                int i25 = 0;
                i = 0;
                i2 = 0;
                i3 = 0;
                while (true) {
                    int i26 = iArr2[(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i24, 0, height - 1) * width) + i23];
                    i25 += i26 >>> 24;
                    i += (i26 >>> 16) & 255;
                    i2 += (i26 >>> 8) & 255;
                    i3 += i26 & 255;
                    if (i24 == i9) {
                        break;
                    } else {
                        i24++;
                    }
                }
                i4 = i25;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
            }
            int i27 = i4;
            for (int i28 = 0; i28 < height; i28++) {
                iArr[(i28 * width) + i23] = ((i27 / i22) << 24) | ((i / i22) << 16) | ((i2 / i22) << 8) | (i3 / i22);
                int i29 = height - 1;
                int i30 = iArr2[(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i28 - i9, 0, i29) * width) + i23];
                int i31 = iArr2[(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i28 + i9 + 1, 0, i29) * width) + i23];
                i27 += (i31 >>> 24) - (i30 >>> 24);
                i += ((i31 >>> 16) & 255) - ((i30 >>> 16) & 255);
                i2 += ((i31 >>> 8) & 255) - ((i30 >>> 8) & 255);
                i3 += (i31 & 255) - (i30 & 255);
            }
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static float ᛵᛷᛶ(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ᛴᛸᛷᲀ.ᲇᛲᛲᛳ(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static final ᛸᲈᛲᲁ ᛵᲇᛴᲇ(ᛶᲇᛳᲈ r13, String str, boolean z) {
        ᛷᛱᲁᛵ r14 = r13.ᲈᛵᲇᛶ("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int i = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r14, "seqno");
            int i2 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r14, "cid");
            int i3 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r14, "name");
            int i4 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r14, "desc");
            if (i == -1 || i2 == -1 || i3 == -1 || i4 == -1) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r14, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (r14.ᛴᛱᛲᛵ()) {
                if (((int) r14.getLong(i2)) >= 0) {
                    int i5 = (int) r14.getLong(i);
                    String str2 = r14.ᛸᛲᛵᲁ(i3);
                    String str3 = r14.getLong(i4) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(Integer.valueOf(i5), str2);
                    linkedHashMap2.put(Integer.valueOf(i5), str3);
                }
            }
            List list = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(linkedHashMap.entrySet(), new ᲁᛶᛳᲈ((byte) 29));
            ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List list2 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(arrayList);
            List list3 = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(linkedHashMap2.entrySet(), new ᲇᛴᲇᛵ((byte) 0));
            ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            ᛸᲈᛲᲁ r2 = new ᛸᲈᛲᲁ(str, z, list2, ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(arrayList2));
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r14, null);
            return r2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r14, th);
                throw th2;
            }
        }
    }

    public static final void ᛶᛱᛳᛸ(Spannable spannable, ᲁᛵᛵᲇ r3, int i, int i2) {
        if (r3 != null) {
            ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r3, 10));
            Iterator it = r3.ᛴᛱᛲᛵ.iterator();
            while (it.hasNext()) {
                arrayList.add(((ᛸᛸᛵᛴ) it.next()).ᛶᛴᛵᲁ);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static int ᛶᛲᲁᲀ(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        if (f4 <= 0.008856452f) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float f5 = f4;
        float[] fArr = ᲇᛲᛲᛳ;
        return ᛶᛸᛴᲇ.ᛶᛴᛵᲁ(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static final ᛲᛸᛱᲇ ᛶᛴᛵᲁ() {
        return new ᛲᛸᛱᲇ(new Paint(7));
    }

    public static float ᛷᲈᛸᲀ(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ᛴᛸᛷᲀ.ᲈᛵᲇᛶ(edgeEffect);
        }
        return 0.0f;
    }

    public static final void ᛸᛲᛵᲁ(ᛱᲀᲀᲇ r1, Button button, Map map, LinkedHashMap linkedHashMap, boolean z) {
        r1.ᲀᛵᛵᲁ.setVisibility(z ? 0 : 8);
        boolean z2 = !z;
        button.setEnabled(z2);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setEnabled(z2);
        }
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((TextView) it2.next()).setEnabled(z2);
        }
        button.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -392556260626432L : -392577735462912L));
    }

    public static ᛱᲁᛴᲁ ᛸᛳᛱᛷ(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                return (ᛱᲁᛴᲁ) declaredConstructor.newInstance(null);
            } catch (IllegalAccessException e) {
                ᛶᲀᲁᛲ.ᛶᛲᲁᲀ("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                ᛶᲀᲁᛲ.ᛶᛲᲁᲀ("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            ᛶᲀᲁᛲ.ᛶᛲᲁᲀ("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    public static final Object ᛸᛳᛶᲁ(WardDatabase wardDatabase, ᲀᛸᲁᛱ r9) {
        ThreadLocal threadLocal = wardDatabase.ᲁᲈᲁᛶ;
        wardDatabase.ᛶᛴᛵᲁ();
        ᛲᛲᛷ r6 = null;
        if (wardDatabase.ᲁᲈᲁᛶ() && !wardDatabase.ᛸᛳᛱᛷ()) {
            ᲁᲇᛷᛱ r1 = (ᲁᲇᛷᛱ) threadLocal.get();
            if ((r1 != null ? (ᲈᛱᛴᛳ) r1.ᛳᲈᲁᛲ(ᲈᛱᛴᛳ.ᛲᛲᛸᲈ) : null) != null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot access database on a different coroutine context inherited from a suspending transaction.");
                return null;
            }
        }
        ᲁᲇᛷᛱ r0 = (ᲁᲇᛷᛱ) threadLocal.get();
        ᛲᛲᲈᛶ r2 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        ᲇᛱᲈᛵ r3 = new ᲇᛱᲈᛵ((Object) (r0 == null ? r2 : r0), (Object) wardDatabase, (Object) r9, r6, (byte) 5);
        Thread.interrupted();
        return ᲀᛷᛷᛱ.ᛶᲈᛸ(r2, new ᛷᲁᛷᛷ(r3, null, (byte) 17));
    }

    public static final float ᛸᛴᲈᛳ(long j, float f, ᛵᲇᛳᲀ r7) {
        float f2;
        long j2 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(j);
        if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 4294967296L)) {
            if (r7.ᲀᛵᛵᲁ() <= 1.05d) {
                return r7.ᛷᲀᛴᛱ(j);
            }
            f2 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j) / ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(r7.ᛳᲁᲇ(f));
        } else {
            if (!ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 8589934592L)) {
                return Float.NaN;
            }
            f2 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j);
        }
        return f2 * f;
    }

    public static final boolean ᲀᛵᛵᲁ(int i, int i2) {
        return (i & i2) == i2;
    }

    public static float ᲁᛱᲇᛳ(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final String ᲁᛵᛵᛶ(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        float f2 = f * 10.0f;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        return String.valueOf(i / 10.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object ᲁᛵᲀᛵ(WardDatabase wardDatabase, ᛲᛲᛷ r16, ᲀᛸᲁᛱ r17, boolean z, boolean z2) {
        ᲁᲇᛵᛷ r1;
        ᲁᲇᛷᛱ r3;
        WardDatabase wardDatabase2;
        boolean z3;
        boolean z4;
        ᲀᛸᲁᛱ r12;
        if (r16 instanceof ᲁᲇᛵᛷ) {
            r1 = (ᲁᲇᛵᛷ) r16;
            int i = r1.ᲁᛱᲇᛳ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲁᛱᲇᛳ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᲁᲇᛵᛷ(r16);
            }
        } else {
            r1 = new ᲁᲇᛵᛷ(r16);
        }
        ᲁᲇᛵᛷ r6 = r1;
        Object obj = r6.ᛶᛲᲁᲀ;
        int i2 = r6.ᲁᛱᲇᛳ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z5 = r6.ᲁᲈᛳᛸ;
                    boolean z6 = r6.ᛷᲈᛸᲀ;
                    ᲀᛸᲁᛱ r4 = r6.ᲀᛵᛵᲁ;
                    WardDatabase wardDatabase3 = r6.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    z3 = z5;
                    z4 = z6;
                    r12 = r4;
                    wardDatabase2 = wardDatabase3;
                } else if (i2 != 3) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            return obj;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (wardDatabase.ᲁᲈᲁᛶ() && wardDatabase.ᛷᲈᛸᲀ() && wardDatabase.ᛸᛳᛱᛷ()) {
            ᛲᛵᛲᛸ r0 = new ᛲᛵᛲᛸ(wardDatabase, null, r17, z2, z);
            r6.ᲁᛱᲇᛳ = 1;
            Object obj2 = wardDatabase.ᛶᛲᲁᲀ(z, r0, r6);
            if (obj2 != r8) {
                return obj2;
            }
        } else {
            r6.ᛸᛳᛱᛷ = wardDatabase;
            r6.ᲀᛵᛵᲁ = r17;
            r6.ᛷᲈᛸᲀ = z;
            r6.ᲁᲈᛳᛸ = z2;
            r6.ᲁᛱᲇᛳ = 2;
            ᲈᛱᛴᛳ r5 = (ᲈᛱᛴᛳ) r6.ᛲᛲᛸᲈ.ᛳᲈᲁᛲ(ᲈᛱᛴᛳ.ᛲᛲᛸᲈ);
            ᲁᲇᛷᛱ r7 = r5 != null ? r5.ᛴᛱᛲᛵ : null;
            if (!wardDatabase.ᲁᲈᲁᛶ()) {
                ᛲᲁᲇᛱ r9 = wardDatabase.ᛶᛴᛵᲁ;
                if (r9 == null) {
                    r9 = null;
                }
                ᲁᲇᛷᛱ r10 = r9.ᛴᛱᛲᛵ;
                if (r7 == null) {
                    r7 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
                }
                r3 = r10.ᲇᲀᛴᛸ(r7);
            } else if (r7 != null) {
                ᛲᲁᲇᛱ r11 = wardDatabase.ᛶᛴᛵᲁ;
                if (r11 == null) {
                    r11 = null;
                }
                r3 = r11.ᛴᛱᛲᛵ.ᲇᲀᛴᛸ(r7);
            } else if (z2) {
                r3 = wardDatabase.ᲈᛵᲇᛶ;
                if (r3 == null) {
                    r3 = null;
                }
            } else {
                ᛲᲁᲇᛱ r13 = wardDatabase.ᛶᛴᛵᲁ;
                if (r13 == null) {
                    r13 = null;
                }
                r3 = r13.ᛴᛱᛲᛵ;
            }
            if (r3 != r8) {
                wardDatabase2 = wardDatabase;
                z3 = z2;
                obj = r3;
                z4 = z;
                r12 = r17;
            }
        }
        ᛴᛴᛶᛳ r14 = new ᛴᛴᛶᛳ(wardDatabase2, null, r12, z4, z3);
        r6.ᛸᛳᛱᛷ = null;
        r6.ᲀᛵᛵᲁ = null;
        r6.ᲁᛱᲇᛳ = 3;
        Object obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ((ᲁᲇᛷᛱ) obj, r14, r6);
        return obj3 == r8 ? r8 : obj3;
    }

    public static final Paint ᲁᲈᛳᛸ(ᛲᛸᛱᲇ r2) {
        if (r2 == null) {
            ᲀᲀᲀᛴ.ᛶᛴᛵᲁ("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(r2.getClass()).ᲈᛵᲇᛶ());
        }
        return (Paint) r2.ᲇᛲᛲᛳ;
    }

    public static void ᲁᲈᲁᛶ(ᛱᛳᲁᲇ r12, ᛷᛱᛸᲁ r13, ᛷᛶᲈᛲ r14) {
        r14.ᛲᛴᲁᛷ = -1;
        ᲀᲁᛷᲁ r1 = r14.ᛶᛲᲈᲈ;
        int[] iArr = r14.ᛳᛶᲇᛵ;
        ᲀᲁᛷᲁ r3 = r14.ᛵᛱᛲᛴ;
        ᲀᲁᛷᲁ r4 = r14.ᲁᛱᲀᲈ;
        ᲀᲁᛷᲁ r5 = r14.ᛷᲀᛴᛱ;
        ᲀᲁᛷᲁ r6 = r14.ᛵᛸᛵᛴ;
        r14.ᲇᲈᛱᛵ = -1;
        int[] iArr2 = r12.ᛳᛶᲇᛵ;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = r6.ᛲᛲᛸᲈ;
            int i2 = r12.ᛲᛴᲁᛷ() - r5.ᛲᛲᛸᲈ;
            r6.ᛸᛳᛱᛷ = r13.ᛷᲈᛸᲀ(r6);
            r5.ᛸᛳᛱᛷ = r13.ᛷᲈᛸᲀ(r5);
            r13.ᛸᛲᛵᲁ(r6.ᛸᛳᛱᛷ, i);
            r13.ᛸᛲᛵᲁ(r5.ᛸᛳᛱᛷ, i2);
            r14.ᛲᛴᲁᛷ = 2;
            r14.ᲇᛳᛸᛱ = i;
            int i3 = i2 - i;
            r14.ᛶᛷᛷᛶ = i3;
            int i4 = r14.ᲀᛷᛲᲈ;
            if (i3 < i4) {
                r14.ᛶᛷᛷᛶ = i4;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i5 = r4.ᛲᛲᛸᲈ;
        int i6 = r12.ᛸᛳᛱᛷ() - r3.ᛲᛲᛸᲈ;
        r4.ᛸᛳᛱᛷ = r13.ᛷᲈᛸᲀ(r4);
        r3.ᛸᛳᛱᛷ = r13.ᛷᲈᛸᲀ(r3);
        r13.ᛸᛲᛵᲁ(r4.ᛸᛳᛱᛷ, i5);
        r13.ᛸᛲᛵᲁ(r3.ᛸᛳᛱᛷ, i6);
        if (r14.ᛲᲁᛷᛶ > 0 || r14.ᲇᛴᲈᲈ == 8) {
            ᛸᲈᛴᲁ r2 = r13.ᛷᲈᛸᲀ(r1);
            r1.ᛸᛳᛱᛷ = r2;
            r13.ᛸᛲᛵᲁ(r2, r14.ᛲᲁᛷᛶ + i5);
        }
        r14.ᲇᲈᛱᛵ = 2;
        r14.ᛷᲇᛲᛷ = i5;
        int i7 = i6 - i5;
        r14.ᲀᛱᛶ = i7;
        int i8 = r14.ᛸᲁᲈᲀ;
        if (i7 < i8) {
            r14.ᲀᛱᛶ = i8;
        }
    }

    public static String ᲇᛲᛲᛳ(ᲈᲇᛱᲈ r19, ᲈᲇᛱᲈ[] r20, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = r19.ᲈᛵᲇᛶ();
        int i6 = 0;
        while (i6 < i5) {
            int i7 = (i6 + i5) / 2;
            while (i7 > -1 && r19.ᲇᛸᛵᛶ(i7) != 10) {
                i7--;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i2 = i8 + i9;
                if (r19.ᲇᛸᛵᛶ(i2) == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i2 - i8;
            int i11 = i;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = r20[i11].ᲇᛸᛵᛶ(i12);
                    byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                    int i14 = b & 255;
                    z = z2;
                    i3 = i14;
                }
                byte b2 = r19.ᲇᛸᛵᛶ(i8 + i13);
                byte[] bArr2 = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (r20[i11].ᲈᛵᲇᛶ() != i12) {
                    z2 = z;
                } else {
                    if (i11 == r20.length - 1) {
                        break;
                    }
                    i11++;
                    i12 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i15 = i10 - i13;
                    int i16 = r20[i11].ᲈᛵᲇᛶ() - i12;
                    int length = r20.length;
                    for (int i17 = i11 + 1; i17 < length; i17++) {
                        i16 += r20[i17].ᲈᛵᲇᛶ();
                    }
                    if (i16 >= i15) {
                        if (i16 <= i15) {
                            return r19.ᛸᛳᛱᛷ(i8, i10 + i8).ᲁᲈᲁᛶ(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                        }
                    }
                }
                i6 = i2 + 1;
            }
            i5 = i7;
        }
        return null;
    }

    public static final void ᲇᛸᛵᛶ(Map map, LinkedHashMap linkedHashMap, ᛱᲀᲀᲇ r12, ᛶᲀᛳᛲ r13, boolean z, LinearLayout linearLayout, TextView textView, Context context, int i, ᛶᲀᛳᛲ r19) {
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ᛶᲁᛵᛱ r7 = (ᛶᲁᛵᛱ) entry.getKey();
            Object value = entry.getValue();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392380166967296L);
            TextView textView2 = (TextView) value;
            boolean z2 = r7 == r13.ᛴᛱᛲᛵ;
            textView2.setSelected(z2);
            textView2.setBackgroundResource(z2 ? 1711800585 : 1711800446);
            textView2.setTextColor(z2 ? context.getColor(1711669547) : i);
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            ᲀᛸᲀᛶ r1 = (ᲀᛸᲀᛶ) entry2.getKey();
            TextView textView3 = (TextView) entry2.getValue();
            boolean z3 = r1 == r19.ᛴᛱᛲᛵ;
            textView3.setSelected(z3);
            textView3.setBackgroundResource(z3 ? 1711800585 : 1711800446);
            textView3.setTextColor(z3 ? context.getColor(1711669547) : i);
        }
        HorizontalScrollView horizontalScrollView = r12.ᲁᲈᛳᛸ;
        Object obj = r13.ᛴᛱᛲᛵ;
        ᛶᲁᛵᛱ r14 = ᛶᲁᛵᛱ.ᲀᛵᛵᲁ;
        horizontalScrollView.setVisibility((obj != r14 || z) ? 8 : 0);
        linearLayout.removeAllViews();
        textView.setText(r13.ᛴᛱᛲᛵ == r14 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392448886444032L) + ((ᛶᲁᛵᛱ) r13.ᛴᛱᛲᛵ).ᛲᛲᛸᲈ.ᛸᛲᛵᲁ : ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392509015986176L)), ((ᛶᲁᛵᛱ) r13.ᛴᛱᛲᛵ).ᛴᛱᛲᛵ, -392530490822656L));
    }

    public static float ᲇᲀᛴᛸ() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static final ᛳᛸᛶᛶ ᲇᲈᛱᛵ(ᛳᛸᛶᛶ r24, ᛳᛸᛶᛶ r25) {
        if (r24 == null) {
            return r25;
        }
        if (r25 == null) {
            return r24;
        }
        ᛳᛳᛶᛸ r1 = r25.ᛶᛴᛵᲁ;
        return ᲀᲇᛳᲀ.ᛶᛴᛵᲁ(r24, r1.ᛸᛲᛵᲁ(), r1.ᛸᛳᛱᛷ(), r1.ᲀᛵᛵᲁ(), r25.ᲈᛵᲇᛶ, r25.ᲇᛲᛲᛳ, r25.ᛸᛲᛵᲁ, r25.ᲇᛸᛵᛶ, r25.ᛴᛱᛲᛵ, r25.ᛲᛲᛸᲈ, r25.ᲁᲈᲁᛶ, r25.ᛸᛳᛱᛷ, r25.ᲀᛵᛵᲁ, r25.ᛷᲈᛸᲀ, r25.ᲁᲈᛳᛸ, r25.ᛶᛲᲁᲀ, r25.ᲁᛱᲇᛳ, r25.ᛲᛴᲁᛷ);
    }

    public static final void ᲇᲈᛷᲈ(ᛸᛳᛶᛶ r3, int i, Object obj) {
        r3.ᛸᛳᛱᛷ[(r3.ᲀᛵᛵᲁ - r3.ᲇᛸᛵᛶ[r3.ᛴᛱᛲᛵ - 1].ᲈᛵᲇᛶ) + i] = obj;
    }

    public static final void ᲈᛴᛱᲇ(Spannable spannable, long j, ᛵᲇᛳᲀ r9, int i, int i2) {
        long j2 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(j);
        if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(ᛶᛵᲈ.ᲇᛵᲀᛷ(r9.ᛷᲀᛴᛱ(j)), false), i, i2, 33);
        } else if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j)), i, i2, 33);
        }
    }

    public static final void ᲈᛵᲇᛶ(Context context, LinearLayout linearLayout, String str, int i, ᛷᛲᲁᛶ r5) {
        Button button = new Button(context);
        button.setText(str);
        button.setAllCaps(false);
        button.setBackgroundResource(i);
        button.setTextColor(context.getColor(1711669401));
        button.setIncludeFontPadding(false);
        button.setMinWidth(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(48));
        button.setMinimumWidth(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(48));
        button.setPadding(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(10), 0, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(10), 0);
        button.setTextSize(13.0f);
        button.setStateListAnimator(null);
        button.setOnClickListener(new ᛴᛳᛱᛳ(r5, (byte) 2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(44));
        layoutParams.setMarginStart(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8));
        linearLayout.addView(button, layoutParams);
    }

    public static final List ᲈᛶᛱᛳ(ᛷᛱᲁᛵ r10) {
        int i = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r10, Name.MARK);
        int i2 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r10, "seq");
        int i3 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r10, "from");
        int i4 = ᛴᛸᛳᛶ.ᛸᛳᛱᛷ(r10, "to");
        ᛸᛴᛵᲈ r4 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        while (r10.ᛴᛱᛲᛵ()) {
            r4.add(new ᲀᛳᛶᛲ((int) r10.getLong(i), (int) r10.getLong(i2), r10.ᛸᛲᛵᲁ(i3), r10.ᛸᛲᛵᲁ(i4)));
        }
        return ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r4));
    }
}
