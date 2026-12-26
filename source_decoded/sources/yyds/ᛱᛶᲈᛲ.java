package yyds;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᲈᛲ extends BaseAdapter {
    public int ᛲᛲᛸᲈ = -1;
    public final ᛳᛱᛶᲈ ᛴᛱᛲᛵ;
    public final int ᛷᲈᛸᲀ;
    public final boolean ᛸᛳᛱᛷ;
    public final LayoutInflater ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;

    public ᛱᛶᲈᛲ(ᛳᛱᛶᲈ r2, LayoutInflater layoutInflater, boolean z, int i) {
        this.ᛸᛳᛱᛷ = z;
        this.ᲀᛵᛵᲁ = layoutInflater;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛷᲈᛸᲀ = i;
        ᛶᛴᛵᲁ();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList;
        boolean z = this.ᛸᛳᛱᛷ;
        ᛳᛱᛶᲈ r1 = this.ᛴᛱᛲᛵ;
        if (z) {
            r1.ᛸᛳᛱᛷ();
            arrayList = r1.ᛲᛴᲁᛷ;
        } else {
            arrayList = r1.ᲁᲈᛳᛸ();
        }
        return this.ᛲᛲᛸᲈ < 0 ? arrayList.size() : arrayList.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.ᲀᛵᛵᲁ.inflate(this.ᛷᲈᛸᲀ, viewGroup, false);
        }
        int i2 = getItem(i).ᛲᛲᛸᲈ;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).ᛲᛲᛸᲈ : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        ᲇᲁᲀᛱ r8 = (ᲇᲁᲀᛱ) view;
        if (this.ᲁᲈᲁᛶ) {
            listMenuItemView.setForceShowIcon(true);
        }
        r8.ᛶᛴᛵᲁ(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        ᛶᛴᛵᲁ();
        super.notifyDataSetChanged();
    }

    public final void ᛶᛴᛵᲁ() {
        ᛳᛱᛶᲈ r0 = this.ᛴᛱᛲᛵ;
        ᛷᛲᛱ r1 = r0.ᛲᲀᛳᛶ;
        if (r1 != null) {
            r0.ᛸᛳᛱᛷ();
            ArrayList arrayList = r0.ᛲᛴᲁᛷ;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ᛷᛲᛱ) arrayList.get(i)) == r1) {
                    this.ᛲᛲᛸᲈ = i;
                    return;
                }
            }
        }
        this.ᛲᛲᛸᲈ = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ᲈᛵᲇᛶ, reason: merged with bridge method [inline-methods] */
    public final ᛷᛲᛱ getItem(int i) {
        ArrayList arrayList;
        boolean z = this.ᛸᛳᛱᛷ;
        ᛳᛱᛶᲈ r1 = this.ᛴᛱᛲᛵ;
        if (z) {
            r1.ᛸᛳᛱᛷ();
            arrayList = r1.ᛲᛴᲁᛷ;
        } else {
            arrayList = r1.ᲁᲈᛳᛸ();
        }
        int i2 = this.ᛲᛲᛸᲈ;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ᛷᛲᛱ) arrayList.get(i);
    }
}
