package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛸᛵᲇ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Boolean bool = (Boolean) obj;
        r1.ᲇᲀᛴᛸ(bool == null ? "null" : bool.toString());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r2) throws IOException {
        if (r2.ᛷᲀᛴᛱ() != 9) {
            return Boolean.valueOf(r2.ᛵᛸᛵᛴ());
        }
        r2.ᲀᲈᛳᲁ();
        return null;
    }
}
