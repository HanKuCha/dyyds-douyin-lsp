package yyds;

import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛲᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ TextView ᛵᛷᛶ;
    public final /* synthetic */ TextView ᛵᲇᛴᲇ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ CustomRecyclerView ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲀᛵᛵᲁ;
    public final /* synthetic */ LinkedHashSet ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ List ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᲇᲈᛱᛵ;
    public final /* synthetic */ EditText ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛳᛲᲈ(ᲇᲇᛱᛱ r1, ᲇᲇᛱᛱ r2, List list, ᛶᲀᛳᛲ r4, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r6, ᛳᲇᲁᛱ r7, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, EditText editText, TextView textView3, TextView textView4, ᛲᛲᛷ r14) {
        super(2, r14);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = r2;
        this.ᲁᲈᛳᛸ = list;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᛱᲇᛳ = linkedHashSet;
        this.ᛲᛴᲁᛷ = r6;
        this.ᲇᲈᛱᛵ = r7;
        this.ᛵᛷᛶ = textView;
        this.ᛸᛳᛶᲁ = customRecyclerView;
        this.ᲁᛵᲀᛵ = textView2;
        this.ᲈᛶᛱᛳ = editText;
        this.ᛵᲇᛴᲇ = textView3;
        this.ᛸᛴᲈᛳ = textView4;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ) {
            ᲇᲇᛱᛱ r7 = this.ᛷᲈᛸᲀ;
            if (!r7.ᛴᛱᛲᛵ) {
                ᛴᛵᲈᛷ.ᛸᛳᛶᲁ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, r7, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲁᲈᛳᛸ, true);
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛵᛳᛲᲈ r0 = (ᛵᛳᛲᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r17) {
        return new ᛵᛳᛲᲈ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, r17);
    }
}
