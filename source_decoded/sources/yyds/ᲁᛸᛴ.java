package yyds;

import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ CustomRecyclerView ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ List ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᲈᛱᛵ;
    public final /* synthetic */ EditText ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛸᛴ(ᲇᲇᛱᛱ r1, List list, ᛶᲀᛳᛲ r3, ᲇᲇᛱᛱ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2, EditText editText, ᛲᛲᛷ r11, byte b) {
        super(2, r11);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = list;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = r4;
        this.ᛲᛴᲁᛷ = r5;
        this.ᲇᲈᛱᛵ = r6;
        this.ᛵᛷᛶ = customRecyclerView;
        this.ᛸᛳᛶᲁ = textView;
        this.ᲁᛵᲀᛵ = textView2;
        this.ᲈᛶᛱᛳ = editText;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲇᲇᛱᛱ r2 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!r2.ᛴᛱᛲᛵ) {
                    ᛳᛱᛶᛸ.ᲈᛶᛱᛳ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᲁᲈᛳᛸ);
                }
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!r2.ᛴᛱᛲᛵ) {
                    ᛳᛱᛶᛸ.ᲈᛶᛱᛳ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᲁᲈᛳᛸ);
                }
                break;
        }
        return r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲁᛸᛴ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᲁᛸᛴ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r18) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲁᛸᛴ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r18, (byte) 0);
            default:
                return new ᲁᛸᛴ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r18, (byte) 1);
        }
    }
}
