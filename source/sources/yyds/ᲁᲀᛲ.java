package yyds;

import android.app.Activity;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲀᛲ {
    public static long ᛲᛲᛸᲈ;
    public static Set ᛴᛱᛲᛵ;
    public static final ᲁᲀᛲ ᛶᛴᛵᲁ;
    public static WeakReference ᛸᛲᛵᲁ;
    public static volatile boolean ᛸᛳᛱᛷ;
    public static volatile boolean ᲁᲈᲁᛶ;
    public static ᛱᛴᛳᛴ ᲇᛲᛲᛳ;
    public static String ᲇᛸᛵᛶ;
    public static final ArrayList ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-637180417937408L);
        ᛶᛴᛵᲁ = new ᲁᲀᛲ();
        ᲈᛵᲇᛶ = new ArrayList();
        ᛸᛲᛵᲁ = new WeakReference(null);
        ᛴᛱᛲᛵ = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
    }

    public static void ᲇᛲᛲᛳ(String str) {
        ᛲᛲᛸᲈ++;
        int i = 0;
        ᲁᲈᲁᛶ = false;
        ᛸᛳᛱᛷ = false;
        ᲈᛵᲇᛶ.clear();
        ᲇᛲᛲᛳ = null;
        ᲇᛸᛵᛶ = null;
        ᛴᛱᛲᛵ = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
        ᛸᛲᛵᲁ.clear();
        ᛸᛲᛵᲁ = new WeakReference(null);
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636948489703424L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, str, -637103108526080L);
        sb.append(ᛲᛲᛸᲈ);
        String string = sb.toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (string.length() != 0) {
            int length = string.length();
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = string.substring(i, i2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
    }

    public static boolean ᲇᛸᛵᛶ(Activity activity) {
        String stringExtra;
        Intent intent = activity.getIntent();
        if (intent == null || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(intent.getStringExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-637150353166336L)), ᲇᛸᛵᛶ) || (stringExtra = intent.getStringExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-637163238068224L))) == null) {
            return false;
        }
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(stringExtra, new char[]{','});
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList.add(obj);
            }
        }
        return ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList).equals(ᛴᛱᛲᛵ);
    }

    public final synchronized boolean ᛶᛴᛵᲁ(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-635921992519680L);
        int i = 0;
        if (!ᲁᲈᲁᛶ) {
            return false;
        }
        Object obj = ᛸᛲᛵᲁ.get();
        if (obj != null) {
            return obj == activity;
        }
        if (!ᲇᛸᛵᛶ(activity)) {
            return false;
        }
        ᛸᛲᛵᲁ = new WeakReference(activity);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-635960647225344L) + activity.getClass().getName() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636098086178816L) + ᛲᛲᛸᲈ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str.length() != 0) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = str.substring(i, i2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
        return true;
    }

    public final synchronized boolean ᛸᛲᛵᲁ(Activity activity, ᛱᛴᛳᛴ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636415913758720L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636454568464384L);
        return ᲁᲈᲁᛶ && r6.ᲈᛵᲇᛶ == ᛲᛲᛸᲈ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛲᛲᛳ, r6) && ᛸᛲᛵᲁ.get() == activity;
    }

    public final synchronized void ᲈᛵᲇᛶ(ᛱᛴᛳᛴ r5, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636480338268160L);
        if (r5.ᲈᛵᲇᛶ == ᛲᛲᛸᲈ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛲᛲᛳ, r5)) {
            if (z) {
                Iterator it = ((List) r5.ᲇᛲᛲᛳ).iterator();
                while (it.hasNext()) {
                    ᲈᛵᲇᛶ.remove((String) it.next());
                }
            }
            ᲇᛲᛲᛳ = null;
            ArrayList arrayList = ᲈᛵᲇᛶ;
            ᛸᛳᛱᛷ = arrayList.isEmpty();
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636506108071936L) + z + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636656431927296L) + ((List) r5.ᲇᛲᛲᛳ).size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636695086632960L) + arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636750921207808L) + ᛲᛲᛸᲈ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str.length() != 0) {
                int length = str.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
    }
}
