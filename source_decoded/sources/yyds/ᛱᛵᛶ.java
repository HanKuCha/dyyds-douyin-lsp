package yyds;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛶ implements ᛷᲀᲁ {
    public final ArrayList ᛶᛴᛵᲁ;
    public final ᛶᛸᲀᲀ ᲇᛲᛲᛳ;
    public final ᛳᲇᛸᲈ ᲈᛵᲇᛶ;

    public ᛱᛵᛶ(ArrayList arrayList, ᛳᲇᛸᲈ r2, ᛶᛸᲀᲀ r3) {
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r3) {
        return !((Boolean) r3.ᲇᛲᛲᛳ(ᛱᛳᛴᛸ.ᲈᛵᲇᛶ)).booleanValue() && ᲁᛲᲇᛳ.ᛲᛴᲁᛷ(this.ᛶᛴᛵᲁ, (InputStream) obj, this.ᲇᛲᛲᛳ) == ImageHeaderParser$ImageType.GIF;
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r9) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(ByteBuffer.wrap(byteArray), i, i2, r9);
    }
}
