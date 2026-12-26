package yyds;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛱᛶ extends FilterOutputStream {
    public final String ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public long ᲁᲈᲁᛶ;

    public final void ᲈᛵᲇᛶ(long j) {
        long j2 = this.ᲁᲈᲁᛶ + j;
        this.ᲁᲈᲁᛶ = j2;
        long j3 = this.ᛴᛱᛲᛵ;
        if (j2 <= j3) {
            return;
        }
        ᲀᛳᛱᛴ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, "超过 ", (j3 / 1024) / 1024, "MB");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ᲈᛵᲇᛶ(i2);
        ((FilterOutputStream) this).out.write(bArr, i, i2);
    }

    public ᛱᛸᛱᛶ(OutputStream outputStream, long j, String str) {
        super(outputStream);
        this.ᛴᛱᛲᛵ = (int) j;
        this.ᛲᛲᛸᲈ = str;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ᲈᛵᲇᛶ(1L);
        ((FilterOutputStream) this).out.write(i);
    }
}
