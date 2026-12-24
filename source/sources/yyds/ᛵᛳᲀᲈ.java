package yyds;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛳᲀᲈ extends ᛳᛸᛴᲀ {
    public static final byte[] ᲇᛲᛲᛳ;
    public static final ᲁᛷᛱᲀ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856730556174336L);
        ᲈᛵᲇᛶ = new ᲁᛷᛱᲀ((byte) 0);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-857052678721536L);
        Charset charset = StandardCharsets.UTF_8;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-857374801268736L);
        byte[] bytes = str.getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-857400571072512L);
        ᲇᛲᛲᛳ = bytes;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        return obj instanceof ᛵᛳᲀᲈ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856348304084992L).hashCode();
    }

    @Override // yyds.ᛳᛸᛴᲀ
    public final Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r7, Bitmap bitmap, int i, int i2) {
        Bitmap bitmapCopy;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856215160098816L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856236634935296L);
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
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856288174542848L);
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

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-856670426632192L);
        messageDigest.update(ᲇᛲᛲᛳ);
    }
}
