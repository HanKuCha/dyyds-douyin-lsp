package yyds;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛳᛷ {
    public static final ᲈᛶᛳᛷ ᛶᛴᛵᲁ = new ᲈᛶᛳᛷ();
    public static final Map ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("douyin.doctype_ecom_live", ᛱᛲᛷᲀ.ᲁᛵᛵᛶ("douyin.doctype_ecom_live", "douyin.doctype_aweme_live")), new ᲇᲀᛶᛲ("douyin.doctype_ecom_goods", ᛱᛲᛷᲀ.ᲁᛵᛵᛶ("douyin.doctype_ecom_goods", "douyin.doctype_ecom_coupon")));

    public static boolean ᛶᛴᛵᲁ(ᛸᛴᛵᲈ r9, LinkedHashSet linkedHashSet) {
        if (!linkedHashSet.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ListIterator listIterator = r9.listIterator(0);
            while (true) {
                ᲇᛵᲈᛸ r2 = (ᲇᛵᲈᛸ) listIterator;
                if (!r2.hasNext()) {
                    break;
                }
                String str = (String) r2.next();
                if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList);
            if (!set.isEmpty()) {
                ᛵᛱᲇᲇ r3 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᛶᛵ(new ᛵᛴᛲᛷ(linkedHashSet, (byte) 1), new ᛴᲈᛶᛱ((byte) 0)));
                while (r3.hasNext()) {
                    String str2 = (String) r3.next();
                    Set setSingleton = (Set) ᲈᛵᲇᛶ.get(str2);
                    if (setSingleton == null) {
                        setSingleton = Collections.singleton(str2);
                    }
                    Set<String> set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (String str3 : set2) {
                            Set<String> set3 = setSingleton;
                            if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                                for (String str4 : set3) {
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str3, str4)) {
                                        if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str3, str4 + '.', false)) {
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
                if (linkedHashSet.contains("intermediate.hot") && set.contains("search_mid_native_tab")) {
                    return true;
                }
            }
        }
        return false;
    }
}
