package yyds;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛱᛶ implements ᛴᲀᛴᛸ {
    public final ScrollFeedbackProvider ᛴᛱᛲᛵ;

    public ᛲᛸᛱᛶ(NestedScrollView nestedScrollView) {
        this.ᛴᛱᛲᛵ = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // yyds.ᛴᲀᛴᛸ
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.ᛴᛱᛲᛵ.onScrollLimit(i, i2, i3, z);
    }

    @Override // yyds.ᛴᲀᛴᛸ
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.ᛴᛱᛲᛵ.onScrollProgress(i, i2, i3, i4);
    }
}
