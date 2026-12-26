package yyds;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛱᛵ extends ᛳᛸᛴᲀ {
    public static final byte[] ᲇᛲᛲᛳ = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);
    public final int ᲈᛵᲇᛶ;

    public ᲈᛳᛱᛵ(int i) {
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("roundingRadius must be greater than 0.", i > 0);
        this.ᲈᛵᲇᛶ = i;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return (obj instanceof ᲈᛳᛱᛵ) && this.ᲈᛵᲇᛶ == ((ᲈᛳᛱᛵ) obj).ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(-569625254, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᲈᛵᲇᛶ, 17));
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r7, Bitmap bitmap, int i, int i2) {
        Paint paint = ᲇᲀᲇᛳ.ᛶᛴᛵᲁ;
        int i3 = this.ᲈᛵᲇᛶ;
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("roundingRadius must be greater than 0.", i3 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmap2 = ᲇᲀᲇᛳ.ᲇᛲᛲᛳ(bitmap, r7);
        Bitmap bitmap3 = r7.ᛸᛲᛵᲁ(bitmap2.getWidth(), bitmap2.getHeight(), config);
        bitmap3.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap3.getWidth(), bitmap3.getHeight());
        Lock lock = ᲇᲀᲇᛳ.ᛸᛲᛵᲁ;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap3);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = i3;
            canvas.drawRoundRect(rectF, f, f, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmap2.equals(bitmap)) {
                r7.ᲇᛸᛵᛶ(bitmap2);
            }
            return bitmap3;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(ᲇᛲᛲᛳ);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.ᲈᛵᲇᛶ).array());
    }
}
