package yyds;

import android.net.http.X509TrustManagerExtensions;
import android.os.StrictMode;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᛱᲁ {
    public static final List ᛱᛸᛷᛸ = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new ᛳᛲᲈᛸ[]{ᛳᛲᲈᛸ.ᲀᛵᛵᲁ, ᛳᛲᲈᛸ.ᲁᲈᲁᛶ});
    public static final List ᲇᛵᲀᛷ = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new ᛵᛱᲈᛶ[]{ᛵᛱᲈᛶ.ᲇᛸᛵᛶ, ᛵᛱᲈᛶ.ᛴᛱᛲᛵ});
    public final ᛳᲁᛶᲁ ᛲᛲᛸᲈ;
    public final SSLSocketFactory ᛲᛴᲁᛷ;
    public final ᛸᛴᲀᲈ ᛲᲀᛳᛶ;
    public final short ᛳᲈᲁᛲ;
    public final boolean ᛴᛱᛲᛵ;
    public final List ᛵᛷᛶ;
    public final ᛶᛵᲈ ᛵᲇᛴᲇ;
    public final int ᛶᛱᛳᛸ;
    public final ᛱᲇᛵ ᛶᛲᲁᲀ;
    public final ᛶᛴᛲᲀ ᛶᛴᛵᲁ;
    public final ᛷᲁᛱᛶ ᛷᲈᛸᲀ;
    public final ᲀᛳᛱᛴ ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public final List ᛸᛳᛶᲁ;
    public final int ᛸᛴᲈᛳ;
    public final ᛴᛶᛲᲀ ᲀᛵᛵᲁ;
    public final SocketFactory ᲁᛱᲇᛳ;
    public final ᛲᲇᲀᛲ ᲁᛵᛵᛶ;
    public final HostnameVerifier ᲁᛵᲀᛵ;
    public final ProxySelector ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final List ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ᛶᲀᛸᛱ ᲇᲀᛴᛸ;
    public final X509TrustManager ᲇᲈᛱᛵ;
    public final char ᲇᲈᛷᲈ;
    public final int ᲈᛴᛱᲇ;
    public final List ᲈᛵᲇᛶ;
    public final ᛶᲈᲈᲇ ᲈᛶᛱᛳ;

    /* JADX WARN: Type inference failed for: r1v8, types: [int, short] */
    public ᛷᛳᛱᲁ(ᛸᛴᛶᲇ r7) throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        ᛶᛵᲈ r0;
        this.ᛶᛴᛵᲁ = r7.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = ᲀᛶᛱᛵ.ᲀᛵᛵᲁ(r7.ᲇᛲᛲᛳ);
        this.ᲇᛲᛲᛳ = ᲀᛶᛱᛵ.ᲀᛵᛵᲁ(r7.ᛸᛲᛵᲁ);
        this.ᛸᛲᛵᲁ = r7.ᲇᛸᛵᛶ;
        this.ᲇᛸᛵᛶ = r7.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = r7.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = r7.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = r7.ᛸᛳᛱᛷ;
        this.ᛸᛳᛱᛷ = r7.ᲀᛵᛵᲁ;
        this.ᲀᛵᛵᲁ = r7.ᛷᲈᛸᲀ;
        this.ᛷᲈᛸᲀ = r7.ᲁᲈᛳᛸ;
        ProxySelector proxySelector = r7.ᛶᛲᲁᲀ;
        if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
            proxySelector = ᛷᛲᛶᛸ.ᛶᛴᛵᲁ;
        }
        this.ᲁᲈᛳᛸ = proxySelector;
        this.ᛶᛲᲁᲀ = r7.ᲁᛱᲇᛳ;
        this.ᲁᛱᲇᛳ = r7.ᛲᛴᲁᛷ;
        List list = r7.ᛸᛳᛶᲁ;
        this.ᛵᛷᛶ = list;
        this.ᛸᛳᛶᲁ = r7.ᲁᛵᲀᛵ;
        this.ᲁᛵᲀᛵ = r7.ᲈᛶᛱᛳ;
        this.ᛸᛴᲈᛳ = r7.ᲈᛴᛱᲇ;
        this.ᲈᛴᛱᲇ = r7.ᛶᛱᛳᛸ;
        this.ᛶᛱᛳᛸ = r7.ᲇᲈᛷᲈ;
        this.ᲇᲈᛷᲈ = r7.ᛳᲈᲁᛲ;
        this.ᛳᲈᲁᛲ = r7.ᛲᲀᛳᛶ;
        ᛸᛴᲀᲈ r1 = r7.ᲁᛵᛵᛶ;
        this.ᛲᲀᛳᛶ = r1 == null ? new ᛸᛴᲀᲈ((byte) 5) : r1;
        ᛲᲇᲀᛲ r2 = r7.ᲇᲀᛴᛸ;
        this.ᲁᛵᛵᛶ = r2 == null ? ᛲᲇᲀᛲ.ᲁᲈᛳᛸ : r2;
        ᛶᲀᛸᛱ r3 = r7.ᲈᛵᲇᛶ;
        if (r3 == null) {
            r3 = new ᛶᲀᛸᛱ((byte) 11);
            r7.ᲈᛵᲇᛶ = r3;
        }
        this.ᲇᲀᛴᛸ = r3;
        if (list != null && list.isEmpty()) {
            this.ᛲᛴᲁᛷ = null;
            this.ᛵᲇᛴᲇ = null;
            this.ᲇᲈᛱᛵ = null;
            this.ᲈᛶᛱᛳ = ᛶᲈᲈᲇ.ᲇᛲᛲᛳ;
            r0 = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.ᛲᛴᲁᛷ = null;
                this.ᛵᲇᛴᲇ = null;
                this.ᲇᲈᛱᛵ = null;
                this.ᲈᛶᛱᛳ = ᛶᲈᲈᲇ.ᲇᛲᛲᛳ;
                r0 = null;
                break;
            }
            if (((ᛵᛱᲈᛶ) it.next()).ᛶᛴᛵᲁ) {
                SSLSocketFactory sSLSocketFactory = r7.ᲇᲈᛱᛵ;
                if (sSLSocketFactory != null) {
                    this.ᛲᛴᲁᛷ = sSLSocketFactory;
                    r0 = r7.ᛸᛴᲈᛳ;
                    this.ᛵᲇᛴᲇ = r0;
                    this.ᲇᲈᛱᛵ = r7.ᛵᛷᛶ;
                    ᛶᲈᲈᲇ r8 = r7.ᛵᲇᛴᲇ;
                    this.ᲈᛶᛱᛳ = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᲈᛵᲇᛶ, r0) ? r8 : new ᛶᲈᲈᲇ(r8.ᛶᛴᛵᲁ, r0);
                    break;
                }
                ᛴᛸᲈᲀ r4 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        this.ᲇᲈᛱᛵ = x509TrustManager;
                        ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
                        try {
                            StrictMode.noteSlowCall("newSSLContext");
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.ᛲᛴᲁᛷ = sSLContext.getSocketFactory();
                            ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
                            try {
                                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
                            } catch (IllegalArgumentException unused) {
                                x509TrustManagerExtensions = null;
                            }
                            ᛴᛴᛶᛴ r5 = x509TrustManagerExtensions != null ? new ᛴᛴᛶᛴ(x509TrustManager, x509TrustManagerExtensions) : null;
                            if (r5 != null) {
                                r0 = r5;
                            } else {
                                StrictMode.noteSlowCall("buildTrustRootIndex");
                                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                                r0 = new ᛷᛸᲀ(new ᲁᛴᲈᲁ((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
                            }
                            this.ᛵᲇᛴᲇ = r0;
                            ᛶᲈᲈᲇ r9 = r7.ᛵᲇᛴᲇ;
                            this.ᲈᛶᛱᛳ = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᲈᛵᲇᛶ, r0) ? r9 : new ᛶᲈᲈᲇ(r9.ᛶᛴᛵᲁ, r0);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("Unexpected default trust managers: ".concat(Arrays.toString(trustManagers)));
                throw null;
            }
        }
        X509TrustManager x509TrustManager2 = this.ᲇᲈᛱᛵ;
        SSLSocketFactory sSLSocketFactory2 = this.ᛲᛴᲁᛷ;
        List list2 = this.ᲇᛲᛲᛳ;
        List list3 = this.ᲈᛵᲇᛶ;
        if (list3.contains(null)) {
            ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(list3, "Null interceptor: ");
            throw null;
        }
        if (list2.contains(null)) {
            ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.ᛵᛷᛶ;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ᛵᛱᲈᛶ) it2.next()).ᛶᛴᛵᲁ) {
                    if (sSLSocketFactory2 == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("sslSocketFactory == null");
                        throw null;
                    }
                    if (r0 == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager2 == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("x509TrustManager == null");
                        throw null;
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            throw null;
        }
        if (r0 != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            throw null;
        }
        if (x509TrustManager2 != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            throw null;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, ᛶᲈᲈᲇ.ᲇᛲᛲᛳ)) {
            return;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
        throw null;
    }

    public final ᛸᛸᲇᛴ ᛶᛴᛵᲁ(ᛵᛳᛴᛳ r2) {
        return new ᛸᛸᲇᛴ(this, r2);
    }
}
