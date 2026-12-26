package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛳᲀᛵᛷ;
import yyds.ᛷᛲᛱ;
import yyds.ᲀᲈᲁᛷ;
import yyds.ᲁᛴᛱᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ExpandedMenuView extends ListView implements ᛳᲀᛵᛷ, ᲀᲈᲁᛷ, AdapterView.OnItemClickListener {
    public static final int[] ᛲᛲᛸᲈ = {R.attr.background, R.attr.divider};
    public ᛳᛱᛶᲈ ᛴᛱᛲᛵ;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        ᲁᛴᛱᛵ r3 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, ᛲᛲᛸᲈ, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) r3.ᛲᛲᛸᲈ;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(r3.ᛵᛷᛶ(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(r3.ᛵᛷᛶ(1));
        }
        r3.ᲈᛴᛱᲇ();
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ᛶᛴᛵᲁ((ᛷᛲᛱ) getAdapter().getItem(i));
    }

    @Override // yyds.ᛳᲀᛵᛷ
    public final boolean ᛶᛴᛵᲁ(ᛷᛲᛱ r3) {
        return this.ᛴᛱᛲᛵ.ᛵᛷᛶ(r3, null, 0);
    }

    @Override // yyds.ᲀᲈᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }
}
