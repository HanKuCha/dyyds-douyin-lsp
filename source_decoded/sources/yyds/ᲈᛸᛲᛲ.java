package yyds;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛸᛲᛲ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        URI uri = (URI) obj;
        r1.ᲇᲀᛴᛸ(uri == null ? null : uri.toASCIIString());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r3) throws IOException {
        if (r3.ᛷᲀᛴᛱ() == 9) {
            r3.ᲀᲈᛳᲁ();
            return null;
        }
        try {
            String str = r3.ᛵᛸᛵᛴ();
            if (str.equals("null")) {
                return null;
            }
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new ᲁᛶᲇᛲ(e);
        }
    }
}
