package yyds;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛳᛶ extends Drawable.ConstantState {
    public final ᛸᛱᛸᛶ ᛶᛴᛵᲁ;

    public ᛵᲁᛳᛶ(ᛸᛱᛸᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new ᛵᲁᲈᛴ(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new ᛵᲁᲈᛴ(this);
    }
}
