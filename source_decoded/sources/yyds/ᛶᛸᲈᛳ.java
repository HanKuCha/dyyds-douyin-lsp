package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᲈᛳ {
    public int ᛲᛴᲁᛷ;
    public CharSequence ᛲᲀᛳᛶ;
    public ᛶᛴᲈᛶ ᛳᲈᲁᛲ;
    public int ᛵᛷᛶ;
    public boolean ᛵᲇᛴᲇ;
    public String ᛶᛱᛳᛸ;
    public int ᛶᛲᲁᲀ;
    public final Menu ᛶᛴᛵᲁ;
    public CharSequence ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public char ᲁᛱᲇᛳ;
    public CharSequence ᲁᛵᛵᛶ;
    public boolean ᲁᛵᲀᛵ;
    public CharSequence ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public final /* synthetic */ ᛸᲈᲁᛸ ᲇᛵᲀᛷ;
    public char ᲇᲈᛱᛵ;
    public String ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;
    public boolean ᲈᛶᛱᛳ;
    public ColorStateList ᲇᲀᛴᛸ = null;
    public PorterDuff.Mode ᛱᛸᛷᛸ = null;
    public int ᲈᛵᲇᛶ = 0;
    public int ᲇᛲᛲᛳ = 0;
    public int ᛸᛲᛵᲁ = 0;
    public int ᲇᛸᛵᛶ = 0;
    public boolean ᛴᛱᛲᛵ = true;
    public boolean ᛲᛲᛸᲈ = true;

    public ᛶᛸᲈᛳ(ᛸᲈᲁᛸ r1, Menu menu) {
        this.ᲇᛵᲀᛷ = r1;
        this.ᛶᛴᛵᲁ = menu;
    }

    public final Object ᛶᛴᛵᲁ(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void ᲈᛵᲇᛶ(MenuItem menuItem) {
        ᛸᲈᲁᛸ r0 = this.ᲇᛵᲀᛷ;
        Context context = r0.ᲇᛲᛲᛳ;
        boolean z = false;
        menuItem.setChecked(this.ᲁᛵᲀᛵ).setVisible(this.ᲈᛶᛱᛳ).setEnabled(this.ᛵᲇᛴᲇ).setCheckable(this.ᛸᛳᛶᲁ >= 1).setTitleCondensed(this.ᲁᲈᛳᛸ).setIcon(this.ᛶᛲᲁᲀ);
        int i = this.ᛸᛴᲈᛳ;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.ᲇᲈᛷᲈ != null) {
            if (context.isRestricted()) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object obj = r0.ᛸᛲᛵᲁ;
            if (obj == null) {
                obj = ᛸᲈᲁᛸ.ᛶᛴᛵᲁ(context);
                r0.ᛸᛲᛵᲁ = obj;
            }
            String str = this.ᲇᲈᛷᲈ;
            ᛷᛲᲈᛳ r2 = new ᛷᛲᲈᛳ();
            r2.ᲈᛵᲇᛶ = obj;
            Class<?> cls = obj.getClass();
            try {
                r2.ᲇᛲᛲᛳ = cls.getMethod(str, ᛷᛲᲈᛳ.ᛸᛲᛵᲁ);
                menuItem.setOnMenuItemClickListener(r2);
            } catch (Exception e) {
                StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Couldn't resolve menu item onClick handler ", str, " in class ");
                sb.append(cls.getName());
                InflateException inflateException = new InflateException(sb.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.ᛸᛳᛶᲁ >= 2) {
            if (menuItem instanceof ᛷᛲᛱ) {
                ᛷᛲᛱ r1 = (ᛷᛲᛱ) menuItem;
                r1.ᲇᲀᛴᛸ = (r1.ᲇᲀᛴᛸ & (-5)) | 4;
            } else if (menuItem instanceof ᲀᛷᛱᛳ) {
                ᲀᛷᛱᛳ r3 = (ᲀᛷᛱᛳ) menuItem;
                ᛵᲁᛷᛵ r4 = r3.ᲁᲈᲁᛶ;
                try {
                    Method declaredMethod = r3.ᛸᛳᛱᛷ;
                    if (declaredMethod == null) {
                        declaredMethod = r4.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        r3.ᛸᛳᛱᛷ = declaredMethod;
                    }
                    declaredMethod.invoke(r4, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.ᛶᛱᛳᛸ;
        if (str2 != null) {
            menuItem.setActionView((View) ᛶᛴᛵᲁ(str2, ᛸᲈᲁᛸ.ᲇᛸᛵᛶ, r0.ᛶᛴᛵᲁ));
            z = true;
        }
        int i2 = this.ᲈᛴᛱᲇ;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        ᛶᛴᲈᛶ r5 = this.ᛳᲈᲁᛲ;
        if (r5 != null) {
            if (menuItem instanceof ᛵᲁᛷᛵ) {
                ((ᛵᲁᛷᛵ) menuItem).ᲈᛵᲇᛶ(r5);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.ᛲᲀᛳᛶ;
        boolean z2 = menuItem instanceof ᛵᲁᛷᛵ;
        if (z2) {
            ((ᛵᲁᛷᛵ) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.ᲁᛵᛵᛶ;
        if (z2) {
            ((ᛵᲁᛷᛵ) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.ᲁᛱᲇᛳ;
        int i3 = this.ᛲᛴᲁᛷ;
        if (z2) {
            ((ᛵᲁᛷᛵ) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.ᲇᲈᛱᛵ;
        int i4 = this.ᛵᛷᛶ;
        if (z2) {
            ((ᛵᲁᛷᛵ) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.ᛱᛸᛷᛸ;
        if (mode != null) {
            if (z2) {
                ((ᛵᲁᛷᛵ) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.ᲇᲀᛴᛸ;
        if (colorStateList != null) {
            if (z2) {
                ((ᛵᲁᛷᛵ) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
