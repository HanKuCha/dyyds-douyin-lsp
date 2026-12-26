package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲁᛳ extends ᛲᛶᛴᲇ {
    public final ArrayList ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᛴᲁᛳ(ᛲᛶᛴᲇ r2) {
        ArrayList arrayList = new ArrayList();
        this.ᛶᛴᛵᲁ = arrayList;
        arrayList.add(r2);
        arrayList.add(null);
        this.ᲈᛵᲇᛶ = 2;
    }

    public final String toString() {
        String str;
        int i = this.ᲈᛵᲇᛶ;
        if (i == 1) {
            str = "&&";
        } else if (i == 2) {
            str = "!";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "||";
        }
        return ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("(", ᛵᛳᲁᲈ.ᲇᲈᛱᛵ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(" ", str, " "), "", this.ᛶᛴᛵᲁ), ")");
    }

    @Override // yyds.ᛶᲈᛷᛴ
    public final boolean ᛶᛴᛵᲁ(ᲈᛱᛶ r5) {
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        if (i == 3) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((ᛲᛶᛴᲇ) it.next()).ᛶᛴᛵᲁ(r5)) {
                    return true;
                }
            }
            return false;
        }
        if (i != 1) {
            return !((ᛲᛶᛴᲇ) arrayList.get(0)).ᛶᛴᛵᲁ(r5);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((ᛲᛶᛴᲇ) it2.next()).ᛶᛴᛵᲁ(r5)) {
                return false;
            }
        }
        return true;
    }

    public ᛸᛴᲁᛳ(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.ᛶᛴᛵᲁ = arrayList2;
        arrayList2.addAll(arrayList);
        this.ᲈᛵᲇᛶ = i;
    }
}
