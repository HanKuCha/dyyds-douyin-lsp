package yyds;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛱᲀ extends HashMap implements ᲈᛵᲈᲀ, ᛵᛲᛶ {
    public static void ᛴᛱᛲᛵ(Map map, StringBuilder sb, ᛱᛳᛳᛶ r6) {
        r6.getClass();
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null || !r6.ᛶᛴᛵᲁ) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                ᛸᛴᲇ.ᛸᛲᲁᲀ(entry.getKey().toString(), value, sb, r6);
            }
        }
        sb.append('}');
    }

    public static String ᲇᛸᛵᛶ(Map map, ᛱᛳᛳᛶ r2) {
        StringBuilder sb = new StringBuilder();
        try {
            ᛴᛱᛲᛵ(map, sb, r2);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return ᲇᛸᛵᛶ(this, ᛱᛸᛸ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᲈᛵᲈᲀ
    public final String ᛶᛴᛵᲁ(ᛱᛳᛳᛶ r1) {
        return ᲇᛸᛵᛶ(this, r1);
    }

    @Override // yyds.ᛶᛷᛴᛶ
    public final void ᛸᛲᛵᲁ(StringBuilder sb) {
        ᛴᛱᛲᛵ(this, sb, ᛱᛸᛸ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᲀᲁᛳᛴ
    public final String ᲇᛲᛲᛳ() {
        return ᲇᛸᛵᛶ(this, ᛱᛸᛸ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛵᛲᛶ
    public final void ᲈᛵᲇᛶ(StringBuilder sb, ᛱᛳᛳᛶ r2) {
        ᛴᛱᛲᛵ(this, sb, r2);
    }
}
