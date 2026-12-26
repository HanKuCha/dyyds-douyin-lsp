package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲈᛱᛷ {
    public static final ArrayList ᛶᛴᛵᲁ = new ArrayList();

    public static void ᛶᛴᛵᲁ(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((ᲁᛱᛴᛵ) it.next()).ᲀᛵᛵᲁ();
            ArrayList arrayList2 = ᛶᛴᛵᲁ;
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!ᲈᲀᛳᛷ.ᲈᛴᛱᲇ(str, (String) it2.next()));
            }
            arrayList2.add(str);
        }
    }
}
