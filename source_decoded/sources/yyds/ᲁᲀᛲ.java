package yyds;

import android.app.Activity;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛲ {
    public static long ᛲᛲᛸᲈ;
    public static volatile boolean ᛸᛳᛱᛷ;
    public static volatile boolean ᲁᲈᲁᛶ;
    public static ᛱᛴᛳᛴ ᲇᛲᛲᛳ;
    public static String ᲇᛸᛵᛶ;
    public static final ᲁᲀᛲ ᛶᛴᛵᲁ = new ᲁᲀᛲ();
    public static final ArrayList ᲈᛵᲇᛶ = new ArrayList();
    public static WeakReference ᛸᛲᛵᲁ = new WeakReference(null);
    public static Set ᛴᛱᛲᛵ = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;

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
        StringBuilder sb = new StringBuilder("WardFeedManager: deactivate reason=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, str, -637103108526080L);
        sb.append(ᛲᛲᛸᲈ);
        String string = sb.toString();
        if (string.length() != 0) {
            int length = string.length();
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = string.substring(i, i2);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
    }

    public static boolean ᲇᛸᛵᛶ(Activity activity) {
        String stringExtra;
        Intent intent = activity.getIntent();
        if (intent == null || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(intent.getStringExtra(Name.MARK), ᲇᛸᛵᛶ) || (stringExtra = intent.getStringExtra("ids")) == null) {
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
        String str = "WardFeedManager: bind activity=" + activity.getClass().getName() + ", session=" + ᛲᛲᛸᲈ;
        if (str.length() != 0) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 2000;
                if (i2 > length) {
                    i2 = length;
                }
                String strSubstring = str.substring(i, i2);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i = i2;
            }
        }
        return true;
    }

    public final synchronized boolean ᛸᛲᛵᲁ(Activity activity, ᛱᛴᛳᛴ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636415913758720L);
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
            String str = "WardFeedManager: complete success=" + z + ", batch=" + ((List) r5.ᲇᛲᛲᛳ).size() + ", remaining=" + arrayList.size() + ", session=" + ᛲᛲᛸᲈ;
            if (str.length() != 0) {
                int length = str.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str.substring(i, i2);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
        }
    }
}
