package yyds;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛶᲈ {
    public final /* synthetic */ StaggeredGridLayoutManager ᛴᛱᛲᛵ;
    public final int ᲇᛸᛵᛶ;
    public final ArrayList ᛶᛴᛵᲁ = new ArrayList();
    public int ᲈᛵᲇᛶ = Integer.MIN_VALUE;
    public int ᲇᛲᛲᛳ = Integer.MIN_VALUE;
    public int ᛸᛲᛵᲁ = 0;

    public ᛵᲁᛶᲈ(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.ᛴᛱᛲᛵ = staggeredGridLayoutManager;
        this.ᲇᛸᛵᛶ = i;
    }

    public final View ᛲᛲᛸᲈ(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.ᛴᛱᛲᛵ;
        View view = null;
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.ᲈᛴᛱᲇ && ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2) >= i) || ((!staggeredGridLayoutManager.ᲈᛴᛱᲇ && ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) arrayList.get(i3);
            if ((staggeredGridLayoutManager.ᲈᛴᛱᲇ && ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view3) <= i) || ((!staggeredGridLayoutManager.ᲈᛴᛱᲇ && ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view3) >= i) || !view3.hasFocusable())) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    public final int ᛴᛱᛲᛵ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.ᛶᛴᛵᲁ.size() == 0) {
            return i;
        }
        ᛶᛴᛵᲁ();
        return this.ᲇᛲᛲᛳ;
    }

    public final void ᛶᛴᛵᲁ() {
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        View view = (View) arrayList.get(arrayList.size() - 1);
        ᲇᛳᲀ r1 = (ᲇᛳᲀ) view.getLayoutParams();
        this.ᲇᛲᛲᛳ = this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view);
        r1.getClass();
    }

    public final int ᛸᛲᛵᲁ() {
        boolean z = this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ;
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        return z ? ᲇᛸᛵᛶ(0, arrayList.size()) : ᲇᛸᛵᛶ(arrayList.size() - 1, -1);
    }

    public final int ᲁᲈᲁᛶ(int i) {
        int i2 = this.ᲈᛵᲇᛶ;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        if (arrayList.size() == 0) {
            return i;
        }
        View view = (View) arrayList.get(0);
        ᲇᛳᲀ r0 = (ᲇᛳᲀ) view.getLayoutParams();
        this.ᲈᛵᲇᛶ = this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view);
        r0.getClass();
        return this.ᲈᛵᲇᛶ;
    }

    public final int ᲇᛲᛲᛳ() {
        boolean z = this.ᛴᛱᛲᛵ.ᲈᛴᛱᲇ;
        ArrayList arrayList = this.ᛶᛴᛵᲁ;
        return z ? ᲇᛸᛵᛶ(arrayList.size() - 1, -1) : ᲇᛸᛵᛶ(0, arrayList.size());
    }

    public final int ᲇᛸᛵᛶ(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.ᛴᛱᛲᛵ;
        int i3 = staggeredGridLayoutManager.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        int i4 = staggeredGridLayoutManager.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
        int i5 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.ᛶᛴᛵᲁ.get(i);
            int i6 = staggeredGridLayoutManager.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view);
            int i7 = staggeredGridLayoutManager.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view);
            boolean z = i6 <= i4;
            boolean z2 = i7 >= i3;
            if (z && z2 && (i6 < i3 || i7 > i4)) {
                return ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
            }
            i += i5;
        }
        return -1;
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᛶᛴᛵᲁ.clear();
        this.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
        this.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
        this.ᛸᛲᛵᲁ = 0;
    }
}
