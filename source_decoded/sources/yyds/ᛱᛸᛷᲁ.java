package yyds;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.MenuItem;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛸᛷᲁ implements ᛱᲇᛷᛷ {
    public Object ᛲᛲᛸᲈ;
    public Object ᛴᛱᛲᛵ;

    public ᛱᛸᛷᲁ() {
        this.ᛲᛲᛸᲈ = new int[2];
    }

    public final MenuItem ᛲᛲᛸᲈ(MenuItem menuItem) {
        if (!(menuItem instanceof ᛵᲁᛷᛵ)) {
            return menuItem;
        }
        ᛵᲁᛷᛵ r3 = (ᛵᲁᛷᛵ) menuItem;
        ᛶᲀᲈᛳ r0 = (ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ;
        if (r0 == null) {
            r0 = new ᛶᲀᲈᛳ(0);
            this.ᛲᛲᛸᲈ = r0;
        }
        MenuItem menuItem2 = (MenuItem) r0.get(r3);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ᲀᛷᛱᛳ r1 = new ᲀᛷᛱᛳ((Context) this.ᛴᛱᛲᛵ, r3);
        ((ᛶᲀᲈᛳ) this.ᛲᛲᛸᲈ).put(r3, r1);
        return r1;
    }

    public abstract int ᛴᛱᛲᛵ();

    public final void ᛷᲈᛸᲀ() {
        ᲇᛲᛲᛳ();
        IntentFilter intentFilter = ᛸᛲᛵᲁ();
        if (intentFilter.countActions() == 0) {
            return;
        }
        ᛶᛸᲇᛵ r1 = (ᛶᛸᲇᛵ) this.ᛴᛱᛲᛵ;
        if (r1 == null) {
            r1 = new ᛶᛸᲇᛵ(this, (byte) 0);
            this.ᛴᛱᛲᛵ = r1;
        }
        ((ᲇᛷᲀᛳ) this.ᛲᛲᛸᲈ).ᲇᲈᛱᛵ.registerReceiver(r1, intentFilter);
    }

    public abstract IntentFilter ᛸᛲᛵᲁ();

    public abstract void ᛸᛳᛱᛷ();

    public abstract int[] ᲀᛵᛵᲁ(int i);

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r5) {
        Context context = (Context) this.ᛴᛱᛲᛵ;
        Class cls = (Class) this.ᛲᛲᛸᲈ;
        return new ᲀᛱᲇᲈ(context, r5.ᛲᛲᛸᲈ(File.class, cls), r5.ᛲᛲᛸᲈ(Uri.class, cls), cls);
    }

    public final int[] ᲁᲈᲁᛶ(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.ᛲᛲᛸᲈ;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public final void ᲇᛲᛲᛳ() {
        ᛶᛸᲇᛵ r0 = (ᛶᛸᲇᛵ) this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            try {
                ((ᲇᛷᲀᛳ) this.ᛲᛲᛸᲈ).ᲇᲈᛱᛵ.unregisterReceiver(r0);
            } catch (IllegalArgumentException unused) {
            }
            this.ᛴᛱᛲᛵ = null;
        }
    }

    public abstract int[] ᲇᛸᛵᛶ(int i);

    public ᛱᛸᛷᲁ(Context context) {
        this.ᛴᛱᛲᛵ = context;
    }

    public ᛱᛸᛷᲁ(Context context, Class cls) {
        this.ᛴᛱᛲᛵ = context;
        this.ᛲᛲᛸᲈ = cls;
    }

    public ᛱᛸᛷᲁ(ᲇᛷᲀᛳ r1) {
        this.ᛲᛲᛸᲈ = r1;
    }
}
