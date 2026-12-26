package yyds;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᲁᲀᲀ extends ViewGroup.MarginLayoutParams {
    public ᛳᛵᲁᲈ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public final Rect ᲈᛵᲇᛶ;

    public ᲈᲁᲀᲀ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᲈᛵᲇᛶ = new Rect();
        this.ᲇᛲᛲᛳ = true;
        this.ᛸᛲᛵᲁ = false;
    }

    public ᲈᲁᲀᲀ(int i, int i2) {
        super(i, i2);
        this.ᲈᛵᲇᛶ = new Rect();
        this.ᲇᛲᛲᛳ = true;
        this.ᛸᛲᛵᲁ = false;
    }

    public ᲈᲁᲀᲀ(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.ᲈᛵᲇᛶ = new Rect();
        this.ᲇᛲᛲᛳ = true;
        this.ᛸᛲᛵᲁ = false;
    }

    public ᲈᲁᲀᲀ(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.ᲈᛵᲇᛶ = new Rect();
        this.ᲇᛲᛲᛳ = true;
        this.ᛸᛲᛵᲁ = false;
    }

    public ᲈᲁᲀᲀ(ᲈᲁᲀᲀ r1) {
        super((ViewGroup.LayoutParams) r1);
        this.ᲈᛵᲇᛶ = new Rect();
        this.ᲇᛲᛲᛳ = true;
        this.ᛸᛲᛵᲁ = false;
    }
}
