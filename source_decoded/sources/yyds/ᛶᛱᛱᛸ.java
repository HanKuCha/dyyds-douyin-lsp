package yyds;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.SQLException;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛱᛱᛸ {
    public static final ᛲᛲᛷ[] ᛶᛴᛵᲁ = new ᛲᛲᛷ[0];
    public static final ᛷᛲᛴᲇ ᲈᛵᲇᛶ = new ᛷᛲᛴᲇ(1.0f, 1.0f);
    public static final long[] ᲇᛲᛲᛳ = new long[0];

    public static String ᛲᛴᲁᛷ(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final long ᛴᛱᛲᛵ(int i, long j) {
        int i2 = ᛴᲁᲇ.ᲇᛲᛲᛳ;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : ᲇᛲᛲᛳ(i4, i);
    }

    public static List ᛵᛷᛶ(ᛱᛵᲇᛱ r24, int i, ᛱᛵᲇᛱ r26, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int i2 = r24.ᲈᛶᛱᛳ(i);
        int i3 = i + i2;
        int i4 = r24.ᛴᛱᛲᛵ(r24.ᲈᛵᲇᛶ, r24.ᛵᛷᛶ(i));
        int i5 = r24.ᛴᛱᛲᛵ(r24.ᲈᛵᲇᛶ, r24.ᛵᛷᛶ(i3));
        int i6 = i5 - i4;
        boolean z5 = i >= 0 && (r24.ᲈᛵᲇᛶ[(r24.ᛵᛷᛶ(i) * 5) + 1] & 201326592) != 0;
        r26.ᛸᛴᲈᛳ(i2);
        r26.ᲈᛴᛱᲇ(i6, r26.ᲈᛶᛱᛳ);
        if (r24.ᛲᛲᛸᲈ < i3) {
            r24.ᛲᲀᛳᛶ(i3);
        }
        if (r24.ᛷᲈᛸᲀ < i5) {
            r24.ᲁᛵᛵᛶ(i5, i3);
        }
        int[] iArr = r26.ᲈᛵᲇᛶ;
        int i7 = r26.ᲈᛶᛱᛳ;
        int i8 = i7 * 5;
        ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i8, i * 5, i3 * 5, r24.ᲈᛵᲇᛶ, iArr);
        Object[] objArr = r26.ᲇᛲᛲᛳ;
        int i9 = r26.ᛸᛳᛱᛷ;
        System.arraycopy(r24.ᲇᛲᛲᛳ, i4, objArr, i9, i6);
        int i10 = r26.ᛸᛴᲈᛳ;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i;
        int i12 = i7 + i2;
        int i13 = i9 - r26.ᛴᛱᛲᛵ(iArr, i7);
        int i14 = r26.ᛶᛲᲁᲀ;
        int i15 = r26.ᲁᲈᛳᛸ;
        int length = objArr.length;
        boolean z6 = z5;
        int i16 = i14;
        int i17 = i7;
        while (i17 < i12) {
            if (i17 != i7) {
                int i18 = (i17 * 5) + 2;
                iArr[i18] = iArr[i18] + i11;
            }
            int[] iArr2 = iArr;
            int i19 = i7;
            iArr2[(i17 * 5) + 4] = ᛱᛵᲇᛱ.ᲁᲈᲁᛶ(r26.ᛴᛱᛲᛵ(iArr, i17) + i13, i16 < i17 ? 0 : r26.ᛷᲈᛸᲀ, i15, length);
            if (i17 == i16) {
                i16++;
            }
            i17++;
            i7 = i19;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        r26.ᛶᛲᲁᲀ = i16;
        int i20 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(r24.ᛸᛲᛵᲁ, i, r24.ᛲᛴᲁᛷ());
        int i21 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(r24.ᛸᛲᛵᲁ, i3, r24.ᛲᛴᲁᛷ());
        if (i20 < i21) {
            ArrayList arrayList = r24.ᛸᛲᛵᲁ;
            ArrayList arrayList2 = new ArrayList(i21 - i20);
            for (int i22 = i20; i22 < i21; i22++) {
                ᛷᛳᲁᛵ r12 = (ᛷᛳᲁᛵ) arrayList.get(i22);
                r12.ᛶᛴᛵᲁ += i11;
                arrayList2.add(r12);
            }
            r26.ᛸᛲᛵᲁ.addAll(ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(r26.ᛸᛲᛵᲁ, r26.ᲈᛶᛱᛳ, r26.ᛲᛴᲁᛷ()), arrayList2);
            arrayList.subList(i20, i21).clear();
            list = arrayList2;
        } else {
            list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        if (!list.isEmpty()) {
            HashMap map = r24.ᲇᛸᛵᛶ;
            HashMap map2 = r26.ᲇᛸᛵᛶ;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i23 = 0; i23 < size; i23++) {
                }
            }
        }
        int i24 = r26.ᛸᛴᲈᛳ;
        r26.ᲁᛳᛵᲀ(i10);
        int i25 = r24.ᛱᛸᛷᛸ(r24.ᲈᛵᲇᛶ, i);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = i25 >= 0;
            if (z7) {
                r24.ᛶᛵ();
                r24.ᛶᛴᛵᲁ(i25 - r24.ᲈᛶᛱᛳ);
                r24.ᛶᛵ();
            }
            r24.ᛶᛴᛵᲁ(i - r24.ᲈᛶᛱᛳ);
            boolean z8 = r24.ᛶᲈᛸ();
            if (z7) {
                r24.ᛶᛲᲈᲈ();
                r24.ᛸᛳᛱᛷ();
                r24.ᛶᛲᲈᲈ();
                r24.ᛸᛳᛱᛷ();
            }
            z4 = z8;
        } else {
            boolean z9 = r24.ᛵᛸᛵᛴ(i, i2);
            r24.ᲁᛱᲀᲈ(i4, i6, i - 1);
            z4 = z9;
        }
        if (z4) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Unexpectedly removed anchors");
        }
        int i26 = r26.ᛲᛴᲁᛷ;
        int i27 = iArr3[i8 + 1];
        r26.ᛲᛴᲁᛷ = i26 + ((1073741824 & i27) != 0 ? 1 : i27 & 67108863);
        if (z2) {
            r26.ᲈᛶᛱᛳ = i12;
            r26.ᛸᛳᛱᛷ = i9 + i6;
        }
        if (z6) {
            r26.ᛸᛲᲁᲀ(i10);
        }
        return list;
    }

    public static final void ᛵᲇᛴᲇ(int i, String str) {
        throw new SQLException(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Error code: ").concat(", message: ".concat(str)));
    }

    public static Intent ᛶᛲᲁᲀ(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String str = ᛲᛴᲁᛷ(appCompatActivity, appCompatActivity.getComponentName());
            if (str == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, str);
            try {
                return ᛲᛴᲁᛷ(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + str + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x0182  */
    public static final void ᛶᛴᛵᲁ(final String str, final long j, final long j2, final long j3, final long j4, final long j5, final boolean z, final ᛸᛵᛳᛳ r38, final ᛱᛳᛵᛴ r39, final ᛷᛲᲁᛶ r40, final ᛶᲁᛵᛸ r41, ᲁᛷᛷᛴ r42, ᛶᲁᲀᲁ r43, final int i) {
        ᲁᛷᛷᛴ r1;
        ᛶᲁᲀᲁ r6;
        int dimensionPixelSize;
        int identifier;
        RoundedCorner roundedCorner;
        float f;
        boolean z2;
        ᛶᲁᲀᲁ r7;
        ᛶᲁᲀᲁ r8 = r43;
        r8.ᲇᛳᛸᛱ(-846508996);
        int i2 = i | (r8.ᛴᛱᛲᛵ(str) ? 4 : 2) | (r8.ᲇᛸᛵᛶ(j) ? 32 : 16) | (r8.ᛴᛱᛲᛵ(null) ? 256 : 128) | (r8.ᲇᛸᛵᛶ(j2) ? 2048 : 1024) | (r8.ᲇᛸᛵᛶ(j3) ? 16384 : 8192) | (r8.ᲇᛸᛵᛶ(j4) ? 131072 : 65536) | (r8.ᲇᛸᛵᛶ(j5) ? 1048576 : 524288) | (r8.ᛲᛲᛸᲈ(z) ? 8388608 : 4194304) | (r8.ᲁᲈᲁᛶ(r38) ? 67108864 : 33554432);
        if (r8.ᛶᛵ(i2 & 1, ((306783379 & i2) == 306783378 && (((3078 | (r8.ᛴᛱᛲᛵ(r41) ? ' ' : (char) 16)) | (r8.ᛴᛱᛲᛵ(null) ? (char) 256 : (char) 128)) & 1171) == 1170) ? false : true)) {
            ᲈᲈᲀ r12 = ᛶᛲᲈᲇ.ᲁᲈᲁᛶ;
            ᛵᲇᛳᲀ r14 = (ᛵᲇᛳᲀ) r8.ᲀᛵᛵᲁ(r12);
            float f2 = ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(((ᲁᛵᛷᛲ) ((ᛱᲀᛴᛵ) r8.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛵᲇᛴᲇ))).ᛶᛴᛵᲁ());
            final boolean z3 = ᛶᛶᛴᛸ.ᛶᛴᛵᲁ(r8);
            boolean z4 = r8.ᛲᛲᛸᲈ(z3);
            Object obj = r8.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r11 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z4 || obj == r11) {
                obj = z3 ? ᛶᲀᲇᛶ.ᛶᛲᲁᲀ : ᛶᲀᲇᛶ.ᲇᲈᛱᛵ;
                r8.ᲇᛴᲈᲈ(obj);
            }
            ᛳᛸᛷᛴ r9 = (ᛳᛸᛷᛴ) obj;
            Context context = (Context) r8.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲈᛵᲇᛶ);
            float f3 = ((ᛵᲇᛳᲀ) r8.ᲀᛵᛵᲁ(r12)).ᲈᛵᲇᛶ();
            WindowInsets rootWindowInsets = ((View) r8.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᲇᛸᛵᛶ)).getRootWindowInsets();
            boolean z5 = r8.ᛴᛱᛲᛵ(context) | r8.ᛴᛱᛲᛵ(rootWindowInsets);
            Object objValueOf = r8.ᛶᛲᲈᲈ();
            if (z5 || objValueOf == r11) {
                if (Build.VERSION.SDK_INT < 31) {
                    int identifier2 = context.getResources().getIdentifier("rounded_corner_radius_bottom", "dimen", "android");
                    if (identifier2 > 0) {
                        dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier2);
                    } else {
                        dimensionPixelSize = 0;
                    }
                } else if (rootWindowInsets == null || (roundedCorner = rootWindowInsets.getRoundedCorner(3)) == null) {
                    identifier = context.getResources().getIdentifier("rounded_corner_radius_bottom", "dimen", "android");
                    if (identifier > 0) {
                        dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                    } else {
                        dimensionPixelSize = 0;
                    }
                } else {
                    int radius = roundedCorner.getRadius();
                    Integer numValueOf = radius > 0 ? Integer.valueOf(radius) : null;
                    if (numValueOf != null) {
                        dimensionPixelSize = numValueOf.intValue();
                    } else {
                        identifier = context.getResources().getIdentifier("rounded_corner_radius_bottom", "dimen", "android");
                        if (identifier > 0) {
                            dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                        } else {
                            dimensionPixelSize = 0;
                        }
                    }
                }
                objValueOf = Integer.valueOf(dimensionPixelSize);
                r8.ᲇᛴᲈᲈ(objValueOf);
            }
            float fIntValue = ((Number) objValueOf).intValue() / f3;
            boolean z6 = r8.ᲇᛲᛲᛳ(fIntValue) | r8.ᲇᛲᛲᛳ(ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(j4)) | r8.ᛲᛲᛸᲈ(z3);
            Object obj2 = r8.ᛶᛲᲈᲈ();
            Object obj3 = obj2;
            if (z6 || obj2 == r11) {
                ᛴᛶᛵᛲ r3 = new ᛴᛶᛵᛲ(fIntValue - (z3 ? 0.0f : ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(j4)));
                ᛴᛶᛵᛲ r0 = new ᛴᛶᛵᛲ(32.0f);
                int iCompareTo = r3.compareTo(r0);
                ᛴᛶᛵᛲ r4 = r3;
                if (iCompareTo < 0) {
                    r4 = r0;
                }
                r8.ᲇᛴᲈᲈ(r4);
                obj3 = r4;
            }
            float f4 = ((ᛴᛶᛵᛲ) obj3).ᛴᛱᛲᛵ;
            boolean z7 = r8.ᲇᛲᛲᛳ(f4);
            Object obj4 = r8.ᛶᛲᲈᲈ();
            if (z7 || obj4 == r11) {
                ᲇᛲᲇᛵ r5 = ᲇᲁᛲᲁ.ᛶᛴᛵᲁ;
                ᛷᛲᛲ r10 = new ᛷᛲᛲ(f4);
                obj4 = new ᲇᛲᲇᛵ(r10, r10, r10, r10);
                r8.ᲇᛴᲈᲈ(obj4);
            }
            ᲇᛲᲇᛵ r13 = (ᲇᛲᲇᛵ) obj4;
            ᛶᛴᛶᛵ r15 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r40, r8);
            r8.ᛷᲀᛸᛶ(1699749305);
            WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
            float f5 = ᛳᲁᛲᲁ.ᛲᛲᛸᲈ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r8).ᛴᛱᛲᛵ, r8).ᲈᛵᲇᛶ();
            float f6 = ᛳᲁᛲᲁ.ᛲᛲᛸᲈ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r8).ᛶᛴᛵᲁ, r8).ᲈᛵᲇᛶ();
            float f7 = ᛳᲁᛲᲁ.ᛲᛲᛸᲈ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r8).ᲈᛵᲇᛶ, r8).ᲈᛵᲇᛶ();
            ᛴᛶᛵᛲ r16 = new ᛴᛶᛵᛲ(f5);
            ᛴᛶᛵᛲ r17 = new ᛴᛶᛵᛲ(f6);
            ᛴᛶᛵᛲ r18 = new ᛴᛶᛵᛲ(f7);
            if (r17.compareTo(r18) < 0) {
                r17 = r18;
            }
            if (r16.compareTo(r17) < 0) {
                r16 = r17;
            }
            r8.ᲇᲈᛱᛵ(false);
            if (z3) {
                r8.ᛷᲀᛸᛶ(1700297106);
                r8.ᲇᲈᛱᛵ(false);
                f = 0.0f;
            } else {
                r8.ᛷᲀᛸᛶ(1700327455);
                f = ᛳᲁᛲᲁ.ᛲᛲᛸᲈ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r8).ᲇᛸᛵᛶ, r8).ᛶᛴᛵᲁ() + ᛳᲁᛲᲁ.ᛲᛲᛸᲈ(ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r8).ᛶᛴᛵᲁ, r8).ᛶᛴᛵᲁ();
                r8.ᲇᲈᛱᛵ(false);
            }
            boolean z8 = r8.ᛴᛱᛲᛵ(r14) | r8.ᲇᛲᛲᛳ(f) | r8.ᲇᛲᛲᛳ(ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(j4)) | r8.ᛲᛲᛸᲈ(z3);
            Object objValueOf2 = r8.ᛶᛲᲈᲈ();
            if (z8 || objValueOf2 == r11) {
                objValueOf2 = Float.valueOf(z3 ? 0.0f : r14.ᲁᛵᲀᛵ(ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(j4) + f));
                r8.ᲇᛴᲈᲈ(objValueOf2);
            }
            final float fFloatValue = ((Number) objValueOf2).floatValue();
            ᛶᲁᛵᛸ r19 = ᛷᛴᛱᲀ.ᛷᲀᛴᛱ(r41).ᲇᛲᛲᛳ(new ᲁᛲᲇᲈ(Float.NaN, z3 ? f2 * 0.6666667f : Float.NaN, 5));
            Object obj5 = r8.ᛶᛲᲈᲈ();
            if (obj5 == r11) {
                obj5 = new ᛸᛲᲁᲀ((Object) r39, (byte) 12);
                r8.ᲇᛴᲈᲈ(obj5);
            }
            ᛶᲁᛵᛸ r20 = ᲀᛷᛷᛱ.ᛱᛸᛷᛸ(r19, (ᲀᛸᲁᛱ) obj5);
            boolean z9 = r8.ᛲᛲᛸᲈ(z3) | ((i2 & 234881024) == 67108864 || r8.ᲁᲈᲁᛶ(r38)) | r8.ᲇᛲᛲᛳ(fFloatValue);
            Object obj6 = r8.ᛶᛲᲈᲈ();
            if (z9 || obj6 == r11) {
                obj6 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛶᲁᛴᛷ
                    @Override // yyds.ᲀᛸᲁᛱ
                    public final Object ᲁᲈᲁᛶ(Object obj7) {
                        ᛱᲇᛶᛲ r21 = (ᛱᲇᛶᛲ) obj7;
                        boolean z10 = z3;
                        ᛸᛵᛳᛳ r2 = r38;
                        if (z10) {
                            float fFloatValue2 = 1.0f - (((Number) r2.ᲇᛲᛲᛳ()).floatValue() * 0.2f);
                            r21.ᲇᛸᛵᛶ(fFloatValue2);
                            r21.ᛴᛱᛲᛵ(fFloatValue2);
                        } else {
                            ᛱᛳᛵᛴ r22 = r39;
                            r21.ᛸᛳᛱᛷ(((Number) r2.ᲇᛲᛲᛳ()).floatValue() * (r22.ᛲᛲᛸᲈ() > 0 ? r22.ᛲᛲᛸᲈ() + fFloatValue : 500.0f));
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r8.ᲇᛴᲈᲈ(obj6);
            }
            ᛶᲁᛵᛸ r2 = ᛶᛵᲈ.ᲇᲈᛱᛵ(r20, (ᲀᛸᲁᛱ) obj6);
            Object obj7 = r8.ᛶᛲᲈᲈ();
            if (obj7 == r11) {
                obj7 = ᲁᛷᲇ.ᲇᛸᛵᛶ;
                r8.ᲇᛴᲈᲈ(obj7);
            }
            ᛶᲁᛵᛸ r21 = ᛱᛵᲀᛸ.ᲈᛴᛱᲇ(ᲀᛷᛷᛱ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛱᛷ(ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r2, (PointerInputEventHandler) obj7), r13), j3), ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(j5), ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(j5));
            ᛶᲁᛵᛸ r22 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
            if (z) {
                r22 = ᲈᛳᛷᛷ.ᲁᛱᲀᲈ(ᲈᛳᛷᛷ.ᲁᛱᲀᲈ(ᲈᛳᛷᛷ.ᲁᛱᲀᲈ(r22, ᲈᛳᛷᛷ.ᛴᛱᛲᛵ), ᲈᛳᛷᛷ.ᛲᛲᛸᲈ), ᲈᛳᛷᛷ.ᲁᲈᲁᛶ);
            }
            ᛶᲁᛵᛸ r23 = r22.ᲇᛲᛲᛳ(ᛷᛴᛱᲀ.ᲇᛸᛵᛶ);
            boolean z10 = r8.ᛴᛱᛲᛵ(r15);
            Object obj8 = r8.ᛶᛲᲈᲈ();
            if (z10 || obj8 == r11) {
                obj8 = new ᛷᛷᛲᛱ(r15);
                r8.ᲇᛴᲈᲈ(obj8);
            }
            ᛶᲁᛵᛸ r24 = ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r23, (PointerInputEventHandler) obj8);
            boolean z11 = r8.ᛴᛱᛲᛵ(r15);
            Object obj9 = r8.ᛶᛲᲈᲈ();
            if (z11 || obj9 == r11) {
                obj9 = new ᛶᛵᲀᛳ(r15, (byte) 1);
                r8.ᲇᛴᲈᲈ(obj9);
            }
            AtomicInteger atomicInteger = ᛲᲇᲈᛷ.ᛶᛴᛵᲁ;
            ᛶᲁᛵᛸ r25 = ᛱᛵᲀᛸ.ᛶᛱᛳᛸ(ᛱᛵᲀᛸ.ᲈᛴᛱᲇ(r24.ᲇᛲᛲᛳ(new ᛷᛳᲈᲇ((ᲀᛸᲁᛱ) obj9)), ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(j4), 0.0f), r16.ᛴᛱᛲᛵ, ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(j4), 5);
            ᲁᛱᲈᛷ r26 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, false);
            int iHashCode = Long.hashCode(r8.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r110 = r8.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r27 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r8, r25);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r111 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r8.ᛷᲇᛲᛷ();
            if (r8.ᛸᛲᲁᲀ) {
                r8.ᛷᲈᛸᲀ(r111);
            } else {
                r8.ᛳᛵᲀᛶ();
            }
            ᛷᛴᛸᛳ r112 = ᛲᛵᛶᲇ.ᲇᛸᛵᛶ;
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r26, r112, r8);
            ᛷᛴᛸᛳ r28 = ᛲᛵᛶᲇ.ᛸᛲᛵᲁ;
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r110, r28, r8);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            ᛷᛴᛸᛳ r113 = ᛲᛵᛶᲇ.ᛴᛱᛲᛵ;
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(numValueOf2, r113, r8);
            ᲀᛷᛱᲁ r29 = ᛲᛵᛶᲇ.ᛲᛲᛸᲈ;
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r8, r29);
            ᛷᛴᛸᛳ r114 = ᛲᛵᛶᲇ.ᲇᛲᛲᛳ;
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r27, r114, r8);
            ᛴᛶᛲᲀ r30 = ᛴᛶᛲᲀ.ᲁᲈᲁᛶ;
            ᛶᲁᛵᛸ r31 = r21.ᲇᛲᛲᛳ(new ᛱᛳᲀ(r9));
            ᛵᛲᛷ r32 = ᛱᲁᛵᛷ.ᛶᛴᛵᲁ(ᛳᛲᛵᲁ.ᲈᛵᲇᛶ, r8, 0);
            int iHashCode2 = Long.hashCode(r8.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r115 = r8.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r33 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r8, r31);
            r8.ᛷᲇᛲᛷ();
            if (r8.ᛸᛲᲁᲀ) {
                r8.ᛷᲈᛸᲀ(r111);
            } else {
                r8.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r32, r112, r8);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r115, r28, r8);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode2), r113, r8);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r8, r29);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r33, r114, r8);
            if (str == null) {
                r8.ᛷᲀᛸᛶ(-263660061);
                z2 = false;
                r8.ᲇᲈᛱᛵ(false);
                r7 = r8;
            } else {
                r8.ᛷᲀᛸᛶ(-263660060);
                ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(str, ᛱᛵᲀᛸ.ᛶᛱᛳᛸ(ᛷᛴᛱᲀ.ᛸᛲᛵᲁ, 0.0f, 12.0f, 7), j, ((ᛵᛶᲀᛶ) ((ᲈᛴᛸᛱ) r8.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ)).ᲁᛱᲇᛳ.getValue()).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ, ᛷᛲᲀᛸ.ᛸᛳᛱᛷ, 0L, new ᛳᛱᛸᛷ(3), 0L, 0, false, 0, 0, null, r43, ((i2 << 3) & 896) | 1572912, 261032);
                ᛶᲁᲀᲁ r34 = r43;
                z2 = false;
                r34.ᲇᲈᛱᛵ(false);
                r7 = r34;
            }
            r7.ᛷᲀᛸᛶ(-263260874);
            r7.ᲇᲈᛱᛵ(z2);
            ᲁᛷᛷᛴ r35 = r42;
            r35.ᛴᛱᛲᛵ(r7, 6);
            r7.ᲇᲈᛱᛵ(true);
            r7.ᲇᲈᛱᛵ(true);
            r1 = r35;
            r6 = r7;
        } else {
            r1 = r42;
            r8.ᛶᛱᛸᛲ();
            r6 = r8;
        }
        ᛸᛳᲇᲇ r36 = r6.ᛸᛳᛶᲁ();
        if (r36 != null) {
            final ᲁᛷᛷᛴ r116 = r1;
            r36.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(str, j, j2, j3, j4, j5, z, r38, r39, r40, r41, r116, i) { // from class: yyds.ᛶᛴᲁᛶ
                public final /* synthetic */ long ᛲᛲᛸᲈ;
                public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛴᲁᛷ;
                public final /* synthetic */ String ᛴᛱᛲᛵ;
                public final /* synthetic */ ᲁᛷᛷᛴ ᛵᛷᛶ;
                public final /* synthetic */ ᛸᛵᛳᛳ ᛶᛲᲁᲀ;
                public final /* synthetic */ long ᛷᲈᛸᲀ;
                public final /* synthetic */ long ᛸᛳᛱᛷ;
                public final /* synthetic */ long ᲀᛵᛵᲁ;
                public final /* synthetic */ ᛱᛳᛵᛴ ᲁᛱᲇᛳ;
                public final /* synthetic */ boolean ᲁᲈᛳᛸ;
                public final /* synthetic */ long ᲁᲈᲁᛶ;
                public final /* synthetic */ ᛶᲁᛵᛸ ᲇᲈᛱᛵ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int i3 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(939524097);
                    ᛶᛱᛱᛸ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, (ᛶᲁᲀᲁ) obj10, i3);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    public static final void ᛷᲈᛸᲀ(ᛶᲇᛳᲈ r1, String str) {
        ᛷᛱᲁᛵ r2 = r1.ᲈᛵᲇᛶ(str);
        try {
            r2.ᛴᛱᛲᛵ();
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r2, th);
                throw th2;
            }
        }
    }

    public static final boolean ᛸᛲᛵᲁ(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList);
                int i2 = 0;
                while (i2 < i) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    ᛵᛲᛸ r10 = (ᛵᛲᛸ) obj2;
                    ᛵᛲᛸ r6 = (ᛵᛲᛸ) obj;
                    arrayList2.add(new ᛳᛵᛸᛲ((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (r6.ᛲᛲᛸᲈ().ᛶᛴᛵᲁ() >> 32)) - Float.intBitsToFloat((int) (r10.ᛲᛲᛸᲈ().ᛶᛴᛵᲁ() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (r6.ᛲᛲᛸᲈ().ᛶᛴᛵᲁ() & 4294967295L)) - Float.intBitsToFloat((int) (r10.ᛲᛲᛸᲈ().ᛶᛴᛵᲁ() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((ᛳᛵᛸᛲ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list)).ᛶᛴᛵᲁ;
            } else {
                if (list.isEmpty()) {
                    ᛶᛱᛸᛷ.ᲈᛵᲇᛶ("Empty collection can't be reduced.");
                }
                Object obj3 = ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
                int i3 = ᛸᲁᛴᛵ.ᛵᛷᛶ(list);
                if (1 <= i3) {
                    int i4 = 1;
                    while (true) {
                        obj3 = new ᛳᛵᛸᛲ(ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(((ᛳᛵᛸᛲ) obj3).ᛶᛴᛵᲁ, ((ᛳᛵᛸᛲ) list.get(i4)).ᛶᛴᛵᲁ));
                        if (i4 == i3) {
                            break;
                        }
                        i4++;
                    }
                }
                j = ((ᛳᛵᛸᛲ) obj3).ᛶᛴᛵᲁ;
            }
            if (Float.intBitsToFloat((int) (j & 4294967295L)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean ᛸᛳᛱᛷ(long j, long j2) {
        return j == j2;
    }

    public static final ᲈᛲᛵᛷ ᛸᛳᛶᲁ(ᲀᛷᲈᲁ r0) {
        ᲈᛲᛵᛷ r1 = r0.ᲁᛵᲀᛵ;
        if (r1 != null) {
            return r1;
        }
        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("LayoutNode should be attached to an owner");
    }

    public static final long ᛸᛴᲈᛳ(long j) {
        return (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
    }

    public static final boolean ᲀᛵᛵᲁ(long j, long j2) {
        return j == j2;
    }

    public static Intent ᲁᛱᲇᛳ(AppCompatActivity appCompatActivity, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String str = ᛲᛴᲁᛷ(appCompatActivity, componentName);
        if (str == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), str);
        return ᛲᛴᲁᛷ(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static final void ᲁᛵᲀᛵ(ᛴᛲᲈᲇ r9, ᛵᛲᛸ r10) {
        Object obj = r10.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᛲᛸᲈ);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return;
        }
        ᛵᛲᛸ r0 = r10.ᲁᲈᛳᛸ();
        if (r0 != null) {
            Object obj2 = r0.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᲇᛸᛵᛶ);
            if (obj2 == null) {
                obj2 = null;
            }
            if (obj2 != null) {
                Object obj3 = r0.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛴᛱᛲᛵ);
                if ((obj3 != null ? obj3 : null) != null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                }
                if (r10.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                    ArrayList arrayList = new ArrayList();
                    List list = r0.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r0.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
                    int size = list.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        ᛵᛲᛸ r6 = (ᛵᛲᛸ) list.get(i2);
                        if (r6.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛶᲈᛸ)) {
                            arrayList.add(r6);
                            if (r6.ᲇᛲᛲᛳ.ᲁᛵᲀᛵ() < r10.ᲇᛲᛲᛳ.ᲁᛵᲀᛵ()) {
                                i++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean z = ᛸᛲᛵᲁ(arrayList);
                    int i3 = z ? 0 : i;
                    int i4 = z ? i : 0;
                    Object obj4 = r10.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛶᲈᛸ);
                    if (obj4 == null) {
                        obj4 = Boolean.FALSE;
                    }
                    r9.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(((Boolean) obj4).booleanValue(), i3, 1, i4, 1));
                }
            }
        }
    }

    public static ᲁᛵᛵᲇ ᲁᲈᛳᛸ() {
        ᲁᛵᛵᲇ r3;
        ᛸᲀᲈᛷ r0 = ᛳᲈᛸᲀ.ᛶᛴᛵᲁ;
        r0.getClass();
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((ᲁᛷᛱᲀ) r0.ᛸᛳᛱᛷ)) {
            r3 = (ᲁᛵᛵᲇ) r0.ᛲᛲᛸᲈ;
            if (r3 == null || localeList != ((LocaleList) r0.ᲁᲈᲁᛶ)) {
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new ᛸᛸᛵᛴ(localeList.get(i)));
                }
                r3 = new ᲁᛵᛵᲇ(arrayList);
                r0.ᲁᲈᲁᛶ = localeList;
                r0.ᛲᛲᛸᲈ = r3;
            }
        }
        return r3;
    }

    public static boolean ᲁᲈᲁᛶ(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = ᲁᲈᲁᛶ(file2) && z;
        }
        return z;
    }

    public static final long ᲇᛲᛲᛳ(int i, int i2) {
        if (i < 0 || i2 < 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        int i3 = ᛴᲁᲇ.ᲇᛲᛲᛳ;
        return j;
    }

    public static void ᲇᛸᛵᛶ(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ᲇᲈᛱᛵ(ᛷᛵᲇᲈ r1) {
        if (((ᲁᛱᛵᲁ) r1).ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r1, 1).ᛶᛴᛵᛷ();
        }
    }

    public static String ᲈᛴᛱᲇ(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            return "CornerRadius.circular(" + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i)) + ')';
        }
        return "CornerRadius.elliptical(" + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i)) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i2)) + ')';
    }

    public static final void ᲈᛵᲇᛶ(final boolean z, final long j, final long j2, final long j3, final long j4, final long j5, final ᲁᛷᛷᛴ r42, final ᛶᲁᛵᛸ r43, final String str, final boolean z2, final ᛷᛲᲁᛶ r46, final ᛷᛲᲁᛶ r47, final boolean z3, final ᲁᛷᛷᛴ r49, ᛶᲁᲀᲁ r50, final int i, final int i2) {
        int i3;
        int i4;
        final ᲁᛷᛷᛴ r12;
        ᛶᲀᲇᲁ r0;
        ᛸᛳᲇᲇ r1;
        ᛸᛵᛳᛳ r5;
        ᛶᛴᛶᛵ r3;
        boolean z4;
        ᛴᛶᛲᲀ r13;
        final ᛸᛵᛳᛳ r6;
        ᛶᲁᲀᲁ r15 = r50;
        Float fValueOf = Float.valueOf(0.01f);
        Float fValueOf2 = Float.valueOf(0.0f);
        r15.ᲇᛳᛸᛱ(1082831271);
        if ((i & 6) == 0) {
            i3 = (r15.ᛲᛲᛸᲈ(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= r15.ᲇᛸᛵᛶ(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= r15.ᲇᛸᛵᛶ(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= r15.ᲇᛸᛵᛶ(j3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= r15.ᲇᛸᛵᛶ(j4) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= r15.ᲇᛸᛵᛶ(j5) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= r15.ᲁᲈᲁᛶ(r42) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= r15.ᛴᛱᛲᛵ(r43) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= r15.ᛴᛱᛲᛵ(str) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= r15.ᛴᛱᛲᛵ(null) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (r15.ᛲᛲᛸᲈ(z2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= r15.ᲁᲈᲁᛶ(r46) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= r15.ᲁᲈᲁᛶ(r47) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= r15.ᛲᛲᛸᲈ(z3) ? 2048 : 1024;
        }
        int i6 = i4 | 24576;
        if ((196608 & i2) == 0) {
            i6 |= r15.ᲁᲈᲁᛶ(r49) ? 131072 : 65536;
        }
        if (r15.ᛶᛵ(i5 & 1, ((i5 & 306783379) == 306783378 && (74899 & i6) == 74898) ? false : true)) {
            Object obj = r15.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r11 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == r11) {
                obj = new ᛸᛵᛳᛳ(fValueOf2, Float.valueOf(1.0E-4f));
                r15.ᲇᛴᲈᲈ(obj);
            }
            ᛸᛵᛳᛳ r2 = (ᛸᛵᛳᛳ) obj;
            Object obj2 = r15.ᛶᛲᲈᲈ();
            if (obj2 == r11) {
                obj2 = new ᛸᛵᛳᛳ(fValueOf2, fValueOf);
                r15.ᲇᛴᲈᲈ(obj2);
            }
            ᛸᛵᛳᛳ r14 = (ᛸᛵᛳᛳ) obj2;
            int i7 = i6;
            ᛶᛴᛶᛵ r10 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r47, r15);
            Object obj3 = r15.ᛶᛲᲈᲈ();
            if (obj3 == r11) {
                obj3 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                r15.ᲇᛴᲈᲈ(obj3);
            }
            ᛶᛴᛶᛵ r4 = (ᛶᛴᛶᛵ) obj3;
            ᛵᲇᛳᲀ r7 = (ᛵᲇᛳᲀ) r15.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ);
            WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
            ᛱᲇᛸᛶ r8 = ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r15).ᲇᛲᛲᛳ;
            ᲇᛴᛵᛲ r9 = (ᲇᛴᛵᛲ) r15.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛵᛷᛶ);
            boolean z5 = ᛶᛶᛴᛸ.ᛶᛴᛵᲁ(r15);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z6 = r15.ᛲᛲᛸᲈ(z5) | ((i5 & 14) == 4) | ((i7 & 14) == 4) | r15.ᲁᲈᲁᛶ(r14) | r15.ᲁᲈᲁᛶ(r2) | r15.ᛴᛱᛲᛵ(r8) | r15.ᛴᛱᛲᛵ(r7) | r15.ᛴᛱᛲᛵ(r9) | r15.ᛴᛱᛲᛵ(r10);
            Object obj4 = r15.ᛶᛲᲈᲈ();
            if (z6 || obj4 == r11) {
                r5 = r2;
                r3 = r4;
                z4 = z5;
                r13 = r11;
                ᛱᛳᲁᛷ r16 = new ᛱᛳᲁᛷ(z4, z, r3, z2, r5, r8, r7, r9, r14, r10, null);
                r6 = r14;
                r15.ᲇᛴᲈᲈ(r16);
                obj4 = r16;
            } else {
                r5 = r2;
                r6 = r14;
                r3 = r4;
                z4 = z5;
                r13 = r11;
            }
            ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(boolValueOf, (ᛶᲀᲇᲁ) obj4, r15);
            if (z || ((Boolean) r3.getValue()).booleanValue()) {
                Object obj5 = r15.ᛶᛲᲈᲈ();
                if (obj5 == r13) {
                    obj5 = ᛱᛵᲀᛸ.ᛲᛴᲁᛷ(r15);
                    r15.ᲇᛴᲈᲈ(obj5);
                }
                final ᛷᲈᛱᲈ r17 = (ᛷᲈᛱᲈ) obj5;
                Object obj6 = r15.ᛶᛲᲈᲈ();
                if (obj6 == r13) {
                    obj6 = new ᛳᛵᛱᛷ(1.0f);
                    r15.ᲇᛴᲈᲈ(obj6);
                }
                final ᛳᛵᛱᛷ r18 = (ᛳᛵᛱᛷ) obj6;
                Object obj7 = r15.ᛶᛲᲈᲈ();
                if (obj7 == r13) {
                    obj7 = new ᛱᛳᛵᛴ(0);
                    r15.ᲇᛴᲈᲈ(obj7);
                }
                final ᛱᛳᛵᛴ r23 = (ᛱᛳᛵᛴ) obj7;
                Object obj8 = r15.ᛶᛲᲈᲈ();
                if (obj8 == r13) {
                    obj8 = new ᛸᛵᛳᛳ(fValueOf2, fValueOf);
                    r15.ᲇᛴᲈᲈ(obj8);
                }
                final ᛸᛵᛳᛳ r19 = (ᛸᛵᛳᛳ) obj8;
                ᛶᛴᛶᛵ r20 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r46, r15);
                final ᛱᲀᛴᛵ r110 = (ᛱᲀᛴᛵ) r15.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛵᲇᛴᲇ);
                Object obj9 = r15.ᛶᛲᲈᲈ();
                if (obj9 == r13) {
                    obj9 = new ᛷᛶᛴᛶ(r20, (byte) 1);
                    r15.ᲇᛴᲈᲈ(obj9);
                }
                final ᛷᛲᲁᛶ r24 = (ᛷᛲᲁᛶ) obj9;
                Object obj10 = r15.ᛶᛲᲈᲈ();
                if (obj10 == r13) {
                    obj10 = new ᲁᛸᛴᲁ(r19, r18, null);
                    r15.ᲇᛴᲈᲈ(obj10);
                }
                final ᲀᛸᲁᛱ r21 = (ᲀᛸᲁᛱ) obj10;
                final boolean z7 = z4;
                final ᛸᛵᛳᛳ r22 = r5;
                r15 = r50;
                r12 = r42;
                r12.ᲀᛵᛵᲁ(r3.getValue(), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-494316275, new ᛶᲀᲇᲁ() { // from class: yyds.ᛴᛳᛴᲁ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj11, Object obj12) {
                        ᛷᛲᲁᛶ r25;
                        ᛶᲁᲀᲁ r26 = (ᛶᲁᲀᲁ) obj11;
                        int iIntValue = ((Integer) obj12).intValue();
                        boolean z8 = r26.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2);
                        ᛲᛱᛴᲀ r27 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        if (!z8) {
                            r26.ᛶᛱᛸᛲ();
                            return r27;
                        }
                        Object obj13 = r26.ᛶᛲᲈᲈ();
                        ᛴᛶᛲᲀ r28 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                        if (obj13 == r28) {
                            obj13 = new ᛶᲈᛸᛲ();
                            r26.ᲇᛴᲈᲈ(obj13);
                        }
                        ᛶᲈᛸᛲ r29 = (ᛶᲈᛸᛲ) obj13;
                        ᛶᛳᛲᲇ r30 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                        boolean z9 = r26.ᲁᲈᲁᛶ(r30) | r26.ᲁᲈᲁᛶ(r30);
                        Object obj14 = r26.ᛶᛲᲈᲈ();
                        if (z9 || obj14 == r28) {
                            obj14 = new ᛲᲀᲇᛱ(r29, (byte) 1);
                            r26.ᲇᛴᲈᲈ(obj14);
                        }
                        ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj14, r26);
                        ᛷᲈᛱᲈ r31 = r17;
                        boolean z10 = r26.ᲁᲈᲁᛶ(r31);
                        ᲀᛸᲁᛱ r32 = r21;
                        boolean z11 = z10 | r26.ᲁᲈᲁᛶ(r32);
                        Object obj15 = r26.ᛶᛲᲈᲈ();
                        if (z11 || obj15 == r28) {
                            obj15 = new ᲀᛶᛱᲀ(r31, r32, (byte) 4);
                            r26.ᲇᛴᲈᲈ(obj15);
                        }
                        ᛷᛲᲁᛶ r33 = (ᛷᛲᲁᛶ) obj15;
                        Object obj16 = r26.ᛶᛲᲈᲈ();
                        ᛷᛲᲁᛶ r111 = r24;
                        if (obj16 == r28) {
                            obj16 = new ᛴᲇᛴᛲ(r111, (byte) 0);
                            r26.ᲇᛴᲈᲈ(obj16);
                        }
                        ᛷᛴᛱᲀ.ᛸᛲᛵᲁ(r29, z, r33, (ᛷᛲᲁᛶ) obj16, r26, 3072);
                        boolean z12 = r26.ᛴᛱᛲᛵ(r29);
                        ᛸᛵᛳᛳ r112 = r19;
                        boolean z13 = z12 | r26.ᲁᲈᲁᛶ(r112);
                        Object obj17 = r26.ᛶᛲᲈᲈ();
                        ᛳᛵᛱᛷ r113 = r18;
                        if (z13 || obj17 == r28) {
                            r25 = r111;
                            ᲇᛱᲈᛵ r114 = new ᲇᛱᲈᛵ((Object) r29, (Object) r112, (Object) r113, (ᛲᛲᛷ) null, (byte) 6);
                            r26.ᲇᛴᲈᲈ(r114);
                            obj17 = r114;
                        } else {
                            r25 = r111;
                        }
                        ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(r27, (ᛶᲀᲇᲁ) obj17, r26);
                        if (z2) {
                            r26.ᛷᲀᛸᛶ(1267938518);
                            long j6 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r26.ᲀᛵᛵᲁ(ᛶᛶᛷᛶ.ᛶᛴᛵᲁ)).ᲇᛳᛸᛱ.getValue()).ᛶᛴᛵᲁ;
                            ᛵᛲᲁᲈ r34 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
                            boolean z14 = r26.ᲇᛸᛵᛶ(j6);
                            ᛸᛵᛳᛳ r115 = r6;
                            boolean z15 = z14 | r26.ᲁᲈᲁᛶ(r115);
                            Object obj18 = r26.ᛶᛲᲈᲈ();
                            if (z15 || obj18 == r28) {
                                obj18 = new ᛱᛸᲀᛱ(j6, r113, r115);
                                r26.ᲇᛴᲈᲈ(obj18);
                            }
                            ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛵᛷᛶ(r34, (ᲀᛸᲁᛱ) obj18), r26, 0);
                            r26.ᲇᲈᛱᛵ(false);
                        } else {
                            r26.ᛷᲀᛸᛶ(1268275829);
                            r26.ᲇᲈᛱᛵ(false);
                        }
                        ᛸᛵᛳᛳ r35 = r22;
                        boolean z16 = r26.ᲁᲈᲁᛶ(r35);
                        boolean z17 = z7;
                        boolean z18 = z16 | r26.ᛲᛲᛸᲈ(z17);
                        ᛱᲀᛴᛵ r36 = r110;
                        boolean z19 = z18 | r26.ᛴᛱᛲᛵ(r36);
                        Object obj19 = r26.ᛶᛲᲈᲈ();
                        if (z19 || obj19 == r28) {
                            obj19 = new ᲀᛴᛵᲇ(r35, z17, r36);
                            r26.ᲇᛴᲈᲈ(obj19);
                        }
                        ᛶᛱᛱᛸ.ᛶᛴᛵᲁ(str, j, j2, j3, j4, j5, z3, r112, r23, r25, ᛶᛵᲈ.ᲇᲈᛱᛵ(r43, (ᲀᛸᲁᛱ) obj19), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1438938535, new ᛵᲇᛶᛴ(r25, r49), r26), r26, 939524096);
                        return r27;
                    }
                }, r15), r15, Integer.valueOf(((i5 >> 12) & 896) | 48));
            } else {
                ᛸᛳᲇᲇ r25 = r15.ᛸᛳᛶᲁ();
                if (r25 == null) {
                    return;
                }
                final byte b = 0;
                r0 = new ᛶᲀᲇᲁ() { // from class: yyds.ᛳᛵᛷᛸ
                    @Override // yyds.ᛶᲀᲇᲁ
                    public final Object ᛴᛱᛲᛵ(Object obj11, Object obj12) {
                        byte b2 = b;
                        ᛲᛱᛴᲀ r26 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        int i8 = i2;
                        int i9 = i;
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ((Integer) obj12).getClass();
                                int i10 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i9 | 1);
                                int i11 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i8);
                                ᛶᛱᛱᛸ.ᲈᛵᲇᛶ(z, j, j2, j3, j4, j5, r42, r43, str, z2, r46, r47, z3, r49, (ᛶᲁᲀᲁ) obj11, i10, i11);
                                break;
                            default:
                                ((Integer) obj12).getClass();
                                int i12 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i9 | 1);
                                int i13 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i8);
                                ᛶᛱᛱᛸ.ᲈᛵᲇᛶ(z, j, j2, j3, j4, j5, r42, r43, str, z2, r46, r47, z3, r49, (ᛶᲁᲀᲁ) obj11, i12, i13);
                                break;
                        }
                        return r26;
                    }
                };
                r1 = r25;
            }
            r1.ᛸᛲᛵᲁ = r0;
        }
        r12 = r42;
        r15.ᛶᛱᛸᛲ();
        ᛸᛳᲇᲇ r26 = r15.ᛸᛳᛶᲁ();
        if (r26 != null) {
            final byte b2 = 1;
            r0 = new ᛶᲀᲇᲁ() { // from class: yyds.ᛳᛵᛷᛸ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj11, Object obj12) {
                    byte b3 = b2;
                    ᛲᛱᛴᲀ r27 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    int i8 = i2;
                    int i9 = i;
                    switch (b3) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            ((Integer) obj12).getClass();
                            int i10 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i9 | 1);
                            int i11 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i8);
                            ᛶᛱᛱᛸ.ᲈᛵᲇᛶ(z, j, j2, j3, j4, j5, r12, r43, str, z2, r46, r47, z3, r49, (ᛶᲁᲀᲁ) obj11, i10, i11);
                            break;
                        default:
                            ((Integer) obj12).getClass();
                            int i12 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i9 | 1);
                            int i13 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i8);
                            ᛶᛱᛱᛸ.ᲈᛵᲇᛶ(z, j, j2, j3, j4, j5, r12, r43, str, z2, r46, r47, z3, r49, (ᛶᲁᲀᲁ) obj11, i12, i13);
                            break;
                    }
                    return r27;
                }
            };
            r1 = r26;
            r1.ᛸᛲᛵᲁ = r0;
        }
    }

    public static final ᛴᲀᛳᲈ ᲈᛶᛱᛳ(ᲁᲀᛵᲀ r10, ᛲᲁᲇᛱ r11, ᛵᛱᲇᛷ r12, Float f) {
        ᛴᛱᛳᛱ.ᲈᛵᲇᛶ.getClass();
        ᛲᛳᲀᛱ r0 = ᛲᛳᲀᛱ.ᛶᛴᛵᲁ;
        ᲇᛱᛳᛶ r1 = new ᲇᛱᛳᛶ((Object) r10, (Object) ᛲᛲᲈᛶ.ᛴᛱᛲᛵ, (byte) 19);
        ᛶᛵᲇᛴ r6 = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(f);
        ᛸᲁᲇᛱ.ᲇᲈᛱᛵ(r12.equals(ᛶᛶᛶᛵ.ᛶᛴᛵᲁ) ? 1 : 4, (ᲁᲇᛷᛱ) r1.ᲁᲈᲁᛶ, r11, new ᛲᛱᲁᲈ(r12, (ᛴᛲᛲᛱ) r1.ᛲᛲᛸᲈ, r6, f, null, (byte) 4));
        return new ᛴᲀᛳᲈ(r6);
    }

    public abstract void ᛲᛲᛸᲈ(IOException iOException);
}
