package yyds;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛴᲈ extends ᛳᲇᲀᛵ {
    public ᛵᛷᛴᲈ(ᲀᲇᲈᲇ r1, WindowInsets windowInsets) {
        super(r1, windowInsets);
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public List<Rect> ᛴᛱᛲᛵ(int i) {
        return this.ᲇᛲᛲᛳ.getBoundingRectsIgnoringVisibility(ᛶᛱᛳᛲ.ᛶᛴᛵᲁ(i));
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public void ᛶᛲᲁᲀ() {
    }

    @Override // yyds.ᛴᛱᛷ, yyds.ᛱᛲᛱᛴ
    public List<Rect> ᲇᛸᛵᛶ(int i) {
        return this.ᲇᛲᛲᛳ.getBoundingRects(ᛶᛱᛳᛲ.ᛶᛴᛵᲁ(i));
    }
}
