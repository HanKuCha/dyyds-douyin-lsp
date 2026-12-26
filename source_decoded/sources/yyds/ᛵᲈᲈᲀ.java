package yyds;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᲈᲀ extends ᲇᛲᲇᛸ {
    public final /* synthetic */ ᛲᛸᲈᲁ ᛷᲈᛸᲀ;
    public long ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲈᲈᲀ(ᛲᛸᲈᲁ r1, ᲀᛳᛱᲈ r2, long j) {
        super(r1, r2);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲀᛵᛵᲁ = j;
        if (j == 0) {
            ᲈᛵᲇᛶ(ᛱᛳᛸᲈ.ᛲᛲᛸᲈ);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        if (this.ᲀᛵᛵᲁ != 0) {
            try {
                z = ᲀᛶᛱᛵ.ᛲᛲᛸᲈ(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
                ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
            }
        }
        this.ᲁᲈᲁᛶ = true;
    }

    @Override // yyds.ᲇᛲᲇᛸ, yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r10) throws IOException {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        long j2 = this.ᲀᛵᛵᲁ;
        if (j2 == 0) {
            return -1L;
        }
        long j3 = super.ᲈᛶᛱᛳ(Math.min(j2, 8192L), r10);
        if (j3 == -1) {
            this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
            throw protocolException;
        }
        long j4 = this.ᲀᛵᛵᲁ - j3;
        this.ᲀᛵᛵᲁ = j4;
        if (j4 == 0) {
            ᲈᛵᲇᛶ(ᛱᛳᛸᲈ.ᛲᛲᛸᲈ);
        }
        return j3;
    }
}
