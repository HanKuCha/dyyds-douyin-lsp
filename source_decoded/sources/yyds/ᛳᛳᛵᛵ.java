package yyds;

import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛵᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ LinkedHashSet ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᛵᛷᛶ;
    public final /* synthetic */ EditText ᛵᲇᛴᲇ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛱᲇᛳ;
    public final /* synthetic */ CustomRecyclerView ᲁᛵᲀᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲈᛴᛱᲇ;
    public final /* synthetic */ TextView ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᛳᛵᛵ(ᲇᲇᛱᛱ r1, ᲇᲇᛱᛱ r2, boolean z, ᛶᲀᛳᛲ r4, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r6, ᛳᲇᲁᛱ r7, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, EditText editText, TextView textView3, TextView textView4, ᛲᛲᛷ r14) {
        super(2, r14);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = r4;
        this.ᛲᛴᲁᛷ = linkedHashSet;
        this.ᲇᲈᛱᛵ = r6;
        this.ᛵᛷᛶ = r7;
        this.ᛸᛳᛶᲁ = textView;
        this.ᲁᛵᲀᛵ = customRecyclerView;
        this.ᲈᛶᛱᛳ = textView2;
        this.ᛵᲇᛴᲇ = editText;
        this.ᛸᛴᲈᛳ = textView3;
        this.ᲈᛴᛱᲇ = textView4;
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
            ᛲᲈᲇᛶ r3 = new ᛲᲈᲇᛶ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, list, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, null);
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
        return ((ᛳᛳᛵᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r17) {
        return new ᛳᛳᛵᛵ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, r17);
    }
}
