package yyds;

import android.os.Trace;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛴᛳ implements ᛷᛵᲇᛴ {
    public Object ᛲᛲᛸᲈ;
    public Object ᛲᛴᲁᛷ;
    public Object ᛴᛱᛲᛵ;
    public Object ᛶᛲᲁᲀ;
    public final Object ᛷᲈᛸᲀ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public Object ᲁᛱᲇᛳ;
    public final Object ᲁᲈᛳᛸ;
    public final Object ᲁᲈᲁᛶ;
    public Object ᲇᲈᛱᛵ;

    public ᲈᲁᛴᛳ() {
        ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᛷᲇᛸᛲ[16]);
        this.ᲁᲈᲁᛶ = r0;
        int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        this.ᛸᛳᛱᛷ = new ᛷᛲᛱᲇ();
        this.ᲀᛵᛵᲁ = r0;
        this.ᛷᲈᛸᲀ = new ᛵᲈᛴᛳ(new Object[16]);
        this.ᲁᲈᛳᛸ = new ᛵᲈᛴᛳ(new ᛷᛲᲁᛶ[16]);
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return (LinearLayout) this.ᛴᛱᛲᛵ;
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᛴᛱᛲᛵ = null;
        this.ᛲᛲᛸᲈ = null;
        ᛵᲈᛴᛳ r1 = (ᛵᲈᛴᛳ) this.ᲁᲈᲁᛶ;
        r1.ᛲᛲᛸᲈ();
        ((ᛷᛲᛱᲇ) this.ᛸᛳᛱᛷ).ᲈᛵᲇᛶ();
        this.ᲀᛵᛵᲁ = r1;
        ((ᛵᲈᛴᛳ) this.ᛷᲈᛸᲀ).ᛲᛲᛸᲈ();
        ((ᛵᲈᛴᛳ) this.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ();
        this.ᛶᛲᲁᲀ = null;
        this.ᲁᛱᲇᛳ = null;
        this.ᛲᛴᲁᛷ = null;
    }

    public final void ᛸᛲᛵᲁ(ᛷᲇᛸᛲ r5) {
        ᛵᲈᛴᛳ r0 = (ᛵᲈᛴᛳ) this.ᲁᲈᲁᛶ;
        if (!((ᛷᛲᛱᲇ) this.ᛸᛳᛱᛷ).ᲇᛲᛲᛳ(r5)) {
            ᛷᛲᛱᲇ r1 = (ᛷᛲᛱᲇ) this.ᲇᲈᛱᛵ;
            if (r1 == null || !r1.ᲇᛲᛲᛳ(r5)) {
                ((ᛵᲈᛴᛳ) this.ᛷᲈᛸᲀ).ᲈᛵᲇᛶ(r5);
                return;
            }
            return;
        }
        ((ᛷᛲᛱᲇ) this.ᛸᛳᛱᛷ).ᛷᲈᛸᲀ(r5);
        if (!((ᛵᲈᛴᛳ) this.ᲀᛵᛵᲁ).ᲀᛵᛵᲁ(r5) && !r0.ᲀᛵᛵᲁ(r5)) {
            Object[] objArr = r0.ᛴᛱᛲᛵ;
            int i = r0.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                if (((ᛷᲇᛸᛲ) objArr[i2]).ᛶᛴᛵᲁ instanceof ᛴᛴᛵᛶ) {
                    throw null;
                }
            }
        }
        Set set = (Set) this.ᛴᛱᛲᛵ;
        if (set != null) {
            set.add(r5.ᛶᛴᛵᲁ);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0069 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x00a7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ᲇᛲᛲᛳ() {
        ᛵᲈᛴᛳ r0 = (ᛵᲈᛴᛳ) this.ᲁᲈᲁᛶ;
        ᛵᲈᛴᛳ r1 = (ᛵᲈᛴᛳ) this.ᛷᲈᛸᲀ;
        Set set = (Set) this.ᛴᛱᛲᛵ;
        if (set != null) {
            this.ᲇᲈᛱᛵ = null;
            byte b = 2;
            if (r1.ᲁᲈᲁᛶ != 0) {
                Trace.beginSection("Compose:onForgotten");
                ᛷᛲᛱᲇ r3 = (ᛷᛲᛱᲇ) this.ᛶᛲᲁᲀ;
                int i = r1.ᲁᲈᲁᛶ;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = r1.ᛴᛱᛲᛵ[i];
                    try {
                        if (obj instanceof ᛷᲇᛸᛲ) {
                            ᲀᛴᛲᛴ r7 = ((ᛷᲇᛸᛲ) obj).ᛶᛴᛵᲁ;
                            set.remove(r7);
                            r7.ᲁᲈᲁᛶ();
                        }
                        if (obj instanceof ᛸᛱᛲᲁ) {
                            if (r3 == null || !r3.ᲇᛲᛲᛳ(obj)) {
                                ((ᛸᛱᛲᲁ) obj).ᲈᛵᲇᛶ();
                            } else {
                                ((ᛸᛱᛲᲁ) obj).ᛶᛴᛵᲁ();
                            }
                        }
                    } catch (Throwable th) {
                        ᛸᛸᲁᛸ r8 = (ᛸᛸᲁᛸ) this.ᛲᛲᛸᲈ;
                        if (r8 != null) {
                            ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th, new ᲀᛶᛱᲀ(r8, obj, b));
                        }
                        throw th;
                    }
                }
                Trace.endSection();
            }
            if (r0.ᲁᲈᲁᛶ != 0) {
                Trace.beginSection("Compose:onRemembered");
                Set set2 = (Set) this.ᛴᛱᛲᛵ;
                if (set2 != null) {
                    Object[] objArr = r0.ᛴᛱᛲᛵ;
                    int i2 = r0.ᲁᲈᲁᛶ;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ᛷᲇᛸᛲ r5 = (ᛷᲇᛸᛲ) objArr[i3];
                        ᲀᛴᛲᛴ r6 = r5.ᛶᛴᛵᲁ;
                        set2.remove(r6);
                        try {
                            r6.ᛶᛴᛵᲁ();
                        } catch (Throwable th2) {
                            ᛸᛸᲁᛸ r9 = (ᛸᛸᲁᛸ) this.ᛲᛲᛸᲈ;
                            if (r9 != null) {
                                ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th2, new ᲀᛶᛱᲀ(r9, r5, b));
                            }
                            throw th2;
                        }
                    }
                }
                Trace.endSection();
            }
        }
    }

    public final void ᲇᛸᛵᛶ(Set set, ᛸᛸᲁᛸ r2) {
        ᛶᛴᛵᲁ();
        this.ᛴᛱᛲᛵ = set;
        this.ᛲᛲᛸᲈ = r2;
    }

    public final void ᲈᛵᲇᛶ() {
        Set set = (Set) this.ᛴᛱᛲᛵ;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ᲀᛴᛲᛴ r0 = (ᲀᛴᛲᛴ) it.next();
                it.remove();
                r0.ᛲᛲᛸᲈ();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public ᲈᲁᛴᛳ(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, ScrollView scrollView, TextView textView4, TextView textView5) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = textView2;
        this.ᛷᲈᛸᲀ = textView3;
        this.ᲁᛱᲇᛳ = frameLayout;
        this.ᛲᛴᲁᛷ = imageView;
        this.ᛲᛲᛸᲈ = linearLayout2;
        this.ᲁᲈᲁᛶ = linearLayout3;
        this.ᲇᲈᛱᛵ = scrollView;
        this.ᲁᲈᛳᛸ = textView4;
        this.ᛶᛲᲁᲀ = textView5;
    }
}
