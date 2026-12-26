package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲇᲈ extends BaseAdapter {
    public final /* synthetic */ ᲈᛸᛸᛸ ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ = -1;

    public ᛸᛷᲇᲈ(ᲈᛸᛸᛸ r1) {
        this.ᛲᛲᛸᲈ = r1;
        ᛶᛴᛵᲁ();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ᛳᛱᛶᲈ r0 = this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ;
        r0.ᛸᛳᛱᛷ();
        int size = r0.ᛲᛴᲁᛷ.size();
        return this.ᛴᛱᛲᛵ < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ.inflate(1712062480, viewGroup, false);
        }
        ((ᲇᲁᲀᛱ) view).ᛶᛴᛵᲁ(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        ᛶᛴᛵᲁ();
        super.notifyDataSetChanged();
    }

    public final void ᛶᛴᛵᲁ() {
        ᛳᛱᛶᲈ r0 = this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ;
        ᛷᛲᛱ r1 = r0.ᛲᲀᛳᛶ;
        if (r1 != null) {
            r0.ᛸᛳᛱᛷ();
            ArrayList arrayList = r0.ᛲᛴᲁᛷ;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ᛷᛲᛱ) arrayList.get(i)) == r1) {
                    this.ᛴᛱᛲᛵ = i;
                    return;
                }
            }
        }
        this.ᛴᛱᛲᛵ = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ᲈᛵᲇᛶ, reason: merged with bridge method [inline-methods] */
    public final ᛷᛲᛱ getItem(int i) {
        ᛳᛱᛶᲈ r0 = this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ;
        r0.ᛸᛳᛱᛷ();
        ArrayList arrayList = r0.ᛲᛴᲁᛷ;
        int i2 = this.ᛴᛱᛲᛵ;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ᛷᛲᛱ) arrayList.get(i);
    }
}
