package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᲈᲇ implements ᛳᛶᛴᲁ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᲀᲁᲈᲇ(byte[] bArr) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(bArr, "Argument must not be null");
        this.ᛲᛲᛸᲈ = bArr;
    }

    private final void ᛴᛱᛲᛵ() {
    }

    private final void ᛶᛴᛵᲁ() {
    }

    private final void ᲇᛲᛲᛳ() {
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Object get() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (AnimatedImageDrawable) obj;
            case 1:
                return (byte[]) obj;
            case 2:
                return obj;
            default:
                return (Bitmap) obj;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final Class ᛸᛲᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return this.ᛲᛲᛸᲈ.getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final void ᲇᛸᛵᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.ᛲᛲᛸᲈ;
                animatedImageDrawable.stop();
                animatedImageDrawable.clearAnimationCallbacks();
                break;
        }
    }

    @Override // yyds.ᛳᛶᛴᲁ
    public final int ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj;
                return (ᲀᛵᛴᛶ.ᛵᛷᛶ(Bitmap.Config.ARGB_8888) * (animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth())) << 1;
            case 1:
                return ((byte[]) obj).length;
            case 2:
                return 1;
            default:
                return ᲀᛵᛴᛶ.ᛲᛴᲁᛷ((Bitmap) obj);
        }
    }

    public /* synthetic */ ᲀᲁᲈᲇ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    public ᲀᲁᲈᲇ(Object obj) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(obj, "Argument must not be null");
        this.ᛲᛲᛸᲈ = obj;
    }
}
