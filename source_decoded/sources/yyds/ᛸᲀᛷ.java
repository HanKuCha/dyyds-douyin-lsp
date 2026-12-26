package yyds;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛷ implements ᛷᛴᛱᲈ {
    public static final ᛸᛴᛸᲀ ᛶᛴᛵᲁ = new ᛸᛴᛸᲀ();
    public static final boolean ᲈᛵᲇᛶ;

    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, ᛷᛴᛱᲀ.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        ᲈᛵᲇᛶ = z;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, String str, List list, ᲈᲇᛱᲈ r4) {
        if (ᲇᛲᛲᛳ(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            parameters.setApplicationProtocols((String[]) ᲀᛷᲇᛵ.ᛸᛳᛶᲁ(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᛸᛲᛵᲁ() {
        return ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return false;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final String ᲈᛵᲇᛶ(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }
}
