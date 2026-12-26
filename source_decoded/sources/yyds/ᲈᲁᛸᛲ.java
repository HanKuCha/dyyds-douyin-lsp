package yyds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛸᛲ extends ᲀᛳᛴᛷ {
    public ᛷᛲᛱ ᛵᲇᛴᲇ;
    public final byte ᛸᛳᛶᲁ;
    public final byte ᲁᛵᲀᛵ;
    public ᛵᛱᲈᲀ ᲈᛶᛱᛳ;

    public ᲈᲁᛸᛲ(Context context, boolean z) {
        super(context, z);
        if (1 == ᲀᛶᛳᲀ.ᛶᛴᛵᲁ(context.getResources().getConfiguration())) {
            this.ᛸᛳᛶᲁ = (byte) 21;
            this.ᲁᛵᲀᛵ = (byte) 22;
        } else {
            this.ᛸᛳᛶᲁ = (byte) 22;
            this.ᲁᛵᲀᛵ = (byte) 21;
        }
    }

    @Override // yyds.ᲀᛳᛴᛷ, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ᛱᛶᲈᛲ r0;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.ᲈᛶᛱᛳ != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                r0 = (ᛱᛶᲈᛲ) headerViewListAdapter.getWrappedAdapter();
            } else {
                r0 = (ᛱᛶᲈᛲ) adapter;
                headersCount = 0;
            }
            ᛷᛲᛱ r1 = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= r0.getCount()) ? null : r0.getItem(i);
            ᛷᛲᛱ r2 = this.ᛵᲇᛴᲇ;
            if (r2 != r1) {
                ᛳᛱᛶᲈ r3 = r0.ᛴᛱᛲᛵ;
                if (r2 != null) {
                    this.ᲈᛶᛱᛳ.ᲇᲈᛱᛵ(r3, r2);
                }
                this.ᛵᲇᛴᲇ = r1;
                if (r1 != null) {
                    this.ᲈᛶᛱᛳ.ᛲᛴᲁᛷ(r3, r1);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.ᛸᛳᛶᲁ) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.ᲁᛵᲀᛵ) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (ᛱᛶᲈᛲ) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (ᛱᛶᲈᛲ) adapter).ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(ᛵᛱᲈᲀ r1) {
        this.ᲈᛶᛱᛳ = r1;
    }

    @Override // yyds.ᲀᛳᛴᛷ, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
