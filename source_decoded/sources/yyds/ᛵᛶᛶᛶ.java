package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛶᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public /* synthetic */ Object ᛲᛴᲁᛷ;
    public Object ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(127);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛶᛶᛶ(Context context, String str, Aweme aweme, Integer num, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᛶᛲᲁᲀ = context;
        this.ᲁᛱᲇᛳ = str;
        this.ᛲᛴᲁᛷ = aweme;
        this.ᲇᲈᛱᛵ = num;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛶᛶᛶ(ᛷᛲᲁᛶ r2, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲇᲈᛱᛵ = r2;
    }
}
