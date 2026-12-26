package yyds;

import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛶᛵ {
    public final String ᛶᛴᛵᲁ;
    public final AbstractSet ᛸᛲᛵᲁ;
    public final AbstractSet ᲇᛲᛲᛳ;
    public final Map ᲈᛵᲇᛶ;

    public ᲁᛴᛶᛵ(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = map;
        this.ᲇᛲᛲᛳ = abstractSet;
        this.ᛸᛲᛵᲁ = abstractSet2;
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛴᛶᛵ)) {
            return false;
        }
        ᲁᛴᛶᛵ r3 = (ᲁᛴᛶᛵ) obj;
        if (!this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) || !this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ)) {
            return false;
        }
        AbstractSet abstractSet2 = this.ᛸᛲᛵᲁ;
        if (abstractSet2 == null || (abstractSet = r3.ᛸᛲᛵᲁ) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append("',\n            |    columns = {");
        sb.append(ᛱᛶᲀᲁ.ᲇᲈᛱᛵ(ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(this.ᲈᛵᲇᛶ.values(), new ᲇᛴᲇᛵ((byte) 2))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(ᛱᛶᲀᲁ.ᲇᲈᛱᛵ(this.ᲇᛲᛲᛳ));
        sb.append("\n            |    indices = {");
        AbstractSet abstractSet = this.ᛸᛲᛵᲁ;
        sb.append(ᛱᛶᲀᲁ.ᲇᲈᛱᛵ(abstractSet != null ? ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(abstractSet, new ᲇᛴᲇᛵ((byte) 3)) : ᛶᛳᛲᲇ.ᛴᛱᛲᛵ));
        sb.append("\n            |}\n        ");
        return ᲀᛳᲈ.ᲀᲈᛳᲁ(sb.toString());
    }
}
