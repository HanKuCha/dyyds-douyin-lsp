package yyds;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛳᛵ {
    public final ᲇᛱᛶᛸ ᛶᛴᛵᲁ;
    public static final ᛶᛱᛳᛵ ᲈᛵᲇᛶ = new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, (ᛱᛲᛱᛷ) null, (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 127));
    public static final ᛶᛱᛳᛵ ᲇᛲᛲᛳ = new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, (ᛱᛲᛱᛷ) null, (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 95));

    public ᛶᛱᛳᛵ(ᲇᛱᛶᛸ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛶᛱᛳᛵ) && ((ᛶᛱᛳᛵ) obj).ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        if (equals(ᲈᛵᲇᛶ)) {
            return "ExitTransition.None";
        }
        if (equals(ᲇᛲᛲᛳ)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(r3.ᲇᛸᛵᛶ);
        return sb.toString();
    }

    public final ᛶᛱᛳᛵ ᛶᛴᛵᲁ(ᛶᛱᛳᛵ r9) {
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
        boolean z = r10.ᲇᛸᛵᛶ || r8.ᲇᛸᛵᛶ;
        Map map = r8.ᛴᛱᛲᛵ;
        Map map2 = r10.ᛴᛱᛲᛵ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ(r2, r3, r4, r5, z, linkedHashMap));
    }
}
