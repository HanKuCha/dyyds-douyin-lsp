package yyds;

import android.text.Editable;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛱᲀᲁᛸ implements ᲀᲀᛳᛴ {
    public final /* synthetic */ boolean ᛶᛴᛵᲁ;
    public final /* synthetic */ LinkedHashMap ᲇᛲᛲᛳ;
    public final /* synthetic */ LinkedHashMap ᲈᛵᲇᛶ;

    public /* synthetic */ ᛱᲀᲁᛸ(boolean z, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = linkedHashMap;
        this.ᲇᛲᛲᛳ = linkedHashMap2;
    }

    @Override // yyds.ᲀᲀᛳᛴ
    public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r12) {
        ᲇᲀᛶᛲ r3;
        String string;
        Object objInvoke;
        String string2;
        String string3;
        boolean z = this.ᛶᛴᛵᲁ;
        LinkedHashMap linkedHashMap = this.ᲈᛵᲇᛶ;
        LinkedHashMap linkedHashMap2 = this.ᲇᛲᛲᛳ;
        if (!z) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76240509210624L));
            return true;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            r3 = null;
            r3 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Editable text = ((EditText) entry.getValue()).getText();
            if (text != null && (string2 = text.toString()) != null && (string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string2).toString()) != null) {
                String str2 = string3.length() > 0 ? string3 : null;
                if (str2 != null) {
                    linkedHashMap3.put(str, str2);
                }
            }
        }
        ᛷᛸᛵᛴ r1 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        ᛳᛲᲈᲇ r2 = ᛳᛲᲈᲇ.ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-677832283394048L);
        ᛱᛷᲇᛲ r4 = new ᛱᛷᲇᛲ();
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            String str3 = (String) entry2.getKey();
            String str4 = (String) entry2.getValue();
            String string4 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString();
            String string5 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString();
            if (string4.length() > 0 && string5.length() > 0) {
                r4.ᛴᛱᛲᛵ.put(string4, new ᛶᲇᛱᲈ(string5));
            }
        }
        if (r4.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ == 0) {
            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-677875233067008L);
        } else {
            string = r4.toString();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-677879528034304L);
        }
        r1.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-13942008582144L);
        ᛷᛸᛵᛴ.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[3], string);
        ᛳᛲᲈᲇ r5 = ᛳᛲᲈᲇ.ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-678326204633088L);
        synchronized (r5) {
            WeakReference weakReference = ᛳᛲᲈᲇ.ᲁᲈᲁᛶ;
            Object obj = weakReference != null ? weakReference.get() : null;
            Method method = ᛳᛲᲈᲇ.ᛸᛳᛱᛷ;
            if (obj != null && method != null) {
                r3 = new ᲇᲀᛶᛲ(obj, method);
            }
        }
        LinkedHashMap linkedHashMap4 = r5.ᲈᛵᲇᛶ();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(linkedHashMap2.keySet());
        linkedHashSet.addAll(linkedHashMap4.keySet());
        for (String str5 : linkedHashSet) {
            String str6 = (String) linkedHashMap4.get(str5);
            if (str6 != null || (str6 = ᛳᛲᲈᲇ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(str5)) != null) {
                ᛳᛲᲈᲇ.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(str5, str6);
                if (r3 != null) {
                    Object obj2 = r3.ᛴᛱᛲᛵ;
                    Method method2 = (Method) r3.ᛲᛲᛸᲈ;
                    try {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        objInvoke = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(parameterTypes), Boolean.class) ? method2.invoke(obj2, Boolean.TRUE, str5, str6, Boolean.FALSE) : (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(0, parameterTypes), String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(1, parameterTypes), Boolean.TYPE)) ? method2.invoke(obj2, str5, Boolean.TRUE, str6, Boolean.FALSE) : method2.invoke(obj2, str5, str6, Boolean.TRUE, Boolean.FALSE);
                    } catch (Throwable th) {
                        objInvoke = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                    if (th2 != null) {
                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-678403514044416L) + str5;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, th2);
                    }
                }
            }
        }
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(linkedHashMap3.isEmpty() ? -76313523654656L : -76352178360320L));
        return false;
    }
}
