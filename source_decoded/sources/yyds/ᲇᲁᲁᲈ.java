package yyds;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᲁᲈ implements ᛱᲈᲇᛳ {
    public final ᛸᛴᛵᲈ ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᲇᲁᲁᲈ) && this.ᛶᛴᛵᲁ.equals(((ᲇᲁᲁᲈ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "Album(photos=" + this.ᛶᛴᛵᲁ + ')';
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᛶᛴᛵᲁ() {
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = this.ᛶᛴᛵᲁ.listIterator(0);
        while (true) {
            ᲇᛵᲈᛸ r2 = (ᲇᛵᲈᛸ) listIterator;
            if (!r2.hasNext()) {
                return ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "\n", null, null, null, 62);
            }
            ᛲᛶᛵᲁ r3 = (ᛲᛶᛵᲁ) r2.next();
            String[] strArr = {r3.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ};
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 2; i++) {
                String str = strArr[i];
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            ᲁᛱᛶᛶ.ᛳᲁᲇ(arrayList2, arrayList);
        }
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }

    public ᲇᲁᲁᲈ(ᛸᛴᛵᲈ r4) {
        this.ᛶᛴᛵᲁ = r4;
        this.ᲈᛵᲇᛶ = "图集 · " + r4.ᛶᛴᛵᲁ() + " 项";
    }
}
