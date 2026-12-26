package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᲀᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Comment ᛲᛴᲁᛷ;
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;
    public final /* synthetic */ Integer ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(229);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛷᲀᲁ(Context context, String str, String str2, Comment comment, Integer num, ᛲᛲᛷ r6, byte b) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
        this.ᛲᛴᲁᛷ = comment;
        this.ᲇᲈᛱᛵ = num;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);
}
