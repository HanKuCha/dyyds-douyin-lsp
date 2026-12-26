package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛳᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Integer ᛲᛴᲁᛷ;
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Aweme ᲁᛱᲇᛳ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(86);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛲᛷᛳᛴ(Context context, String str, Aweme aweme, Integer num, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = aweme;
        this.ᛲᛴᲁᛷ = num;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);
}
