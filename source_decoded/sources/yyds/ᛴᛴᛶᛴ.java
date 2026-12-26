package yyds;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛶᛴ extends ᛶᛵᲈ {
    public final X509TrustManagerExtensions ᛴᛱᛲᛵ;
    public final X509TrustManager ᲇᛸᛵᛶ;

    public ᛴᛴᛶᛴ(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.ᲇᛸᛵᛶ = x509TrustManager;
        this.ᛴᛱᛲᛵ = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛴᛴᛶᛴ) && ((ᛴᛴᛶᛴ) obj).ᲇᛸᛵᛶ == this.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return System.identityHashCode(this.ᲇᛸᛵᛶ);
    }

    @Override // yyds.ᛶᛵᲈ
    public final List ᲇᛸᛵᛶ(String str, List list) throws SSLPeerUnverifiedException {
        try {
            return this.ᛴᛱᛲᛵ.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
