package yyds;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛴᛲ implements ᛷᛱᛴᲇ {
    public static final ᛸᲈᛴᛸ ᛲᛲᛸᲈ = ᛸᲈᛴᛸ.ᛶᛴᛵᲁ(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final ᛸᲈᛴᛸ ᲁᲈᲁᛶ = new ᛸᲈᛴᛸ("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, ᛸᲈᛴᛸ.ᲇᛸᛵᛶ);
    public final ᛶᛸᲀᲀ ᛴᛱᛲᛵ;

    public ᛵᛱᛴᛲ(ᛶᛸᲀᲀ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛵᲁᲀᲁ
    public final boolean ᛶᛲᲁᲀ(Object obj, File file, ᛲᛷᛴᛶ r11) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((ᛳᛶᛴᲁ) obj).get();
        ᛸᲈᛴᛸ r1 = ᲁᲈᲁᛶ;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) r11.ᲇᛲᛲᛳ(r1);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) r11.ᲇᛲᛲᛳ(ᛲᛲᛸᲈ)).intValue();
        OutputStream outputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    ᛶᛸᲀᲀ r8 = this.ᛴᛱᛲᛵ;
                    if (r8 != null) {
                        try {
                            outputStream = new ᲇᛸᲀᲁ(fileOutputStream, r8);
                        } catch (IOException e) {
                            e = e;
                            outputStream = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            outputStream = fileOutputStream;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        outputStream = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, outputStream);
                    outputStream.close();
                    try {
                        outputStream.close();
                    } catch (IOException unused3) {
                    }
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap) + " in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos) + ", options format: " + r11.ᲇᛲᛲᛳ(r1) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // yyds.ᛷᛱᛴᲇ
    public final int ᛸᛴᲈᛳ(ᛲᛷᛴᛶ r1) {
        return 2;
    }
}
