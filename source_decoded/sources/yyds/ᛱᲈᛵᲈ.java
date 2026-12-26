package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛵᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲇᛶᛱ ᛲᛴᲁᛷ;
    public final /* synthetic */ Method ᛶᛲᲁᲀ;
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ Method ᲁᛱᲇᛳ;
    public final /* synthetic */ LinkedHashMap ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(295);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲈᛵᲈ(LinkedHashMap linkedHashMap, Method method, Method method2, ᲇᛶᛱ r4, Object obj, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᲈᛳᛸ = linkedHashMap;
        this.ᛶᛲᲁᲀ = method;
        this.ᲁᛱᲇᛳ = method2;
        this.ᛲᛴᲁᛷ = r4;
        this.ᲇᲈᛱᛵ = obj;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);
}
