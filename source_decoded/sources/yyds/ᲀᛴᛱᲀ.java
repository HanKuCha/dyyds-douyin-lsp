package yyds;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛱᲀ extends ᛲᲀᛸᲇ implements ᲈᲀᛸᛲ {
    public final /* synthetic */ ᛱᛳᲀᛳ ᛸᛳᛱᛷ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛴᛱᲀ(ᛱᛳᲀᛳ r2, Context context) {
        super(context, null, 1711538209);
        this.ᛸᛳᛱᛷ = r2;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        ᲇᲇᛴᛲ.ᛶᛴᛵᲁ(this, getContentDescription());
        setOnTouchListener(new ᲇᛶᲀᛶ(this, this));
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.ᛸᛳᛱᛷ.ᲁᲈᛳᛸ();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }

    @Override // yyds.ᲈᲀᛸᛲ
    public final boolean ᲇᛲᛲᛳ() {
        return false;
    }

    @Override // yyds.ᲈᲀᛸᛲ
    public final boolean ᲈᛵᲇᛶ() {
        return false;
    }
}
