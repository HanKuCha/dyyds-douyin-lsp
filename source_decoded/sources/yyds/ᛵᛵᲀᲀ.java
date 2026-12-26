package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛵᛵᲀᲀ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            r3.ᲇᲈᛱᛵ();
        } else {
            r3.ᛶᛱᛳᛸ(number.longValue());
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r2) throws IOException {
        if (r2.ᛷᲀᛴᛱ() == 9) {
            r2.ᲀᲈᛳᲁ();
            return null;
        }
        try {
            return Long.valueOf(r2.ᲇᲀᛴᛸ());
        } catch (NumberFormatException e) {
            throw new ᲁᛶᲇᛲ(e);
        }
    }
}
