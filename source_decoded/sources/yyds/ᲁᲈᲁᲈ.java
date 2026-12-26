package yyds;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᲁᲈ {
    public final ᲈᛵᲇᛸ ᛶᛴᛵᲁ;
    public final ᲈᲇᛱᲈ ᛸᛲᛵᲁ;
    public final InetSocketAddress ᲇᛲᛲᛳ;
    public final Proxy ᲈᛵᲇᛶ;

    public ᲁᲈᲁᲈ(ᲈᛵᲇᛸ r1, Proxy proxy, InetSocketAddress inetSocketAddress, ᲈᲇᛱᲈ r4) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = proxy;
        this.ᲇᛲᛲᛳ = inetSocketAddress;
        this.ᛸᛲᛵᲁ = r4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲁᲈᲁᲈ)) {
            return false;
        }
        ᲁᲈᲁᲈ r3 = (ᲁᲈᲁᲈ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲈᛵᲇᛶ, this.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲇᛲᛲᛳ, this.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛸᛲᛵᲁ, this.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + ((this.ᛶᛴᛵᲁ.hashCode() + 527) * 31)) * 31)) * 31;
        ᲈᲇᛱᲈ r2 = this.ᛸᛲᛵᲁ;
        return iHashCode + (r2 != null ? r2.hashCode() : 0);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        ᲈᛵᲇᛸ r1 = this.ᛶᛴᛵᲁ;
        ᲀᛳᛱᲈ r2 = r1.ᲁᲈᲁᛶ;
        ᲀᛳᛱᲈ r3 = r1.ᲁᲈᲁᛶ;
        String str = r2.ᛸᛲᛵᲁ;
        InetSocketAddress inetSocketAddress = this.ᲇᛲᛲᛳ;
        InetAddress address = inetSocketAddress.getAddress();
        String str2 = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(hostAddress);
        if (ᛷᛶᲈᛳ.ᛳᲁᲇ(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (r3.ᲇᛸᛵᛶ != inetSocketAddress.getPort() || str.equals(str2)) {
            sb.append(":");
            sb.append(r3.ᲇᛸᛵᛶ);
        }
        if (!str.equals(str2)) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (str2 == null) {
                sb.append("<unresolved>");
            } else if (ᛷᛶᲈᛳ.ᛳᲁᲇ(str2, ':')) {
                sb.append("[");
                sb.append(str2);
                sb.append("]");
            } else {
                sb.append(str2);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        if (this.ᛸᛲᛵᲁ != null) {
            sb.append(" with ECH");
        }
        return sb.toString();
    }
}
