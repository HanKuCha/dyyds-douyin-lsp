package yyds;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛵᛵ extends ᛳᛸᛴᲀ {
    public static final byte[] ᲈᛵᲇᛶ = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return obj instanceof ᲈᛸᛵᛵ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return 1101716364;
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r6, Bitmap bitmap, int i, int i2) {
        Paint paint = ᲇᲀᲇᛳ.ᛶᛴᛵᲁ;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmap2 = ᲇᲀᲇᛳ.ᲇᛲᛲᛳ(bitmap, r6);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmap3 = r6.ᛸᛲᛵᲁ(iMin, iMin, config);
        bitmap3.setHasAlpha(true);
        Lock lock = ᲇᲀᲇᛳ.ᛸᛲᛵᲁ;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap3);
            canvas.drawCircle(f2, f2, f2, ᲇᲀᲇᛳ.ᲈᛵᲇᛶ);
            canvas.drawBitmap(bitmap2, (Rect) null, rectF, ᲇᲀᲇᛳ.ᲇᛲᛲᛳ);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmap2.equals(bitmap)) {
                r6.ᲇᛸᛵᛶ(bitmap2);
            }
            return bitmap3;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(ᲈᛵᲇᛶ);
    }
}
