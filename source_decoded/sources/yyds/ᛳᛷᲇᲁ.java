package yyds;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲇᲁ implements ᛷᲀᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public ᛳᛷᲇᲁ(byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 1:
                this.ᲈᛵᲇᛶ = new ᛳᛷᲇᲁ((byte) 0);
                break;
            default:
                this.ᲈᛵᲇᛶ = new ᛶᲀᲇᛶ((byte) 20);
                break;
        }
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

    public final ᛷᛸᲇᲇ ᲇᛲᛲᛳ(ImageDecoder.Source source, int i, int i2, ᛲᛷᛴᛶ r7) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ᛳᛴᛳᛳ(i, i2, r7));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new ᛷᛸᲇᲇ(bitmapDecodeBitmap, (ᛶᲀᲇᛶ) this.ᲈᛵᲇᛶ);
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r6) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᲇᛲᛲᛳ((ImageDecoder.Source) obj, i, i2, r6);
            case 1:
                return ((ᛳᛷᲇᲁ) obj2).ᲇᛲᛲᛳ(ImageDecoder.createSource((ByteBuffer) obj), i, i2, r6);
            default:
                return ᛷᛸᲇᲇ.ᲇᛲᛲᛳ(((ᲁᛸᛸᛶ) obj).ᲈᛵᲇᛶ(), (ᲇᛷᛴᛴ) obj2);
        }
    }

    public ᛳᛷᲇᲁ(ᲇᛷᛴᛴ r2) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲈᛵᲇᛶ = r2;
    }
}
