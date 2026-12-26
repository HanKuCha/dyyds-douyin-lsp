package yyds;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.StateSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲁᛷ {
    public int ᛲᛲᛸᲈ;
    public GradientDrawable ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public GradientDrawable ᛶᛲᲁᲀ;
    public final ᛱᲁᲀᛱ ᛶᛴᛵᲁ;
    public ColorStateList ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public ColorStateList ᛸᛳᛱᛷ;
    public ColorStateList ᲀᛵᛵᲁ;
    public GradientDrawable ᲁᛱᲇᛳ;
    public PorterDuff.Mode ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;
    public final Paint ᲁᲈᛳᛸ = new Paint(1);
    public boolean ᲇᲈᛱᛵ = false;

    public ᛷᛲᲁᛷ(ᛱᲁᲀᛱ r3) {
        this.ᛶᛴᛵᲁ = r3;
    }

    public final ᛶᲁᛱᲇ ᛶᛴᛵᲁ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.ᛶᛲᲁᲀ = gradientDrawable;
        gradientDrawable.setCornerRadius(this.ᛴᛱᛲᛵ + 1.0E-5f);
        this.ᛶᛲᲁᲀ.setColor(-1);
        ᲈᛵᲇᛶ();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.ᲁᛱᲇᛳ = gradientDrawable2;
        gradientDrawable2.setCornerRadius(this.ᛴᛱᛲᛵ + 1.0E-5f);
        this.ᲁᛱᲇᛳ.setColor(0);
        this.ᲁᛱᲇᛳ.setStroke(this.ᛲᛲᛸᲈ, this.ᲀᛵᛵᲁ);
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ}), this.ᲈᛵᲇᛶ, this.ᛸᛲᛵᲁ, this.ᲇᛲᛲᛳ, this.ᲇᛸᛵᛶ);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.ᛲᛴᲁᛷ = gradientDrawable3;
        gradientDrawable3.setCornerRadius(this.ᛴᛱᛲᛵ + 1.0E-5f);
        this.ᛲᛴᲁᛷ.setColor(-1);
        ColorStateList colorStateList = this.ᛷᲈᛸᲀ;
        int[] iArr = ᲈᲀᛳᛷ.ᲁᛱᲇᛳ;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(ᲈᲀᛳᛷ.ᛶᛲᲁᲀ, colorStateList.getDefaultColor()) : 0;
        int iMin = Math.min(Color.alpha(colorForState) << 1, 255);
        int i = ᛶᛸᛴᲇ.ᛶᛴᛵᲁ;
        if (iMin < 0 || iMin > 255) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("alpha must be between 0 and 255.");
            return null;
        }
        int i2 = (colorForState & 16777215) | (iMin << 24);
        int[][] iArr2 = {iArr, StateSet.NOTHING};
        int colorForState2 = colorStateList != null ? colorStateList.getColorForState(ᲈᲀᛳᛷ.ᲁᲈᛳᛸ, colorStateList.getDefaultColor()) : 0;
        int iMin2 = Math.min(Color.alpha(colorForState2) << 1, 255);
        if (iMin2 >= 0 && iMin2 <= 255) {
            return new ᛶᲁᛱᲇ(new ColorStateList(iArr2, new int[]{i2, (colorForState2 & 16777215) | (iMin2 << 24)}), insetDrawable, this.ᛲᛴᲁᛷ);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("alpha must be between 0 and 255.");
        return null;
    }

    public final void ᲈᛵᲇᛶ() {
        GradientDrawable gradientDrawable = this.ᛶᛲᲁᲀ;
        if (gradientDrawable != null) {
            gradientDrawable.setTintList(this.ᛸᛳᛱᛷ);
            PorterDuff.Mode mode = this.ᲁᲈᲁᛶ;
            if (mode != null) {
                this.ᛶᛲᲁᲀ.setTintMode(mode);
            }
        }
    }
}
