package yyds;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛷᲈᛱᛶ implements ᛶᲈᲁᛱ {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public ᛸᛴᲁ ᲁᲈᲁᛶ;

    public ᛷᲈᛱᛶ(int i, int i2) {
        if (!ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(i, i2)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", " and height: "));
            throw null;
        }
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛲᛸᲈ(ᛲᛴᲈᛸ r1) {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛴᲁᛷ(Drawable drawable) {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public void ᛴᛱᛲᛵ(Drawable drawable) {
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛷᲈᛸᲀ(ᛲᛴᲈᛸ r2) throws Throwable {
        r2.ᲁᲈᛳᛸ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final ᛸᛴᲁ ᛸᛳᛶᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛴᛱᲇ(ᛸᛴᲁ r1) {
        this.ᲁᲈᲁᛶ = r1;
    }

    public ᛷᲈᛱᛶ() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
