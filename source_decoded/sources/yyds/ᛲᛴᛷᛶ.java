package yyds;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛷᛶ extends ᛳᛲᛴᲀ {
    public static final ᛲᛴᛷᛶ ᛲᛲᛸᲈ = new ᛲᛴᛷᛶ();
    public static final ThreadLocal ᲁᲈᲁᛶ = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() {
        Method method;
        Object obj;
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        ᲁᛷᲁᛳ r1 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r0, "getCommentDiggCountFormatter", "评论点赞真实数量", 2);
        Method method2 = r1 != null ? r1.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null;
        ᲁᛷᲁᛳ r2 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r0, "getCommentDiggGlobalCountFormatter", "评论点赞真实数量", 2);
        Method method3 = r2 != null ? r2.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null;
        List<ᲁᛷᲁᛳ> list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ("getCommentDiggCountFormatCallers", "评论点赞真实数量", true);
        ArrayList arrayList = new ArrayList();
        for (ᲁᛷᲁᛳ r6 : list) {
            try {
                obj = r6.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("加载评论点赞数量作用域失败: " + r6, th2);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            Method method4 = (Method) obj;
            if (method4 != null) {
                arrayList.add(method4);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<Method> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((Method) obj2).toGenericString())) {
                arrayList2.add(obj2);
            }
        }
        for (Method method5 : arrayList2) {
            ᛸᛳᛱ r7 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            XposedInterface.HookHandle hookHandleIntercept = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(method5).intercept(new ᛲᲀᛳᲁ((byte) 0));
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept);
        }
        ᛲᛴᲁᛷ(method3, null, new ᛲᛲᛲᛳ((byte) 12));
        ᲁᛷᲁᛳ r3 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, "getCommentLegacyDiggCountFormatter", "评论点赞真实数量", 2);
        if (r3 != null) {
            method = r3.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
            if (method.equals(method2)) {
                method = null;
            }
        } else {
            method = null;
        }
        ᛲᛴᲁᛷ(method, null, new ᛲᛲᛲᛳ((byte) 13));
    }
}
