package yyds;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛱᛳ extends ᛱᛸᛷᲁ implements MenuItem {
    public Method ᛸᛳᛱᛷ;
    public final ᛵᲁᛷᛵ ᲁᲈᲁᛶ;

    public ᲀᛷᛱᛳ(Context context, ᛵᲁᛷᛵ r2) {
        super(context);
        if (r2 != null) {
            this.ᲁᲈᲁᛶ = r2;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return this.ᲁᲈᲁᛶ.collapseActionView();
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return this.ᲁᲈᲁᛶ.expandActionView();
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        ᛶᛴᲈᛶ r1 = this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ();
        if (r1 instanceof ᛶᛴᲈᛶ) {
            return r1.ᛶᛴᛵᲁ;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View actionView = this.ᲁᲈᲁᛶ.getActionView();
        return actionView instanceof ᲁᲈᛸᛴ ? (View) ((ᲁᲈᛸᛴ) actionView).ᛴᛱᛲᛵ : actionView;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.ᲁᲈᲁᛶ.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.ᲁᲈᲁᛶ.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.ᲁᲈᲁᛶ.getContentDescription();
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.ᲁᲈᲁᛶ.getGroupId();
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.ᲁᲈᲁᛶ.getIcon();
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.ᲁᲈᲁᛶ.getIconTintList();
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.ᲁᲈᲁᛶ.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.ᲁᲈᲁᛶ.getIntent();
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.ᲁᲈᲁᛶ.getItemId();
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.ᲁᲈᲁᛶ.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.ᲁᲈᲁᛶ.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.ᲁᲈᲁᛶ.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.ᲁᲈᲁᛶ.getOrder();
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.ᲁᲈᲁᛶ.getSubMenu();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.ᲁᲈᲁᛶ.getTitle();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        return this.ᲁᲈᲁᛶ.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.ᲁᲈᲁᛶ.getTooltipText();
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.ᲁᲈᲁᛶ.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.ᲁᲈᲁᛶ.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.ᲁᲈᲁᛶ.isCheckable();
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return this.ᲁᲈᲁᛶ.isChecked();
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return this.ᲁᲈᲁᛶ.isEnabled();
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return this.ᲁᲈᲁᛶ.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        ᛶᛴᲈᛶ r0 = new ᛶᛴᲈᛶ(this, actionProvider);
        if (actionProvider == null) {
            r0 = null;
        }
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(r0);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        ᛵᲁᛷᛵ r0 = this.ᲁᲈᲁᛶ;
        r0.setActionView(i);
        View actionView = r0.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            r0.setActionView(new ᲁᲈᛸᛴ(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.ᲁᲈᲁᛶ.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.ᲁᲈᲁᛶ.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.ᲁᲈᲁᛶ.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.ᲁᲈᲁᛶ.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.ᲁᲈᲁᛶ.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.ᲁᲈᲁᛶ.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.ᲁᲈᲁᛶ.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.ᲁᲈᲁᛶ.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.ᲁᲈᲁᛶ.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.ᲁᲈᲁᛶ.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.ᲁᲈᲁᛶ.setOnActionExpandListener(onActionExpandListener != null ? new ᛵᛲᲁᲇ(this, onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.ᲁᲈᲁᛶ.setOnMenuItemClickListener(onMenuItemClickListener != null ? new ᛷᛲᲈᛳ(this, onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.ᲁᲈᲁᛶ.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        this.ᲁᲈᲁᛶ.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        this.ᲁᲈᲁᛶ.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.ᲁᲈᲁᛶ.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ᲁᲈᲁᛶ.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.ᲁᲈᲁᛶ.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        return this.ᲁᲈᲁᛶ.setVisible(z);
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.ᲁᲈᲁᛶ.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.ᲁᲈᲁᛶ.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.ᲁᲈᲁᛶ.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.ᲁᲈᲁᛶ.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.ᲁᲈᲁᛶ.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new ᲁᲈᛸᛴ(view);
        }
        this.ᲁᲈᲁᛶ.setActionView(view);
        return this;
    }
}
