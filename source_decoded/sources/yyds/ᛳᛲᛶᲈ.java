package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛶᲈ {
    public final int ᛶᛴᛵᲁ;
    public static final ᛳᛲᛶᲈ ᲈᛵᲇᛶ = new ᛳᛲᛶᲈ(0);
    public static final ᛳᛲᛶᲈ ᲇᛲᛲᛳ = new ᛳᛲᛶᲈ(1);

    public ᛳᛲᛶᲈ(int i) {
        this.ᛶᛴᛵᲁ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛳᛲᛶᲈ) {
            return this.ᛶᛴᛵᲁ == ((ᛳᛲᛶᲈ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ;
    }

    public final String toString() {
        int i = this.ᛶᛴᛵᲁ;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("TextDecoration["), ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
