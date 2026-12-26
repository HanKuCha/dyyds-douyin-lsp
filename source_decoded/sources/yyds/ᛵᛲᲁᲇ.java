package yyds;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᲁᲇ implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲀᛷᛱᛳ ᲈᛵᲇᛶ;

    public ᛵᛲᲁᲇ(ᲀᛷᛱᛳ r1, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᛶᛴᛵᲁ = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.ᛶᛴᛵᲁ.onMenuItemActionCollapse(this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.ᛶᛴᛵᲁ.onMenuItemActionExpand(this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(menuItem));
    }
}
