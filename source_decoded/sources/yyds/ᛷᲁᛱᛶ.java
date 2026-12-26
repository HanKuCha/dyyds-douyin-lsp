package yyds;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᛱᛶ implements ᲈᲈᛴᲈ {
    public final String toString() {
        return "Dns.SYSTEM";
    }

    @Override // yyds.ᲈᲈᛴᲈ
    public final List ᛶᛴᛵᲁ(String str) throws UnknownHostException {
        ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
        try {
            return ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(InetAddress.getAllByName(str));
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    @Override // yyds.ᲈᲈᛴᲈ
    public final ᛲᛷᛸᛴ ᲈᛵᲇᛶ(ᛱᛲᲈᛲ r1) {
        ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
        return ᲈᛶᛴᛴ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r1);
    }
}
