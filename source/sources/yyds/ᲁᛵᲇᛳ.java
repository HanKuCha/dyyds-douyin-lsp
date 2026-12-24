package yyds;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛵᲇᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛵᲇᛳ(Context context, ᛶᲀᛳᛲ r3, ᛷᛷᛳᛸ r4, ᛶᲀᛳᛲ r5, ᛷᛷᛳᛸ r6, ᛸᛴᲇ r7) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0197 A[Catch: all -> 0x021c, TryCatch #2 {all -> 0x021c, blocks: (B:46:0x0157, B:48:0x015d, B:51:0x0163, B:54:0x016d, B:56:0x0173, B:58:0x0177, B:60:0x017c, B:63:0x018a, B:64:0x0191, B:66:0x0197, B:68:0x01fa, B:70:0x0201, B:73:0x0206), top: B:119:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01fa A[Catch: all -> 0x021c, TryCatch #2 {all -> 0x021c, blocks: (B:46:0x0157, B:48:0x015d, B:51:0x0163, B:54:0x016d, B:56:0x0173, B:58:0x0177, B:60:0x017c, B:63:0x018a, B:64:0x0191, B:66:0x0197, B:68:0x01fa, B:70:0x0201, B:73:0x0206), top: B:119:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0201 A[Catch: all -> 0x021c, TryCatch #2 {all -> 0x021c, blocks: (B:46:0x0157, B:48:0x015d, B:51:0x0163, B:54:0x016d, B:56:0x0173, B:58:0x0177, B:60:0x017c, B:63:0x018a, B:64:0x0191, B:66:0x0197, B:68:0x01fa, B:70:0x0201, B:73:0x0206), top: B:119:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0205  */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0197, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        Object obj2;
        String str;
        int length;
        int i;
        int i2;
        Object objInvoke;
        Class<?> declaringClass;
        Object obj3;
        Object obj4;
        Object objInvoke2;
        byte b = this.ᛴᛱᛲᛵ;
        int i3 = 0;
        ᛳᲁᲀᛲ r8 = null;
        ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj5 = this.ᲁᲈᛳᛸ;
        Object obj6 = this.ᛷᲈᛸᲀ;
        Object obj7 = this.ᲀᛵᛵᲁ;
        Object obj8 = this.ᛸᛳᛱᛷ;
        Object obj9 = this.ᲁᲈᲁᛶ;
        Object obj10 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛱ[] r0 = (ᛳᛱ[]) obj10;
                List list = (List) obj9;
                ᛱ r13 = (ᛱ) obj8;
                ᛷᛷᛳᛸ r12 = (ᛷᛷᛳᛸ) obj7;
                ᛷᛷᛳᛸ r11 = (ᛷᛷᛳᛸ) obj6;
                ᛱᛴᛳᛱ r10 = (ᛱᛴᛳᛱ) obj5;
                ᛵᲈᛸᛶ r15 = (ᛵᲈᛸᛶ) obj;
                int length2 = r0.length;
                int i4 = 0;
                while (i3 < length2) {
                    ᛵᲀᲇᲇ.ᛸᛲᛵᲁ(r15, r0[i3], (ᛲᲈᲀᲇ) list.get(i4), r13.getLayoutDirection(), r12.ᛴᛱᛲᛵ, r11.ᛴᛱᛲᛵ, r10.ᛶᛴᛵᲁ);
                    i3++;
                    i4++;
                }
                return r9;
            case 1:
                ᛱᛴᛱᲇ r4 = (ᛱᛴᛱᲇ) obj10;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj9;
                Context context = (Context) obj8;
                ᛶᲀᛳᛲ r14 = (ᛶᲀᛳᛲ) obj7;
                TextView textView = (TextView) obj6;
                TextView textView2 = (TextView) obj5;
                ᛱᛴᛱᛱ r1 = (ᛱᛴᛱᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303062027079680L);
                String str2 = r1.ᛶᛴᛵᲁ();
                if (r4 == ᛱᛴᛱᲇ.ᛴᛱᛲᛵ) {
                    linkedHashMap.clear();
                    linkedHashMap.put(str2, r1);
                } else if (linkedHashMap.containsKey(str2)) {
                    linkedHashMap.remove(str2);
                } else {
                    linkedHashMap.put(str2, r1);
                }
                Object obj11 = r14.ᛴᛱᛲᛵ;
                if (obj11 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303122156621824L);
                } else {
                    r8 = (ᛳᲁᲀᛲ) obj11;
                }
                ᛴᛳᛳᛵ.ᲈᛵᛷᛶ(context, linkedHashMap, r4, r8, textView, textView2);
                return r9;
            case 2:
                Field field = (Field) obj10;
                Method method = (Method) obj8;
                ArrayList arrayList = (ArrayList) obj6;
                String str3 = (String) obj5;
                String str4 = (String) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213096877625344L);
                try {
                    field.set(obj9, str4);
                    ᲁᲁᲀᛴ.ᛲᛲᛸᲈ.getClass();
                    ᲁᲁᲀᛴ.ᲀᲈᛳᲁ(method, obj7, arrayList);
                    obj2 = r9;
                } catch (Throwable th) {
                    obj2 = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th2 != null) {
                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213144122265600L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th2);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1213191366905856L));
                }
                try {
                    field.set(obj9, str3);
                    break;
                } catch (Throwable unused) {
                }
                return r9;
            case 3:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336648671334400L);
                ᛳᛷᲁᲈ.ᲈᛵᲇᛶ((ᛶᲀᛳᛲ) obj10, (ᛶᲀᛳᛲ) obj9, (ᛶᲀᛳᛲ) obj8, (ᛶᲀᛳᛲ) obj7, (ᛶᲀᛳᛲ) obj6, (ᛵᲈᛸᛸ) obj5);
                return r9;
            case 4:
                ThreadLocal threadLocal = (ThreadLocal) obj10;
                Method method2 = (Method) obj9;
                Method method3 = (Method) obj8;
                Method method4 = (Method) obj7;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj6;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj5;
                ᲀᛶᲀᛶ r2 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062815971938304L);
                ᲈᛴᲇᲀ r16 = (ᲈᛴᲇᲀ) threadLocal.get();
                if (r16 != null) {
                    try {
                        ᛳᲀᛳᛵ r3 = r16.ᲈᛵᲇᛶ;
                        if (!r16.ᲇᛲᛲᛳ) {
                            Object obj12 = r2.ᲇᛲᛲᛳ;
                            if (obj12 != null && method2 != null && (objInvoke = method2.invoke(r16.ᛶᛴᛵᲁ, null)) != null) {
                                Object objInvoke3 = method3 != null ? method3.invoke(objInvoke, null) : null;
                                Map map = objInvoke3 instanceof Map ? (Map) objInvoke3 : null;
                                if (map != null) {
                                    Map map2 = ᛳᛱᲇᛴ.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(map, r3);
                                    if (!map2.isEmpty() && method4 != null) {
                                        method4.invoke(obj12, map2);
                                    }
                                    if (atomicBoolean.compareAndSet(false, true)) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062867511545856L) + r16.ᲇᛲᛲᛳ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062966295793664L) + r3.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1063013540433920L) + r3.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1063052195139584L) + r3.ᲇᛲᛲᛳ;
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                        if (str.length() != 0) {
                                            length = str.length();
                                            i = 0;
                                            while (i < length) {
                                                i2 = i + 2000;
                                                if (i2 > length) {
                                                    i2 = length;
                                                }
                                                String strSubstring = str.substring(i, i2);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                i = i2;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (atomicBoolean.compareAndSet(false, true)) {
                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062867511545856L) + r16.ᲇᛲᛲᛳ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062966295793664L) + r3.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1063013540433920L) + r3.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1063052195139584L) + r3.ᲇᛲᛲᛳ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str.length() != 0) {
                                length = str.length();
                                i = 0;
                                while (i < length) {
                                    i2 = i + 2000;
                                    if (i2 > length) {
                                        i2 = length;
                                    }
                                    String strSubstring2 = str.substring(i, i2);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                    i = i2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            if (atomicBoolean2.compareAndSet(false, true)) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1063082259910656L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, th3);
                            }
                        } finally {
                            threadLocal.remove();
                        }
                        break;
                    }
                }
                return r9;
            case 5:
                Method method5 = (Method) obj9;
                Method method6 = (Method) obj8;
                Method method7 = (Method) obj7;
                Method method8 = (Method) obj6;
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) obj5;
                ᲀᛶᲀᛶ r5 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1062691417886720L);
                ᲈᛴᲇᲀ r6 = (ᲈᛴᲇᲀ) ((ThreadLocal) obj10).get();
                if (r6 != null && method5 != null && (declaringClass = method5.getDeclaringClass()) != null) {
                    Iterator it = r5.ᲈᛵᲇᛶ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (declaringClass.isInstance(next)) {
                                obj3 = next;
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    if (obj3 != null) {
                        if (method6 != null) {
                            try {
                                objInvoke2 = method6.invoke(r6.ᛶᛴᛵᲁ, null);
                            } catch (Throwable th4) {
                                obj4 = new ᛴᲇᛴᛶ(th4);
                            }
                        } else {
                            objInvoke2 = null;
                        }
                        obj4 = objInvoke2;
                        if (ᛶᲇᛷᛳ.ᛵᛸᛵᛴ(method5, method7, method8, atomicBoolean3, obj3, r6.ᲈᛵᲇᛶ, obj4 instanceof ᛴᲇᛴᛶ ? null : obj4)) {
                            r6.ᲇᛲᛲᛳ = true;
                        }
                    }
                    break;
                }
                return r9;
            case 6:
                Context context2 = (Context) obj10;
                ᛶᲀᛳᛲ r7 = (ᛶᲀᛳᛲ) obj9;
                ᛷᛷᛳᛸ r17 = (ᛷᛷᛳᛸ) obj7;
                ᛶᲀᛳᛲ r18 = (ᛶᲀᛳᛲ) obj8;
                ᛷᛷᛳᛸ r19 = (ᛷᛷᛳᛸ) obj6;
                ᛸᛴᲇ r20 = (ᛸᛴᲇ) obj5;
                ᛲᲁᛶᛱ r21 = (ᛲᲁᛶᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175696302411776L);
                String str7 = r21.ᛷᲈᛸᲀ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r21.ᲁᲈᛳᛸ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175734957117440L))) {
                    ᛶᲀᲇᛶ.ᛲᲀᛳᛶ(r7, r17, r18, r19, r20, r21, true);
                } else if (str7 == null || str7.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175756431953920L));
                } else {
                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(context2, str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                }
                return r9;
            default:
                ᛸᛴᲇ r110 = (ᛸᛴᲇ) obj9;
                int iIntValue = ((Integer) obj).intValue();
                ((TextView) obj10).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178105779064832L) + iIntValue + ')');
                ᲀᲇᛳᛳ r22 = new ᲀᲇᛳᛳ((Context) obj8, iIntValue, (CustomRecyclerView) obj7, (CustomRecyclerView) obj6, (LinearLayout) obj5);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331951507607552L);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r110.ᲁᲈᲁᛶ, new ᛳᲁᛱᲀ(r110, r22, null, (byte) 5));
                return r9;
        }
    }

    public /* synthetic */ ᲁᛵᲇᛳ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
        this.ᛷᲈᛸᲀ = obj5;
        this.ᲁᲈᛳᛸ = obj6;
    }

    public /* synthetic */ ᲁᛵᲇᛳ(ᲀᛲᲁᛸ r1, Field field, Object obj, Method method, Object obj2, ArrayList arrayList, String str) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = field;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = method;
        this.ᲀᛵᛵᲁ = obj2;
        this.ᛷᲈᛸᲀ = arrayList;
        this.ᲁᲈᛳᛸ = str;
    }
}
