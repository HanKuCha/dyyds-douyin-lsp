package yyds;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᛱᲈ extends Filter {
    public ᲇᲀᛷᛸ ᛶᛴᛵᲁ;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursor;
        ᛵᛴᛲᛶ r3 = (ᛵᛴᛲᛶ) this.ᛶᛴᛵᲁ;
        SearchView searchView = r3.ᲇᲈᛱᛵ;
        String string = charSequence == null ? "" : charSequence.toString();
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursor = r3.ᛴᛱᛲᛵ(r3.ᛵᛷᛶ, string);
                if (cursor != null) {
                    cursor.getCount();
                } else {
                    cursor = null;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        } else {
            cursor = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursor != null) {
            filterResults.count = cursor.getCount();
            filterResults.values = cursor;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        ᲇᲀᛷᛸ r0 = this.ᛶᛴᛵᲁ;
        Cursor cursor = r0.ᲁᲈᲁᛶ;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        r0.ᲈᛵᲇᛶ((Cursor) obj);
    }
}
