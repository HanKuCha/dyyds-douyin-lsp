package yyds;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲀᛷᛸ extends BaseAdapter implements Filterable {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public ᲈᲇᛳᛶ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public ᛳᲁᛴᛳ ᲀᛵᛵᲁ;
    public ᛸᲇᛱᲈ ᲁᲈᛳᛸ;
    public Cursor ᲁᲈᲁᛶ;

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.ᛴᛱᛲᛵ || (cursor = this.ᲁᲈᲁᛶ) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.ᛴᛱᛲᛵ) {
            return null;
        }
        this.ᲁᲈᲁᛶ.moveToPosition(i);
        if (view == null) {
            ᛵᛴᛲᛶ r2 = (ᛵᛴᛲᛶ) this;
            view = r2.ᛲᛴᲁᛷ.inflate(r2.ᲁᛱᲇᛳ, viewGroup, false);
        }
        ᛶᛴᛵᲁ(view, this.ᲁᲈᲁᛶ);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        ᛸᲇᛱᲈ r0 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            return r0;
        }
        ᛸᲇᛱᲈ r1 = new ᛸᲇᛱᲈ();
        r1.ᛶᛴᛵᲁ = this;
        this.ᲁᲈᛳᛸ = r1;
        return r1;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.ᛴᛱᛲᛵ || (cursor = this.ᲁᲈᲁᛶ) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.ᲁᲈᲁᛶ;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.ᛴᛱᛲᛵ && (cursor = this.ᲁᲈᲁᛶ) != null && cursor.moveToPosition(i)) {
            return this.ᲁᲈᲁᛶ.getLong(this.ᛸᛳᛱᛷ);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.ᛴᛱᛲᛵ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.ᲁᲈᲁᛶ.moveToPosition(i)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            ᛵᛴᛲᛶ r3 = (ᛵᛴᛲᛶ) this;
            view = r3.ᛲᛴᲁᛷ.inflate(r3.ᛶᛲᲁᲀ, viewGroup, false);
            view.setTag(new ᛸᛶᛶᲀ(view));
            ((ImageView) view.findViewById(1711866348)).setImageResource(r3.ᲈᛶᛱᛳ);
        }
        ᛶᛴᛵᲁ(view, this.ᲁᲈᲁᛶ);
        return view;
    }

    public abstract void ᛶᛴᛵᲁ(View view, Cursor cursor);

    public abstract String ᲇᛲᛲᛳ(Cursor cursor);

    public void ᲈᛵᲇᛶ(Cursor cursor) {
        Cursor cursor2 = this.ᲁᲈᲁᛶ;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                ᛳᲁᛴᛳ r1 = this.ᲀᛵᛵᲁ;
                if (r1 != null) {
                    cursor2.unregisterContentObserver(r1);
                }
                ᲈᲇᛳᛶ r2 = this.ᛷᲈᛸᲀ;
                if (r2 != null) {
                    cursor2.unregisterDataSetObserver(r2);
                }
            }
            this.ᲁᲈᲁᛶ = cursor;
            if (cursor != null) {
                ᛳᲁᛴᛳ r3 = this.ᲀᛵᛵᲁ;
                if (r3 != null) {
                    cursor.registerContentObserver(r3);
                }
                ᲈᲇᛳᛶ r4 = this.ᛷᲈᛸᲀ;
                if (r4 != null) {
                    cursor.registerDataSetObserver(r4);
                }
                this.ᛸᛳᛱᛷ = cursor.getColumnIndexOrThrow("_id");
                this.ᛴᛱᛲᛵ = true;
                notifyDataSetChanged();
            } else {
                this.ᛸᛳᛱᛷ = -1;
                this.ᛴᛱᛲᛵ = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }
}
