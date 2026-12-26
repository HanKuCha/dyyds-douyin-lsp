package yyds;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᲇᛴᛲ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᲇᛴᛲ(ᛷᛲᲁᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛷᛲᲁᛶ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1.ᲈᛵᲇᛶ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                try {
                    return (List) r1.ᲈᛵᲇᛶ();
                } catch (SSLPeerUnverifiedException unused) {
                    return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
        }
    }
}
