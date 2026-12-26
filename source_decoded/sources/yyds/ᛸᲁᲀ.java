package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᲁᲀ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            r3.ᲇᲈᛱᛵ();
        } else {
            r3.ᛶᛱᛳᛸ(number.shortValue());
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        if (r4.ᛷᲀᛴᛱ() == 9) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        try {
            int i = r4.ᛳᲈᲁᛲ();
            if (i <= 65535 && i >= -32768) {
                return Short.valueOf((short) i);
            }
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Lossy conversion from ", i, " to short; at path ");
            sb.append(r4.ᛲᛴᲁᛷ(true));
            throw new ᲁᛶᲇᛲ(sb.toString());
        } catch (NumberFormatException e) {
            throw new ᲁᛶᲇᛲ(e);
        }
    }
}
