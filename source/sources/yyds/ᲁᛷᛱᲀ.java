package yyds;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.thegrizzlylabs.sardineandroid.model.Response;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᲁᛷᛱᲀ implements ᛱᲁᲀᛵ, ᛲᛳᲁᛱ, ᛶᛲᛸᛸ, ᛱᲇᛷᛷ, ᛱᲁᛴᲇ, ᲀᲀᲁᲀ {
    public static volatile ᲁᛷᛱᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛷᛱᲀ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 14:
                int iHashCode = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + "<" + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Bundle.class).ᲇᛲᛲᛳ() + ">";
            case 15:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public final Object ᛴᛱᛲᛵ(ᛸᲈᛸᛷ r4) {
        List<Response> response = ᲁᛱᛶᛷ.ᲁᛵᲀᛵ(r4).getResponse();
        ArrayList arrayList = new ArrayList(response.size());
        for (Response response2 : response) {
            try {
                arrayList.add(new ᛵᛸᲀᲀ(response2));
            } catch (URISyntaxException unused) {
                Log.w("ᲁᛷᛱᲀ", "Ignore resource with invalid URI " + response2.getHref());
            }
        }
        return arrayList;
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᛵᛷᛶ(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new ᲀᛷᛵᛳ((ByteBuffer) obj));
    }

    @Override // yyds.ᲀᲀᲁᲀ
    public final ᛱᲁᛴᲁ ᛶᛴᛵᲁ(ᛱᛲᛸᲁ r1, ᲁᛷᛸᛲ r2) {
        return ᛸᛲᛵᲁ(r1.ᛶᛴᛵᲁ(), r2);
    }

    @Override // yyds.ᲀᲀᲁᲀ
    public final ᛱᲁᛴᲁ ᛸᛲᛵᲁ(Class cls, ᲁᛷᛸᛲ r2) {
        return ᲈᛵᲇᛶ(cls);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x007a A[LOOP:2: B:46:0x0070->B:50:0x007a, LOOP_END] */
    @Override // yyds.ᛱᲁᲀᛵ
    public final boolean ᛸᛳᛱᛷ(String str) {
        int i;
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0 || str.trim() != str) {
            return true;
        }
        char cCharAt = str.charAt(0);
        if (ᛶᛸᛵᛶ.ᲁᛵᛵᛶ(cCharAt) || ᛶᛸᛵᛶ.ᲇᲀᛴᛸ(cCharAt)) {
            return true;
        }
        for (int i2 = 1; i2 < length; i2++) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 == '}' || cCharAt2 == ']' || cCharAt2 == ',' || cCharAt2 == ':' || ᛶᛸᛵᛶ.ᲇᲀᛴᛸ(cCharAt2)) {
                return true;
            }
        }
        if (ᛶᛸᛵᛶ.ᛳᲈᲁᛲ(str)) {
            return true;
        }
        char cCharAt3 = str.charAt(0);
        if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
            int i3 = 1;
            while (i3 < length) {
                cCharAt3 = str.charAt(i3);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                i3++;
            }
            if (i3 == length) {
                return true;
            }
            if (cCharAt3 != '.') {
                i = i3 + 1;
            } else {
                i++;
            }
            while (i < length) {
                cCharAt3 = str.charAt(i);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                i++;
            }
            if (i == length) {
                return true;
            }
            if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                int i4 = i + 1;
                if (i4 == length) {
                    return false;
                }
                char cCharAt4 = str.charAt(i4);
                if (cCharAt4 == '+' || cCharAt4 == '-') {
                    i += 2;
                    str.charAt(i);
                } else {
                    i = i4;
                }
            }
            if (i == length) {
                return false;
            }
            while (i < length) {
                char cCharAt5 = str.charAt(i);
                if (cCharAt5 < '0' || cCharAt5 > '9') {
                    break;
                }
                i++;
            }
            if (i == length) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        switch (this.ᛴᛱᛲᛵ) {
            case 16:
                return new ᛸᛳᲇᛷ(r3.ᛲᛲᛸᲈ(Uri.class, InputStream.class), (byte) 0);
            default:
                return new ᛸᛳᲇᛷ(r3.ᛲᛲᛸᲈ(ᲀᲈᛷᲇ.class, InputStream.class), (byte) 1);
        }
    }

    @Override // yyds.ᛲᛳᲁᛱ
    public final void ᲇᛲᛲᛳ(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    public final ᛸᛴᲇ ᲇᛸᛵᛶ(Context context) {
        ᛸᛴᲇ r0;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1334657337004032L);
        ᛸᛴᲇ r1 = ᛸᛴᲇ.ᛵᲇᛴᲇ;
        if (r1 != null) {
            return r1;
        }
        synchronized (this) {
            r0 = ᛸᛴᲇ.ᛵᲇᛴᲇ;
            if (r0 == null) {
                Context applicationContext = context.getApplicationContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1334691696742400L);
                r0 = new ᛸᛴᲇ(applicationContext);
                ᛸᛴᲇ.ᛵᲇᛴᲇ = r0;
            }
        }
        return r0;
    }

    @Override // yyds.ᲀᲀᲁᲀ
    public final ᛱᲁᛴᲁ ᲈᛵᲇᛶ(Class cls) {
        return ᛸᛴᛷᛷ.ᛸᛳᛱᛷ(cls);
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᲈᛶᛱᛳ(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new ᲀᛷᛵᛳ((ByteBuffer) obj));
    }
}
