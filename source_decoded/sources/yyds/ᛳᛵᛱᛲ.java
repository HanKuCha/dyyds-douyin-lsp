package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᛱᛲ implements ᛷᲀᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᛳᛵᛱᛲ(Context context) {
        this.ᛶᛴᛵᲁ = (byte) 3;
        this.ᲇᛲᛲᛳ = new ᛳᛷᲇᲁ((byte) 0);
        this.ᲈᛵᲇᛶ = context.getApplicationContext();
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r5) {
        String type;
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛷᲀᲁ) obj2).ᛶᛴᛵᲁ(obj, r5);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            case 2:
                return true;
            default:
                Uri uri = (Uri) obj;
                String scheme = uri.getScheme();
                return ("content".equals(scheme) || "file".equals(scheme) || "android.resource".equals(scheme)) && ((type = ((Context) obj2).getContentResolver().getType(uri)) == null || !type.equals("image/gif"));
        }
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r15) {
        boolean z;
        ᛸᛵᲀᛷ r12;
        ᛵᛶᛲᲀ r0;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛶᛴᲁ r13 = ((ᛷᲀᲁ) this.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ(obj, i, i2, r15);
                Resources resources = (Resources) this.ᲇᛲᛲᛳ;
                if (r13 != null) {
                    return new ᛷᛸᲇᲇ(resources, r13);
                }
                return null;
            case 1:
                ᛳᛶᛴᲁ r14 = ((ᛸᛵᛶᛱ) this.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ((Uri) obj, r15);
                if (r14 == null) {
                    return null;
                }
                return ᛸᲁᲇᛱ.ᛲᛲᛸᲈ((ᲇᛷᛴᛴ) this.ᲇᛲᛲᛳ, (Drawable) ((ᲈᛳᲁᛸ) r14).get(), i, i2);
            case 2:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof ᛸᛵᲀᛷ) {
                    r12 = (ᛸᛵᲀᛷ) inputStream;
                    z = false;
                } else {
                    z = true;
                    r12 = new ᛸᛵᲀᛷ(inputStream, (ᛶᛸᲀᲀ) this.ᲇᛲᛲᛳ);
                }
                ArrayDeque arrayDeque = ᛵᛶᛲᲀ.ᲁᲈᲁᛶ;
                synchronized (arrayDeque) {
                    r0 = (ᛵᛶᛲᲀ) arrayDeque.poll();
                    break;
                }
                if (r0 == null) {
                    r0 = new ᛵᛶᛲᲀ();
                }
                ᛵᛶᛲᲀ r4 = r0;
                r4.ᛴᛱᛲᛵ = r12;
                ᛵᲈᛲᛸ r1 = new ᛵᲈᛲᛸ(r4);
                ᲇᛱᛳᛶ r10 = new ᲇᛱᛳᛶ((Object) r12, (Object) r4, (byte) 23);
                try {
                    ᛳᛴᲈᲇ r5 = (ᛳᛴᲈᲇ) this.ᲈᛵᲇᛶ;
                    ᛷᛸᲇᲇ r11 = r5.ᛶᛴᛵᲁ(new ᛸᲀᲈᛷ(r1, r5.ᛸᛲᛵᲁ, r5.ᲇᛲᛲᛳ), i, i2, r15, r10);
                    r4.ᛲᛲᛸᲈ = null;
                    r4.ᛴᛱᛲᛵ = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(r4);
                        break;
                    }
                    return r11;
                } finally {
                    r4.ᛲᛲᛸᲈ = null;
                    r4.ᛴᛱᛲᛵ = null;
                    ArrayDeque arrayDeque2 = ᛵᛶᛲᲀ.ᲁᲈᲁᛶ;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(r4);
                        if (z) {
                            r12.ᲇᛲᛲᛳ();
                        }
                    }
                }
            default:
                Uri uri = (Uri) obj;
                Context context = (Context) this.ᲈᛵᲇᛶ;
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uri);
                if (Log.isLoggable("UriBitmapDecoder", 2)) {
                    Log.v("UriBitmapDecoder", "decoding " + uri + ", mimeType: " + context.getContentResolver().getType(uri) + ", [" + i + ", " + i2 + "]");
                }
                return ((ᛳᛷᲇᲁ) this.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ(sourceCreateSource, i, i2, r15);
        }
    }

    public /* synthetic */ ᛳᛵᛱᛲ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    public ᛳᛵᛱᛲ(Resources resources, ᛷᲀᲁ r3) {
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᲇᛲᛲᛳ = resources;
        this.ᲈᛵᲇᛶ = r3;
    }
}
