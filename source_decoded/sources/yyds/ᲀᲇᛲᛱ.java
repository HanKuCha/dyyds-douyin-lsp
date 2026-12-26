package yyds;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛲᛱ implements ᛵᲁᛷᛵ {
    public CharSequence ᛲᛲᛸᲈ;
    public CharSequence ᛲᛴᲁᛷ;
    public CharSequence ᛴᛱᛲᛵ;
    public ColorStateList ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public Drawable ᛶᛲᲁᲀ;
    public char ᛷᲈᛸᲀ;
    public char ᛸᛳᛱᛷ;
    public PorterDuff.Mode ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public Context ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public Intent ᲁᲈᲁᛶ;
    public CharSequence ᲇᲈᛱᛵ;
    public boolean ᲈᛶᛱᛳ;

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.ᛷᲈᛸᲀ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.ᛲᛴᲁᛷ;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.ᛶᛲᲁᲀ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.ᛵᛷᛶ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.ᛸᛳᛶᲁ;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.ᛸᛳᛱᛷ;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.ᛲᛲᛸᲈ;
        return charSequence != null ? charSequence : this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.ᲇᲈᛱᛵ;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.ᛵᲇᛴᲇ & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.ᛵᲇᛴᲇ & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.ᛵᲇᛴᲇ & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.ᛵᲇᛴᲇ & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.ᛷᲈᛸᲀ = Character.toLowerCase(c);
        this.ᲁᲈᛳᛸ = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.ᛵᲇᛴᲇ = ((this.ᛵᲇᛴᲇ & (-2)) | (z ? 1 : 0)) == true ? 1 : 0;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.ᛵᲇᛴᲇ = (this.ᛵᲇᛴᲇ & (-3)) | (z ? 2 : 0);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.ᛲᛴᲁᛷ = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.ᛵᲇᛴᲇ = (this.ᛵᲇᛴᲇ & (-17)) | (z ? 16 : 0);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.ᛶᛲᲁᲀ = this.ᲁᛱᲇᛳ.getDrawable(i);
        ᲇᛲᛲᛳ();
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.ᛵᛷᛶ = colorStateList;
        this.ᲁᛵᲀᛵ = true;
        ᲇᛲᛲᛳ();
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.ᛸᛳᛶᲁ = mode;
        this.ᲈᛶᛱᛳ = true;
        ᲇᛲᛲᛳ();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.ᲁᲈᲁᛶ = intent;
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.ᛸᛳᛱᛷ = c;
        this.ᲀᛵᛵᲁ = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.ᛸᛳᛱᛷ = c;
        this.ᲀᛵᛵᲁ = KeyEvent.normalizeMetaState(i);
        this.ᛷᲈᛸᲀ = Character.toLowerCase(c2);
        this.ᲁᲈᛳᛸ = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.ᛴᛱᛲᛵ = this.ᲁᛱᲇᛳ.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ᛲᛲᛸᲈ = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.ᲇᲈᛱᛵ = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.ᛵᲇᛴᲇ = (this.ᛵᲇᛴᲇ & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ
    public final ᛶᛴᲈᛶ ᛶᛴᛵᲁ() {
        return null;
    }

    public final void ᲇᛲᛲᛳ() {
        Drawable drawable = this.ᛶᛲᲁᲀ;
        if (drawable != null) {
            if (this.ᲁᛵᲀᛵ || this.ᲈᛶᛱᛳ) {
                this.ᛶᛲᲁᲀ = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.ᛶᛲᲁᲀ = drawableMutate;
                if (this.ᲁᛵᲀᛵ) {
                    drawableMutate.setTintList(this.ᛵᛷᛶ);
                }
                if (this.ᲈᛶᛱᛳ) {
                    this.ᛶᛲᲁᲀ.setTintMode(this.ᛸᛳᛶᲁ);
                }
            }
        }
    }

    @Override // yyds.ᛵᲁᛷᛵ
    public final ᛵᲁᛷᛵ ᲈᛵᲇᛶ(ᛶᛴᲈᛶ r1) {
        throw new UnsupportedOperationException();
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ᛵᲁᛷᛵ setContentDescription(CharSequence charSequence) {
        this.ᛲᛴᲁᛷ = charSequence;
        return this;
    }

    @Override // yyds.ᛵᲁᛷᛵ, android.view.MenuItem
    public final ᛵᲁᛷᛵ setTooltipText(CharSequence charSequence) {
        this.ᲇᲈᛱᛵ = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.ᛸᛳᛱᛷ = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.ᛶᛲᲁᲀ = drawable;
        ᲇᛲᛲᛳ();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.ᛷᲈᛸᲀ = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.ᛴᛱᛲᛵ = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.ᛸᛳᛱᛷ = c;
        this.ᛷᲈᛸᲀ = Character.toLowerCase(c2);
        return this;
    }
}
