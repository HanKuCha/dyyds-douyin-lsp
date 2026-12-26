package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᛶᲁᛱ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Character ch = (Character) obj;
        r1.ᲇᲀᛴᛸ(ch == null ? null : String.valueOf(ch));
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r5) throws IOException {
        if (r5.ᛷᲀᛴᛱ() == 9) {
            r5.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r5.ᛵᛸᛵᛴ();
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Expecting character, got: ", str, "; at ");
        sb.append(r5.ᛲᛴᲁᛷ(true));
        throw new ᲁᛶᲇᛲ(sb.toString());
    }
}
