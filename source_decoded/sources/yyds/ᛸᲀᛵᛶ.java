package yyds;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛵᛶ extends ᛳᛸᛴᲀ {
    public static final byte[] ᲈᛵᲇᛶ = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return obj instanceof ᛸᲀᛵᛶ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return 1572326941;
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r1, Bitmap bitmap, int i, int i2) {
        return ᲇᲀᲇᛳ.ᲈᛵᲇᛶ(r1, bitmap, i, i2);
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(ᲈᛵᲇᛶ);
    }
}
