package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛲᲁ implements ᛷᲀᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛶᛲᛲᲁ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r2) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲀᲁᲈᲇ((File) obj);
            case 1:
                return new ᲀᲁᲈᲇ((Bitmap) obj, (byte) 3);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new ᲈᛳᲁᛸ(drawable, (byte) 1);
                }
                return null;
        }
    }
}
