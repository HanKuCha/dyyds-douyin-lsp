package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᲈᛲᲈ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ CustomRecyclerView ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(200);
    }

    public /* synthetic */ ᛱᲈᛲᲈ(Context context, ᛷᛲᲁᛶ r3, ᛸᛴᲇ r4, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, LinearLayout linearLayout2, ᛶᲀᲇᲁ r8) {
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = context;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛲᛲᛸᲈ = customRecyclerView;
        this.ᛷᲈᛸᲀ = linearLayout;
        this.ᲁᲈᛳᛸ = linearLayout2;
        this.ᛶᛲᲁᲀ = r8;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final native Object ᲈᛵᲇᛶ();

    public /* synthetic */ ᛱᲈᛲᲈ(ᛷᛷᛳᛸ r2, ᛸᛴᲇ r3, ᛶᲀᛳᛲ r4, ᛷᛷᛳᛸ r5, ᛷᛷᛳᛸ r6, ᛶᲀᛳᛲ r7, CustomRecyclerView customRecyclerView) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛶᛲᲁᲀ = r7;
        this.ᛲᛲᛸᲈ = customRecyclerView;
    }
}
