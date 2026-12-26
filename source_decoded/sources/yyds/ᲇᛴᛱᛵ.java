package yyds;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᛱᛵ {
    public final ᛴᲀᛴᛸ ᛶᛴᛵᲁ;

    public ᲇᛴᛱᛵ(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.ᛶᛴᛵᲁ = new ᛲᛸᛱᛶ(nestedScrollView);
        } else {
            this.ᛶᛴᛵᲁ = new ᛲᛸᛲᲈ((byte) 14);
        }
    }
}
