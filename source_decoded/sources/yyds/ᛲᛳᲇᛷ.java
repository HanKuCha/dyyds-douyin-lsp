package yyds;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᲇᛷ extends ᛳᛸᛴᲀ {
    public static final byte[] ᲈᛵᲇᛶ = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return obj instanceof ᛲᛳᲇᛷ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return -599754482;
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r7, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = ᲇᲀᲇᛳ.ᛶᛴᛵᲁ;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmap2 = r7.ᛸᛲᛵᲁ(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(bitmap.hasAlpha());
        ᲇᲀᲇᛳ.ᛶᛴᛵᲁ(bitmap, bitmap2, matrix);
        if (!bitmap2.equals(bitmap) && ((bitmap2.getWidth() != bitmap.getWidth() || bitmap2.getHeight() != bitmap.getHeight()) && Log.isLoggable("GlideMemoryTracking", 3))) {
            ᲀᛵᛴᛶ.ᛲᲀᛳᛶ("TransformationUtils [centerCrop]", null, bitmap2, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmap2;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(ᲈᛵᲇᛶ);
    }
}
