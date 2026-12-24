package yyds;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛷᛳᲁ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Aweme ᛸᛳᛱᛷ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᛴᛷᛳᲁ(Context context, String str, Aweme aweme) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = aweme;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛲᛷ r1 = null;
        Aweme aweme = this.ᛸᛳᛱᛷ;
        String str = this.ᲁᲈᲁᛶ;
        Context context = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-368478673965056L));
                } else {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛷᛵᛳᛲ(context, aweme, r1, (byte) 1));
                }
                break;
            default:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛸᲈ(context, str, aweme, (ᛲᛲᛷ) null));
                break;
        }
    }

    public /* synthetic */ ᛴᛷᛳᲁ(String str, Context context, Aweme aweme) {
        this.ᲁᲈᲁᛶ = str;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = aweme;
    }
}
