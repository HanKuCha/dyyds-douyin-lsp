package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛴᲁ extends View {
    public boolean ᛴᛱᛲᛵ;

    public ᲇᲀᛴᲁ(Context context) {
        super(context);
        this.ᛴᛱᛲᛵ = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.ᛴᛱᛲᛵ = z;
    }

    public void setGuidelineBegin(int i) {
        ᛶᛵᲁᲀ r0 = (ᛶᛵᲁᲀ) getLayoutParams();
        if (this.ᛴᛱᛲᛵ && r0.ᛶᛴᛵᲁ == i) {
            return;
        }
        r0.ᛶᛴᛵᲁ = i;
        setLayoutParams(r0);
    }

    public void setGuidelineEnd(int i) {
        ᛶᛵᲁᲀ r0 = (ᛶᛵᲁᲀ) getLayoutParams();
        if (this.ᛴᛱᛲᛵ && r0.ᲈᛵᲇᛶ == i) {
            return;
        }
        r0.ᲈᛵᲇᛶ = i;
        setLayoutParams(r0);
    }

    public void setGuidelinePercent(float f) {
        ᛶᛵᲁᲀ r0 = (ᛶᛵᲁᲀ) getLayoutParams();
        if (this.ᛴᛱᛲᛵ && r0.ᲇᛲᛲᛳ == f) {
            return;
        }
        r0.ᲇᛲᛲᛳ = f;
        setLayoutParams(r0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
