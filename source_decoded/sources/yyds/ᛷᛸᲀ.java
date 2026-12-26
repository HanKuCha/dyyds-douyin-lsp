package yyds;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᲀ extends ᛶᛵᲈ {
    public final ᲁᛴᲈᲁ ᲇᛸᛵᛶ;

    public ᛷᛸᲀ(ᲁᛴᲈᲁ r1) {
        this.ᲇᛸᛵᛶ = r1;
    }

    public static boolean ᲁᛳᛵᲀ(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i) {
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof ᛷᛸᲀ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛷᛸᲀ) obj).ᲇᛸᛵᛶ, this.ᲇᛸᛵᛶ);
    }

    public final int hashCode() {
        return this.ᲇᛸᛵᛶ.hashCode();
    }

    @Override // yyds.ᛶᛵᲈ
    public final List ᲇᛸᛵᛶ(String str, List list) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(arrayDeque.removeFirst());
        int i = 0;
        boolean z = false;
        while (i < 9) {
            X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(arrayList.size() - 1);
            ᲁᛴᲈᲁ r4 = this.ᲇᛸᛵᛶ;
            r4.getClass();
            Set set = (Set) r4.ᛶᛴᛵᲁ.get(x509Certificate2.getIssuerX500Principal());
            X509Certificate x509Certificate3 = null;
            Object obj = null;
            if (set != null) {
                for (Object obj2 : set) {
                    try {
                        x509Certificate2.verify(((X509Certificate) obj2).getPublicKey());
                        obj = obj2;
                        break;
                    } catch (Exception unused) {
                    }
                }
                x509Certificate3 = (X509Certificate) obj;
            }
            if (x509Certificate3 != null) {
                if (arrayList.size() > 1 || !x509Certificate2.equals(x509Certificate3)) {
                    arrayList.add(x509Certificate3);
                }
                if (ᲁᛳᛵᲀ(x509Certificate3, x509Certificate3, arrayList.size() - 2)) {
                    return arrayList;
                }
                z = true;
                i++;
                z = z;
            } else {
                Iterator it = arrayDeque.iterator();
                do {
                    if (!it.hasNext()) {
                        if (!z) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                        return arrayList;
                    }
                    x509Certificate = (X509Certificate) it.next();
                } while (!ᲁᛳᛵᲀ(x509Certificate2, x509Certificate, arrayList.size() - 1));
                it.remove();
                arrayList.add(x509Certificate);
                i++;
                z = z;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
