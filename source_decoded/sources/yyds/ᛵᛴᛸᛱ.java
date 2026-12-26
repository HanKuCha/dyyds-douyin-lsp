package yyds;

import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛸᛱ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ CustomRecyclerView ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᲈᛱᛵ;
    public final /* synthetic */ EditText ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛴᛸᛱ(ᲇᲇᛱᛱ r1, ᛶᲀᛳᛲ r2, ᲇᲇᛱᛱ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2, EditText editText, ᛲᛲᛷ r10, byte b) {
        super(2, r10);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = r3;
        this.ᛲᛴᲁᛷ = r4;
        this.ᲇᲈᛱᛵ = r5;
        this.ᛵᛷᛶ = customRecyclerView;
        this.ᛸᛳᛶᲁ = textView;
        this.ᲁᛵᲀᛵ = textView2;
        this.ᲈᛶᛱᛳ = editText;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (z) {
                    if (z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r2;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                List list = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.ᲁᛵᲀᛵ();
                ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r3 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲁᛸᛴ r6 = new ᲁᛸᛴ(this.ᲁᲈᛳᛸ, list, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, null, (byte) 0);
                this.ᛷᲈᛸᲀ = true;
                return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r6, this) == r4 ? r4 : r2;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (z2) {
                    if (z2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r2;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                List list2 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.ᲁᛵᲀᛵ();
                ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r7 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᲁᛸᛴ r8 = new ᲁᛸᛴ(this.ᲁᲈᛳᛸ, list2, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, null, (byte) 1);
                this.ᛷᲈᛸᲀ = true;
                return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r7, r8, this) == r4 ? r4 : r2;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᛵᛴᛸᛱ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r15) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛵᛴᛸᛱ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r15, (byte) 0);
            default:
                return new ᛵᛴᛸᛱ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r15, (byte) 1);
        }
    }
}
