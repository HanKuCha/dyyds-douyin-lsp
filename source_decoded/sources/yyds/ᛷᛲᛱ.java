package yyds;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛱ implements ᛵᲁᛷᛵ {
    public int ᛱᛸᛷᛸ;
    public final int ᛲᛲᛸᲈ;
    public char ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public Drawable ᛵᛷᛶ;
    public MenuItem.OnMenuItemClickListener ᛵᲇᛴᲇ;
    public char ᛶᛲᲁᲀ;
    public MenuItem.OnActionExpandListener ᛶᲈᛸ;
    public CharSequence ᛷᲈᛸᲀ;
    public final int ᛸᛳᛱᛷ;
    public CharSequence ᛸᛴᲈᛳ;
    public CharSequence ᲀᛵᛵᲁ;
    public ᛶᛴᲈᛶ ᲀᲈᛳᲁ;
    public final ᛳᛱᛶᲈ ᲁᛵᲀᛵ;
    public Intent ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public View ᲇᛵᲀᛷ;
    public CharSequence ᲈᛴᛱᲇ;
    public ᲀᛲᲁᛲ ᲈᛶᛱᛳ;
    public int ᲁᛱᲇᛳ = 4096;
    public int ᲇᲈᛱᛵ = 4096;
    public int ᛸᛳᛶᲁ = 0;
    public ColorStateList ᛶᛱᛳᛸ = null;
    public PorterDuff.Mode ᲇᲈᛷᲈ = null;
    public boolean ᛳᲈᲁᛲ = false;
    public boolean ᛲᲀᛳᛶ = false;
    public boolean ᲁᛵᛵᛶ = false;
    public int ᲇᲀᛴᛸ = 16;
    public boolean ᛵᛸᛵᛴ = false;

    public ᛷᛲᛱ(ᛳᛱᛶᲈ r3, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.ᲁᛵᲀᛵ = r3;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i3;
        this.ᛸᛳᛱᛷ = i4;
        this.ᲀᛵᛵᲁ = charSequence;
        this.ᛱᛸᛷᛸ = i5;
    }

    public static void ᲇᛲᛲᛳ(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.ᛱᛸᛷᛸ & 8) == 0) {
            return false;
        }
        if (this.ᲇᛵᲀᛷ == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.ᛶᲈᛸ;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!ᲇᛸᛵᛶ()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.ᛶᲈᛸ;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.ᲇᛵᲀᛷ;
        if (view != null) {
            return view;
        }
        ᛶᛴᲈᛶ r0 = this.ᲀᲈᛳᲁ;
        if (r0 == null) {
            return null;
        }
        View viewOnCreateActionView = r0.ᛶᛴᛵᲁ.onCreateActionView(this);
        this.ᲇᛵᲀᛷ = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.ᲇᲈᛱᛵ;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.ᛲᛴᲁᛷ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.ᛸᛴᲈᛳ;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.ᛵᛷᛶ;
        if (drawable != null) {
            return ᛸᛲᛵᲁ(drawable);
        }
        int i = this.ᛸᛳᛶᲁ;
        if (i == 0) {
            return null;
        }
        Drawable drawable2 = ᛶᛵᲈ.ᲁᛱᲇᛳ(this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ, i);
        this.ᛸᛳᛶᲁ = 0;
        this.ᛵᛷᛶ = drawable2;
        return ᛸᛲᛵᲁ(drawable2);
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.ᛶᛱᛳᛸ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.ᲇᲈᛷᲈ;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.ᲁᛱᲇᛳ;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.ᛶᛲᲁᲀ;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.ᲈᛶᛱᛳ;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.ᛷᲈᛸᲀ;
        return charSequence != null ? charSequence : this.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.ᲈᛴᛱᲇ;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.ᲈᛶᛱᛳ != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.ᛵᛸᛵᛴ;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.ᲇᲀᛴᛸ & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.ᲇᲀᛴᛸ & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.ᲇᲀᛴᛸ & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ᛶᛴᲈᛶ r0 = this.ᲀᲈᛳᲁ;
        if (r0 == null || !r0.ᛶᛴᛵᲁ.overridesItemVisibility()) {
            return (this.ᲇᲀᛴᛸ & 8) == 0;
        }
        return (this.ᲇᲀᛴᛸ & 8) == 0 && this.ᲀᲈᛳᲁ.ᛶᛴᛵᲁ.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        ᛳᛱᛶᲈ r0 = this.ᲁᛵᲀᛵ;
        Context context = r0.ᛴᛱᛲᛵ;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.ᲇᛵᲀᛷ = viewInflate;
        this.ᲀᲈᛳᲁ = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.ᛴᛱᛲᛵ) > 0) {
            viewInflate.setId(i2);
        }
        r0.ᲇᲈᛱᛵ = true;
        r0.ᲇᲈᛱᛵ(true);
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.ᛲᛴᲁᛷ == c && this.ᲇᲈᛱᛵ == i) {
            return this;
        }
        this.ᛲᛴᲁᛷ = Character.toLowerCase(c);
        this.ᲇᲈᛱᛵ = KeyEvent.normalizeMetaState(i);
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.ᲇᲀᛴᛸ;
        int i2 = (i & (-2)) | (z ? 1 : 0);
        this.ᲇᲀᛴᛸ = i2 == true ? 1 : 0;
        if (i != i2) {
            this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.ᲇᲀᛴᛸ;
        int i2 = i & 4;
        ᛳᛱᛶᲈ r3 = this.ᲁᛵᲀᛵ;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.ᲇᲀᛴᛸ = i3;
            if (i != i3) {
                r3.ᲇᲈᛱᛵ(false);
            }
            return this;
        }
        ArrayList arrayList = r3.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        r3.ᲈᛴᛱᲇ();
        for (int i4 = 0; i4 < size; i4++) {
            ᛷᛲᛱ r5 = (ᛷᛲᛱ) arrayList.get(i4);
            if (r5.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && (r5.ᲇᲀᛴᛸ & 4) != 0 && r5.isCheckable()) {
                boolean z2 = r5 == this;
                int i5 = r5.ᲇᲀᛴᛸ;
                int i6 = (i5 & (-3)) | (z2 ? 2 : 0);
                r5.ᲇᲀᛴᛸ = i6;
                if (i5 != i6) {
                    r5.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
                }
            }
        }
        r3.ᛸᛴᲈᛳ();
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ᛵᲁᛷᛵ setContentDescription(CharSequence charSequence) {
        this.ᛸᛴᲈᛳ = charSequence;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i = this.ᲇᲀᛴᛸ;
        if (z) {
            this.ᲇᲀᛴᛸ = i | 16;
        } else {
            this.ᲇᲀᛴᛸ = i & (-17);
        }
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.ᛵᛷᛶ = null;
        this.ᛸᛳᛶᲁ = i;
        this.ᲁᛵᛵᛶ = true;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.ᛶᛱᛳᛸ = colorStateList;
        this.ᛳᲈᲁᛲ = true;
        this.ᲁᛵᛵᛶ = true;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.ᲇᲈᛷᲈ = mode;
        this.ᛲᲀᛳᛶ = true;
        this.ᲁᛵᛵᛶ = true;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.ᲁᲈᛳᛸ = intent;
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.ᛶᛲᲁᲀ == c && this.ᲁᛱᲇᛳ == i) {
            return this;
        }
        this.ᛶᛲᲁᲀ = c;
        this.ᲁᛱᲇᛳ = KeyEvent.normalizeMetaState(i);
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.ᛶᲈᛸ = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.ᛵᲇᛴᲇ = onMenuItemClickListener;
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.ᛶᛲᲁᲀ = c;
        this.ᲁᛱᲇᛳ = KeyEvent.normalizeMetaState(i);
        this.ᛲᛴᲁᛷ = Character.toLowerCase(c2);
        this.ᲇᲈᛱᛵ = KeyEvent.normalizeMetaState(i2);
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.ᛱᛸᛷᛸ = i;
        ᛳᛱᛶᲈ r3 = this.ᲁᛵᲀᛵ;
        r3.ᲇᲈᛱᛵ = true;
        r3.ᲇᲈᛱᛵ(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.ᲀᛵᛵᲁ = charSequence;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        ᲀᛲᲁᛲ r0 = this.ᲈᛶᛱᛳ;
        if (r0 != null) {
            r0.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ᛷᲈᛸᲀ = charSequence;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ᛵᲁᛷᛵ setTooltipText(CharSequence charSequence) {
        this.ᲈᛴᛱᲇ = charSequence;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.ᲇᲀᛴᛸ;
        int i2 = (i & (-9)) | (z ? 0 : 8);
        this.ᲇᲀᛴᛸ = i2;
        if (i != i2) {
            ᛳᛱᛶᲈ r3 = this.ᲁᛵᲀᛵ;
            r3.ᛶᛲᲁᲀ = true;
            r3.ᲇᲈᛱᛵ(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.ᲀᛵᛵᲁ;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        int i = this.ᲇᲀᛴᛸ;
        if (z) {
            this.ᲇᲀᛴᛸ = i | 32;
        } else {
            this.ᲇᲀᛴᛸ = i & (-33);
        }
    }

    @Override // yyds.ᛵᲁᛷᛵ
    public final ᛶᛴᲈᛶ ᛶᛴᛵᲁ() {
        return this.ᲀᲈᛳᲁ;
    }

    public final Drawable ᛸᛲᛵᲁ(Drawable drawable) {
        if (drawable != null && this.ᲁᛵᛵᛶ && (this.ᛳᲈᲁᛲ || this.ᛲᲀᛳᛶ)) {
            drawable = drawable.mutate();
            if (this.ᛳᲈᲁᛲ) {
                drawable.setTintList(this.ᛶᛱᛳᛸ);
            }
            if (this.ᛲᲀᛳᛶ) {
                drawable.setTintMode(this.ᲇᲈᛷᲈ);
            }
            this.ᲁᛵᛵᛶ = false;
        }
        return drawable;
    }

    public final boolean ᲇᛸᛵᛶ() {
        ᛶᛴᲈᛶ r2;
        if ((this.ᛱᛸᛷᛸ & 8) != 0) {
            View viewOnCreateActionView = this.ᲇᛵᲀᛷ;
            if (viewOnCreateActionView == null && (r2 = this.ᲀᲈᛳᲁ) != null) {
                viewOnCreateActionView = r2.ᛶᛴᛵᲁ.onCreateActionView(this);
                this.ᲇᛵᲀᛷ = viewOnCreateActionView;
            }
            if (viewOnCreateActionView != null) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛵᲁᛷᛵ
    public final ᛵᲁᛷᛵ ᲈᛵᲇᛶ(ᛶᛴᲈᛶ r3) {
        this.ᲇᛵᲀᛷ = null;
        this.ᲀᲈᛳᲁ = r3;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(true);
        ᛶᛴᲈᛶ r4 = this.ᲀᲈᛳᲁ;
        if (r4 != null) {
            r4.ᲈᛵᲇᛶ = new ᛶᲀᛸᛱ((Object) this, (byte) 25);
            r4.ᛶᛴᛵᲁ.setVisibilityListener(r4);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.ᛸᛳᛶᲁ = 0;
        this.ᛵᛷᛶ = drawable;
        this.ᲁᛵᛵᛶ = true;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.ᛶᛲᲁᲀ == c) {
            return this;
        }
        this.ᛶᛲᲁᲀ = c;
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.ᛶᛲᲁᲀ = c;
        this.ᛲᛴᲁᛷ = Character.toLowerCase(c2);
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.ᛲᛴᲁᛷ == c) {
            return this;
        }
        this.ᛲᛴᲁᛷ = Character.toLowerCase(c);
        this.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.ᲇᛵᲀᛷ = view;
        this.ᲀᲈᛳᲁ = null;
        if (view != null && view.getId() == -1 && (i = this.ᛴᛱᛲᛵ) > 0) {
            view.setId(i);
        }
        ᛳᛱᛶᲈ r3 = this.ᲁᛵᲀᛵ;
        r3.ᲇᲈᛱᛵ = true;
        r3.ᲇᲈᛱᛵ(true);
        return this;
    }
}
