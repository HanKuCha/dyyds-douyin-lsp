package yyds;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᲈᲇ {
    public static volatile String ᛴᛱᛲᛵ;
    public static Method ᛸᛳᛱᛷ;
    public static WeakReference ᲁᲈᲁᛶ;
    public static final ᛳᛲᲈᲇ ᛶᛴᛵᲁ = new ᛳᛲᲈᲇ();
    public static final LinkedHashMap ᲈᛵᲇᛶ = new LinkedHashMap();
    public static final LinkedHashMap ᲇᛲᛲᛳ = new LinkedHashMap();
    public static final LinkedHashMap ᛸᛲᛵᲁ = new LinkedHashMap();
    public static final LinkedHashMap ᲇᛸᛵᛶ = new LinkedHashMap();
    public static volatile LinkedHashMap ᛲᛲᛸᲈ = new LinkedHashMap();

    public final void ᛶᛴᛵᲁ(Object obj, Method method) {
        if (obj == null || method == null) {
            return;
        }
        method.setAccessible(true);
        synchronized (this) {
            WeakReference weakReference = ᲁᲈᲁᛶ;
            if ((weakReference != null ? weakReference.get() : null) == obj && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛸᛳᛱᛷ, method)) {
                return;
            }
            ᲁᲈᲁᛶ = new WeakReference(obj);
            ᛸᛳᛱᛷ = method;
        }
    }

    public final String ᛸᛲᛵᲁ(String str) {
        String str2;
        String string = str != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        synchronized (this) {
            str2 = (String) ᲈᛵᲇᛶ.get(string);
        }
        return str2;
    }

    public final String ᲇᛸᛵᛶ(String str, String str2) {
        LinkedHashMap linkedHashMap = ᲈᛵᲇᛶ();
        String str3 = null;
        String string = str != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        String string2 = str2 != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        String str4 = (String) linkedHashMap.get(string);
        synchronized (this) {
            LinkedHashMap linkedHashMap2 = ᲇᛲᛲᛳ;
            String str5 = (String) linkedHashMap2.get(string);
            if (str4 != null) {
                if (string2.length() > 0 && !string2.equals(str4) && !string2.equals(str5)) {
                    ᲈᛵᲇᛶ.put(string, string2);
                }
                linkedHashMap2.put(string, str4);
                str3 = str4;
            } else if (str5 != null && string2.equals(str5)) {
                linkedHashMap2.remove(string);
                str3 = (String) ᲈᛵᲇᛶ.get(string);
            } else if (string2.length() > 0) {
                ᲈᛵᲇᛶ.put(string, string2);
                linkedHashMap2.remove(string);
            }
        }
        return str3;
    }

    public final LinkedHashMap ᲈᛵᲇᛶ() {
        LinkedHashMap linkedHashMap;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[3]);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᛴᛱᛲᛵ)) {
            return new LinkedHashMap(ᛲᛲᛸᲈ);
        }
        synchronized (this) {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᛴᛱᛲᛵ)) {
                ᛲᛲᛸᲈ = ᲇᛲᛲᛳ(str);
                ᛴᛱᛲᛵ = str;
            }
            linkedHashMap = new LinkedHashMap(ᛲᛲᛸᲈ);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static LinkedHashMap ᲇᛲᛲᛳ(String str) {
        ?? linkedHashMap;
        ?? linkedHashMap2;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return new LinkedHashMap();
        }
        try {
            ᛷᛳᲈᛲ r5 = ᛲᲈᛴᛵ.ᲇᲈᛱᛵ(str);
            if (!(r5 instanceof ᛱᛷᲇᛲ)) {
                linkedHashMap2 = new LinkedHashMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : (ᲈᛷᛱᛲ) r5.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet()) {
                    String str2 = (String) entry.getKey();
                    ᛷᛳᲈᛲ r1 = (ᛷᛳᲈᛲ) entry.getValue();
                    r1.getClass();
                    if ((r1 instanceof ᛶᲇᛱᲈ) && (((ᛶᲇᛱᲈ) r1).ᛴᛱᛲᛵ instanceof String)) {
                        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
                        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r1.ᲇᛲᛲᛳ()).toString();
                        if (string.length() > 0 && string2.length() > 0) {
                            linkedHashMap.put(string, string2);
                        }
                    }
                }
                linkedHashMap2 = linkedHashMap;
            }
        } catch (Throwable th) {
            linkedHashMap = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(linkedHashMap2);
        ?? linkedHashMap3 = linkedHashMap2;
        if (th2 != null) {
            linkedHashMap3 = new LinkedHashMap();
        }
        return (LinkedHashMap) linkedHashMap3;
    }

    public final void ᛴᛱᛲᛵ(String str, String str2) {
        String string;
        LinkedHashMap linkedHashMap;
        ᲇᛱᛸᲀ r1;
        Object obj;
        if (str != null) {
            string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            synchronized (this) {
                linkedHashMap = ᛸᛲᛵᲁ;
                r1 = (ᲇᛱᛸᲀ) linkedHashMap.get(string);
            }
            if (r1 == null) {
                return;
            }
            Object obj2 = r1.ᛶᛴᛵᲁ.get();
            if (obj2 == null) {
                synchronized (this) {
                    if (linkedHashMap.get(string) == r1) {
                        linkedHashMap.remove(string);
                    }
                }
                return;
            }
            try {
                r1.ᲈᛵᲇᛶ.set(obj2, str2);
                obj = Boolean.TRUE;
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                String str3 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-678205945548800L, string, -940770181255168L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th2);
                obj = Boolean.FALSE;
            }
        }
    }
}
