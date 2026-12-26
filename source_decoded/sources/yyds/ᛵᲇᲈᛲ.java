package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᲇᲈᛲ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ ᛶᲀᲇᲁ ᛶᛲᲁᲀ;
    public final /* synthetic */ LinearLayout ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛸᛴᲇ ᛸᛳᛱᛷ;
    public final /* synthetic */ CustomRecyclerView ᲀᛵᛵᲁ;
    public final /* synthetic */ LinearLayout ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛷᛲᲁᛶ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(18);
    }

    public /* synthetic */ ᛵᲇᲈᛲ(Context context, ᛷᛲᲁᛶ r3, ᛸᛴᲇ r4, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, LinearLayout linearLayout2, ᛶᲀᲇᲁ r8) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = linearLayout;
        this.ᲁᲈᛳᛸ = linearLayout2;
        this.ᛶᛲᲁᲀ = r8;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    public /* synthetic */ ᛵᲇᲈᛲ(Context context, ᛶᲀᲇᲁ r3, ᛷᛲᲁᛶ r4, ᛸᛴᲇ r5, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.ᛲᛲᛸᲈ = context;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = linearLayout;
        this.ᲁᲈᛳᛸ = linearLayout2;
    }
}
