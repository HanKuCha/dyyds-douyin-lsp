package yyds;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛸᛱᛶ extends FilterOutputStream {
    public final String ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public long ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛸᛱᛶ(OutputStream outputStream, long j, String str) {
        super(outputStream);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322166041612288L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322196106383360L);
        this.ᛴᛱᛲᛵ = (int) j;
        this.ᛲᛲᛸᲈ = str;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322247645990912L);
        ᲈᛵᲇᛶ(i2);
        ((FilterOutputStream) this).out.write(bArr, i, i2);
    }

    public final void ᲈᛵᲇᛶ(long j) {
        long j2 = this.ᲁᲈᲁᛶ + j;
        this.ᲁᲈᲁᛶ = j2;
        long j3 = this.ᛴᛱᛲᛵ;
        if (j2 <= j3) {
            return;
        }
        ᲀᛳᛱᛴ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322277710761984L), (j3 / 1024) / 1024, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322294890631168L));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ᲈᛵᲇᛶ(1L);
        ((FilterOutputStream) this).out.write(i);
    }
}
