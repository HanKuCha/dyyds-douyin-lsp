package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛲᲀᛸᲇ extends ImageView {
    public final ᛲᛸᛱᲇ ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᲀᛸᲇ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        this.ᲁᲈᲁᛶ = false;
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛲᲁᛴᲁ r1 = new ᛲᲁᛴᲁ(this);
        this.ᛴᛱᛲᛵ = r1;
        r1.ᛷᲈᛸᲀ(attributeSet, i);
        ᛲᛸᛱᲇ r2 = new ᛲᛸᛱᲇ(this);
        this.ᛲᛲᛸᲈ = r2;
        r2.ᛸᛲᛵᲁ(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        ᛲᛸᛱᲇ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᲁᲈᲁᛶ();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᛸᛳᛱᛷ();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        ᲈᛲᛶ r1;
        ᛲᛸᛱᲇ r2 = this.ᛲᛲᛸᲈ;
        if (r2 == null || (r1 = (ᲈᛲᛶ) r2.ᛸᛲᛵᲁ) == null) {
            return null;
        }
        return (ColorStateList) r1.ᲇᛲᛲᛳ;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        ᲈᛲᛶ r1;
        ᛲᛸᛱᲇ r2 = this.ᛲᛲᛸᲈ;
        if (r2 == null || (r1 = (ᲈᛲᛶ) r2.ᛸᛲᛵᲁ) == null) {
            return null;
        }
        return (PorterDuff.Mode) r1.ᛸᛲᛵᲁ;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛲᲁᲀ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲁᛱᲇᛳ(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ᛲᛸᛱᲇ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ᛲᛸᛱᲇ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null && drawable != null && !this.ᲁᲈᲁᛶ) {
            r0.ᲈᛵᲇᛶ = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
            if (this.ᲁᲈᲁᛶ) {
                return;
            }
            ImageView imageView = (ImageView) r0.ᲇᛲᛲᛳ;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(r0.ᲈᛵᲇᛶ);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.ᲁᲈᲁᛶ = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ᛲᛸᛱᲇ r2 = this.ᛲᛲᛸᲈ;
        if (r2 != null) {
            ImageView imageView = (ImageView) r2.ᲇᛲᛲᛳ;
            if (i != 0) {
                Drawable drawable = ᛶᛵᲈ.ᲁᛱᲇᛳ(imageView.getContext(), i);
                if (drawable != null) {
                    ᲀᛸᛳᛸ.ᛶᛴᛵᲁ(drawable);
                }
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageDrawable(null);
            }
            r2.ᛶᛴᛵᲁ();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ᛲᛸᛱᲇ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛵᲇᛴᲇ(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ᛲᛸᛱᲇ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            ᲈᛲᛶ r0 = (ᲈᛲᛶ) r1.ᛸᛲᛵᲁ;
            if (r0 == null) {
                r0 = new ᲈᛲᛶ();
                r1.ᛸᛲᛵᲁ = r0;
            }
            r0.ᲇᛲᛲᛳ = colorStateList;
            r0.ᲈᛵᲇᛶ = true;
            r1.ᛶᛴᛵᲁ();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        ᛲᛸᛱᲇ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            ᲈᛲᛶ r0 = (ᲈᛲᛶ) r1.ᛸᛲᛵᲁ;
            if (r0 == null) {
                r0 = new ᲈᛲᛶ();
                r1.ᛸᛲᛵᲁ = r0;
            }
            r0.ᛸᛲᛵᲁ = mode;
            r0.ᛶᛴᛵᲁ = true;
            r1.ᛶᛴᛵᲁ();
        }
    }
}
