package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛷᛴᛱᛶ {
    public static final Map ᛶᛴᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᲈᛵᲇᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᲇᛲᛲᛳ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᛸᛲᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᲇᛸᛵᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();

    public static void ᛲᛲᛸᲈ(Window window, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932824491757568L);
        Map map = ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932854556528640L);
        synchronized (map) {
            ᛳᛲᲀᛲ r1 = (ᛳᛲᲀᛲ) map.get(window);
            if (r1 == null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-932940455874560L);
                map.put(window, new ᛳᛲᲀᛲ(i, window.isNavigationBarContrastEnforced()));
            } else {
                r1.ᛶᛴᛵᲁ = i;
            }
        }
    }

    public static void ᛴᛱᛲᛵ(Window window, int i) {
        ᲈᲈᲁᛱ r2;
        int i2;
        Map map = ᲈᛵᲇᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933296938160128L);
        synchronized (map) {
            ᲈᲈᲁᛱ r1 = (ᲈᲈᲁᛱ) map.get(window);
            r2 = null;
            if (r1 != null) {
                int i3 = r1.ᲇᛲᛲᛳ & (~i);
                r1.ᲇᛲᛲᛳ = i3;
                if (i3 == 0) {
                    map.remove(window);
                } else {
                    r1 = null;
                }
                r2 = r1;
            }
        }
        if (r2 == null) {
            return;
        }
        Boolean bool = r2.ᛶᛴᛵᲁ;
        ᲈᲀᛳᛷ.ᛶᛱᛳᛸ(window, bool != null ? bool.booleanValue() : true);
        Map map2 = ᛸᛲᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933382837506048L);
        synchronized (map2) {
            i2 = map2.containsKey(window) ? 1280 : 0;
        }
        window.getDecorView().setSystemUiVisibility(r2.ᲈᛵᲇᛶ | i2);
    }

    public static void ᛶᛴᛵᲁ(Window window, int i) {
        boolean z;
        Map map = ᲈᛵᲇᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933125139468288L);
        synchronized (map) {
            ᲈᲈᲁᛱ r1 = (ᲈᲈᲁᛱ) map.get(window);
            if (r1 == null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933211038814208L);
                map.put(window, new ᲈᲈᲁᛱ(ᲇᛸᛵᛶ(window), window.getDecorView().getSystemUiVisibility(), i));
                z = true;
            } else {
                r1.ᲇᛲᛲᛳ |= i;
                z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛸᛵᛶ(window), Boolean.TRUE);
            }
        }
        if (z) {
            ᲈᲀᛳᛷ.ᛶᛱᛳᛸ(window, false);
        }
    }

    public static Activity ᛸᛲᛵᲁ(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext == context) {
                return null;
            }
            context = baseContext;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public static void ᛸᛳᛱᛷ(Window window) {
        Integer num;
        Map map = ᛸᛲᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933924003385344L);
        synchronized (map) {
            num = (Integer) map.remove(window);
        }
        if (num != null) {
            int iIntValue = num.intValue();
            View decorView = window.getDecorView();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934014197698560L);
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~iIntValue));
        }
    }

    public static void ᲁᲈᲁᛶ(Window window) {
        Integer num;
        Map map = ᲇᛲᛲᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934091507109888L);
        synchronized (map) {
            num = (Integer) map.remove(window);
        }
        if (num != null) {
            int iIntValue = num.intValue();
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = attributes.layoutInDisplayCutoutMode;
            if (i != 3 || i == iIntValue) {
                return;
            }
            attributes.layoutInDisplayCutoutMode = iIntValue;
            window.setAttributes(attributes);
        }
    }

    public static void ᲇᛲᛲᛳ(Activity activity, boolean z, boolean z2) {
        int iIntValue;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934327730311168L);
        Window window = activity.getWindow();
        int i = (z2 ? 2 : 0) | (z ? 1 : 0);
        Map map = ᲇᛸᛵᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934366385016832L);
        synchronized (map) {
            Integer num = (Integer) map.get(window);
            iIntValue = num != null ? num.intValue() : 0;
        }
        if (z) {
            View decorView = window.getDecorView();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933666305347584L);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            Map map2 = ᛸᛲᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933743614758912L);
            synchronized (map2) {
                if (!map2.containsKey(window)) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933833809072128L);
                    map2.put(window, Integer.valueOf((~systemUiVisibility) & 1280));
                }
            }
            int i2 = systemUiVisibility | 1280;
            if (i2 != systemUiVisibility) {
                decorView.setSystemUiVisibility(i2);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            Map map3 = ᲇᛲᛲᛳ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933503096590336L);
            synchronized (map3) {
                if (!map3.containsKey(window)) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933584700968960L);
                    map3.put(window, Integer.valueOf(attributes.layoutInDisplayCutoutMode));
                }
            }
            if (attributes.layoutInDisplayCutoutMode != 3) {
                attributes.layoutInDisplayCutoutMode = 3;
                window.setAttributes(attributes);
            }
        }
        if (z2) {
            ᛶᛴᛵᲁ(window, 2);
        }
        if (i == 0 && iIntValue == 0) {
            ᛸᛳᛱᛷ(window);
            ᲁᲈᲁᛶ(window);
            ᛴᛱᛲᛵ(window, 2);
            return;
        }
        ᛸᛴᲀᲈ r5 = new ᛸᛴᲀᲈ(window.getDecorView());
        ᲁᛱᛸᛱ r4 = Build.VERSION.SDK_INT >= 35 ? new ᛲᛳᛳᛵ(window, r5) : new ᲁᛱᛸᛱ(window, r5);
        r4.ᲇᛲᛲᛳ();
        if ((i & 1) != 0) {
            ((WindowInsetsController) r4.ᲈᛵᲇᛶ).hide(1);
        } else if ((iIntValue & 1) != 0) {
            ((WindowInsetsController) r4.ᲈᛵᲇᛶ).show(1);
        }
        if ((i & 2) != 0) {
            ((WindowInsetsController) r4.ᲈᛵᲇᛶ).hide(2);
        } else if ((iIntValue & 2) != 0) {
            ((WindowInsetsController) r4.ᲈᛵᲇᛶ).show(2);
        }
        if (!z) {
            ᛸᛳᛱᛷ(window);
            ᲁᲈᲁᛶ(window);
        }
        if (!z2) {
            ᛴᛱᛲᛵ(window, 2);
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934413629657088L);
        synchronized (map) {
            try {
                if (i == 0) {
                    map.remove(window);
                } else {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934460874297344L);
                    map.put(window, Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Boolean ᲇᛸᛵᛶ(Window window) {
        Object obj;
        try {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(window);
            ((ᛷᛵᲁᛶ) r3.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r4 = r3.ᛳᲈᲁᛲ();
            r4.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933026355220480L);
            ᛴᛳᲁᛳ r5 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r4.ᛶᛴᛵᲁ());
            Object obj2 = r5 != null ? r5.ᛵᛸᛵᛴ(new Object[0]) : null;
            obj = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        return (Boolean) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    public static void ᲈᛵᲇᛶ(Activity activity, boolean z) {
        ᛳᛲᲀᛲ r1;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934203176259584L);
        Window window = activity.getWindow();
        if (z) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-933473031819264L);
            ᛶᛴᛵᲁ(window, 1);
            if (window.getNavigationBarColor() != 0) {
                ᛲᛲᛸᲈ(window, window.getNavigationBarColor());
            }
            window.setNavigationBarColor(0);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934173111488512L);
            window.setNavigationBarContrastEnforced(false);
            return;
        }
        Map map = ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-934241830965248L);
        synchronized (map) {
            r1 = (ᛳᛲᲀᛲ) map.remove(window);
        }
        if (r1 != null) {
            window.setNavigationBarColor(r1.ᛶᛴᛵᲁ);
            window.setNavigationBarContrastEnforced(r1.ᲈᛵᲇᛶ);
        }
        ᛴᛱᛲᛵ(window, 1);
    }
}
