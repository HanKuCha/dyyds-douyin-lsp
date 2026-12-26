package yyds;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛶᛳ implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ᲀᛴᛶᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᛳᲀᲀ ᛴᛱᛲᛵ;

    public ᛱᛳᛶᛳ(ᲀᛴᛶᛶ r1, ᛱᛳᲀᲀ r2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ᲀᛴᛶᛶ r1 = this.ᛲᛲᛸᲈ;
        DialogInterface.OnClickListener onClickListener = r1.ᲁᲈᲁᛶ;
        ᛱᛳᲀᲀ r0 = this.ᛴᛱᛲᛵ;
        onClickListener.onClick(r0.ᲈᛵᲇᛶ, i);
        if (r1.ᛸᛳᛱᛷ) {
            return;
        }
        r0.ᲈᛵᲇᛶ.dismiss();
    }
}
