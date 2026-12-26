package yyds;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᲁᛶ implements View.OnFocusChangeListener {
    public final /* synthetic */ SearchView ᛶᛴᛵᲁ;

    public ᛵᲀᲁᛶ(SearchView searchView) {
        this.ᛶᛴᛵᲁ = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        SearchView searchView = this.ᛶᛴᛵᲁ;
        View.OnFocusChangeListener onFocusChangeListener = searchView.ᛴᛸᲁᛷ;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z);
        }
    }
}
