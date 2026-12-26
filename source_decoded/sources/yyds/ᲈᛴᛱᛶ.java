package yyds;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛱᛶ extends ᛷᛸᛷᲈ {
    public final /* synthetic */ ᛸᛱᲇᛵ ᲁᛱᲇᛳ;

    public ᲈᛴᛱᛶ(ᛸᛱᲇᛵ r1) {
        this.ᲁᛱᲇᛳ = r1;
    }

    public final void ᛷᲈᛸᲀ() {
        if (ᛸᛳᛱᛷ()) {
            throw new SocketTimeoutException("timeout");
        }
    }

    @Override // yyds.ᛷᛸᛷᲈ
    public final void ᲀᛵᛵᲁ() {
        this.ᲁᛱᲇᛳ.ᲇᛸᛵᛶ(9);
        ᲁᛵᲈᛶ r4 = this.ᲁᛱᲇᛳ.ᛲᛲᛸᲈ;
        synchronized (r4) {
            long j = r4.ᲁᛵᲀᛵ;
            long j2 = r4.ᛸᛳᛶᲁ;
            if (j < j2) {
                return;
            }
            r4.ᛸᛳᛶᲁ = j2 + 1;
            r4.ᲈᛶᛱᛳ = System.nanoTime() + 1000000000;
            ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r4.ᛶᛲᲁᲀ, ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), r4.ᲁᲈᲁᛶ, " ping"), new ᛷᲀᛴᛱ(r4, (byte) 12));
        }
    }
}
