package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛶᲇᛲᲀ {
    public static final Set ᛶᛴᛵᲁ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827670807449600L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827692282286080L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827709462155264L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827726642024448L));
    public static final Set ᲈᛵᲇᛶ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827748116860928L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827769591697408L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827791066533888L));

    public static ᛸᛴᛵᲈ ᛶᛴᛵᲁ(List list, List list2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827391634575360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827464649019392L);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ᲀᛷᛱᛴ((List) it.next(), false));
        }
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new ᲀᛷᛱᛴ((List) it2.next(), true));
        }
        return ᲈᛵᲇᛶ(ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList, arrayList2));
    }

    public static String ᛸᛲᛵᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827520483594240L);
        String str2 = ᲇᛲᛲᛳ(str);
        return str2.length() == 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827537663463424L) : str2;
    }

    public static String ᲇᛲᛲᛳ(String str) {
        String str2 = ᛷᛶᲈᛳ.ᛸᛷᛶᛳ(ᛷᛶᲈᛳ.ᛸᛷᛶᛳ(str, '#'), '?');
        String str3 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str2, '/', str2);
        if (!ᛷᛶᲈᛳ.ᛳᲁᲇ(str3, '.')) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827572023201792L);
        }
        String str4 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str3, '.', str3);
        Locale locale = Locale.ROOT;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827576318169088L);
        String lowerCase = str4.toLowerCase(locale);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827597793005568L);
        return lowerCase;
    }

    public static ᛸᛴᛵᲈ ᲇᛸᛵᛶ(List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-827361569804288L);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ᲀᛷᛱᛴ((List) it.next(), true));
        }
        return ᲈᛵᲇᛶ(arrayList);
    }

    public static ᛸᛴᛵᲈ ᲈᛵᲇᛶ(ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ᛸᛴᛵᲈ r1 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ᲀᛷᛱᛴ r2 = (ᲀᛷᛱᛴ) it.next();
            ᛵᛴᛲᛷ r4 = new ᛵᛴᛲᛷ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛶᲁᛵᛷ(new ᛵᛴᛲᛷ(r2.ᛶᛴᛵᲁ, (byte) 1), ᲁᲈᲁᛳ.ᛶᛲᲁᲀ), ᛴᲀᛸᛴ.ᛶᛲᲁᲀ), (byte) 2);
            ᛵᛷᛶ r5 = new ᛵᛷᛶ(new ᲁᛶᛳᲈ((byte) 22), (byte) 6);
            ArrayList arrayList2 = ᲇᛸᛴᲇ.ᛲᲁᛷᛶ(r4);
            ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList2, r5);
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str = (String) ((ᛲᛳᲈᛴ) it2.next()).ᲈᛵᲇᛶ;
                if (linkedHashSet.add(str)) {
                    r1.add(new ᛵᛲᛸᛶ(str, r2.ᲈᛵᲇᛶ));
                }
            }
        }
        return ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r1);
    }
}
