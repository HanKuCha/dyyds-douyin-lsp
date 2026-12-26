package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᲈᛶ extends SeekBar {
    public final ᛳᛶᛵᛵ ᛴᛱᛲᛵ;

    public ᲁᛴᲈᛶ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538809);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛳᛶᛵᛵ r2 = new ᛳᛶᛵᛵ(this);
        this.ᛴᛱᛲᛵ = r2;
        r2.ᲇᲀᛴᛸ(attributeSet, 1711538809);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛳᛶᛵᛵ r2 = this.ᛴᛱᛲᛵ;
        ᲁᛴᲈᛶ r0 = r2.ᛸᛴᲈᛳ;
        Drawable drawable = r2.ᲈᛴᛱᲇ;
        if (drawable != null && drawable.isStateful() && drawable.setState(r0.getDrawableState())) {
            r0.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.ᛴᛱᛲᛵ.ᲀᛱᛶ(canvas);
    }
}
