package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᲀᛳᛶ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            r1.ᲇᲈᛱᛵ();
            return;
        }
        r1.ᲇᛵᲀᛷ();
        r1.ᲈᛵᲇᛶ();
        r1.ᛴᛱᛲᛵ.write(bool.booleanValue() ? "true" : "false");
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r2) throws IOException {
        int i = r2.ᛷᲀᛴᛱ();
        if (i != 9) {
            return i == 6 ? Boolean.valueOf(Boolean.parseBoolean(r2.ᛵᛸᛵᛴ())) : Boolean.valueOf(r2.ᛸᛴᲈᛳ());
        }
        r2.ᲀᲈᛳᲁ();
        return null;
    }
}
