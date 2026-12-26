package yyds;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᲀᲁ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final TextView ᛷᲈᛸᲀ;
    public final LinearLayout ᛸᛳᛱᛷ;
    public final CustomRecyclerView ᲀᛵᛵᲁ;
    public final ImageView ᲁᲈᲁᛶ;

    public ᛵᛶᲀᲁ(LinearLayout linearLayout, TextView textView, ImageView imageView, LinearLayout linearLayout2, CustomRecyclerView customRecyclerView, TextView textView2) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = imageView;
        this.ᛸᛳᛱᛷ = linearLayout2;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = textView2;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
