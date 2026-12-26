package yyds;

import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛷᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛳᲇᲁᛱ ᛲᛴᲁᛷ;
    public final /* synthetic */ CustomRecyclerView ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ List ᲁᛵᲀᛵ;
    public final /* synthetic */ boolean ᲁᲈᛳᛸ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;
    public final /* synthetic */ LinkedHashSet ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᛳᛷᛶ(ᲇᲇᛱᛱ r1, boolean z, ᛶᲀᛳᛲ r3, ᲇᲇᛱᛱ r4, ᛳᲇᲁᛱ r5, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list, LinkedHashSet linkedHashSet, ᛲᛲᛷ r11) {
        super(2, r11);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = z;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = r4;
        this.ᛲᛴᲁᛷ = r5;
        this.ᲇᲈᛱᛵ = textView;
        this.ᛵᛷᛶ = customRecyclerView;
        this.ᛸᛳᛶᲁ = textView2;
        this.ᲁᛵᲀᛵ = list;
        this.ᲈᛶᛱᛳ = linkedHashSet;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
            List list = ᛵᛸᛶᛳ.ᲈᛶᛱᛳ();
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛵᲁᛷᲁ r3 = new ᛵᲁᛷᲁ(this.ᛷᲈᛸᲀ, list, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, null);
            this.ᲀᛵᛵᲁ = true;
            Object obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, this);
            ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r4) {
                return r4;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛳᛳᛷᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r14) {
        return new ᛳᛳᛷᛶ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r14);
    }
}
