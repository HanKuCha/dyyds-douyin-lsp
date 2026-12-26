package yyds;

import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᲀᲇ extends ᛳᛲᛴᲀ {
    public static final ᲀᲀᲀᲇ ᛲᛲᛸᲈ = new ᲀᲀᲀᲇ();
    public static final ThreadLocal ᲁᲈᲁᛶ = new ThreadLocal();

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() {
        Object obj;
        ᲁᛷᲁᛳ r0 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, "getFeedRightCountFormatter", "视频右侧真实数量", 2);
        Method method = r0 != null ? r0.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null;
        List<ᲁᛷᲁᛳ> list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ("getFeedRightCountFormatCallers", "视频右侧真实数量", true);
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
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("加载视频右侧数量作用域失败: " + r6, th2);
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
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept);
        }
        if (method != null && !arrayList2.isEmpty()) {
            ᛲᛴᲁᛷ(method, null, new ᲀᛴᲀᲀ((byte) 20));
        }
        ᲁᛷᲁᛳ r1 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, "getFeedRightCollectCountFormatter", "视频右侧真实数量", 2);
        ᛲᛴᲁᛷ(r1 != null ? r1.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null, null, new ᲀᛴᲀᲀ((byte) 21));
    }
}
