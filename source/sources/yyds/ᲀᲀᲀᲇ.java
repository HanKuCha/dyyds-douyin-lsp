package yyds;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲀᲀᲇ extends ᛳᛲᛴᲀ {
    public static final ᲀᲀᲀᲇ ᛲᛲᛸᲈ;
    public static final ThreadLocal ᲁᲈᲁᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166638216384512L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166689755992064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166913094291456L);
        ᛲᛲᛸᲈ = new ᲀᲀᲀᲇ();
        ᲁᲈᲁᛶ = new ThreadLocal();
    }

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() {
        Object obj;
        ᲁᛷᲁᛳ r0 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-765818983419904L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-765934947536896L), 2);
        Method method = r0 != null ? r0.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null;
        List<ᲁᛷᲁᛳ> list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-765973602242560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-766106746228736L), true);
        ArrayList arrayList = new ArrayList();
        for (ᲁᛷᲁᛳ r6 : list) {
            try {
                obj = r6.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165547294691328L) + r6;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            Method method2 = (Method) obj;
            if (method2 != null) {
                arrayList.add(method2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<Method> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((Method) obj2).toGenericString())) {
                arrayList2.add(obj2);
            }
        }
        for (Method method3 : arrayList2) {
            ᛸᛳᛱ r7 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            XposedInterface.HookHandle hookHandleIntercept = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(method3).intercept(new ᛲᲀᛳᲁ((byte) 1));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1165616014168064L);
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept);
        }
        if (method != null && !arrayList2.isEmpty()) {
            ᛲᛴᲁᛷ(method, null, new ᲀᛴᲀᲀ((byte) 20));
        }
        ᲁᛷᲁᛳ r1 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-766145400934400L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-766291429822464L), 2);
        ᛲᛴᲁᛷ(r1 != null ? r1.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null, null, new ᲀᛴᲀᲀ((byte) 21));
    }
}
