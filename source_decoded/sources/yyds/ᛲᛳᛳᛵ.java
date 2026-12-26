package yyds;

import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᛳᛵ extends ᲁᛱᛸᛱ {
    @Override // yyds.ᲁᛱᛸᛱ
    public final void ᛶᛴᛵᲁ(boolean z) {
        ((WindowInsetsController) this.ᲈᛵᲇᛶ).setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // yyds.ᲁᛱᛸᛱ
    public final void ᲇᛲᛲᛳ() {
        ((WindowInsetsController) this.ᲈᛵᲇᛶ).setSystemBarsBehavior(2);
    }

    @Override // yyds.ᲁᛱᛸᛱ
    public final void ᲈᛵᲇᛶ(boolean z) {
        ((WindowInsetsController) this.ᲈᛵᲇᛶ).setSystemBarsAppearance(z ? 8 : 0, 8);
    }
}
