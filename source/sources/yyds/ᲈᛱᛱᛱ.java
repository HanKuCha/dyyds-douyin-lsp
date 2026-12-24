package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛱᛱᛱ {
    public static volatile String ᛲᛲᛸᲈ;
    public static volatile ᲇᲇᛷᛷ ᛸᛳᛱᛷ;
    public static final ᲈᛱᛱᛱ ᛶᛴᛵᲁ = new ᲈᛱᛱᛱ();
    public static final LinkedHashMap ᲈᛵᲇᛶ = new LinkedHashMap();
    public static final HashSet ᲇᛲᛲᛳ = new HashSet();
    public static final HashMap ᛸᛲᛵᲁ = new HashMap();
    public static final CopyOnWriteArraySet ᲇᛸᛵᛶ = new CopyOnWriteArraySet();
    public static final Handler ᛴᛱᛲᛵ = new Handler(Looper.getMainLooper());
    public static volatile LinkedHashMap ᲁᲈᲁᛶ = new LinkedHashMap();

    public static String ᛷᲈᛸᲀ(ᛱᛷᲇᛲ r1, String str) {
        String str2;
        ᛷᛳᲈᛲ r2 = (ᛷᛳᲈᛲ) r1.ᛴᛱᛲᛵ.get(str);
        String string = null;
        if (r2 != null) {
            if (!(r2 instanceof ᛶᲇᛱᲈ) || !(((ᛶᲇᛱᲈ) r2).ᛴᛱᛲᛵ instanceof String)) {
                r2 = null;
            }
            if (r2 != null && (str2 = r2.ᲇᛲᛲᛳ()) != null) {
                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
            }
        }
        return string == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-434161608822784L) : string;
    }

    public static String ᛸᛲᛵᲁ(LinkedHashMap linkedHashMap) {
        ᛱᛳᛱᛶ r2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433255370723328L);
        ᛱᛷᲇᛲ r0 = new ᛱᛷᲇᛲ();
        Iterator it = ᲇᛸᛴᲇ.ᲇᛳᛸᛱ(new ᛵᛴᛲᛷ(linkedHashMap.entrySet(), (byte) 1), 64).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            r2 = r0.ᛴᛱᛲᛵ;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            ᛸᛱᛳᛱ r1 = (ᛸᛱᛳᛱ) entry.getValue();
            String str2 = ᲀᛵᛵᲁ(str);
            if (str2.length() != 0) {
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r1.ᛶᛴᛵᲁ).toString();
                String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(r1.ᲈᛵᲇᛶ).toString();
                if (ᲁᲈᲁᛶ(string) || ᲁᲈᲁᛶ(string2)) {
                    ᛱᛷᲇᛲ r5 = new ᛱᛷᲇᛲ();
                    boolean z = ᲁᲈᲁᛶ(string);
                    ᛱᛳᛱᛶ r7 = r5.ᛴᛱᛲᛵ;
                    if (z) {
                        r7.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433298320396288L), new ᛶᲇᛱᲈ(string));
                    }
                    if (ᲁᲈᲁᛶ(string2)) {
                        r7.put(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433336975101952L), new ᛶᲇᛱᲈ(string2));
                    }
                    r2.put(str2, r5);
                }
            }
        }
        if (r2.ᛸᛳᛱᛷ == 0) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433384219742208L);
        }
        String string3 = r0.toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433388514709504L);
        return string3;
    }

    public static String ᲀᛵᛵᲁ(String str) {
        if (str == null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433001967652864L);
        }
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
        if (string.length() <= 0 || string.length() > 128) {
            string = null;
        }
        return string == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433006262620160L) : string;
    }

    public static boolean ᲁᲈᲁᛶ(String str) {
        return !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && str.length() <= 6000000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static LinkedHashMap ᲇᛲᛲᛳ(String str) {
        ?? linkedHashMap;
        ?? linkedHashMap2;
        ᛸᛱᛳᛱ r3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433010557587456L);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return new LinkedHashMap();
        }
        try {
            ᛷᛳᲈᛲ r7 = ᛲᲈᛴᛵ.ᲇᲈᛱᛵ(str);
            if (r7 instanceof ᛱᛷᲇᛲ) {
                linkedHashMap = new LinkedHashMap();
                Set setEntrySet = r7.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ.entrySet();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433027737456640L);
                for (Map.Entry entry : ᲇᛸᛴᲇ.ᲇᛳᛸᛱ(new ᛵᛴᛲᛷ(setEntrySet, (byte) 1), 64)) {
                    String str2 = (String) entry.getKey();
                    ᛷᛳᲈᛲ r1 = (ᛷᛳᲈᛲ) entry.getValue();
                    String str3 = ᲀᛵᛵᲁ(str2);
                    if (str3.length() != 0) {
                        r1.getClass();
                        if ((r1 instanceof ᛶᲇᛱᲈ) && (((ᛶᲇᛱᲈ) r1).ᛴᛱᛲᛵ instanceof String)) {
                            String str4 = r1.ᲇᛲᛲᛳ();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433087866998784L);
                            String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString();
                            r3 = new ᛸᛱᛳᛱ(string, string);
                        } else if (r1 instanceof ᛱᛷᲇᛲ) {
                            ᛱᛷᲇᛲ r2 = r1.ᲈᛵᲇᛶ();
                            r3 = new ᛸᛱᛳᛱ(ᛷᲈᛸᲀ(r2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433160881442816L)), ᛷᲈᛸᲀ(r2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433199536148480L)));
                        } else {
                            r3 = new ᛸᛱᛳᛱ();
                        }
                        String str5 = r3.ᲈᛵᲇᛶ;
                        String str6 = r3.ᛶᛴᛵᲁ;
                        if (ᲁᲈᲁᛶ(str6) || ᲁᲈᲁᛶ(str5)) {
                            if (!ᲁᲈᲁᛶ(str6)) {
                                str6 = null;
                            }
                            if (str6 == null) {
                                str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433246780788736L);
                            }
                            if (!ᲁᲈᲁᛶ(str5)) {
                                str5 = null;
                            }
                            if (str5 == null) {
                                str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433251075756032L);
                            }
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633456681291776L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-633495335997440L);
                            linkedHashMap.put(str3, new ᛸᛱᛳᛱ(str6, str5));
                        }
                    }
                }
                linkedHashMap2 = linkedHashMap;
            } else {
                linkedHashMap2 = new LinkedHashMap();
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

    public static void ᲇᛸᛵᛶ(ᲁᛸ r5) {
        Long l = (Long) ᛸᛲᛵᲁ.get(new ᛶᛲᛸᲀ(r5.ᛶᛴᛵᲁ, r5.ᲈᛵᲇᛶ));
        long j = r5.ᲇᛲᛲᛳ;
        if (l == null || l.longValue() != j) {
            throw new ᲈᛶᛵᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914291707875328L));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛲᛲᛸᲈ(Context context, Uri uri, ᲁᛸ r11, ᲀᛶᛲᲀ r12) {
        ᛱᛱᲀᲀ r0;
        if (r12 instanceof ᛱᛱᲀᲀ) {
            r0 = (ᛱᛱᲀᲀ) r12;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛱᛱᲀᲀ(this, r12);
            }
        } else {
            r0 = new ᛱᛱᲀᲀ(this, r12);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r9 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            ᲁᛶᛱᲈ r2 = new ᲁᛶᛱᲈ(r11, context, uri, null, (byte) 0);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r2, r0);
            ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r10) {
                return r10;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433654802681856L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
    }

    public final boolean ᛴᛱᛲᛵ(String str, Boolean bool) {
        ᛸᛱᛳᛱ r1;
        String str2 = ᲀᛵᛵᲁ(str);
        if (str2.length() == 0 || (r1 = (ᛸᛱᛳᛱ) ᲈᛵᲇᛶ().get(str2)) == null) {
            return false;
        }
        if (bool != null) {
            return !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(bool.booleanValue() ? r1.ᛶᛴᛵᲁ : r1.ᲈᛵᲇᛶ);
        }
        return !r1.ᲈᛵᲇᛶ();
    }

    public final void ᛶᛴᛵᲁ(String str, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433629032878080L);
        String str2 = ᲀᛵᛵᲁ(str);
        if (str2.length() == 0) {
            return;
        }
        ᛶᛲᛸᲀ r0 = new ᛶᛲᛸᲀ(str2, z);
        synchronized (this) {
            HashMap map = ᛸᛲᛵᲁ;
            Long l = (Long) map.get(r0);
            map.put(r0, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        }
    }

    public final Drawable ᛸᛳᛱᛷ(Resources resources, String str, boolean z) {
        String str2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433448644251648L);
        String str3 = ᲀᛵᛵᲁ(str);
        if (str3.length() == 0) {
            return null;
        }
        ᛸᛱᛳᛱ r10 = (ᛸᛱᛳᛱ) ᲈᛵᲇᛶ().get(str3);
        if (r10 != null) {
            str2 = r10.ᲈᛵᲇᛶ;
            String str4 = r10.ᛶᛴᛵᲁ;
            String str5 = z ? str4 : str2;
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                str2 = str5;
            } else if (!z) {
                str2 = str4;
            }
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-433491593924608L);
        }
        String str6 = str2;
        ᛶᛲᛸᲀ r5 = new ᛶᛲᛸᲀ(str3, z);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
            synchronized (this) {
                ᲈᛵᲇᛶ.remove(r5);
                ᲇᛲᛲᛳ.remove(r5);
            }
            return null;
        }
        synchronized (this) {
            ᛵᛶᛶᲇ r11 = (ᛵᛶᛶᲇ) ᲈᛵᲇᛶ.get(r5);
            if (r11 != null) {
                if (!r11.ᛶᛴᛵᲁ.equals(str6)) {
                    r11 = null;
                }
                if (r11 != null) {
                    ᛷᛷᛵᛶ r12 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                    ᛱᲁᛱᛱ r13 = r11.ᲈᛵᲇᛶ;
                    return r13 != null ? ᛷᛷᛵᛶ.ᲇᲈᛱᛵ(r13, resources) : null;
                }
            }
            if (!ᲇᛲᛲᛳ.add(r5)) {
                return null;
            }
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᛲᲀᲈ(str3, str6, r5, z, null));
            return null;
        }
    }

    public final LinkedHashMap ᲈᛵᲇᛶ() {
        LinkedHashMap linkedHashMap;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = ᛷᛸᛵᛴ.ᲇᛳᛸᛱ();
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᛲᛲᛸᲈ)) {
            return new LinkedHashMap(ᲁᲈᲁᛶ);
        }
        synchronized (this) {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᛲᛲᛸᲈ)) {
                ᲁᲈᲁᛶ = ᲇᛲᛲᛳ(str);
                ᛲᛲᛸᲈ = str;
            }
            linkedHashMap = new LinkedHashMap(ᲁᲈᲁᛶ);
        }
        return linkedHashMap;
    }
}
