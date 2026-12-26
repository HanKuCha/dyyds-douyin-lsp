package yyds;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᛵᛶ extends ᲁᛳᲀᲇ {
    public static final ᲀᲇᲈᲇ ᛸᛳᛱᛷ = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, WindowInsets.CONSUMED);

    public ᛳᛵᛶ(ᲀᲇᲈᲇ r1, WindowInsets windowInsets) {
        super(r1, windowInsets);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public boolean ᛵᛷᛶ(int i) {
        return this.ᲇᛲᛲᛳ.isVisible(ᛷᲀᛱᲁ.ᛶᛴᛵᲁ(i));
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public final void ᛸᛲᛵᲁ(View view) {
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public ᛱᛵᲁᲇ ᛸᛳᛱᛷ(int i) {
        return ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ.getInsetsIgnoringVisibility(ᛷᲀᛱᲁ.ᛶᛴᛵᲁ(i)));
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public ᛱᛵᲁᲇ ᲁᲈᲁᛶ(int i) {
        return ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ.getInsets(ᛷᲀᛱᲁ.ᛶᛴᛵᲁ(i)));
    }
}
