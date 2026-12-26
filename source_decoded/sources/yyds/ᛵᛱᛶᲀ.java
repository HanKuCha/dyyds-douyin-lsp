package yyds;

import java.lang.ref.Reference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛱᛶᲀ {
    public static final ArrayList ᛶᛴᛵᲁ = new ArrayList();

    public static synchronized boolean ᛶᛴᛵᲁ(String str) {
        ᛷᛷᲈᛸ r2;
        for (Reference reference : ᛶᛴᛵᲁ) {
            if (reference != null && (r2 = (ᛷᛷᲈᛸ) reference.get()) != null && str.equals(r2.ᛲᛲᛸᲈ) && r2.ᛴᛱᛲᛵ) {
                return true;
            }
        }
        return false;
    }

    public static synchronized ArrayList ᲈᛵᲇᛶ(String str) {
        ArrayList arrayList;
        ᛷᛷᲈᛸ r3;
        arrayList = new ArrayList(1);
        for (Reference reference : ᛶᛴᛵᲁ) {
            if (reference != null && (r3 = (ᛷᛷᲈᛸ) reference.get()) != null && str.equals(r3.ᛲᛲᛸᲈ)) {
                arrayList.add(r3);
            }
        }
        return arrayList;
    }
}
