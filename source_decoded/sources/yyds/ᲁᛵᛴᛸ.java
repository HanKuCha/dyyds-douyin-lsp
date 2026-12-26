package yyds;

import java.net.ProxySelector;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛴᛸ {
    public final int ᛲᛲᛸᲈ;
    public final ᛳᲁᛶᲁ ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public final boolean ᛵᛷᛶ;
    public final ᛶᛵᲈ ᛵᲇᛴᲇ;
    public final ᲈᲈᛴᲈ ᛶᛲᲁᲀ;
    public final ᛸᛸᲇᛴ ᛶᛴᛵᲁ;
    public final ᛶᲀᛸᛱ ᛷᲈᛸᲀ;
    public final ᲀᲇᲈ ᛸᛲᛵᲁ;
    public final ᛳᲁᛶᲁ ᛸᛳᛱᛷ;
    public final SocketFactory ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public final ᛶᲈᲈᲇ ᲀᛵᛵᲁ;
    public final HostnameVerifier ᲁᛱᲇᛳ;
    public final SSLSocketFactory ᲁᛵᲀᛵ;
    public final ᛴᛶᛲᲀ ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final ᛵᛳᛴᛳ ᲇᛸᛵᛶ;
    public final ProxySelector ᲇᲈᛱᛵ;
    public final ArrayList ᲈᛵᲇᛶ;
    public final X509TrustManager ᲈᛶᛱᛳ;

    public ᲁᛵᛴᛸ(ᛸᛸᲇᛴ r1, ArrayList arrayList, int i, ᲀᲇᲈ r4, ᛵᛳᛴᛳ r5, int i2, int i3, int i4, ᛳᲁᛶᲁ r9, ᛶᲈᲈᲇ r10, ᛶᲀᛸᛱ r11, ᛴᛶᛲᲀ r12, ᲈᲈᛴᲈ r13, HostnameVerifier hostnameVerifier, ᛳᲁᛶᲁ r15, ProxySelector proxySelector, boolean z, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager, ᛶᛵᲈ r21) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = i3;
        this.ᲁᲈᲁᛶ = i4;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
        this.ᛷᲈᛸᲀ = r11;
        this.ᲁᲈᛳᛸ = r12;
        this.ᛶᛲᲁᲀ = r13;
        this.ᲁᛱᲇᛳ = hostnameVerifier;
        this.ᛲᛴᲁᛷ = r15;
        this.ᲇᲈᛱᛵ = proxySelector;
        this.ᛵᛷᛶ = z;
        this.ᛸᛳᛶᲁ = socketFactory;
        this.ᲁᛵᲀᛵ = sSLSocketFactory;
        this.ᲈᛶᛱᛳ = x509TrustManager;
        this.ᛵᲇᛴᲇ = r21;
    }

    public static ᲁᛵᛴᛸ ᛶᛴᛵᲁ(ᲁᛵᛴᛸ r24, int i, ᲀᲇᲈ r26, ᛵᛳᛴᛳ r27, int i2) {
        return new ᲁᛵᛴᛸ(r24.ᛶᛴᛵᲁ, r24.ᲈᛵᲇᛶ, (i2 & 1) != 0 ? r24.ᲇᛲᛲᛳ : i, (i2 & 2) != 0 ? r24.ᛸᛲᛵᲁ : r26, (i2 & 4) != 0 ? r24.ᲇᛸᛵᛶ : r27, r24.ᛴᛱᛲᛵ, r24.ᛲᛲᛸᲈ, r24.ᲁᲈᲁᛶ, r24.ᛸᛳᛱᛷ, r24.ᲀᛵᛵᲁ, r24.ᛷᲈᛸᲀ, r24.ᲁᲈᛳᛸ, r24.ᛶᛲᲁᲀ, r24.ᲁᛱᲇᛳ, r24.ᛲᛴᲁᛷ, r24.ᲇᲈᛱᛵ, r24.ᛵᛷᛶ, r24.ᛸᛳᛶᲁ, r24.ᲁᛵᲀᛵ, r24.ᲈᛶᛱᛳ, r24.ᛵᲇᛴᲇ);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final yyds.ᛸᲈᛸᛷ ᲈᛵᲇᛶ(yyds.ᛵᛳᛴᛳ r48) {
        /*
            Method dump skipped, instruction units count: 2062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲁᛵᛴᛸ.ᲈᛵᲇᛶ(yyds.ᛵᛳᛴᛳ):yyds.ᛸᲈᛸᛷ");
    }
}
