package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛵᲀ {
    public final float ᛶᛴᛵᲁ;
    public final ArrayList ᛸᛲᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public float ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛱᛵᲀ)) {
            return false;
        }
        ᛲᛱᛵᲀ r3 = (ᛲᛱᛵᲀ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) == 0 && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && Float.compare(this.ᲇᛸᛵᛶ, r3.ᲇᛸᛵᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲇᛸᛵᛶ) + ((this.ᛸᛲᛵᲁ.hashCode() + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatrixColumn(x=");
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛶᛴᛵᲁ, -402305836388352L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -402327311224832L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛲᛲᛳ, -402365965930496L);
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", opacity=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲇᛸᛵᛶ, ')');
    }

    public ᛲᛱᛵᲀ(float f, float f2, float f3, ArrayList arrayList, float f4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = arrayList;
        this.ᲇᛸᛵᛶ = f4;
    }
}
