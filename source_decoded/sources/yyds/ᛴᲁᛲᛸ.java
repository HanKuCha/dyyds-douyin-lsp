package yyds;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛲᛸ implements ᛷᲀᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final ᛸᛴᲇ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᲁᛲᛸ(ᛸᛴᲇ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r5) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        ᛸᛴᲇ r3 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ImageHeaderParser$ImageType imageHeaderParser$ImageType = ᲁᛲᲇᛳ.ᲇᲈᛱᛵ((ArrayList) r3.ᛲᛲᛸᲈ, (ByteBuffer) obj);
                if (imageHeaderParser$ImageType != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageType == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageType2 = ᲁᛲᲇᛳ.ᛲᛴᲁᛷ((ArrayList) r3.ᛲᛲᛸᲈ, (InputStream) obj, (ᛶᛸᲀᲀ) r3.ᲁᲈᲁᛶ);
                if (imageHeaderParser$ImageType2 != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageType2 == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛸᛴᲇ.ᛵᛷᛶ(ImageDecoder.createSource((ByteBuffer) obj), i, i2, r4);
            default:
                return ᛸᛴᲇ.ᛵᛷᛶ(ImageDecoder.createSource(ᛲᛱᛱᲀ.ᲈᛵᲇᛶ((InputStream) obj, false)), i, i2, r4);
        }
    }
}
