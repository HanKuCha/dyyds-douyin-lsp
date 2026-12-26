package yyds;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᛱᛶᲈ implements Menu {
    public static final int[] ᛱᛸᛷᛸ = {1, 4, 5, 3, 2, 0};
    public final Resources ᛲᛲᛸᲈ;
    public final ArrayList ᛲᛴᲁᛷ;
    public ᛷᛲᛱ ᛲᲀᛳᛶ;
    public final Context ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public final ArrayList ᛷᲈᛸᲀ;
    public final boolean ᛸᛳᛱᛷ;
    public CharSequence ᛸᛳᛶᲁ;
    public ᲇᛷᛱᛸ ᲀᛵᛵᲁ;
    public final ArrayList ᲁᛱᲇᛳ;
    public Drawable ᲁᛵᲀᛵ;
    public final ArrayList ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public boolean ᲇᲀᛴᛸ;
    public boolean ᲇᲈᛱᛵ;
    public View ᲈᛶᛱᛳ;
    public boolean ᛵᛷᛶ = false;
    public boolean ᛵᲇᛴᲇ = false;
    public boolean ᛸᛴᲈᛳ = false;
    public boolean ᲈᛴᛱᲇ = false;
    public boolean ᛶᛱᛳᛸ = false;
    public final ArrayList ᲇᲈᛷᲈ = new ArrayList();
    public final CopyOnWriteArrayList ᛳᲈᲁᛲ = new CopyOnWriteArrayList();
    public boolean ᲁᛵᛵᛶ = false;

    public ᛳᛱᛶᲈ(Context context) {
        boolean z = false;
        this.ᛴᛱᛲᛵ = context;
        Resources resources = context.getResources();
        this.ᛲᛲᛸᲈ = resources;
        this.ᛷᲈᛸᲀ = new ArrayList();
        this.ᲁᲈᛳᛸ = new ArrayList();
        this.ᛶᛲᲁᲀ = true;
        this.ᲁᛱᲇᛳ = new ArrayList();
        this.ᛲᛴᲁᛷ = new ArrayList();
        this.ᲇᲈᛱᛵ = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z = true;
        }
        this.ᛸᛳᛱᛷ = z;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return ᛶᛴᛵᲁ(0, 0, 0, this.ᛲᛲᛸᲈ.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.ᛴᛱᛲᛵ.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            ᛷᛲᛱ r4 = ᛶᛴᛵᲁ(i, i2, i3, resolveInfo.loadLabel(packageManager));
            r4.setIcon(resolveInfo.loadIcon(packageManager));
            r4.ᲁᲈᛳᛸ = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = r4;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        ᛷᛲᛱ r1 = ᛶᛴᛵᲁ(i, i2, i3, charSequence);
        ᲀᛲᲁᛲ r2 = new ᲀᛲᲁᛲ(this.ᛴᛱᛲᛵ, this, r1);
        r1.ᲈᛶᛱᛳ = r2;
        r2.setHeaderTitle(r1.ᲀᛵᛵᲁ);
        return r2;
    }

    @Override // android.view.Menu
    public final void clear() {
        ᛷᛲᛱ r0 = this.ᛲᲀᛳᛶ;
        if (r0 != null) {
            ᛸᛲᛵᲁ(r0);
        }
        this.ᛷᲈᛸᲀ.clear();
        ᲇᲈᛱᛵ(true);
    }

    public final void clearHeader() {
        this.ᲁᛵᲀᛵ = null;
        this.ᛸᛳᛶᲁ = null;
        this.ᲈᛶᛱᛳ = null;
        ᲇᲈᛱᛵ(false);
    }

    @Override // android.view.Menu
    public final void close() {
        ᲇᛲᛲᛳ(true);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ᛷᛲᛱ r2 = (ᛷᛲᛱ) arrayList.get(i2);
            if (r2.ᛴᛱᛲᛵ == i) {
                return r2;
            }
            if (r2.hasSubMenu() && (menuItemFindItem = r2.ᲈᛶᛱᛳ.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.ᛷᲈᛸᲀ.get(i);
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.ᲇᲀᛴᛸ) {
            return true;
        }
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ᛷᛲᛱ) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ᛲᛲᛸᲈ(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return ᛵᛷᛶ(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        ᛷᛲᛱ r1 = ᛲᛲᛸᲈ(i, keyEvent);
        boolean z = r1 != null ? ᛵᛷᛶ(r1, null, i2) : false;
        if ((i2 & 2) != 0) {
            ᲇᛲᛲᛳ(true);
        }
        return z;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((ᛷᛲᛱ) arrayList.get(i3)).ᛲᛲᛸᲈ == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((ᛷᛲᛱ) arrayList.get(i3)).ᛲᛲᛸᲈ != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            ᲇᲈᛱᛵ(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((ᛷᛲᛱ) arrayList.get(i2)).ᛴᛱᛲᛵ == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        ᲇᲈᛱᛵ(true);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ᛷᛲᛱ r3 = (ᛷᛲᛱ) arrayList.get(i2);
            if (r3.ᛲᛲᛸᲈ == i) {
                r3.ᲇᲀᛴᛸ = (r3.ᲇᲀᛴᛸ & (-5)) | (z2 ? 4 : 0);
                r3.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.ᲁᛵᛵᛶ = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ᛷᛲᛱ r2 = (ᛷᛲᛱ) arrayList.get(i2);
            if (r2.ᛲᛲᛸᲈ == i) {
                r2.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ᛷᛲᛱ r6 = (ᛷᛲᛱ) arrayList.get(i2);
            if (r6.ᛲᛲᛸᲈ == i) {
                int i3 = r6.ᲇᲀᛴᛸ;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                r6.ᲇᲀᛴᛸ = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            ᲇᲈᛱᛵ(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.ᲁᲈᲁᛶ = z;
        ᲇᲈᛱᛵ(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.ᛷᲈᛸᲀ.size();
    }

    public final ᛷᛲᛱ ᛲᛲᛸᲈ(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.ᲇᲈᛷᲈ;
        arrayList.clear();
        ᲁᲈᲁᛶ(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (ᛷᛲᛱ) arrayList.get(0);
        }
        boolean z = ᲁᛱᲇᛳ();
        for (int i2 = 0; i2 < size; i2++) {
            ᛷᛲᛱ r5 = (ᛷᛲᛱ) arrayList.get(i2);
            char c = z ? r5.ᛲᛴᲁᛷ : r5.ᛶᛲᲁᲀ;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (z && c == '\b' && i == 67))) {
                return r5;
            }
        }
        return null;
    }

    public boolean ᛲᛴᲁᛷ() {
        return this.ᛸᛳᛱᛷ;
    }

    public boolean ᛴᛱᛲᛵ(ᛷᛲᛱ r6) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
        boolean z = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        ᲈᛴᛱᲇ();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ᛳᛳᲇᛱ r4 = (ᛳᛳᲇᛱ) weakReference.get();
            if (r4 != null) {
                z = r4.ᲀᛵᛵᲁ(r6);
                if (z) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        ᛸᛴᲈᛳ();
        if (z) {
            this.ᛲᲀᛳᛶ = r6;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00a4 A[SYNTHETIC] */
    public final boolean ᛵᛷᛶ(MenuItem menuItem, ᛳᛳᲇᛱ r8, int i) {
        ᛶᛴᲈᛶ r1;
        boolean zExpandActionView;
        ᛶᛴᲈᛶ r2;
        boolean z;
        ᲀᛲᲁᛲ r7;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        ᛳᛳᲇᛱ r4;
        ᛷᛲᛱ r9 = (ᛷᛲᛱ) menuItem;
        boolean z2 = false;
        if (r9 == null || !r9.isEnabled()) {
            return false;
        }
        ᛳᛱᛶᲈ r3 = r9.ᲁᛵᲀᛵ;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = r9.ᛵᲇᛴᲇ;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(r9)) && !r3.ᲇᛸᛵᛶ(r3, r9)) {
            Intent intent = r9.ᲁᲈᛳᛸ;
            if (intent != null) {
                try {
                    r3.ᛴᛱᛲᛵ.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    r1 = r9.ᲀᲈᛳᲁ;
                    if (r1 == null) {
                    }
                    zExpandActionView = false;
                    r2 = r9.ᲀᲈᛳᲁ;
                    if (r2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (r9.ᲇᛸᛵᛶ()) {
                        zExpandActionView |= r9.expandActionView();
                        if (zExpandActionView) {
                            ᲇᛲᛲᛳ(true);
                        }
                    } else if (r9.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            ᲇᛲᛲᛳ(false);
                        }
                        if (!r9.hasSubMenu()) {
                            ᲀᛲᲁᛲ r10 = new ᲀᛲᲁᛲ(this.ᛴᛱᛲᛵ, this, r9);
                            r9.ᲈᛶᛱᛳ = r10;
                            r10.setHeaderTitle(r9.ᲀᛵᛵᲁ);
                        }
                        r7 = r9.ᲈᛶᛱᛳ;
                        if (z) {
                            r2.ᛶᛴᛵᲁ.onPrepareSubMenu(r7);
                        }
                        copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (r8 != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                r4 = (ᛳᛳᲇᛱ) weakReference.get();
                                if (r4 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!z2) {
                                    z2 = r4.ᛲᛲᛸᲈ(r7);
                                }
                            }
                        }
                        zExpandActionView |= z2;
                        if (!zExpandActionView) {
                            ᲇᛲᛲᛳ(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            ᲇᛲᛲᛳ(false);
                        }
                        if (!r9.hasSubMenu()) {
                            ᲀᛲᲁᛲ r11 = new ᲀᛲᲁᛲ(this.ᛴᛱᛲᛵ, this, r9);
                            r9.ᲈᛶᛱᛳ = r11;
                            r11.setHeaderTitle(r9.ᲀᛵᛵᲁ);
                        }
                        r7 = r9.ᲈᛶᛱᛳ;
                        if (z) {
                            r2.ᛶᛴᛵᲁ.onPrepareSubMenu(r7);
                        }
                        copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            z2 = r8 != null ? r8.ᛲᛲᛸᲈ(r7) : false;
                            while (r8.hasNext()) {
                                r4 = (ᛳᛳᲇᛱ) weakReference.get();
                                if (r4 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!z2) {
                                    z2 = r4.ᛲᛲᛸᲈ(r7);
                                }
                            }
                        }
                        zExpandActionView |= z2;
                        if (!zExpandActionView) {
                            ᲇᛲᛲᛳ(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                r1 = r9.ᲀᲈᛳᲁ;
                if (r1 == null && r1.ᛶᛴᛵᲁ.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        r2 = r9.ᲀᲈᛳᲁ;
        if (r2 == null && r2.ᛶᛴᛵᲁ.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (r9.ᲇᛸᛵᛶ()) {
            zExpandActionView |= r9.expandActionView();
            if (zExpandActionView) {
                ᲇᛲᛲᛳ(true);
            }
        } else if (r9.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                ᲇᛲᛲᛳ(false);
            }
            if (!r9.hasSubMenu()) {
                ᲀᛲᲁᛲ r12 = new ᲀᛲᲁᛲ(this.ᛴᛱᛲᛵ, this, r9);
                r9.ᲈᛶᛱᛳ = r12;
                r12.setHeaderTitle(r9.ᲀᛵᛵᲁ);
            }
            r7 = r9.ᲈᛶᛱᛳ;
            if (z) {
                r2.ᛶᛴᛵᲁ.onPrepareSubMenu(r7);
            }
            copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (r8 != null) {
                }
                while (r8.hasNext()) {
                    r4 = (ᛳᛳᲇᛱ) weakReference.get();
                    if (r4 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!z2) {
                        z2 = r4.ᛲᛲᛸᲈ(r7);
                    }
                }
            }
            zExpandActionView |= z2;
            if (!zExpandActionView) {
                ᲇᛲᛲᛳ(true);
            }
        } else if ((i & 1) == 0) {
            ᲇᛲᛲᛳ(true);
        }
        return zExpandActionView;
    }

    public final void ᛵᲇᛴᲇ(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.ᲈᛶᛱᛳ = view;
            this.ᛸᛳᛶᲁ = null;
            this.ᲁᛵᲀᛵ = null;
        } else {
            if (i > 0) {
                this.ᛸᛳᛶᲁ = this.ᛲᛲᛸᲈ.getText(i);
            } else if (charSequence != null) {
                this.ᛸᛳᛶᲁ = charSequence;
            }
            if (i2 > 0) {
                this.ᲁᛵᲀᛵ = this.ᛴᛱᛲᛵ.getDrawable(i2);
            } else if (drawable != null) {
                this.ᲁᛵᲀᛵ = drawable;
            }
            this.ᲈᛶᛱᛳ = null;
        }
        ᲇᲈᛱᛵ(false);
    }

    public boolean ᛶᛲᲁᲀ() {
        return this.ᲁᛵᛵᛶ;
    }

    public final ᛷᛲᛱ ᛶᛴᛵᲁ(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("order does not contain a valid category.");
            return null;
        }
        int i6 = (ᛱᛸᛷᛸ[i5] << 16) | (65535 & i3);
        ᛷᛲᛱ r2 = new ᛷᛲᛱ(this, i, i2, i3, i6, charSequence, this.ᛵᛷᛶ ? 1 : 0);
        ArrayList arrayList = this.ᛷᲈᛸᲀ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ᛷᛲᛱ) arrayList.get(size)).ᛸᛳᛱᛷ <= i6) {
                i4 = size + 1;
                arrayList.add(i4, r2);
                ᲇᲈᛱᛵ(true);
                return r2;
            }
        }
        i4 = 0;
        arrayList.add(i4, r2);
        ᲇᲈᛱᛵ(true);
        return r2;
    }

    public ᛳᛱᛶᲈ ᛷᲈᛸᲀ() {
        return this;
    }

    public boolean ᛸᛲᛵᲁ(ᛷᛲᛱ r6) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
        boolean z = false;
        if (!copyOnWriteArrayList.isEmpty() && this.ᛲᲀᛳᛶ == r6) {
            ᲈᛴᛱᲇ();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ᛳᛳᲇᛱ r4 = (ᛳᛳᲇᛱ) weakReference.get();
                if (r4 != null) {
                    z = r4.ᛸᛳᛱᛷ(r6);
                    if (z) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            ᛸᛴᲈᛳ();
            if (z) {
                this.ᛲᲀᛳᛶ = null;
            }
        }
        return z;
    }

    public final void ᛸᛳᛱᛷ() {
        ArrayList arrayList = ᲁᲈᛳᛸ();
        if (this.ᲇᲈᛱᛵ) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
            boolean z = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ᛳᛳᲇᛱ r6 = (ᛳᛳᲇᛱ) weakReference.get();
                if (r6 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z |= r6.ᲁᲈᲁᛶ();
                }
            }
            ArrayList arrayList2 = this.ᲁᛱᲇᛳ;
            ArrayList arrayList3 = this.ᛲᛴᲁᛷ;
            if (z) {
                arrayList2.clear();
                arrayList3.clear();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ᛷᛲᛱ r7 = (ᛷᛲᛱ) arrayList.get(i);
                    if ((r7.ᲇᲀᛴᛸ & 32) == 32) {
                        arrayList2.add(r7);
                    } else {
                        arrayList3.add(r7);
                    }
                }
            } else {
                arrayList2.clear();
                arrayList3.clear();
                arrayList3.addAll(ᲁᲈᛳᛸ());
            }
            this.ᲇᲈᛱᛵ = false;
        }
    }

    public final void ᛸᛳᛶᲁ(ᛳᛳᲇᛱ r4) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ᛳᛳᲇᛱ r2 = (ᛳᛳᲇᛱ) weakReference.get();
            if (r2 == null || r2 == r4) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public final void ᛸᛴᲈᛳ() {
        this.ᛵᲇᛴᲇ = false;
        if (this.ᛸᛴᲈᛳ) {
            this.ᛸᛴᲈᛳ = false;
            ᲇᲈᛱᛵ(this.ᲈᛴᛱᲇ);
        }
    }

    public String ᲀᛵᛵᲁ() {
        return "android:menu:actionviewstates";
    }

    public boolean ᲁᛱᲇᛳ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᲁᛵᲀᛵ(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(ᲀᛵᛵᲁ());
            int size = this.ᛷᲈᛸᲀ.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (actionView != null && actionView.getId() != -1) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((ᲀᛲᲁᛲ) item.getSubMenu()).ᲁᛵᲀᛵ(bundle);
                }
            }
            int i2 = bundle.getInt("android:menu:expandedactionview");
            if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
                return;
            }
            menuItemFindItem.expandActionView();
        }
    }

    public final ArrayList ᲁᲈᛳᛸ() {
        boolean z = this.ᛶᛲᲁᲀ;
        ArrayList arrayList = this.ᲁᲈᛳᛸ;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.ᛷᲈᛸᲀ;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ᛷᛲᛱ r5 = (ᛷᛲᛱ) arrayList2.get(i);
            if (r5.isVisible()) {
                arrayList.add(r5);
            }
        }
        this.ᛶᛲᲁᲀ = false;
        this.ᲇᲈᛱᛵ = true;
        return arrayList;
    }

    public final void ᲁᲈᲁᛶ(ArrayList arrayList, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean z = ᲁᛱᲇᛳ();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.ᛷᲈᛸᲀ;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ᛷᛲᛱ r7 = (ᛷᛲᛱ) arrayList2.get(i3);
                if (r7.hasSubMenu()) {
                    r7.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ(arrayList, i, keyEvent);
                }
                if (z) {
                    c = r7.ᛲᛴᲁᛷ;
                    i2 = r7.ᲇᲈᛱᛵ;
                } else {
                    c = r7.ᛶᛲᲁᲀ;
                    i2 = r7.ᲁᛱᲇᛳ;
                }
                if ((modifiers & 69647) == (i2 & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (z && c == '\b' && i == 67)) && r7.isEnabled()) {
                        arrayList.add(r7);
                    }
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ(boolean z) {
        if (this.ᛶᛱᛳᛸ) {
            return;
        }
        this.ᛶᛱᛳᛸ = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ᛳᛳᲇᛱ r3 = (ᛳᛳᲇᛱ) weakReference.get();
            if (r3 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                r3.ᲈᛵᲇᛶ(this, z);
            }
        }
        this.ᛶᛱᛳᛸ = false;
    }

    public boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r1, MenuItem menuItem) {
        ᲇᛷᛱᛸ r0 = this.ᲀᛵᛵᲁ;
        return r0 != null && r0.ᛴᛱᛲᛵ(r1, menuItem);
    }

    public final void ᲇᲈᛱᛵ(boolean z) {
        if (this.ᛵᲇᛴᲇ) {
            this.ᛸᛴᲈᛳ = true;
            if (z) {
                this.ᲈᛴᛱᲇ = true;
                return;
            }
            return;
        }
        if (z) {
            this.ᛶᛲᲁᲀ = true;
            this.ᲇᲈᛱᛵ = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.ᛳᲈᲁᛲ;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        ᲈᛴᛱᲇ();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ᛳᛳᲇᛱ r2 = (ᛳᛳᲇᛱ) weakReference.get();
            if (r2 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                r2.ᲇᛸᛵᛶ();
            }
        }
        ᛸᛴᲈᛳ();
    }

    public final void ᲈᛴᛱᲇ() {
        if (this.ᛵᲇᛴᲇ) {
            return;
        }
        this.ᛵᲇᛴᲇ = true;
        this.ᛸᛴᲈᛳ = false;
        this.ᲈᛴᛱᲇ = false;
    }

    public final void ᲈᛵᲇᛶ(ᛳᛳᲇᛱ r3, Context context) {
        this.ᛳᲈᲁᛲ.add(new WeakReference(r3));
        r3.ᲇᛲᛲᛳ(context, this);
        this.ᲇᲈᛱᛵ = true;
    }

    public final void ᲈᛶᛱᛳ(Bundle bundle) {
        int size = this.ᛷᲈᛸᲀ.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((ᲀᛲᲁᛲ) item.getSubMenu()).ᲈᛶᛱᛳ(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(ᲀᛵᛵᲁ(), sparseArray);
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return ᛶᛴᛵᲁ(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return ᛶᛴᛵᲁ(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return ᛶᛴᛵᲁ(i, i2, i3, this.ᛲᛲᛸᲈ.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.ᛲᛲᛸᲈ.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.ᛲᛲᛸᲈ.getString(i4));
    }
}
