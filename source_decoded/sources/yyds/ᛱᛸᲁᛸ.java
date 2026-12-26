package yyds;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲁᛸ implements ᛲᲇᛶᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Context ᲈᛵᲇᛶ;

    public ᛱᛸᲁᛸ(Context context, byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 1:
                this.ᲈᛵᲇᛶ = context.getApplicationContext();
                break;
            case 2:
                this.ᲈᛵᲇᛶ = context.getApplicationContext();
                break;
            default:
                this.ᲈᛵᲇᛶ = context;
                break;
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r10) {
        Long l;
        byte b = this.ᛶᛴᛵᲁ;
        Context context = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Uri uri = (Uri) obj;
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(uri), new ᛱᲇᛳᛱ(context, uri, (byte) 0));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(uri2), ᲁᛸᛲᛸ.ᲇᛲᛲᛳ(context, uri2, new ᛶᲀᛸᛱ(context.getContentResolver(), (byte) 2)));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) r10.ᲇᛲᛲᛳ(ᛱᲈᛲᲇ.ᛸᛲᛵᲁ)) == null || l.longValue() != -1) {
                    return null;
                }
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(uri3), ᲁᛸᛲᛸ.ᲇᛲᛲᛳ(context, uri3, new ᛷᛲᛴᛵ(context.getContentResolver(), (byte) 0)));
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛱᲈᛳᛲ.ᲈᛶᛱᛳ((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return ᛱᲈᛳᛲ.ᲈᛶᛱᛳ(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return ᛱᲈᛳᛲ.ᲈᛶᛱᛳ(uri2) && uri2.getPathSegments().contains("video");
        }
    }
}
