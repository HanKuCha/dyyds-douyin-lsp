package yyds;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᲈᲁᛷᲈ {
    public static final ConcurrentHashMap ᛶᛴᛵᲁ = new ConcurrentHashMap();

    public static boolean ᛶᛴᛵᲁ(String str) {
        Integer num;
        if (str == null) {
            return false;
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = null;
        }
        return (str == null || (num = (Integer) ᛶᛴᛵᲁ.get(str)) == null || num.intValue() != 0) ? false : true;
    }

    public static void ᲈᛵᲇᛶ(Aweme aweme) {
        if (aweme != null) {
            ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-638258454728704L);
            r0.getClass();
            String str2 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(aweme, str);
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-638297109434368L);
            r0.getClass();
            Number number = (Number) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(aweme, str3);
            Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
            if (numValueOf == null || str2 == null) {
                return;
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                ConcurrentHashMap concurrentHashMap = ᛶᛴᛵᲁ;
                if (concurrentHashMap.size() >= 1000 && !concurrentHashMap.containsKey(str2)) {
                    concurrentHashMap.clear();
                }
                concurrentHashMap.put(str2, numValueOf);
            }
        }
    }
}
