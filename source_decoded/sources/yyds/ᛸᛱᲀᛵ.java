package yyds;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᲀᛵ extends ᛲᲀᛵᲈ {
    @Override // yyds.ᛲᲀᛵᲈ, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getLayoutDirection() != 1) {
            super.draw(canvas);
            return;
        }
        float fExactCenterX = getBounds().exactCenterX();
        canvas.scale(-1.0f, 1.0f, fExactCenterX, 0.0f);
        super.draw(canvas);
        canvas.scale(-1.0f, 1.0f, fExactCenterX, 0.0f);
    }

    @Override // yyds.ᛲᲀᛵᲈ, android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        boolean padding = this.ᛴᛱᛲᛵ.getPadding(rect);
        if (getLayoutDirection() == 1) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    @Override // yyds.ᛲᲀᛵᲈ, android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        super.onLayoutDirectionChanged(i);
        return true;
    }
}
