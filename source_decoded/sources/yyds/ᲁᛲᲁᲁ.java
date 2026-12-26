package yyds;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᲁᲁ {
    public static final ᲁᛲᲁᲁ ᲈᛵᲇᛶ = new ᲁᛲᲁᲁ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, (ᛱᛲᛱᛷ) null, (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 127));
    public final ᲇᛱᛶᛸ ᛶᛴᛵᲁ;

    public ᲁᛲᲁᲁ(ᲇᛱᛶᛸ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᲁᛲᲁᲁ) && ((ᲁᛲᲁᲁ) obj).ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        if (equals(ᲈᛵᲇᛶ)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        ᲇᛱᛶᛸ r3 = this.ᛶᛴᛵᲁ;
        ᲀᛶᛴᛴ r1 = r3.ᛶᛴᛵᲁ;
        sb.append(r1 != null ? r1.toString() : null);
        sb.append(",\nSlide - ");
        ᛴᛳᛲᲈ r2 = r3.ᲈᛵᲇᛶ;
        sb.append(r2 != null ? r2.toString() : null);
        sb.append(",\nShrink - ");
        ᛱᛲᛱᛷ r4 = r3.ᲇᛲᛲᛳ;
        sb.append(r4 != null ? r4.toString() : null);
        sb.append(",\nScale - ");
        ᛶᛵᲇᛲ r5 = r3.ᛸᛲᛵᲁ;
        sb.append(r5 != null ? r5.toString() : null);
        return sb.toString();
    }

    public final ᲁᛲᲁᲁ ᛶᛴᛵᲁ(ᲁᛲᲁᲁ r9) {
        ᲇᛱᛶᛸ r10 = r9.ᛶᛴᛵᲁ;
        ᲀᛶᛴᛴ r2 = r10.ᛶᛴᛵᲁ;
        ᲇᛱᛶᛸ r8 = this.ᛶᛴᛵᲁ;
        if (r2 == null) {
            r2 = r8.ᛶᛴᛵᲁ;
        }
        ᛴᛳᛲᲈ r3 = r10.ᲈᛵᲇᛶ;
        if (r3 == null) {
            r3 = r8.ᲈᛵᲇᛶ;
        }
        ᛱᛲᛱᛷ r4 = r10.ᲇᛲᛲᛳ;
        if (r4 == null) {
            r4 = r8.ᲇᛲᛲᛳ;
        }
        ᛶᛵᲇᛲ r5 = r10.ᛸᛲᛵᲁ;
        if (r5 == null) {
            r5 = r8.ᛸᛲᛵᲁ;
        }
        Map map = r8.ᛴᛱᛲᛵ;
        Map map2 = r10.ᛴᛱᛲᛵ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new ᲁᛲᲁᲁ(new ᲇᛱᛶᛸ(r2, r3, r4, r5, linkedHashMap, 32));
    }
}
