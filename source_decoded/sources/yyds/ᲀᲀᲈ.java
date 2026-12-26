package yyds;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᲈ implements ᛶᛶᲈᛱ {
    @Override // yyds.ᛶᛶᲈᛱ
    public final ᛷᛴᛱᲈ ᛴᛱᛲᛵ(SSLSocket sSLSocket) {
        return new ᛸᛷᛱᛴ();
    }

    @Override // yyds.ᛶᛶᲈᛱ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return ᛸᛷᛱᛴ.ᲈᛵᲇᛶ && Conscrypt.isConscrypt(sSLSocket);
    }
}
