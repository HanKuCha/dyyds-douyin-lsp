package yyds;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᛶ extends ᛱᛸᛷᲁ implements Menu {
    public final ᛳᛱᛶᲈ ᲁᲈᲁᛶ;

    public ᛷᲁᛶ(Context context, ᛳᛱᛶᲈ r2) {
        super(context);
        if (r2 != null) {
            this.ᲁᲈᲁᛶ = r2;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.ᲁᲈᲁᛶ.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = ᛲᛲᛸᲈ(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.ᲁᲈᲁᛶ.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        ᛶᲀᲈᛳ r0 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.clear();
        }
        this.ᲁᲈᲁᛶ.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.ᲁᲈᲁᛶ.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.ᲁᲈᲁᛶ.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.ᲁᲈᲁᛶ.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.ᲁᲈᲁᛶ.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.ᲁᲈᲁᛶ.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ) != null) {
            int i2 = 0;
            while (true) {
                ᛶᲀᲈᛳ r1 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
                if (i2 >= r1.ᲁᲈᲁᛶ) {
                    break;
                }
                if (((ᛵᲁᛷᛵ) r1.ᛴᛱᛲᛵ(i2)).getGroupId() == i) {
                    ((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.ᲁᲈᲁᛶ.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ) != null) {
            int i2 = 0;
            while (true) {
                ᛶᲀᲈᛳ r1 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
                if (i2 >= r1.ᲁᲈᲁᛶ) {
                    break;
                }
                if (((ᛵᲁᛷᛵ) r1.ᛴᛱᛲᛵ(i2)).getItemId() == i) {
                    ((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(i2);
                    break;
                }
                i2++;
            }
        }
        this.ᲁᲈᲁᛶ.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.ᲁᲈᲁᛶ.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.ᲁᲈᲁᛶ.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.ᲁᲈᲁᛶ.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.ᲁᲈᲁᛶ.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.ᲁᲈᲁᛶ.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.ᲁᲈᲁᛶ.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.ᲁᲈᲁᛶ.addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.add(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ.add(i, i2, i3, i4));
    }
}
