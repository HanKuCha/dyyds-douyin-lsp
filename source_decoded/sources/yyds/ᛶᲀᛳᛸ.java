package yyds;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᲀᛳᛸ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ TextView ᛷᲈᛸᲀ;
    public final /* synthetic */ LinkedHashSet ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᲀᛳᛸ(LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r3, ᛳᲇᲁᛱ r4, TextView textView, TextView textView2, ᲇᲇᛱᛱ r7) {
        this.ᛸᛳᛱᛷ = linkedHashSet;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = textView2;
        this.ᲁᲈᛳᛸ = r7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲇᛱᛱ r0 = this.ᲁᲈᛳᛸ;
        TextView textView = this.ᛷᲈᛸᲀ;
        TextView textView2 = this.ᲀᛵᛵᲁ;
        LinkedHashSet linkedHashSet = this.ᛸᛳᛱᛷ;
        ᛳᲇᲁᛱ r4 = this.ᲁᲈᲁᛶ;
        ᛶᲀᛳᛲ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Iterable iterable = (Iterable) r6.ᛴᛱᛲᛵ;
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ᛳᛵᛳ) it.next()).ᲇᛲᛲᛳ());
                }
                linkedHashSet.addAll(arrayList);
                r4.ᲇᛲᛲᛳ();
                ᛴᛵᲈᛷ.ᲈᛶᛱᛳ(linkedHashSet, textView2, textView, r0);
                break;
            default:
                for (ᛳᛵᛳ r7 : (Iterable) r6.ᛴᛱᛲᛵ) {
                    if (!linkedHashSet.add(r7.ᲇᛲᛲᛳ())) {
                        linkedHashSet.remove(r7.ᲇᛲᛲᛳ());
                    }
                }
                r4.ᲇᛲᛲᛳ();
                ᛴᛵᲈᛷ.ᲈᛶᛱᛳ(linkedHashSet, textView2, textView, r0);
                break;
        }
    }

    public /* synthetic */ ᛶᲀᛳᛸ(ᛶᲀᛳᛲ r2, ᛳᲇᲁᛱ r3, LinkedHashSet linkedHashSet, TextView textView, TextView textView2, ᲇᲇᛱᛱ r7) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = linkedHashSet;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = textView2;
        this.ᲁᲈᛳᛸ = r7;
    }
}
