package yyds;

import android.app.Activity;
import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛴᛶᛳ {
    public static final ᛶᛴᛶᛳ ᛶᛴᛵᲁ;
    public static final WeakHashMap ᲇᛲᛲᛳ;
    public static final WeakHashMap ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-174453526368256L);
        ᛶᛴᛵᲁ = new ᛶᛴᛶᛳ();
        ᲈᛵᲇᛶ = new WeakHashMap();
        ᲇᛲᛲᛳ = new WeakHashMap();
    }

    public static void ᛶᛴᛵᲁ(Activity activity, String str) {
        ᛸᲁᛱᲇ r3;
        WeakHashMap weakHashMap = ᲈᛵᲇᛶ;
        Map map = (Map) weakHashMap.get(activity);
        if (map != null && (r3 = (ᛸᲁᛱᲇ) map.remove(str)) != null) {
            r3.ᛶᛴᛵᲁ();
        }
        Map map2 = (Map) weakHashMap.get(activity);
        if (map2 == null || !map2.isEmpty()) {
            return;
        }
        weakHashMap.remove(activity);
    }

    public static void ᛸᛲᛵᲁ(ᛱᲈᲁᲀ r2, Activity activity) {
        if (!r2.ᛸᛲᛵᲁ) {
            int i = r2.ᲇᛲᛲᛳ;
            if (i > 0) {
                i--;
                r2.ᲇᛲᛲᛳ = i;
            }
            if (i <= 0) {
                r2.ᛶᛴᛵᲁ();
            }
        }
        if (r2.ᛸᛲᛵᲁ) {
            WeakHashMap weakHashMap = ᲇᛲᛲᛳ;
            if (weakHashMap.get(activity) == r2) {
                weakHashMap.remove(activity);
            }
        }
    }

    public static void ᲇᛲᛲᛳ(Activity activity, ᛶᛴᛳᛲ r7) {
        Collection collectionValues;
        ᛶᛴᛳᛲ r0 = ᛶᛴᛳᛲ.ON_ANY;
        if (r7 != r0) {
            WeakHashMap weakHashMap = ᲇᛲᛲᛳ;
            ᛱᲈᲁᲀ r2 = (ᛱᲈᲁᲀ) weakHashMap.get(activity);
            if (r2 != null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-245419271000064L);
                ᲀᛶᲁᲈ r3 = r2.ᛶᛴᛵᲁ;
                if (r3 != null) {
                    ᲀᲇᛷᛶ r4 = r3.ᛴᛱᛲᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161091883110400L);
                    boolean z = r3.ᲁᲈᲁᛶ;
                    if (!z && r7 != r0) {
                        if (r7 != ᛶᛴᛳᛲ.ON_DESTROY) {
                            try {
                                r4.ᛸᛲᛵᲁ(r7);
                            } catch (Throwable unused) {
                            }
                        } else if (!z) {
                            r3.ᲁᲈᲁᛶ = true;
                            try {
                                r4.ᛲᛲᛸᲈ(ᲀᲈᛳᛸ.ᛴᛱᛲᛵ);
                            } catch (Throwable unused2) {
                            }
                            r3.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
                        }
                    }
                }
            }
            if (r7 == ᛶᛴᛳᛲ.ON_DESTROY) {
                Map map = (Map) ᲈᛵᲇᛶ.remove(activity);
                if (map != null && (collectionValues = map.values()) != null) {
                    Iterator it = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(collectionValues).iterator();
                    while (it.hasNext()) {
                        ((ᛸᲁᛱᲇ) it.next()).ᛶᛴᛵᲁ();
                    }
                }
                ᛱᲈᲁᲀ r6 = (ᛱᲈᲁᲀ) weakHashMap.remove(activity);
                if (r6 != null) {
                    r6.ᛶᛴᛵᲁ();
                }
            }
        }
    }

    public static void ᲈᛵᲇᛶ(ᛷᲀᛴᛱ r3) {
        Object obj;
        try {
            r3.ᲈᛵᲇᛶ();
            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172885863305216L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-172915928076288L), th2);
        }
    }
}
