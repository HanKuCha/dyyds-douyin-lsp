package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛵᲁ implements View.OnClickListener {
    public final /* synthetic */ SearchView ᛴᛱᛲᛵ;

    public ᛶᛴᛵᲁ(SearchView searchView) {
        this.ᛴᛱᛲᛵ = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchView searchView = this.ᛴᛱᛲᛵ;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.ᛵᲇᛴᲇ;
        if (view == searchView.ᲇᲈᛷᲈ) {
            searchView.ᛵᲇᛴᲇ(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.ᛳᲁᲇ;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.ᛲᲀᛳᛶ) {
            searchView.ᛷᲈᛸᲀ();
            return;
        }
        if (view == searchView.ᛳᲈᲁᛲ) {
            searchView.ᛲᛴᲁᛷ();
            return;
        }
        if (view != searchView.ᲁᛵᛵᛶ) {
            if (view == searchAutoComplete) {
                ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(searchAutoComplete);
                return;
            }
            return;
        }
        SearchableInfo searchableInfo = searchView.ᛸᛲᛱᲀ;
        if (searchableInfo != null) {
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.ᲀᛵᛵᲁ(searchView.ᲁᛳᛵᲀ, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.ᲇᛱᲈᛵ);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }
}
