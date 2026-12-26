package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲈᛶ {
    public static final ᛵᛱᲈᛶ ᛴᛱᛲᛵ;
    public static final ᛵᛱᲈᛶ ᲇᛸᛵᛶ;
    public final boolean ᛶᛴᛵᲁ;
    public final String[] ᛸᛲᛵᲁ;
    public final String[] ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    static {
        ᛱᛴᲇᛲ r0 = ᛱᛴᲇᛲ.ᛸᛳᛶᲁ;
        ᛱᛴᲇᛲ r1 = ᛱᛴᲇᛲ.ᲁᛵᲀᛵ;
        ᛱᛴᲇᛲ r2 = ᛱᛴᲇᛲ.ᲈᛶᛱᛳ;
        ᛱᛴᲇᛲ r3 = ᛱᛴᲇᛲ.ᲁᲈᛳᛸ;
        ᛱᛴᲇᛲ r4 = ᛱᛴᲇᛲ.ᲁᛱᲇᛳ;
        ᛱᛴᲇᛲ r5 = ᛱᛴᲇᛲ.ᛶᛲᲁᲀ;
        ᛱᛴᲇᛲ r6 = ᛱᛴᲇᛲ.ᛲᛴᲁᛷ;
        ᛱᛴᲇᛲ r7 = ᛱᛴᲇᛲ.ᛵᛷᛶ;
        ᛱᛴᲇᛲ r8 = ᛱᛴᲇᛲ.ᲇᲈᛱᛵ;
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(r0, r1, r2, r3, r4, r5, r6, r7, r8);
        List list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(r0, r1, r2, r3, r4, r5, r6, r7, r8, ᛱᛴᲇᛲ.ᲀᛵᛵᲁ, ᛱᛴᲇᛲ.ᛷᲈᛸᲀ, ᛱᛴᲇᛲ.ᲁᲈᲁᛶ, ᛱᛴᲇᛲ.ᛸᛳᛱᛷ, ᛱᛴᲇᛲ.ᛴᛱᛲᛵ, ᛱᛴᲇᛲ.ᛲᛲᛸᲈ, ᛱᛴᲇᛲ.ᲇᛸᛵᛶ);
        ᲈᛲᛶ r9 = new ᲈᛲᛶ();
        ᛱᛴᲇᛲ[] r10 = (ᛱᛴᲇᛲ[]) list.toArray(new ᛱᛴᲇᛲ[0]);
        r9.ᲈᛵᲇᛶ((ᛱᛴᲇᛲ[]) Arrays.copyOf(r10, r10.length));
        ᲈᲀᲀᲇ r11 = ᲈᲀᲀᲇ.ᛲᛲᛸᲈ;
        ᲈᲀᲀᲇ r12 = ᲈᲀᲀᲇ.ᲁᲈᲁᛶ;
        r9.ᲇᛲᛲᛳ(r11, r12);
        r9.ᲈᛵᲇᛶ = true;
        r9.ᛶᛴᛵᲁ();
        ᲈᛲᛶ r13 = new ᲈᛲᛶ();
        ᛱᛴᲇᛲ[] r14 = (ᛱᛴᲇᛲ[]) list2.toArray(new ᛱᛴᲇᛲ[0]);
        r13.ᲈᛵᲇᛶ((ᛱᛴᲇᛲ[]) Arrays.copyOf(r14, r14.length));
        r13.ᲇᛲᛲᛳ(r11, r12);
        r13.ᲈᛵᲇᛶ = true;
        ᲇᛸᛵᛶ = r13.ᛶᛴᛵᲁ();
        ᲈᛲᛶ r15 = new ᲈᛲᛶ();
        ᛱᛴᲇᛲ[] r16 = (ᛱᛴᲇᛲ[]) list2.toArray(new ᛱᛴᲇᛲ[0]);
        r15.ᲈᛵᲇᛶ((ᛱᛴᲇᛲ[]) Arrays.copyOf(r16, r16.length));
        r15.ᲇᛲᛲᛳ(r11, r12, ᲈᲀᲀᲇ.ᛸᛳᛱᛷ, ᲈᲀᲀᲇ.ᲀᛵᛵᲁ);
        r15.ᲈᛵᲇᛶ = true;
        r15.ᛶᛴᛵᲁ();
        ᛴᛱᛲᛵ = new ᛵᛱᲈᛶ(false, false, null, null);
    }

    public ᛵᛱᲈᛶ(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
        this.ᲇᛲᛲᛳ = strArr;
        this.ᛸᛲᛵᲁ = strArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛵᛱᲈᛶ)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ᛵᛱᲈᛶ r3 = (ᛵᛱᲈᛶ) obj;
        boolean z = r3.ᛶᛴᛵᲁ;
        boolean z2 = this.ᛶᛴᛵᲁ;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && Arrays.equals(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.ᛶᛴᛵᲁ) {
            return 17;
        }
        String[] strArr = this.ᲇᛲᛲᛳ;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.ᛸᛲᛵᲁ;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.ᲈᛵᲇᛶ ? 1 : 0);
    }

    public final String toString() {
        if (!this.ᛶᛴᛵᲁ) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(ᲈᛵᲇᛶ(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(ᲇᛲᛲᛳ(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        String[] strArr = this.ᲇᛲᛲᛳ;
        if (strArr != null) {
            enabledCipherSuites = ᛷᲇᛱᛳ.ᛸᛳᛱᛷ(strArr, enabledCipherSuites, ᛱᛴᲇᛲ.ᲇᛲᛲᛳ);
        }
        String[] strArr2 = this.ᛸᛲᛵᲁ;
        String[] strArr3 = strArr2 != null ? ᛷᲇᛱᛳ.ᛸᛳᛱᛷ(sSLSocket.getEnabledProtocols(), strArr2, ᛵᛸᲁᛸ.ᲈᛵᲇᛶ) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        ᲁᛶᛳᲈ r3 = ᛱᛴᲇᛲ.ᲇᛲᛲᛳ;
        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (r3.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.ᛶᛴᛵᲁ;
        if (!z2) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no cipher suites for cleartext connections");
            return;
        }
        if (strArr4.length == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("At least one cipher suite is required");
            return;
        }
        String[] strArr5 = (String[]) Arrays.copyOf(strArr4, strArr4.length);
        String[] strArr6 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        if (!z2) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("no TLS versions for cleartext connections");
            return;
        }
        if (strArr6.length == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("At least one TLS version is required");
            return;
        }
        ᛵᛱᲈᛶ r2 = new ᛵᛱᲈᛶ(z2, this.ᲈᛵᲇᛶ, strArr5, (String[]) Arrays.copyOf(strArr6, strArr6.length));
        if (r2.ᲇᛲᛲᛳ() != null) {
            sSLSocket.setEnabledProtocols(r2.ᛸᛲᛵᲁ);
        }
        if (r2.ᲈᛵᲇᛶ() != null) {
            sSLSocket.setEnabledCipherSuites(r2.ᲇᛲᛲᛳ);
        }
    }

    public final ArrayList ᲇᛲᛲᛳ() {
        String[] strArr = this.ᛸᛲᛵᲁ;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ᲀᛷᛷᛱ.ᲁᛵᲀᛵ(str));
        }
        return arrayList;
    }

    public final ArrayList ᲈᛵᲇᛶ() {
        String[] strArr = this.ᲇᛲᛲᛳ;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ᛱᛴᲇᛲ.ᲈᛵᲇᛶ.ᛵᛷᛶ(str));
        }
        return arrayList;
    }
}
