package yyds;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᲇᛲ extends ArrayList implements ᲈᛵᲈᲀ, ᛵᛲᛶ {
    public static void ᛴᛱᛲᛵ(List list, StringBuilder sb, ᛱᛳᛳᛶ r5) {
        r5.getClass();
        sb.append('[');
        boolean z = true;
        for (Object obj : list) {
            if (z) {
                z = false;
            } else {
                sb.append(',');
            }
            if (obj == null) {
                sb.append("null");
            } else {
                ᛱᛸᛸ.ᛶᛴᛵᲁ(obj, sb, r5);
            }
        }
        sb.append(']');
    }

    public static String ᲇᛸᛵᛶ(List list, ᛱᛳᛳᛶ r2) {
        StringBuilder sb = new StringBuilder();
        try {
            ᛴᛱᛲᛵ(list, sb, r2);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    @Override // java.util.AbstractCollection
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
