package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᲇᛳᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ CustomRecyclerView ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(141);
    }

    public /* synthetic */ ᲀᲇᛳᛳ(int i, ᛷᛷᛳᛸ r3, CustomRecyclerView customRecyclerView, ᛷᛲᲈᛸ r5, ᛷᛷᛳᛸ r6) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = r5;
        this.ᛸᛳᛱᛷ = r6;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    public /* synthetic */ ᲀᲇᛳᛳ(int i, ᛷᛷᛳᛸ r3, ᛷᛷᛳᛸ r4, CustomRecyclerView customRecyclerView, ᛷᛲᲈᛸ r6) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = r6;
    }

    public /* synthetic */ ᲀᲇᛳᛳ(Context context, int i, CustomRecyclerView customRecyclerView, CustomRecyclerView customRecyclerView2, LinearLayout linearLayout) {
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = i;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛸᛳᛱᛷ = customRecyclerView2;
        this.ᛷᲈᛸᲀ = linearLayout;
    }
}
