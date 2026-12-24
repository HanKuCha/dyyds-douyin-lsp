package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᲀᲀᛸ implements ᛶᲈᲁᛱ {
    public final ᲀᲇᛵᲀ ᛲᛲᛸᲈ;
    public final ImageView ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛸᛳᛱᛷ;
    public Animatable ᲁᲈᲁᛶ;

    public ᛱᲀᲀᛸ(ImageView imageView, byte b) {
        this.ᛸᛳᛱᛷ = b;
        this.ᛴᛱᛲᛵ = imageView;
        this.ᛲᛲᛸᲈ = new ᲀᲇᛵᲀ(imageView);
    }

    public final String toString() {
        return "Target for: " + this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛲᛸᲈ(ᛲᛴᲈᛸ r1) {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.remove(r1);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛴᲁᛷ(Drawable drawable) {
        ᛶᛴᛵᲁ(null);
        this.ᲁᲈᲁᛶ = null;
        this.ᛴᛱᛲᛵ.setImageDrawable(drawable);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛴᛱᛲᛵ(Drawable drawable) {
        ᛶᛴᛵᲁ(null);
        this.ᲁᲈᲁᛶ = null;
        this.ᛴᛱᛲᛵ.setImageDrawable(drawable);
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
        Animatable animatable = this.ᲁᲈᲁᛶ;
        if (animatable != null) {
            animatable.start();
        }
    }

    public final void ᛶᛴᛵᲁ(Object obj) {
        byte b = this.ᛸᛳᛱᛷ;
        ImageView imageView = this.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                imageView.setImageBitmap((Bitmap) obj);
                break;
            default:
                imageView.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛷᲈᛸᲀ(ᛲᛴᲈᛸ r7) throws Throwable {
        ᲀᲇᛵᲀ r6 = this.ᛲᛲᛸᲈ;
        ArrayList arrayList = r6.ᲈᛵᲇᛶ;
        ImageView imageView = r6.ᛶᛴᛵᲁ;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i = r6.ᛶᛴᛵᲁ(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        int i2 = r6.ᛶᛴᛵᲁ(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE)) {
            r7.ᲁᲈᛳᛸ(i, i2);
            return;
        }
        if (!arrayList.contains(r7)) {
            arrayList.add(r7);
        }
        if (r6.ᲇᛲᛲᛳ == null) {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            ᛶᛵᛴᛷ r0 = new ᛶᛵᛴᛷ(r6);
            r6.ᲇᛲᛲᛳ = r0;
            viewTreeObserver.addOnPreDrawListener(r0);
        }
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final ᛸᛴᲁ ᛸᛳᛶᲁ() {
        Object tag = this.ᛴᛱᛲᛵ.getTag(1711866453);
        if (tag != null) {
            if (tag instanceof ᛸᛴᲁ) {
                return (ᛸᛴᲁ) tag;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲁᛵᲀᛵ(Drawable drawable) {
        ᲀᲇᛵᲀ r0 = this.ᛲᛲᛸᲈ;
        ViewTreeObserver viewTreeObserver = r0.ᛶᛴᛵᲁ.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(r0.ᲇᛲᛲᛳ);
        }
        r0.ᲇᛲᛲᛳ = null;
        r0.ᲈᛵᲇᛶ.clear();
        Animatable animatable = this.ᲁᲈᲁᛶ;
        if (animatable != null) {
            animatable.stop();
        }
        ᛶᛴᛵᲁ(null);
        this.ᲁᲈᲁᛶ = null;
        this.ᛴᛱᛲᛵ.setImageDrawable(drawable);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛴᛱᲇ(ᛸᛴᲁ r2) {
        this.ᛴᛱᛲᛵ.setTag(1711866453, r2);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛵᲇᛶ(Object obj) {
        ᛶᛴᛵᲁ(obj);
        if (!(obj instanceof Animatable)) {
            this.ᲁᲈᲁᛶ = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.ᲁᲈᲁᛶ = animatable;
        animatable.start();
    }
}
