package yyds;

import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛷᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛳᲇᲁᛱ ᛲᛴᲁᛷ;
    public final /* synthetic */ CustomRecyclerView ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ List ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ List ᲁᛵᲀᛵ;
    public final /* synthetic */ boolean ᲁᲈᛳᛸ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;
    public final /* synthetic */ LinkedHashSet ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲁᛷᲁ(ᲇᲇᛱᛱ r1, List list, boolean z, ᛶᲀᛳᛲ r4, ᲇᲇᛱᛱ r5, ᛳᲇᲁᛱ r6, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list2, LinkedHashSet linkedHashSet, ᛲᛲᛷ r12) {
        super(2, r12);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = list;
        this.ᲁᲈᛳᛸ = z;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᛱᲇᛳ = r5;
        this.ᛲᛴᲁᛷ = r6;
        this.ᲇᲈᛱᛵ = textView;
        this.ᛵᛷᛶ = customRecyclerView;
        this.ᛸᛳᛶᲁ = textView2;
        this.ᲁᛵᲀᛵ = list2;
        this.ᲈᛶᛱᛳ = linkedHashSet;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ) {
            ᛳᛷᲁᲈ.ᛷᲈᛸᲀ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛵᲁᛷᲁ r0 = (ᛵᲁᛷᲁ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r15) {
        return new ᛵᲁᛷᲁ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r15);
    }
}
