package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛳᲈᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Method ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Method ᛶᛲᲁᲀ;
    public final /* synthetic */ Method ᛷᲈᛸᲀ;
    public final /* synthetic */ Method ᛸᛳᛱᛷ;
    public final /* synthetic */ Method ᲀᛵᛵᲁ;
    public final /* synthetic */ AtomicBoolean ᲁᛱᲇᛳ;
    public final /* synthetic */ Method ᲁᲈᛳᛸ;
    public final /* synthetic */ Field ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(235);
    }

    public /* synthetic */ ᛶᛳᲈᲀ(Method method, Field field, Method method2, Method method3, Method method4, Method method5, Method method6, AtomicBoolean atomicBoolean, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = field;
        this.ᛸᛳᛱᛷ = method2;
        this.ᲀᛵᛵᲁ = method3;
        this.ᛷᲈᛸᲀ = method4;
        this.ᲁᲈᛳᛸ = method5;
        this.ᛶᛲᲁᲀ = method6;
        this.ᲁᛱᲇᛳ = atomicBoolean;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);
}
