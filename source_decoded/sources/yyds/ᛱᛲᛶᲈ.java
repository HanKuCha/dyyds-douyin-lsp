package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛶᲈ {
    public final String ᛶᛴᛵᲁ;
    public final ArrayList ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final ArrayList ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛱᛲᛶᲈ(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = arrayList;
        this.ᲇᛸᛵᛶ = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛲᛶᲈ)) {
            return false;
        }
        ᛱᛲᛶᲈ r3 = (ᛱᛲᛶᲈ) obj;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ)) {
            return this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲇᛸᛵᛶ.hashCode() + ((this.ᛸᛲᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲀᛳᲈ.ᲀᲈᛳᲁ("\n            |ForeignKey {\n            |   referenceTable = '" + this.ᛶᛴᛵᲁ + "',\n            |   onDelete = '" + this.ᲈᛵᲇᛶ + "',\n            |   onUpdate = '" + this.ᲇᛲᛲᛳ + "',\n            |   columnNames = {" + ᛱᛶᲀᲁ.ᲈᛴᛱᲇ(ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(this.ᛸᛲᛵᲁ)) + "\n            |   referenceColumnNames = {" + ᛱᛶᲀᲁ.ᛸᛴᲈᛳ(ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(this.ᲇᛸᛵᛶ)) + "\n            |}\n        "));
    }
}
