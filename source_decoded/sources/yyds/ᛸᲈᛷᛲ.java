package yyds;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛷᛲ implements ᛳᛵᛳᲁ {
    public final long ᛲᛲᛸᲈ;
    public final ᛳᛵᛳᲁ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲀᲇᲈ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ = true;
    public boolean ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;

    public ᛸᲈᛷᛲ(ᲀᲇᲈ r1, ᛳᛵᛳᲁ r2, long j, boolean z) {
        this.ᛶᛲᲁᲀ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = z;
        if (j == 0) {
            ᲇᛲᛲᛳ(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.ᲁᲈᛳᛸ) {
            return;
        }
        this.ᲁᲈᛳᛸ = true;
        try {
            ᲈᛵᲇᛶ();
            ᲇᛲᛲᛳ(null);
        } catch (IOException e) {
            throw ᲇᛲᛲᛳ(e);
        }
    }

    public final String toString() {
        return ᛸᲈᛷᛲ.class.getSimpleName() + '(' + this.ᛴᛱᛲᛵ + ')';
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    public final IOException ᲇᛲᛲᛳ(IOException iOException) {
        if (this.ᛷᲈᛸᲀ) {
            return iOException;
        }
        this.ᛷᲈᛸᲀ = true;
        if (iOException == null && this.ᲀᛵᛵᲁ) {
            this.ᲀᛵᛵᲁ = false;
            ((ᛸᛸᲇᛴ) this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ.getClass();
        }
        return ᲀᲇᲈ.ᛸᛲᛵᲁ(this.ᛶᛲᲁᲀ, this.ᲁᲈᲁᛶ, iOException, 8);
    }

    public final void ᲈᛵᲇᛶ() throws IOException {
        this.ᛴᛱᛲᛵ.close();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r11) throws IOException {
        if (this.ᲁᲈᛳᛸ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        try {
            long j2 = this.ᛴᛱᛲᛵ.ᲈᛶᛱᛳ(8192L, r11);
            if (this.ᲀᛵᛵᲁ) {
                this.ᲀᛵᛵᲁ = false;
                ((ᛸᛸᲇᛴ) this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ.getClass();
            }
            if (j2 == -1) {
                ᲇᛲᛲᛳ(null);
                return -1L;
            }
            long j3 = this.ᛸᛳᛱᛷ + j2;
            long j4 = this.ᛲᛲᛸᲈ;
            if (j4 == -1 || j3 <= j4) {
                this.ᛸᛳᛱᛷ = j3;
                if (((ᲁᛳᛱᲁ) this.ᛶᛲᲁᲀ.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ()) {
                    ᲇᛲᛲᛳ(null);
                }
                return j2;
            }
            throw new ProtocolException("expected " + this.ᛲᛲᛸᲈ + " bytes but received " + j3);
        } catch (IOException e) {
            throw ᲇᛲᛲᛳ(e);
        }
    }
}
