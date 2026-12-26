package yyds;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛸᛷ extends ByteArrayOutputStream {
    public final /* synthetic */ ᛴᲇᲀᲁ ᛴᛱᛲᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛴᛸᛷ(ᛴᲇᲀᲁ r1, int i) {
        super(i);
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ.name());
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
