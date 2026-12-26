package yyds;

import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᲀᛷ implements ᲈᛲᲀᛱ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲁᲈᲀᛷ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᲈᛲᲀᛱ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // yyds.ᲈᛲᲀᛱ
    public final ᛷᛵᛳᲀ ᲈᛵᲇᛶ(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛴᛱᛲᛳ((ByteBuffer) obj, (byte) 0);
            case 1:
                return new ᛷᛲᛴᛵ(obj, (byte) 8);
            default:
                return new com.bumptech.glide.load.data.ᛶᛴᛵᲁ((ParcelFileDescriptor) obj);
        }
    }
}
