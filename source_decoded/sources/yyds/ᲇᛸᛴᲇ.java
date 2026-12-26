package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛸᛴᲇ extends ᲇᲇᲈᛵ {
    public static ArrayList ᛲᲁᛷᛶ(ᲁᛳᛷᛲ r2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = r2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static ᛶᛱᛸᲇ ᛳᛱᲈᛳ(ᲁᛳᛷᛲ r3, ᲁᛳᛷᛲ r4) {
        ᲁᛳᛷᛲ r5 = ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(new ᲁᛳᛷᛲ[]{r3, r4});
        ᛴᲈᛶᛱ r0 = new ᛴᲈᛶᛱ((byte) 1);
        if (!(r5 instanceof ᛶᲁᛵᛷ)) {
            return new ᛶᛱᛸᲇ(r5, new ᛵᲈᛵᛷ((byte) 22), r0);
        }
        ᛶᲁᛵᛷ r6 = (ᛶᲁᛵᛷ) r5;
        return new ᛶᛱᛸᲇ(r6.ᛶᛴᛵᲁ, r6.ᲈᛵᲇᛶ, r0);
    }

    public static Object ᛳᲁᲇ(ᲈᛶᛴᲁ r1) {
        ᛵᛱᲇᲇ r0 = new ᛵᛱᲇᲇ(r1);
        if (r0.hasNext()) {
            return r0.next();
        }
        return null;
    }

    public static ᲈᛶᛴᲁ ᛴᛸᲁᛷ(ᲁᛳᛷᛲ r2) {
        return ᛶᛵ(r2, new ᛴᲈᛶᛱ((byte) 2));
    }

    public static ᛶᛱᛸᲇ ᛶᛱᛸᛲ(ᲁᛳᛷᛲ r2, ᲀᛸᲁᛱ r3) {
        return new ᛶᛱᛸᲇ(r2, r3, ᛸᛷᲇᛸ.ᛶᛲᲁᲀ);
    }

    public static ᲈᛶᛴᲁ ᛶᛵ(ᲁᛳᛷᛲ r2, ᲀᛸᲁᛱ r3) {
        return new ᲈᛶᛴᲁ(r2, false, r3);
    }

    public static String ᛶᛷᛷᛶ(ᲁᛳᛷᛲ r5, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : r5) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            ᛳᲁᛲᲁ.ᛴᛱᛲᛵ(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object ᛷᲀᛸᛶ(ᲁᛳᛷᛲ r1) {
        Iterator it = r1.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static List ᛷᲇᛲᛷ(ᲁᛳᛷᛲ r2) {
        Iterator it = r2.iterator();
        if (!it.hasNext()) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static ᲁᛳᛷᛲ ᛸᛲᲁᲀ(Object obj, ᲀᛸᲁᛱ r4) {
        return obj == null ? ᲁᲀ.ᛶᛴᛵᲁ : new ᲇᲈᲇᛴ(new ᛷᲀᛴᛱ(obj, (byte) 24), r4, (byte) 1);
    }

    public static ᲈᛶᛴᲁ ᲀᛱᛶ(ᲁᛳᛷᛲ r1, ᲀᛸᲁᛱ r2) {
        return ᛴᛸᲁᛷ(new ᛶᲁᛵᛷ(r1, r2));
    }

    public static Set ᲀᛷᛲᲈ(ᲁᛳᛷᛲ r2) {
        Iterator it = r2.iterator();
        if (!it.hasNext()) {
            return ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singleton(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    public static ᲈᛶᛴᲁ ᲁᛳᛵᲀ(ᲁᛳᛷᛲ r2, ᲀᛸᲁᛱ r3) {
        return new ᲈᛶᛴᲁ(r2, true, r3);
    }

    public static ᲁᛳᛷᛲ ᲇᛳᛸᛱ(ᲁᛳᛷᛲ r1, int i) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ᲁᲀ.ᛶᛴᛵᲁ;
        }
        return r1 instanceof ᛸᛱᛴᛱ ? ((ᛸᛱᛴᛱ) r1).ᛶᛴᛵᲁ(i) : new ᲀᲀᛸᛳ(r1, i);
    }
}
