package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛲᲁ {
    public final String ᛶᛴᛵᲁ;
    public final List ᛸᛲᛵᲁ;
    public final List ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public ᛸᲈᛲᲁ(String str, boolean z, List list, List list2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = list;
        this.ᛸᛲᛵᲁ = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.ᛸᛲᛵᲁ = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛸᲈᛲᲁ) {
            ᛸᲈᛲᲁ r5 = (ᛸᲈᛲᲁ) obj;
            String str = r5.ᛶᛴᛵᲁ;
            if (this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ)) {
                String str2 = this.ᛶᛴᛵᲁ;
                return ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str2, "index_", false) ? ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.ᛶᛴᛵᲁ;
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((((ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.ᲈᛵᲇᛶ ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲀᛳᲈ.ᲀᲈᛳᲁ("\n            |Index {\n            |   name = '" + this.ᛶᛴᛵᲁ + "',\n            |   unique = '" + this.ᲈᛵᲇᛶ + "',\n            |   columns = {" + ᛱᛶᲀᲁ.ᲈᛴᛱᲇ(this.ᲇᛲᛲᛳ) + "\n            |   orders = {" + ᛱᛶᲀᲁ.ᛸᛴᲈᛳ(this.ᛸᛲᛵᲁ) + "\n            |}\n        "));
    }
}
