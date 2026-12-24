package yyds;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲇᲁᲁ extends FilterInputStream {
    public final String ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public long ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᲇᲁᲁ(InputStream inputStream, long j, String str) {
        super(inputStream);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132045019287552L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132070789091328L);
        this.ᛴᛱᛲᛵ = (int) j;
        this.ᛲᛲᛸᲈ = str;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132122328698880L);
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            ᲈᛵᲇᛶ(i3);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            ᲈᛵᲇᛶ(jSkip);
        }
        return jSkip;
    }

    public final void ᲈᛵᲇᛶ(long j) {
        long j2 = this.ᲁᲈᲁᛶ + j;
        this.ᲁᲈᲁᛶ = j2;
        long j3 = this.ᛴᛱᛲᛵ;
        if (j2 <= j3) {
            return;
        }
        ᲀᛳᛱᛴ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132152393469952L), (j3 / 1024) / 1024, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132169573339136L));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = super.read();
        if (i >= 0) {
            ᲈᛵᲇᛶ(1L);
        }
        return i;
    }
}
