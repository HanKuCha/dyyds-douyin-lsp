package yyds;

import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛳᛱ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(277);
    }

    public /* synthetic */ ᛲᛳᛱ(Method method, Method method2) {
        this.ᛴᛱᛲᛵ = (byte) 11;
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = method2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    public /* synthetic */ ᛲᛳᛱ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = obj2;
    }

    public /* synthetic */ ᛲᛳᛱ(View view, Context context, ᛸᲀᛱᛳ r3) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᲁᲈᲁᛶ = view;
        this.ᛲᛲᛸᲈ = context;
    }
}
