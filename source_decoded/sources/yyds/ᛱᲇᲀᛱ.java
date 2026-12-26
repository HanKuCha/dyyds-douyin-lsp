package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᲇᲀᛱ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            r1.ᲇᲈᛱᛵ();
        } else {
            r1.ᲇᲀᛴᛸ(number.toString());
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r2) throws IOException {
        if (r2.ᛷᲀᛴᛱ() != 9) {
            return Long.valueOf(r2.ᲇᲀᛴᛸ());
        }
        r2.ᲀᲈᛳᲁ();
        return null;
    }
}
