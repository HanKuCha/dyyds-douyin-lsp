package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛷᛲᛴ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ TextView ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ LinearLayout ᛸᛳᛱᛷ;
    public final /* synthetic */ Context ᲀᛵᛵᲁ;
    public final /* synthetic */ CustomRecyclerView ᲁᲈᲁᛶ;

    public /* synthetic */ ᛱᛷᛲᛴ(byte b, Context context, LinearLayout linearLayout, TextView textView, CustomRecyclerView customRecyclerView) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = customRecyclerView;
        this.ᛸᛳᛱᛷ = linearLayout;
        this.ᲀᛵᛵᲁ = context;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Context context = this.ᲀᛵᛵᲁ;
        LinearLayout linearLayout = this.ᛸᛳᛱᛷ;
        CustomRecyclerView customRecyclerView = this.ᲁᲈᲁᛶ;
        TextView textView = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛷᲁᲈ.ᛶᛲᲁᲀ(textView, customRecyclerView, linearLayout, context);
                break;
            case 1:
                ᛳᛷᲁᲈ.ᛶᛲᲁᲀ(textView, customRecyclerView, linearLayout, context);
                break;
            default:
                ᛳᛷᲁᲈ.ᛶᛲᲁᲀ(textView, customRecyclerView, linearLayout, context);
                break;
        }
        return r1;
    }
}
