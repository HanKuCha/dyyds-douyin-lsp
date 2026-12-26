package yyds;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛸᛸ implements ᛳᛳᲇᛱ, AdapterView.OnItemClickListener {
    public LayoutInflater ᛲᛲᛸᲈ;
    public Context ᛴᛱᛲᛵ;
    public ᛸᛷᲇᲈ ᛷᲈᛸᲀ;
    public ExpandedMenuView ᛸᛳᛱᛷ;
    public ᲇᛸᲁᛷ ᲀᛵᛵᲁ;
    public ᛳᛱᛶᲈ ᲁᲈᲁᛶ;

    public ᲈᛸᛸᛸ(ContextWrapper contextWrapper) {
        this.ᛴᛱᛲᛵ = contextWrapper;
        this.ᛲᛲᛸᲈ = LayoutInflater.from(contextWrapper);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.ᲁᲈᲁᛶ.ᛵᛷᛶ(this.ᛷᲈᛸᲀ.getItem(i), this, 0);
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛲᛲᛸᲈ(ᲀᛲᲁᛲ r7) {
        boolean zHasVisibleItems = r7.hasVisibleItems();
        Context context = r7.ᛴᛱᛲᛵ;
        if (!zHasVisibleItems) {
            return false;
        }
        ᛶᛳᛶᲇ r0 = new ᛶᛳᛶᲇ();
        r0.ᛴᛱᛲᛵ = r7;
        ᛳᲇᲈᛲ r2 = new ᛳᲇᲈᛲ(context);
        ᲀᛴᛶᛶ r4 = (ᲀᛴᛶᛶ) r2.ᲇᛲᛲᛳ;
        ᲈᛸᛸᛸ r3 = new ᲈᛸᛸᛸ(r4.ᛶᛴᛵᲁ);
        r0.ᲁᲈᲁᛶ = r3;
        r3.ᲀᛵᛵᲁ = r0;
        r7.ᲈᛵᲇᛶ(r3, context);
        ᲈᛸᛸᛸ r1 = r0.ᲁᲈᲁᛶ;
        ᛸᛷᲇᲈ r5 = r1.ᛷᲈᛸᲀ;
        if (r5 == null) {
            r5 = new ᛸᛷᲇᲈ(r1);
            r1.ᛷᲈᛸᲀ = r5;
        }
        r4.ᛲᛲᛸᲈ = r5;
        r4.ᲁᲈᲁᛶ = r0;
        View view = r7.ᲈᛶᛱᛳ;
        if (view != null) {
            r4.ᲇᛸᛵᛶ = view;
        } else {
            r4.ᲇᛲᛲᛳ = r7.ᲁᛵᲀᛵ;
            r4.ᛸᛲᛵᲁ = r7.ᛸᛳᛶᲁ;
        }
        r4.ᛴᛱᛲᛵ = r0;
        ᛶᲇᛳᲀ r6 = r2.ᲇᛸᛵᛶ();
        r0.ᛲᛲᛸᲈ = r6;
        r6.setOnDismissListener(r0);
        WindowManager.LayoutParams attributes = r0.ᛲᛲᛸᲈ.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        r0.ᛲᛲᛸᲈ.show();
        ᲇᛸᲁᛷ r8 = this.ᲀᛵᛵᲁ;
        if (r8 == null) {
            return true;
        }
        r8.ᲇᛸᛵᛶ(r7);
        return true;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᛸᛲᛵᲁ(ᲇᛸᲁᛷ r1) {
        throw null;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛸᛳᛱᛷ(ᛷᛲᛱ r1) {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲀᛵᛵᲁ(ᛷᛲᛱ r1) {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛲᛲᛳ(Context context, ᛳᛱᛶᲈ r3) {
        if (this.ᛴᛱᛲᛵ != null) {
            this.ᛴᛱᛲᛵ = context;
            if (this.ᛲᛲᛸᲈ == null) {
                this.ᛲᛲᛸᲈ = LayoutInflater.from(context);
            }
        }
        this.ᲁᲈᲁᛶ = r3;
        ᛸᛷᲇᲈ r1 = this.ᛷᲈᛸᲀ;
        if (r1 != null) {
            r1.notifyDataSetChanged();
        }
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛸᛵᛶ() {
        ᛸᛷᲇᲈ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.notifyDataSetChanged();
        }
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1, boolean z) {
        ᲇᛸᲁᛷ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ(r1, z);
        }
    }
}
