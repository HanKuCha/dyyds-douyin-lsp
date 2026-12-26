package yyds;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛷᛱ implements ᛶᲇᲇᛲ {
    public final long ᛲᛲᛸᲈ;
    public final ᛶᲇᲇᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲀᲇᲈ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public long ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;

    public ᛱᛶᛷᛱ(ᲀᲇᲈ r1, ᛶᲇᲇᛲ r2, long j, boolean z) {
        this.ᛶᛲᲁᲀ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = z;
        this.ᛷᲈᛸᲀ = z;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.ᲁᲈᛳᛸ) {
            return;
        }
        this.ᲁᲈᛳᛸ = true;
        long j = this.ᛲᛲᛸᲈ;
        if (j != -1 && this.ᲀᛵᛵᲁ != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            ᲈᛵᲇᛶ();
            ᲇᛲᛲᛳ(null);
        } catch (IOException e) {
            throw ᲇᛲᛲᛳ(e);
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() throws IOException {
        try {
            ᛸᛲᛵᲁ();
        } catch (IOException e) {
            throw ᲇᛲᛲᛳ(e);
        }
    }

    public final String toString() {
        return ᛱᛶᛷᛱ.class.getSimpleName() + '(' + this.ᛴᛱᛲᛵ + ')';
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r7) throws IOException {
        if (this.ᲁᲈᛳᛸ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return;
        }
        long j2 = this.ᛲᛲᛸᲈ;
        if (j2 != -1 && this.ᲀᛵᛵᲁ + j > j2) {
            throw new ProtocolException("expected " + this.ᛲᛲᛸᲈ + " bytes but received " + (this.ᲀᛵᛵᲁ + j));
        }
        try {
            if (this.ᛷᲈᛸᲀ) {
                this.ᛷᲈᛸᲀ = false;
                ((ᛸᛸᲇᛴ) this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ.getClass();
            }
            this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ(j, r7);
            this.ᲀᛵᛵᲁ += j;
        } catch (IOException e) {
            throw ᲇᛲᛲᛳ(e);
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    public final void ᛸᛲᛵᲁ() {
        this.ᛴᛱᛲᛵ.flush();
    }

    public final IOException ᲇᛲᛲᛳ(IOException iOException) {
        if (this.ᛸᛳᛱᛷ) {
            return iOException;
        }
        this.ᛸᛳᛱᛷ = true;
        return ᲀᲇᲈ.ᛸᛲᛵᲁ(this.ᛶᛲᲁᲀ, this.ᲁᲈᲁᛶ, iOException, 4);
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᛴᛱᛲᛵ.close();
    }
}
