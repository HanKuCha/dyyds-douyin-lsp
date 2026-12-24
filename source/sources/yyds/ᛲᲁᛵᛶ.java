package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᲁᛵᛶ {
    public static volatile boolean ᛲᛲᛸᲈ;
    public static volatile int ᛴᛱᛲᛵ;
    public static boolean ᛸᛳᛱᛷ;
    public static volatile String ᲇᛸᛵᛶ;
    public static final ᛲᲁᛵᛶ ᛶᛴᛵᲁ = new ᛲᲁᛵᛶ();
    public static final ᛷᛲᛴᛵ ᲈᛵᲇᛶ = new ᛷᛲᛴᛵ((byte) 13);
    public static final ᛷᲀᛲᛶ ᲇᛲᛲᛳ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 10));
    public static final Set ᛸᛲᛵᲁ = Collections.newSetFromMap(new WeakHashMap());
    public static volatile WeakReference ᲁᲈᲁᛶ = new WeakReference(null);
    public static final AtomicBoolean ᲀᛵᛵᲁ = new AtomicBoolean();
    public static final AtomicBoolean ᛷᲈᛸᲀ = new AtomicBoolean();
    public static volatile ᲀᛵᛲᛴ[] ᲁᲈᛳᛸ = new ᲀᛵᛲᛴ[0];
    public static final ᛶᛱᲁᛱ ᛶᛲᲁᲀ = new ᛶᛱᲁᛱ();
    public static final ᲇᲀᲁ ᲁᛱᲇᛳ = new ᲇᲀᲁ();

    public static boolean ᛴᛱᛲᛵ() {
        return ᛴᛱᛲᛵ != 0;
    }

    public static void ᛶᛴᛵᲁ(ContextWrapper contextWrapper) {
        if (ᛴᛱᛲᛵ()) {
            int i = 0;
            try {
                ᛷᛲᛴᛵ r7 = ᲈᛵᲇᛶ;
                ThreadLocal threadLocal = (ThreadLocal) r7.ᛲᛲᛸᲈ;
                Object obj = threadLocal.get();
                Boolean bool = Boolean.TRUE;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, bool)) {
                    return;
                }
                threadLocal.set(bool);
                try {
                    Resources resources = contextWrapper.getResources();
                    ᲇᛲᛲᛳ(resources);
                    Resources resources2 = contextWrapper.getBaseContext().getResources();
                    if (resources2 != resources) {
                        ᲇᛲᛲᛳ(resources2);
                    }
                    if ((contextWrapper instanceof Activity) && !ᛸᛳᛱᛷ) {
                        Configuration configuration = resources.getConfiguration();
                        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945812472860672L) + configuration.densityDpi + '/' + displayMetrics.densityDpi + ' ' + displayMetrics.widthPixels + (char) 215 + displayMetrics.heightPixels + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945846832599040L) + configuration.screenWidthDp + (char) 215 + configuration.screenHeightDp + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945864012468224L) + configuration.smallestScreenWidthDp;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str.length() != 0) {
                            int length = str.length();
                            int i2 = 0;
                            while (i2 < length) {
                                int i3 = i2 + 2000;
                                if (i3 > length) {
                                    i3 = length;
                                }
                                String strSubstring = str.substring(i2, i3);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i2 = i3;
                            }
                        }
                        ᛸᛳᛱᛷ = true;
                    }
                } finally {
                    ((ThreadLocal) r7.ᛲᛲᛸᲈ).set(Boolean.FALSE);
                }
            } catch (Throwable th) {
                String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945889782272000L).concat(th.getClass().getSimpleName());
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (strConcat.length() != 0) {
                    int length2 = strConcat.length();
                    while (i < length2) {
                        int i4 = i + 2000;
                        if (i4 > length2) {
                            i4 = length2;
                        }
                        String strSubstring2 = strConcat.substring(i, i4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i = i4;
                    }
                }
            }
        }
    }

    public static /* synthetic */ void ᲇᛲᛲᛳ(Resources resources) {
        Configuration configuration = resources.getConfiguration();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-945958501748736L);
        ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(resources, configuration);
    }

    public static void ᲇᛸᛵᛶ(DisplayMetrics displayMetrics, float f) {
        int i = ᛴᛱᛲᛵ;
        int i2 = displayMetrics.densityDpi;
        float f2 = displayMetrics.density;
        float f3 = displayMetrics.scaledDensity;
        if (i != 0) {
            float f4 = i / 160.0f;
            Float fValueOf = Float.valueOf(f);
            if (Math.abs(f) > Float.MAX_VALUE || f <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = (fValueOf != null ? fValueOf.floatValue() : 1.0f) * f4;
            if (i2 == i && f2 == f4 && f3 == fFloatValue) {
                return;
            }
            displayMetrics.densityDpi = i;
            displayMetrics.density = f4;
            displayMetrics.scaledDensity = fFloatValue;
        }
    }

    public final void ᛲᛲᛸᲈ() {
        Resources resources = (Resources) ᲇᛲᛲᛳ.getValue();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946052991029248L);
        ᛸᛲᛵᲁ(resources, null);
        Application application = (Application) ᲁᲈᲁᛶ.get();
        if (application != null) {
            ᛶᛴᛵᲁ(application);
        }
        Set set = ᛸᛲᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-946168955146240L);
        Iterator it = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(set).iterator();
        while (it.hasNext()) {
            ᛶᛴᛵᲁ((ContextWrapper) it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛸᛲᛵᲁ(Resources resources, ᲁᛳᛳᛴ r10) {
        ᲀᛵᛲᛴ r5;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        ᲀᛵᛲᛴ[] r1 = ᲁᲈᛳᛸ;
        int length = r1.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r5 = null;
                break;
            }
            r5 = r1[i];
            if (r5.get() == displayMetrics) {
                break;
            } else {
                i++;
            }
        }
        if (r5 == null || !r5.ᛶᛴᛵᲁ(displayMetrics, configuration) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲈᛵᲇᛶ, r10)) {
            synchronized (this) {
                ᲀᛵᛲᛴ[] r2 = ᲁᲈᛳᛸ;
                ArrayList arrayList = new ArrayList();
                for (ᲀᛵᛲᛴ r6 : r2) {
                    DisplayMetrics displayMetrics2 = (DisplayMetrics) r6.get();
                    if (displayMetrics2 != null && displayMetrics2 != displayMetrics) {
                        arrayList.add(r6);
                    }
                }
                Object[] array = arrayList.toArray(new ᲀᛵᛲᛴ[0]);
                ᲀᛵᛲᛴ r3 = new ᲀᛵᛲᛴ(displayMetrics, configuration, r10);
                int length2 = array.length;
                Object[] objArrCopyOf = Arrays.copyOf(array, length2 + 1);
                objArrCopyOf[length2] = r3;
                ᲁᲈᛳᛸ = (ᲀᛵᛲᛴ[]) objArrCopyOf;
            }
        }
        ᲇᛸᛵᛶ(displayMetrics, configuration.fontScale);
    }

    public final void ᲈᛵᲇᛶ(Resources resources, Configuration configuration) {
        ᲀᛵᛲᛴ r9;
        int i;
        if (resources == ((Resources) ᲇᛲᛲᛳ.getValue())) {
            ᛸᛲᛵᲁ(resources, null);
            return;
        }
        int i2 = ᛴᛱᛲᛵ;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        ᲀᛵᛲᛴ[] r5 = ᲁᲈᛳᛸ;
        int length = r5.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                r9 = null;
                break;
            }
            r9 = r5[i3];
            if (r9.get() == displayMetrics) {
                break;
            } else {
                i3++;
            }
        }
        ᲁᛳᛳᛴ r12 = r9 != null ? r9.ᲈᛵᲇᛶ : null;
        if (r12 != null && r9.ᛶᛴᛵᲁ(displayMetrics, configuration) && configuration.densityDpi == i2 && r12.ᛶᛴᛵᲁ == configuration.screenWidthDp && r12.ᲈᛵᲇᛶ == configuration.screenHeightDp && r12.ᲇᛲᛲᛳ == configuration.smallestScreenWidthDp) {
            ᲇᛸᛵᛶ(displayMetrics, configuration.fontScale);
            return;
        }
        int i4 = configuration.screenWidthDp;
        int i5 = configuration.screenHeightDp;
        int i6 = configuration.smallestScreenWidthDp;
        ᲁᛳᛳᛴ r13 = new ᲁᛳᛳᛴ(i4, i5, i6);
        int i7 = configuration.densityDpi;
        int i8 = displayMetrics.widthPixels;
        int i9 = displayMetrics.heightPixels;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-938472373751808L);
        if (160 > i2 || i2 >= 961) {
            r12 = r13;
        } else {
            double d = ((double) i7) / 160.0d;
            int i10 = ᛲᛸᛸᛲ.ᲇᲈᛷᲈ(d, i2, i4, i8, d > 0.0d && i5 > 0 && ᛶᛵᲈ.ᛱᛸᛷᛸ(((double) i9) / d) == i5);
            int i11 = ᛲᛸᛸᛲ.ᲇᲈᛷᲈ(d, i2, i5, i9, d > 0.0d && i4 > 0 && ᛶᛵᲈ.ᛱᛸᛷᛸ(((double) i8) / d) == i4);
            if (r12 == null || r12.ᛶᛴᛵᲁ != i10 || r12.ᲈᛵᲇᛶ != i11 || r12.ᲇᛲᛲᛳ != i6) {
                int iMin = Math.min(i4, i5);
                int iMin2 = Math.min(i10, i11);
                if (i6 <= 0) {
                    i = i11;
                } else if (iMin <= 0) {
                    i = i11;
                    i6 = ᛲᛸᛸᛲ.ᲇᲈᛷᲈ(d, i2, i6, 0, false);
                } else {
                    i = i11;
                    i6 = i6 >= iMin ? iMin2 : ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛶᛵᲈ.ᛱᛸᛷᛸ((((double) i6) * ((double) iMin2)) / ((double) iMin)), 1, iMin2);
                }
                r12 = new ᲁᛳᛳᛴ(i10, i, i6);
            }
        }
        if (configuration.densityDpi != i2 || !r13.equals(r12)) {
            Configuration configuration2 = new Configuration(configuration);
            configuration2.densityDpi = i2;
            configuration2.screenWidthDp = r12.ᛶᛴᛵᲁ;
            configuration2.screenHeightDp = r12.ᲈᛵᲇᛶ;
            configuration2.smallestScreenWidthDp = r12.ᲇᛲᛲᛳ;
            resources.updateConfiguration(configuration2, null);
        }
        ᛸᛲᛵᲁ(resources, r12);
    }
}
