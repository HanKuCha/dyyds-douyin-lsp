package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛷᲈᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲀᛵᲁᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Method ᛸᛳᛱᛷ;
    public final /* synthetic */ Method ᲀᛵᛵᲁ;
    public final /* synthetic */ Method ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(228);
    }

    public /* synthetic */ ᲇᛷᲈᲇ(ᲀᛵᲁᛸ r1, Method method, Method method2, Method method3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = method;
        this.ᛸᛳᛱᛷ = method2;
        this.ᲀᛵᛵᲁ = method3;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);
}
