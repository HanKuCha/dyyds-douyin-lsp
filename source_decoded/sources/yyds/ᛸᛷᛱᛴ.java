package yyds;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛱᛴ implements ᛷᛴᛱᲈ {
    public static final ᲀᲀᲈ ᛶᛴᛵᲁ = new ᲀᲀᲈ();
    public static final boolean ᲈᛵᲇᛶ;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, ᛲᲁᛷᛱ.class.getClassLoader());
            if (Conscrypt.isAvailable() && ᛲᲁᛷᛱ.ᛶᛴᛵᲁ()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        ᲈᛵᲇᛶ = z;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, String str, List list, ᲈᲇᛱᲈ r4) {
        if (ᲇᛲᛲᛳ(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) ᲀᛷᲇᛵ.ᛸᛳᛶᲁ(list).toArray(new String[0]));
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᛸᛲᛵᲁ() {
        return ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final String ᲈᛵᲇᛶ(SSLSocket sSLSocket) {
        if (ᲇᛲᛲᛳ(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }
}
