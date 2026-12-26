package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᲁᛸ implements ᛳᛶᛴᲁ, ᲁᛶᛵᲇ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final Drawable ᛴᛱᛲᛵ;

    public ᲈᛳᲁᛸ(Drawable drawable, byte b) {
        this.ᛲᛲᛸᲈ = b;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(drawable, "Argument must not be null");
        this.ᛴᛱᛲᛵ = drawable;
    }

    private final void ᲇᛲᛲᛳ() {
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Object get() {
        Drawable drawable = this.ᛴᛱᛲᛵ;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // yyds.ᲁᛶᛵᲇ
    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛲᛲᛸᲈ;
        Drawable drawable = this.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛵᲁᲈᛴ) drawable).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ.prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof ᛵᲁᲈᛴ) {
                    ((ᛵᲁᲈᛴ) drawable).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ.prepareToDraw();
                }
                break;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Class ᛸᛲᛵᲁ() {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛵᲁᲈᛴ.class;
            default:
                return this.ᛴᛱᛲᛵ.getClass();
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final void ᲇᛸᛵᛶ() {
        ᛶᛸᲀᲀ r2;
        ᛶᛸᲀᲀ r5;
        ᛶᛸᲀᲀ r6;
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᲁᲈᛴ r7 = (ᛵᲁᲈᛴ) this.ᛴᛱᛲᛵ;
                r7.stop();
                r7.ᛸᛳᛱᛷ = true;
                ᛸᛱᛸᛶ r8 = r7.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
                ᛵᛵᛱᲈ r1 = r8.ᛸᛲᛵᲁ;
                r8.ᲇᛲᛲᛳ.clear();
                Bitmap bitmap = r8.ᲁᲈᛳᛸ;
                if (bitmap != null) {
                    r8.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ(bitmap);
                    r8.ᲁᲈᛳᛸ = null;
                }
                r8.ᛴᛱᛲᛵ = false;
                ᛳᛳᛶᲈ r3 = r8.ᛸᛳᛱᛷ;
                if (r3 != null) {
                    r1.ᛶᛴᛵᲁ(r3);
                    r8.ᛸᛳᛱᛷ = null;
                }
                ᛳᛳᛶᲈ r4 = r8.ᛷᲈᛸᲀ;
                if (r4 != null) {
                    r1.ᛶᛴᛵᲁ(r4);
                    r8.ᛷᲈᛸᲀ = null;
                }
                ᛳᛳᛶᲈ r9 = r8.ᛶᛲᲁᲀ;
                if (r9 != null) {
                    r1.ᛶᛴᛵᲁ(r9);
                    r8.ᛶᛲᲁᲀ = null;
                }
                ᲁᛸᛸᛶ r10 = r8.ᛶᛴᛵᲁ;
                ᛸᛴᲇ r11 = r10.ᲇᛲᛲᛳ;
                r10.ᲁᲈᛳᛸ = null;
                byte[] bArr = r10.ᛸᛳᛱᛷ;
                if (bArr != null && (r6 = (ᛶᛸᲀᲀ) r11.ᲁᲈᲁᛶ) != null) {
                    r6.ᛲᛲᛸᲈ(bArr);
                }
                int[] iArr = r10.ᲀᛵᛵᲁ;
                if (iArr != null && (r5 = (ᛶᛸᲀᲀ) r11.ᲁᲈᲁᛶ) != null) {
                    r5.ᛲᛲᛸᲈ(iArr);
                }
                Bitmap bitmap2 = r10.ᛶᛲᲁᲀ;
                if (bitmap2 != null) {
                    ((ᲇᛷᛴᛴ) r11.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ(bitmap2);
                }
                r10.ᛶᛲᲁᲀ = null;
                r10.ᛸᛲᛵᲁ = null;
                r10.ᲁᛵᲀᛵ = null;
                byte[] bArr2 = r10.ᲇᛸᛵᛶ;
                if (bArr2 != null && (r2 = (ᛶᛸᲀᲀ) r11.ᲁᲈᲁᛶ) != null) {
                    r2.ᛲᛲᛸᲈ(bArr2);
                }
                r8.ᲀᛵᛵᲁ = true;
                break;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final int ᲈᛵᲇᛶ() {
        byte b = this.ᛲᛲᛸᲈ;
        Drawable drawable = this.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛱᛸᛶ r3 = ((ᛵᲁᲈᛴ) drawable).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
                ᲁᛸᛸᛶ r0 = r3.ᛶᛴᛵᲁ;
                return r0.ᛸᛲᛵᲁ.limit() + r0.ᛸᛳᛱᛷ.length + (r0.ᲀᛵᛵᲁ.length << 2) + r3.ᲁᛱᲇᛳ;
            default:
                return Math.max(1, (drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth()) << 2);
        }
    }
}
