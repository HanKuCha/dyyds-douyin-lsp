package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛸᛴᲀ implements ᛵᛷᛱᛲ {
    @Override // yyds.ᛵᛷᛱᛲ
    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(Context context, ᛳᛶᛴᲁ r4, int i, int i2) {
        if (!ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        ᲇᛷᛴᛴ r3 = com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context).ᛴᛱᛲᛵ;
        Bitmap bitmap = (Bitmap) r4.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmap2 = ᲇᛲᛲᛳ(r3, bitmap, i, i2);
        return bitmap.equals(bitmap2) ? r4 : ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(bitmap2, r3);
    }

    public Bitmap ᲇᛲᛲᛳ(ᲇᛷᛴᛴ r3, Bitmap bitmap, int i, int i2) {
        Paint paint = ᲇᲀᲇᛳ.ᛶᛴᛵᲁ;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return ᲇᲀᲇᛳ.ᲈᛵᲇᛶ(r3, bitmap, i, i2);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }
}
