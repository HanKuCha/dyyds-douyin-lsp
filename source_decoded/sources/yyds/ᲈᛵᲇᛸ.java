package yyds;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᲇᛸ {
    public final ProxySelector ᛲᛲᛸᲈ;
    public final ᛳᲁᛶᲁ ᛴᛱᛲᛵ;
    public final ᲈᲈᛴᲈ ᛶᛴᛵᲁ;
    public final HostnameVerifier ᛸᛲᛵᲁ;
    public final List ᛸᛳᛱᛷ;
    public final List ᲀᛵᛵᲁ;
    public final ᲀᛳᛱᲈ ᲁᲈᲁᛶ;
    public final SSLSocketFactory ᲇᛲᛲᛳ;
    public final ᛶᲈᲈᲇ ᲇᛸᛵᛶ;
    public final SocketFactory ᲈᛵᲇᛶ;

    public ᲈᛵᲇᛸ(String str, int i, ᲈᲈᛴᲈ r3, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ᛶᲈᲈᲇ r7, ᛳᲁᛶᲁ r8, List list, List list2, ProxySelector proxySelector) {
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = socketFactory;
        this.ᲇᛲᛲᛳ = sSLSocketFactory;
        this.ᛸᛲᛵᲁ = hostnameVerifier;
        this.ᲇᛸᛵᛶ = r7;
        this.ᛴᛱᛲᛵ = r8;
        this.ᛲᛲᛸᲈ = proxySelector;
        ᲁᛳᲇ r4 = new ᲁᛳᲇ();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            r4.ᲇᛲᛲᛳ = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("unexpected scheme: ".concat(str2));
                throw null;
            }
            r4.ᲇᛲᛲᛳ = "https";
        }
        String str3 = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 7, str));
        if (str3 == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("unexpected host: ".concat(str));
            throw null;
        }
        r4.ᛴᛱᛲᛵ = str3;
        if (1 > i || i >= 65536) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "unexpected port: "));
            throw null;
        }
        r4.ᲈᛵᲇᛶ = i;
        this.ᲁᲈᲁᛶ = r4.ᲈᛵᲇᛶ();
        this.ᛸᛳᛱᛷ = ᲀᛶᛱᛵ.ᲀᛵᛵᲁ(list);
        this.ᲀᛵᛵᲁ = ᲀᛶᛱᛵ.ᲀᛵᛵᲁ(list2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲈᛵᲇᛸ)) {
            return false;
        }
        ᲈᛵᲇᛸ r3 = (ᲈᛵᲇᛸ) obj;
        return this.ᲁᲈᲁᛶ.equals(r3.ᲁᲈᲁᛶ) && ᛶᛴᛵᲁ(r3);
    }

    public final int hashCode() {
        return Objects.hashCode(this.ᲇᛸᛵᛶ) + ((Objects.hashCode(this.ᛸᛲᛵᲁ) + ((Objects.hashCode(this.ᲇᛲᛲᛳ) + ((this.ᛲᛲᛸᲈ.hashCode() + ((this.ᲀᛵᛵᲁ.hashCode() + ((this.ᛸᛳᛱᛷ.hashCode() + ((this.ᛴᛱᛲᛵ.hashCode() + ((this.ᛶᛴᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ, 527, 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        ᲀᛳᛱᲈ r1 = this.ᲁᲈᲁᛶ;
        sb.append(r1.ᛸᛲᛵᲁ);
        sb.append(':');
        sb.append(r1.ᲇᛸᛵᛶ);
        sb.append(", ");
        sb.append("proxySelector=" + this.ᛲᛲᛸᲈ);
        sb.append('}');
        return sb.toString();
    }

    public final boolean ᛶᛴᛵᲁ(ᲈᛵᲇᛸ r3) {
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) && this.ᛸᛳᛱᛷ.equals(r3.ᛸᛳᛱᛷ) && this.ᲀᛵᛵᲁ.equals(r3.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r3.ᲇᛸᛵᛶ) && this.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ == r3.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ;
    }
}
