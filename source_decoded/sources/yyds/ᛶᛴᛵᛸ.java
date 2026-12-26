package yyds;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛵᛸ {
    public final ᲈᲀᲀᲇ ᛶᛴᛵᲁ;
    public final ᛷᲀᛲᛶ ᛸᛲᛵᲁ;
    public final List ᲇᛲᛲᛳ;
    public final ᛱᛴᲇᛲ ᲈᛵᲇᛶ;

    public ᛶᛴᛵᛸ(ᲈᲀᲀᲇ r1, ᛱᛴᲇᛲ r2, List list, ᛷᛲᲁᛶ r4) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = list;
        this.ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛴᲇᛴᛲ(r4, (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᛴᛵᛸ)) {
            return false;
        }
        ᛶᛴᛵᛸ r3 = (ᛶᛴᛵᛸ) obj;
        return r3.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && r3.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ(), ᛶᛴᛵᲁ()) && r3.ᲇᛲᛲᛳ.equals(this.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ((ᛶᛴᛵᲁ().hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + ((this.ᛶᛴᛵᲁ.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        List<Certificate> list = ᛶᛴᛵᲁ();
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        for (Certificate certificate : list) {
            arrayList.add(certificate instanceof X509Certificate ? ((X509Certificate) certificate).getSubjectDN().toString() : certificate.getType());
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(" cipherSuite=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list2 = this.ᲇᛲᛲᛳ;
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
        for (Certificate certificate2 : list2) {
            arrayList2.add(certificate2 instanceof X509Certificate ? ((X509Certificate) certificate2).getSubjectDN().toString() : certificate2.getType());
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    public final List ᛶᛴᛵᲁ() {
        return (List) this.ᛸᛲᛵᲁ.getValue();
    }
}
