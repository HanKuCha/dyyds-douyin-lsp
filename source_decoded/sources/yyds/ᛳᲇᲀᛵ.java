package yyds;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᲇᲀᛵ extends ᛶᲇᛵᛴ {
    public static final ᲀᲇᲈᲇ ᲀᛵᛵᲁ = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, WindowInsets.CONSUMED);

    public ᛳᲇᲀᛵ(ᲀᲇᲈᲇ r1, WindowInsets windowInsets) {
        super(r1, windowInsets);
    }

    @Override // yyds.ᛳᛵᛶ, yyds.ᛱᛲᛱᛴ
    public boolean ᛵᛷᛶ(int i) {
        return this.ᲇᛲᛲᛳ.isVisible(ᛶᛱᛳᛲ.ᛶᛴᛵᲁ(i));
    }

    @Override // yyds.ᛳᛵᛶ, yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public ᛱᛵᲁᲇ ᛸᛳᛱᛷ(int i) {
        return ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ.getInsetsIgnoringVisibility(ᛶᛱᛳᛲ.ᛶᛴᛵᲁ(i)));
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public void ᲁᲈᛳᛸ(View view) {
    }

    @Override // yyds.ᛳᛵᛶ, yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public ᛱᛵᲁᲇ ᲁᲈᲁᛶ(int i) {
        return ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ.getInsets(ᛶᛱᛳᛲ.ᛶᛴᛵᲁ(i)));
    }
}
