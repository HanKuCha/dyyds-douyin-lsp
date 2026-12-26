package yyds;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲈᛳ implements MenuItem.OnMenuItemClickListener {
    public static final Class[] ᛸᛲᛵᲁ = {MenuItem.class};
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 0;
    public Object ᲇᛲᛲᛳ;
    public Object ᲈᛵᲇᛶ;

    public ᛷᛲᲈᛳ(ᲀᛷᛱᛳ r2, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.ᲇᛲᛲᛳ = r2;
        this.ᲈᛵᲇᛶ = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Object obj = this.ᲈᛵᲇᛶ;
                Method method = (Method) this.ᲇᛲᛲᛳ;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                    }
                    method.invoke(obj, menuItem);
                    return true;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            default:
                return ((MenuItem.OnMenuItemClickListener) this.ᲈᛵᲇᛶ).onMenuItemClick(((ᲀᛷᛱᛳ) this.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ(menuItem));
        }
    }

    public /* synthetic */ ᛷᛲᲈᛳ() {
    }
}
