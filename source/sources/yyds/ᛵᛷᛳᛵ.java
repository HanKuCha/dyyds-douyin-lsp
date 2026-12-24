package yyds;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛵᛷᛳᛵ {
    public static final ᛷᛷᛶᛶ ᛶᛴᛵᲁ = new ᛷᛷᛶᛶ();

    public static void ᛲᛲᛸᲈ(ᲈᛶᛶᛱ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858607456882688L);
        ArrayList arrayList = new ArrayList(ᲈᛵᲇᛶ());
        arrayList.removeIf(new ᛶᛷᲀ(new ᛸᛲᲁᲀ((Object) r3, (byte) 16), (byte) 0));
        ᲁᲈᲁᛶ(arrayList);
    }

    public static boolean ᛴᛱᛲᛵ(ᲈᛶᛶᛱ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858903809626112L);
        if (r4.ᛲᛲᛸᲈ() == 0) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(r4.ᛲᛲᛸᲈ());
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static void ᛶᛴᛵᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858766370672640L);
        if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858800730411008L))) {
            return;
        }
        ArrayList arrayList = new ArrayList(ᲇᛲᛲᛳ());
        arrayList.removeIf(new ᛶᛷᲀ(new ᛱᲈᛳᛸ(str, (byte) 4), (byte) 1));
        String str2 = ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(arrayList);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15900513669120L);
        ᛷᛸᛵᛴ.ᛲᲁᲇᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[181], str2);
        List<ᲈᛶᛶᛱ> list = ᲈᛵᲇᛶ();
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        for (ᲈᛶᛶᛱ r3 : list) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲇᛸᛵᛶ(), str)) {
                r3 = ᲈᛶᛶᛱ.ᛶᛴᛵᲁ(r3, 0, 0L, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858835090149376L), 767);
            }
            arrayList2.add(r3);
        }
        ᲁᲈᲁᛶ(arrayList2);
    }

    public static ArrayList ᛸᛲᛵᲁ() {
        List list = ᲈᛵᲇᛶ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ᛴᛱᛲᛵ((ᲈᛶᛶᛱ) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void ᛸᛳᛱᛷ(ᲈᛶᛶᛱ r12) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858925284462592L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = r12.ᛲᛲᛸᲈ();
        int i = -1;
        int i2 = 0;
        int i3 = 1;
        if (j != 0) {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.add(5, -1);
            boolean z = calendar3.get(1) == calendar2.get(1) && calendar3.get(2) == calendar2.get(2) && calendar3.get(5) == calendar2.get(5);
            boolean z2 = calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
            if (z) {
                i3 = 1 + r12.ᛸᛲᛵᲁ();
            } else if (z2) {
                i3 = r12.ᛸᛲᛵᲁ();
            }
        }
        ᲈᛶᛶᛱ r13 = ᲈᛶᛶᛱ.ᛶᛴᛵᲁ(r12, i3, jCurrentTimeMillis, null, 927);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858628931719168L);
        ArrayList arrayList = new ArrayList(ᲈᛵᲇᛶ());
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲈᛶᛶᛱ) it.next()).ᛴᛱᛲᛵ(), r13.ᛴᛱᛲᛵ())) {
                i = i4;
                break;
            }
            i4++;
        }
        if (i >= 0) {
            arrayList.set(i, r13);
            ᲁᲈᲁᛶ(arrayList);
        }
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858946759299072L) + r12.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858972529102848L) + r12.ᛷᲈᛸᲀ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858985414004736L) + i3 + (char) 22825;
        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
            int length = str.length();
            while (i2 < length) {
                int i5 = i2 + 2000;
                if (i5 > length) {
                    i5 = length;
                }
                String strSubstring = str.substring(i2, i5);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i2 = i5;
            }
        }
    }

    public static void ᲁᲈᲁᛶ(ArrayList arrayList) {
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        String str = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ᲈᛶᛶᛱ r2 = (ᲈᛶᛶᛱ) it.next();
            String str2 = r2.ᲁᲈᲁᛶ();
            if (str2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                r2.ᲁᲈᛳᛸ(str);
            }
        }
        String str3 = ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(arrayList);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15866153930752L);
        ᛷᛸᛵᛴ.ᲁᲇᛸᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[180], str3);
    }

    public static List ᲇᛲᛲᛳ() {
        List list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᛲᲁᲇᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[181]);
        if (str.length() == 0) {
            return Collections.singletonList(ᲀᛷᛶᛳ.ᛸᛴᲈᛳ);
        }
        try {
            List list2 = (List) ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str, new ᛱᛸᲀ().ᲈᛵᲇᛶ);
            if (list2 != null) {
                list = list2;
            }
        } catch (Exception e) {
            String str2 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-858663291457536L, str, -940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
        }
        if (list.isEmpty()) {
            return Collections.singletonList(ᲀᛷᛶᛳ.ᛸᛴᲈᛳ);
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) it.next()).ᲀᛵᛵᲁ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858706241130496L))) {
                    return list;
                }
            }
        }
        return ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(Collections.singletonList(ᲀᛷᛶᛳ.ᛸᛴᲈᛳ), list);
    }

    public static ᲀᛷᛶᛳ ᲇᛸᛵᛶ(String str) {
        Object next;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858869449887744L);
        Iterator it = ᲇᛲᛲᛳ().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲀᛷᛶᛳ) next).ᲀᛵᛵᲁ(), str)) {
                return (ᲀᛷᛶᛳ) next;
            }
        }
        next = null;
        return (ᲀᛷᛶᛳ) next;
    }

    public static List ᲈᛵᲇᛶ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᲁᲇᛸᛲ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[180]);
        int length = str.length();
        List list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (length == 0) {
            return list;
        }
        try {
            List list2 = (List) ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str, new ᛴᛵᲈᛶ().ᲈᛵᲇᛶ);
            if (list2 != null) {
                list = list2;
            }
        } catch (Exception e) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858547327340544L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
        }
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        String str3 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ᲈᛶᛶᛱ r4 = (ᲈᛶᛶᛱ) obj;
            String str4 = r4.ᲁᲈᲁᛶ();
            if (str4 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲁᲈᲁᛶ(), str3)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
