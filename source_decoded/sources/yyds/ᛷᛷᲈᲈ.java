package yyds;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛷᲈᲈ implements ᛱᲇᲈ, ᛳᛳᲇᛱ, AdapterView.OnItemClickListener {
    public Rect ᛴᛱᛲᛵ;

    public static int ᲁᲈᛳᛸ(ListAdapter listAdapter, Context context, int i) {
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(0, 0);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (ᛱᛶᲈᛲ) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (ᛱᛶᲈᛲ) listAdapter).ᛴᛱᛲᛵ.ᛵᛷᛶ((MenuItem) listAdapter.getItem(i), this, !(this instanceof ᛲᛴᲇᛶ) ? 0 : 4);
    }

    public abstract void ᛲᛴᲁᛷ(int i);

    public abstract void ᛵᛷᛶ(PopupWindow.OnDismissListener onDismissListener);

    public abstract void ᛶᛲᲁᲀ(View view);

    public void ᛷᲈᛸᲀ(ᛳᛱᛶᲈ r1) {
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛸᛳᛱᛷ(ᛷᛲᛱ r1) {
        return false;
    }

    public abstract void ᛸᛳᛶᲁ(boolean z);

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲀᛵᛵᲁ(ᛷᛲᛱ r1) {
        return false;
    }

    public abstract void ᲁᛱᲇᛳ(boolean z);

    public abstract void ᲁᛵᲀᛵ(int i);

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛲᛲᛳ(Context context, ᛳᛱᛶᲈ r2) {
    }

    public abstract void ᲇᲈᛱᛵ(int i);
}
