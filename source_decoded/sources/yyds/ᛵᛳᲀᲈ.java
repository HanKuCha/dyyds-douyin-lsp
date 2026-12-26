package yyds;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᲀᲈ extends ᛳᛸᛴᲀ {
    public static final ᲁᛷᛱᲀ ᲈᛵᲇᛶ = new ᲁᛷᛱᲀ((byte) 0);
    public static final byte[] ᲇᛲᛲᛳ = "com.ss.android.ugc.awemes.util.FeedBackgroundBlackBarCropTransformation.v1".getBytes(StandardCharsets.UTF_8);

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return obj instanceof ᛵᛳᲀᲈ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return "com.ss.android.ugc.awemes.util.FeedBackgroundBlackBarCropTransformation.v1".hashCode();
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r7, Bitmap bitmap, int i, int i2) {
        Bitmap bitmapCopy;
        ᲈᛵᲇᛶ.getClass();
        try {
            if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                if (bitmapCopy != null) {
                }
                return bitmap;
            }
            bitmapCopy = bitmap;
            ᛷᲈᛲ r9 = ᛱᛶᲀᲁ.ᲁᲈᛳᛸ(bitmapCopy);
            if (r9 == null) {
                return bitmap;
            }
            Bitmap.Config config = bitmapCopy.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmap2 = r7.ᛶᛴᛵᲁ(r9.ᲇᛲᛲᛳ(), r9.ᲈᛵᲇᛶ(), config);
            bitmap2.setDensity(bitmap.getDensity());
            bitmap2.setHasAlpha(bitmapCopy.hasAlpha());
            bitmap2.eraseColor(0);
            new Canvas(bitmap2).drawBitmap(bitmapCopy, new Rect(r9.ᛶᛴᛵᲁ, r9.ᲈᛵᲇᛶ, r9.ᲇᛲᛲᛳ, r9.ᛸᛲᛵᲁ), new Rect(0, 0, r9.ᲇᛲᛲᛳ(), r9.ᲈᛵᲇᛶ()), new Paint(7));
            return bitmap2;
        } finally {
            if (bitmapCopy != bitmap) {
                bitmapCopy.recycle();
            }
        }
    }
}
