package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛲᛸᛶ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᲇᲁ ᛴᛱᛲᛵ;
    public final /* synthetic */ LinearLayout ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛸᛴᲇ ᛸᛳᛱᛷ;
    public final /* synthetic */ CustomRecyclerView ᲀᛵᛵᲁ;
    public final /* synthetic */ LinearLayout ᲁᲈᛳᛸ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(30);
    }

    public /* synthetic */ ᛷᛲᛸᛶ(Context context, ᛷᛲᲁᛶ r2, ᛸᛴᲇ r3, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, LinearLayout linearLayout2, ᛶᲀᲇᲁ r7) {
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = linearLayout;
        this.ᲁᲈᛳᛸ = linearLayout2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);
}
