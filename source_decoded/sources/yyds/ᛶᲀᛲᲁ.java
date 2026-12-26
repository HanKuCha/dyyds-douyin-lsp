package yyds;

import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᲀᛲᲁ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        Locale locale = (Locale) obj;
        r1.ᲇᲀᛴᛸ(locale == null ? null : locale.toString());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        if (r4.ᛷᲀᛴᛱ() == 9) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(r4.ᛵᛸᛵᛴ(), "_");
        String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        if (strNextToken2 == null && strNextToken3 == null) {
            return new Locale(strNextToken);
        }
        return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
    }
}
