package yyds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᲁᛲ extends ᛳᛱᛶᲈ implements SubMenu {
    public final ᛷᛲᛱ ᲀᲈᛳᲁ;
    public final ᛳᛱᛶᲈ ᲇᛵᲀᛷ;

    public ᲀᛲᲁᛲ(Context context, ᛳᛱᛶᲈ r2, ᛷᛲᛱ r3) {
        super(context);
        this.ᲇᛵᲀᛷ = r2;
        this.ᲀᲈᛳᲁ = r3;
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.ᲀᲈᛳᲁ;
    }

    @Override // yyds.ᛳᛱᛶᲈ, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.ᲇᛵᲀᛷ.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        ᛵᲇᛴᲇ(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        ᛵᲇᛴᲇ(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        ᛵᲇᛴᲇ(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.ᲀᲈᛳᲁ.setIcon(drawable);
        return this;
    }

    @Override // yyds.ᛳᛱᛶᲈ, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.ᲇᛵᲀᛷ.setQwertyMode(z);
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᛲᛴᲁᛷ() {
        return this.ᲇᛵᲀᛷ.ᛲᛴᲁᛷ();
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᛴᛱᛲᛵ(ᛷᛲᛱ r1) {
        return this.ᲇᛵᲀᛷ.ᛴᛱᛲᛵ(r1);
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᛶᛲᲁᲀ() {
        return this.ᲇᛵᲀᛷ.ᛶᛲᲁᲀ();
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final ᛳᛱᛶᲈ ᛷᲈᛸᲀ() {
        return this.ᲇᛵᲀᛷ.ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᛸᛲᛵᲁ(ᛷᛲᛱ r1) {
        return this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(r1);
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final String ᲀᛵᛵᲁ() {
        int i = this.ᲀᲈᛳᲁ.ᛴᛱᛲᛵ;
        if (i == 0) {
            return null;
        }
        return ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "android:menu:actionviewstates:");
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᲁᛱᲇᛳ() {
        return this.ᲇᛵᲀᛷ.ᲁᛱᲇᛳ();
    }

    @Override // yyds.ᛳᛱᛶᲈ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r2, MenuItem menuItem) {
        return super.ᲇᛸᛵᛶ(r2, menuItem) || this.ᲇᛵᲀᛷ.ᲇᛸᛵᛶ(r2, menuItem);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.ᲀᲈᛳᲁ.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        ᛵᲇᛴᲇ(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        ᛵᲇᛴᲇ(i, null, 0, null, null);
        return this;
    }
}
