package yyds;

import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᛴᲀᲇ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        r1.ᲇᲀᛴᛸ(inetAddress == null ? null : inetAddress.getHostAddress());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r2) throws IOException {
        if (r2.ᛷᲀᛴᛱ() != 9) {
            return InetAddress.getByName(r2.ᛵᛸᛵᛴ());
        }
        r2.ᲀᲈᛳᲁ();
        return null;
    }
}
