package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛵᲁ implements Runnable {
    public final /* synthetic */ SearchView.SearchAutoComplete ᛴᛱᛲᛵ;

    public ᛸᛲᛵᲁ(SearchView.SearchAutoComplete searchAutoComplete) {
        this.ᛴᛱᛲᛵ = searchAutoComplete;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchView.SearchAutoComplete searchAutoComplete = this.ᛴᛱᛲᛵ;
        if (searchAutoComplete.ᲁᲈᛳᛸ) {
            ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
            searchAutoComplete.ᲁᲈᛳᛸ = false;
        }
    }
}
