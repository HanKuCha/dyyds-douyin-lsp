package yyds;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛱᛲ extends ᲈᛶᛱᛶ {
    public ᛳᛸᛱᛲ(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.ᛴᛱᛲᛵ.mark(Integer.MAX_VALUE);
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void ᲇᛲᛲᛳ(long j) throws IOException {
        int i = this.ᲁᲈᲁᛶ;
        if (i > j) {
            this.ᲁᲈᲁᛶ = 0;
            this.ᛴᛱᛲᛵ.reset();
        } else {
            j -= (long) i;
        }
        ᲈᛵᲇᛶ((int) j);
    }

    public ᛳᛸᛱᛲ(byte[] bArr) {
        super(bArr);
        this.ᛴᛱᛲᛵ.mark(Integer.MAX_VALUE);
    }
}
