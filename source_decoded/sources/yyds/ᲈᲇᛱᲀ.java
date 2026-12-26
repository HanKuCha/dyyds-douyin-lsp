package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᲇᛱᲀ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;

    public ᲈᲇᛱᲀ(ᛷᛵᲇᛴ r2) {
        this.ᲁᲈᲁᛶ = r2.getRoot();
        this.ᛸᛳᛱᛷ = r2;
    }

    public final View ᛲᛲᛸᲈ() {
        View view = (View) this.ᲁᲈᲁᛶ;
        if (view != null) {
            return view;
        }
        View viewInflate = ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(ᛱᛴᲀᲁ.ᛵᲇᛴᲇ()).inflate(0, (ViewGroup) new RelativeLayout(ᛱᛴᲀᲁ.ᛵᲇᛴᲇ()), false);
        this.ᲁᲈᲁᛶ = viewInflate;
        return viewInflate;
    }

    public final void ᛴᛱᛲᛵ(ᲈᛸᲇᛴ r6) {
        ᲇᲇᛸᛳ r2;
        int i;
        ᛲᛲᛷ[] r7;
        synchronized (this) {
            int i2 = this.ᛴᛱᛲᛵ - 1;
            this.ᛴᛱᛲᛵ = i2;
            r2 = (ᲇᲇᛸᛳ) this.ᛸᛳᛱᛷ;
            if (i2 == 0) {
                this.ᛲᛲᛸᲈ = 0;
            }
            r7 = r6.ᲈᛵᲇᛶ(this);
        }
        for (ᛲᛲᛷ r0 : r7) {
            if (r0 != null) {
                r0.ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
            }
        }
        if (r2 != null) {
            r2.ᲇᲈᛷᲈ(-1);
        }
    }

    public final ᲈᛸᲇᛴ ᛶᛴᛵᲁ() {
        ᲈᛸᲇᛴ r3;
        ᲇᲇᛸᛳ r0;
        synchronized (this) {
            ᲈᛸᲇᛴ[] r1 = (ᲈᛸᲇᛴ[]) this.ᲁᲈᲁᛶ;
            if (r1 == null) {
                r1 = ᲇᛸᛵᛶ();
                this.ᲁᲈᲁᛶ = r1;
            } else if (this.ᛴᛱᛲᛵ >= r1.length) {
                Object[] objArrCopyOf = Arrays.copyOf(r1, r1.length << 1);
                this.ᲁᲈᲁᛶ = (ᲈᛸᲇᛴ[]) objArrCopyOf;
                r1 = (ᲈᛸᲇᛴ[]) objArrCopyOf;
            }
            int i = this.ᛲᛲᛸᲈ;
            do {
                r3 = r1[i];
                if (r3 == null) {
                    r3 = ᲇᛲᛲᛳ();
                    r1[i] = r3;
                }
                i++;
                if (i >= r1.length) {
                    i = 0;
                }
            } while (!r3.ᛶᛴᛵᲁ(this));
            this.ᛲᛲᛸᲈ = i;
            this.ᛴᛱᛲᛵ++;
            r0 = (ᲇᲇᛸᛳ) this.ᛸᛳᛱᛷ;
        }
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ(1);
        }
        return r3;
    }

    public abstract void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r1, View view, ᛷᛵᲇᛴ r3);

    public final ᲇᲇᛸᛳ ᲁᲈᲁᛶ() {
        ᲇᲇᛸᛳ r0;
        synchronized (this) {
            r0 = (ᲇᲇᛸᛳ) this.ᛸᛳᛱᛷ;
            if (r0 == null) {
                int i = this.ᛴᛱᛲᛵ;
                r0 = new ᲇᲇᛸᛳ(1, Integer.MAX_VALUE, 2);
                r0.ᲁᛵᲀᛵ(Integer.valueOf(i));
                this.ᛸᛳᛱᛷ = r0;
            }
        }
        return r0;
    }

    public ᲈᛸᲇᛴ ᲇᛲᛲᛳ() {
        ᛸᛴᛸᛲ r2 = new ᛸᛴᛸᛲ();
        r2.ᛶᛴᛵᲁ = -1L;
        return r2;
    }

    public ᲈᛸᲇᛴ[] ᲇᛸᛵᛶ() {
        return new ᛸᛴᛸᛲ[2];
    }

    public final void ᲈᛵᲇᛶ(ViewGroup viewGroup, ᛱᛴᲀᲁ r5) {
        if (ᛲᛲᛸᲈ() == null || ᛲᛲᛸᲈ().getParent() == viewGroup || viewGroup.getTag(-109) == ᛲᛲᛸᲈ().toString()) {
            return;
        }
        if (ᛲᛲᛸᲈ().getParent() != null) {
            ((ViewGroup) ᛲᛲᛸᲈ().getParent()).removeView(ᛲᛲᛸᲈ());
        }
        ViewGroup.LayoutParams layoutParams = ᛲᛲᛸᲈ().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        viewGroup.addView(ᛲᛲᛸᲈ(), layoutParams);
        ᛸᛳᛱᛷ(r5, ᛲᛲᛸᲈ(), (ᛷᛵᲇᛴ) this.ᛸᛳᛱᛷ);
        View view = ᛲᛲᛸᲈ();
        if (r5.hashCode() == this.ᛴᛱᛲᛵ && view.hashCode() == this.ᛲᛲᛸᲈ) {
            return;
        }
        this.ᛴᛱᛲᛵ = r5.hashCode();
        this.ᛲᛲᛸᲈ = view.hashCode();
        ᛲᛲᛸᲈ();
    }
}
