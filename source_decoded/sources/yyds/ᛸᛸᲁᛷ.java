package yyds;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛸᲁᛷ extends ᛴᛱᛷ {
    public ᛱᛵᲁᲇ ᲁᲈᲁᛶ;

    public ᛸᛸᲁᛷ(ᲀᲇᲈᲇ r1, WindowInsets windowInsets) {
        super(r1, windowInsets);
        this.ᲁᲈᲁᛶ = null;
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public boolean ᛲᛴᲁᛷ() {
        return this.ᲇᛲᛲᛳ.isConsumed();
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public final ᛱᛵᲁᲇ ᲀᛵᛵᲁ() {
        ᛱᛵᲁᲇ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            return r0;
        }
        WindowInsets windowInsets = this.ᲇᛲᛲᛳ;
        ᛱᛵᲁᲇ r1 = ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.ᲁᲈᲁᛶ = r1;
        return r1;
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public ᲀᲇᲈᲇ ᲇᛲᛲᛳ() {
        return ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, this.ᲇᛲᛲᛳ.consumeSystemWindowInsets());
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public ᲀᲇᲈᲇ ᲈᛵᲇᛶ() {
        return ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, this.ᲇᛲᛲᛳ.consumeStableInsets());
    }
}
