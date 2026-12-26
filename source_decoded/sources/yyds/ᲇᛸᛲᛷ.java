package yyds;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛲᛷ {
    public boolean ᛴᛱᛲᛵ;
    public final ᲀᛱᛶ ᛶᛴᛵᲁ;
    public final OnBackInvokedCallback ᛸᛲᛵᲁ;
    public final ᲁᲈᛳᛴ ᲇᛲᛲᛳ;
    public OnBackInvokedDispatcher ᲇᛸᛵᛶ;
    public final ᛴᛳᛸᛶ ᲈᛵᲇᛶ = new ᛴᛳᛸᛶ();

    public ᲇᛸᛲᛷ(ᲀᛱᛶ r2) {
        this.ᛶᛴᛵᲁ = r2;
        if (Build.VERSION.SDK_INT >= 33) {
            this.ᲇᛲᛲᛳ = new ᲁᲈᛳᛴ(this, (byte) 0);
            this.ᛸᛲᛵᲁ = ᲇᛱᲇᛸ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(new ᲁᲈᛳᛴ(this, (byte) 1));
        }
    }

    public final void ᛶᛴᛵᲁ(ᛴᛶᛲᛲ r3, ᛵᛳᛶᲀ r4) {
        ᲀᲇᛷᛶ r5 = r3.ᲇᛸᛵᛶ();
        if (r5.ᛲᛲᛸᲈ != ᲀᲈᛳᛸ.ᛴᛱᛲᛵ) {
            r4.ᲈᛵᲇᛶ.add(new ᛱᛸᛵᛱ(this, r5, r4));
            if (Build.VERSION.SDK_INT >= 33) {
                ᲇᛲᛲᛳ();
                r4.ᲇᛲᛲᛳ = this.ᲇᛲᛲᛳ;
            }
        }
    }

    public final void ᲇᛲᛲᛳ() {
        boolean z;
        ᛴᛳᛸᛶ r2 = this.ᲈᛵᲇᛶ;
        if (r2 != null && r2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = r2.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((ᛵᛳᛶᲀ) it.next()).ᛶᛴᛵᲁ) {
                z = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.ᲇᛸᛵᛶ;
        OnBackInvokedCallback onBackInvokedCallback = this.ᛸᛲᛵᲁ;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        boolean z2 = this.ᛴᛱᛲᛵ;
        ᲇᛱᲇᛸ r6 = ᲇᛱᲇᛸ.ᛶᛴᛵᲁ;
        if (z) {
            if (z2) {
                return;
            }
            r6.ᲈᛵᲇᛶ(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.ᛴᛱᛲᛵ = true;
            return;
        }
        if (z2) {
            r6.ᲇᛲᛲᛳ(onBackInvokedDispatcher, onBackInvokedCallback);
            this.ᛴᛱᛲᛵ = false;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        Object objPrevious;
        ᛴᛳᛸᛶ r0 = this.ᲈᛵᲇᛶ;
        ListIterator listIterator = r0.listIterator(r0.ᛶᛴᛵᲁ());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((ᛵᛳᛶᲀ) objPrevious).ᛶᛴᛵᲁ);
        ᛵᛳᛶᲀ r1 = (ᛵᛳᛶᲀ) objPrevious;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ();
        } else {
            this.ᛶᛴᛵᲁ.run();
        }
    }
}
