package yyds;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛱᛸ extends ᲇᛲᲇᛸ {
    public boolean ᛷᲈᛸᲀ;
    public long ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛲᛸᲈᲁ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲀᛱᛸ(ᛲᛸᲈᲁ r1, ᲀᛳᛱᲈ r2) {
        super(r1, r2);
        this.ᲁᲈᛳᛸ = r1;
        this.ᲀᛵᛵᲁ = -1L;
        this.ᛷᲈᛸᲀ = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        if (this.ᛷᲈᛸᲀ) {
            try {
                z = ᲀᛶᛱᛵ.ᛲᛲᛸᲈ(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
                ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
            }
        }
        this.ᲁᲈᲁᛶ = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
    
        if (r16.ᛷᲈᛸᲀ == false) goto L43;
     */
    @Override // yyds.ᲇᛲᲇᛸ, yyds.ᛳᛵᛳᲁ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r19) throws IOException {
        ᛲᛸᲈᲁ r1 = this.ᲁᲈᛳᛸ;
        ᛸᲀᲈᛷ r2 = r1.ᲇᛲᛲᛳ;
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        if (this.ᛷᲈᛸᲀ) {
            long j2 = this.ᲀᛵᛵᲁ;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    ((ᲁᛴᛸᛳ) r2.ᛲᛲᛸᲈ).ᛲᛴᲁᛷ(Long.MAX_VALUE);
                }
                try {
                    ᲁᛴᛸᛳ r3 = (ᲁᛴᛸᛳ) r2.ᛲᛲᛸᲈ;
                    ᲀᛷᛴᛴ r10 = r3.ᛲᛲᛸᲈ;
                    r3.ᲇᲈᛱᛵ(1L);
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        if (!r3.ᲁᲈᲁᛶ(i2)) {
                            break;
                        }
                        byte b = r10.ᲇᛲᛲᛳ(i);
                        if ((b < 48 || b > 57) && ((b < 97 || b > 102) && (b < 65 || b > 70))) {
                            if (i != 0) {
                                break;
                            }
                            ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(Integer.toString(b, 16)));
                        }
                        i = i2;
                    }
                    this.ᲀᛵᛵᲁ = r10.ᲁᛱᲇᛳ();
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(((ᲁᛴᛸᛳ) r2.ᛲᛲᛸᲈ).ᛲᛴᲁᛷ(Long.MAX_VALUE)).toString();
                    if (this.ᲀᛵᛵᲁ < 0 || (string.length() > 0 && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.ᲀᛵᛵᲁ + string + '\"');
                    }
                    if (this.ᲀᛵᛵᲁ == 0) {
                        this.ᛷᲈᛸᲀ = false;
                        ᲈᛵᲇᛶ(r1.ᲇᛸᛵᛶ.ᛴᛱᛲᛵ());
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long j3 = super.ᲈᛶᛱᛳ(Math.min(8192L, this.ᲀᛵᛵᲁ), r19);
            if (j3 != -1) {
                this.ᲀᛵᛵᲁ -= j3;
                return j3;
            }
            r1.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
            throw protocolException;
        }
        return -1L;
    }
}
