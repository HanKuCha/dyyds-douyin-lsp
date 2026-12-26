package yyds;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛱᲀ extends Drawable {
    public final ActionBarContainer ᛶᛴᛵᲁ;

    public ᛲᛸᛱᲀ(ActionBarContainer actionBarContainer) {
        this.ᛶᛴᛵᲁ = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.ᛶᛴᛵᲁ;
        if (actionBarContainer.ᲁᲈᛳᛸ) {
            Drawable drawable = actionBarContainer.ᛷᲈᛸᲀ;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.ᛸᛳᛱᛷ;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.ᲀᛵᛵᲁ;
        if (drawable3 == null || !actionBarContainer.ᛶᛲᲁᲀ) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.ᛶᛴᛵᲁ;
        if (actionBarContainer.ᲁᲈᛳᛸ) {
            if (actionBarContainer.ᛷᲈᛸᲀ != null) {
                actionBarContainer.ᛸᛳᛱᛷ.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.ᛸᛳᛱᛷ;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
