package yyds;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᲁᛵ implements ᛷᛴᛱᲈ {
    public final ᛶᛶᲈᛱ ᛶᛴᛵᲁ;
    public ᛷᛴᛱᲈ ᲈᛵᲇᛶ;

    public ᛱᛱᲁᛵ(ᛶᛶᲈᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, String str, List list, ᲈᲇᛱᲈ r4) {
        ᛷᛴᛱᲈ r0 = ᲇᛸᛵᛶ(sSLSocket);
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ(sSLSocket, str, list, r4);
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᛸᛲᛵᲁ() {
        return true;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(sSLSocket);
    }

    public final synchronized ᛷᛴᛱᲈ ᲇᛸᛵᛶ(SSLSocket sSLSocket) {
        if (this.ᲈᛵᲇᛶ == null && this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(sSLSocket)) {
            this.ᲈᛵᲇᛶ = this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(sSLSocket);
        }
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final String ᲈᛵᲇᛶ(SSLSocket sSLSocket) {
        ᛷᛴᛱᲈ r0 = ᲇᛸᛵᛶ(sSLSocket);
        if (r0 != null) {
            return r0.ᲈᛵᲇᛶ(sSLSocket);
        }
        return null;
    }
}
