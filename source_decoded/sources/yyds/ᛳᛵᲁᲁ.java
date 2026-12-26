package yyds;

import android.app.Dialog;
import android.content.Context;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᲁᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Dialog ᲁᛱᲇᛳ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(193);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛵᲁᲁ(Context context, ᛶᲀᛳᛲ r2, Dialog dialog, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = dialog;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);
}
