package yyds;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛸᛷ implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ ᛵᛴᛴᛷ ᛶᛴᛵᲁ;

    public ᲈᛸᛸᛷ(View view, ᛵᛴᛴᛷ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(view, ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(view, windowInsets)).ᲈᛵᲇᛶ();
    }
}
