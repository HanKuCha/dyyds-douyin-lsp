package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᲁᛵ implements ᛵᛷᛱᛲ {
    public final ᛵᛷᛱᛲ ᲈᛵᲇᛶ;

    public ᛵᛴᲁᛵ(ᛵᛷᛱᛲ r2) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r2, "Argument must not be null");
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᛵᛴᲁᛵ) {
            return this.ᲈᛵᲇᛶ.equals(((ᛵᛴᲁᛵ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    @Override // yyds.ᛵᛷᛱᛲ
    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(Context context, ᛳᛶᛴᲁ r6, int i, int i2) {
        ᛵᲁᲈᛴ r0 = (ᛵᲁᲈᛴ) r6.get();
        ᛷᛸᲇᲇ r3 = new ᛷᛸᲇᲇ(r0.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ, com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context).ᛴᛱᛲᛵ);
        ᛵᛷᛱᛲ r4 = this.ᲈᛵᲇᛶ;
        ᛳᛶᛴᲁ r5 = r4.ᛶᛴᛵᲁ(context, r3, i, i2);
        if (r3 != r5) {
            r3.ᲇᛸᛵᛶ();
        }
        r0.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r4, (Bitmap) r5.get());
        return r6;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(messageDigest);
    }
}
