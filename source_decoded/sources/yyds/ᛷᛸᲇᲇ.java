package yyds;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᲇᲇ implements ᛳᛶᛴᲁ, ᲁᛶᛵᲇ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final Object ᲁᲈᲁᛶ;

    public ᛷᛸᲇᲇ(Bitmap bitmap, ᲇᛷᛴᛴ r3) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(bitmap, "Bitmap must not be null");
        this.ᛲᛲᛸᲈ = bitmap;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r3, "BitmapPool must not be null");
        this.ᲁᲈᲁᛶ = r3;
    }

    public static ᛷᛸᲇᲇ ᲇᛲᛲᛳ(Bitmap bitmap, ᲇᛷᛴᛴ r2) {
        if (bitmap == null) {
            return null;
        }
        return new ᛷᛸᲇᲇ(bitmap, r2);
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Object get() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (Bitmap) this.ᛲᛲᛸᲈ;
            default:
                return new BitmapDrawable((Resources) this.ᛲᛲᛸᲈ, (Bitmap) ((ᛳᛶᛴᲁ) this.ᲁᲈᲁᛶ).get());
        }
    }

    @Override // yyds.ᲁᛶᛵᲇ
    public final void ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((Bitmap) this.ᛲᛲᛸᲈ).prepareToDraw();
                break;
            default:
                ᛳᛶᛴᲁ r1 = (ᛳᛶᛴᲁ) this.ᲁᲈᲁᛶ;
                if (r1 instanceof ᲁᛶᛵᲇ) {
                    ((ᲁᛶᛵᲇ) r1).ᛶᛴᛵᲁ();
                }
                break;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Class ᛸᛲᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final void ᲇᛸᛵᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲇᛷᛴᛴ) this.ᲁᲈᲁᛶ).ᲇᛸᛵᛶ((Bitmap) this.ᛲᛲᛸᲈ);
                break;
            default:
                ((ᛳᛶᛴᲁ) this.ᲁᲈᲁᛶ).ᲇᛸᛵᛶ();
                break;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final int ᲈᛵᲇᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᲀᛵᛴᛶ.ᛲᛴᲁᛷ((Bitmap) this.ᛲᛲᛸᲈ);
            default:
                return ((ᛳᛶᛴᲁ) this.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ();
        }
    }

    public ᛷᛸᲇᲇ(Resources resources, ᛳᛶᛴᲁ r3) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(resources, "Argument must not be null");
        this.ᛲᛲᛸᲈ = resources;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r3, "Argument must not be null");
        this.ᲁᲈᲁᛶ = r3;
    }
}
