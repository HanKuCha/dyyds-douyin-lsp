package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᲇᛶ implements View.OnKeyListener {
    public final /* synthetic */ SearchView ᛴᛱᛲᛵ;

    public ᲈᛵᲇᛶ(SearchView searchView) {
        this.ᛴᛱᛲᛵ = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        int length;
        SearchView searchView = this.ᛴᛱᛲᛵ;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.ᛵᲇᛴᲇ;
        if (searchView.ᛸᛲᛱᲀ != null) {
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i == 66) {
                    view.cancelLongPress();
                    searchView.getContext().startActivity(searchView.ᛸᛳᛱᛷ("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                    return true;
                }
            } else if (searchView.ᛸᛲᛱᲀ != null && searchView.ᛶᛷᛷᛶ != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                if (i == 66 || i == 84 || i == 61) {
                    searchView.ᲁᲈᛳᛸ(searchAutoComplete.getListSelection());
                    return true;
                }
                if (i == 21) {
                    length = 0;
                } else if (i == 22) {
                    length = searchAutoComplete.length();
                } else if (i == 19) {
                    searchAutoComplete.getListSelection();
                    return false;
                }
                searchAutoComplete.setSelection(length);
                searchAutoComplete.setListSelection(0);
                searchAutoComplete.clearListSelection();
                ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(searchAutoComplete, 1);
                if (searchAutoComplete.enoughToFilter()) {
                    searchAutoComplete.showDropDown();
                }
                return true;
            }
        }
        return false;
    }
}
