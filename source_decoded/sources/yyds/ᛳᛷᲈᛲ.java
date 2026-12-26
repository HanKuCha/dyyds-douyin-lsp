package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲈᛲ extends RatingBar {
    public final ᛸᛴᲇ ᛴᛱᛲᛵ;

    public ᛳᛷᲈᛲ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538778);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛸᛴᲇ r2 = new ᛸᛴᲇ(this);
        this.ᛴᛱᛲᛵ = r2;
        r2.ᲇᲀᛴᛸ(attributeSet, 1711538778);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
