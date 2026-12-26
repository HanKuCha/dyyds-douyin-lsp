package yyds;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛲᛶ implements ᲇᛷᲁᛴ {
    @Override // yyds.ᲇᛷᲁᛴ
    public final ImageHeaderParser$ImageType ᛴᛱᛲᛵ(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final ImageHeaderParser$ImageType ᛶᛴᛵᲁ(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final int ᛸᛲᛵᲁ(ByteBuffer byteBuffer, ᛶᛸᲀᲀ r3) {
        AtomicReference atomicReference = ᛲᛱᛱᲀ.ᛶᛴᛵᲁ;
        return ᲇᛸᛵᛶ(new ᛳᛱᲇᲇ(byteBuffer), r3);
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final boolean ᲇᛲᛲᛳ(InputStream inputStream, ᛶᛸᲀᲀ r2) {
        return false;
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final int ᲇᛸᛵᛶ(InputStream inputStream, ᛶᛸᲀᲀ r2) throws Throwable {
        int i;
        ᲈᛱᛳ r0 = new ᲈᛱᛳ(inputStream);
        ᛵᛷᲁᛶ r1 = r0.ᲇᛲᛲᛳ("Orientation");
        if (r1 != null) {
            try {
                i = r1.ᲇᛸᛵᛶ(r0.ᛴᛱᛲᛵ);
            } catch (NumberFormatException unused) {
                i = 1;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final boolean ᲈᛵᲇᛶ(ByteBuffer byteBuffer, ᛶᛸᲀᲀ r2) {
        return false;
    }
}
