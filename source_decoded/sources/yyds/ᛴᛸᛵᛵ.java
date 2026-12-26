package yyds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛵᛵ implements ᛵᛷᛱᛲ {
    public final boolean ᲇᛲᛲᛳ;
    public final ᛵᛷᛱᛲ ᲈᛵᲇᛶ;

    public ᛴᛸᛵᛵ(ᛵᛷᛱᛲ r1, boolean z) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = z;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᛴᛸᛵᛵ) {
            return this.ᲈᛵᲇᛶ.equals(((ᛴᛸᛵᛵ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    @Override // yyds.ᛵᛷᛱᛲ
    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(Context context, ᛳᛶᛴᲁ r4, int i, int i2) {
        ᲇᛷᛴᛴ r0 = com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context).ᛴᛱᛲᛵ;
        Drawable drawable = (Drawable) r4.get();
        ᛷᛸᲇᲇ r1 = ᛸᲁᲇᛱ.ᛲᛲᛸᲈ(r0, drawable, i, i2);
        if (r1 == null) {
            if (!this.ᲇᛲᛲᛳ) {
                return r4;
            }
            ᛶᲀᲁᛲ.ᛸᛳᛶᲁ(drawable, "Unable to convert ", " to a Bitmap");
            return null;
        }
        ᛳᛶᛴᲁ r2 = this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(context, r1, i, i2);
        if (!r2.equals(r1)) {
            return new ᛷᛸᲇᲇ(context.getResources(), r2);
        }
        r2.ᲇᛸᛵᛶ();
        return r4;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(messageDigest);
    }
}
