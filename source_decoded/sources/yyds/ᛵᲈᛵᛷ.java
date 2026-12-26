package yyds;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.awemes.WardDatabase;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᲈᛵᛷ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᲈᛵᛷ(WardDatabase wardDatabase) {
        this.ᛴᛱᛲᛵ = (byte) 21;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:161:0x03fd A[Catch: Exception -> 0x040f, TryCatch #0 {Exception -> 0x040f, blocks: (B:159:0x03d9, B:161:0x03fd, B:163:0x0407, B:166:0x040c), top: B:336:0x03d9 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0406  */
    /* JADX WARN: Code duplicated, block: B:165:0x040b  */
    /* JADX WARN: Code duplicated, block: B:185:0x045c  */
    /* JADX WARN: Code duplicated, block: B:236:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:336:0x03d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x045e A[SYNTHETIC] */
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
        ViewGroup viewGroup;
        Object obj2;
        Method method;
        Method method2;
        Object objInvoke;
        long j;
        long j2;
        Boolean bool;
        Boolean bool2;
        Object[] objArr;
        Boolean bool3;
        ᛴᛳᲁᛳ r0;
        Object obj3;
        Object obj4;
        String str;
        Object obj5;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 3;
        long j3 = -940735821516800L;
        long j4 = -940804540993536L;
        long j5 = -940770181255168L;
        boolean z = true;
        ᛳᛸᛶᛶ = null;
        ᛳᛸᛶᛶ r12 = null;
        obj = null;
        obj = null;
        obj = null;
        obj = null;
        Object obj6 = null;
        int i = 0;
        ᛲᛱᛴᲀ r14 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛴᛸᛸ r1 = ᲈᛴᛸᛸ.ᛲᛲᛸᲈ;
                Object obj7 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                r1.getClass();
                ViewGroup viewGroup2 = (ViewGroup) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj7, "android.widget.LinearLayout");
                if (viewGroup2 != null || (viewGroup2 = (ViewGroup) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj7, "android.view.ViewGroup")) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ᛴᛶᛲᲀ.ᛵᛷᛶ(linkedHashMap, viewGroup2);
                    ᲀᛱᛱᛶ.ᛶᛴᛵᲁ.getClass();
                    TextView textView = (TextView) linkedHashMap.get("粉丝");
                    if (textView != null && (viewGroup = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(textView)) != null && !viewGroup.hasOnLongClickListeners()) {
                        viewGroup.setOnLongClickListener(new ᛴᲀᲈᲀ(linkedHashMap, (byte) 5));
                    }
                    ᲀᛱᛱᛶ.ᲇᛲᛲᛳ(linkedHashMap);
                }
                return r14;
            case 1:
                ᲀᛶᲀᛶ r2 = (ᲀᛶᲀᛶ) obj;
                ArrayList arrayList = ᛶᲀᛸᲁ.ᛸᛳᛱᛷ;
                ᛶᲀᛸᲁ r3 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                Object obj8 = r2.ᛶᛴᛵᲁ;
                if (obj8 != null) {
                    Object obj9 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᲈᛵᲇᛶ);
                    Integer num = obj9 instanceof Integer ? (Integer) obj9 : null;
                    if (num != null && num.intValue() == 201) {
                        r3.getClass();
                        try {
                            Field field = ᛶᲀᛸᲁ.ᛳᛱᲈᛳ;
                            Object obj10 = field != null ? field.get(obj8) : null;
                            obj2 = obj10 instanceof ViewGroup ? (ViewGroup) obj10 : null;
                        } catch (Throwable th) {
                            obj2 = new ᛴᲇᛴᛶ(th);
                        }
                        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        if (th2 != null) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 读取作品 RecyclerView 失败", th2);
                        }
                        ViewGroup viewGroup3 = (ViewGroup) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
                        if (viewGroup3 != null) {
                            ᲁᛱᛶᛶ.ᛸᛲᲁᲀ(arrayList, new ᛸᛵᛳᛲ(obj8, (byte) 11));
                            arrayList.add(new ᲁᲇᲁᛷ(new WeakReference(obj8), new WeakReference(viewGroup3)));
                            viewGroup3.post(new ᲁᲁᛸᛳ((byte) 6));
                        }
                        break;
                    } else if (num != null && num.intValue() == 204) {
                        r3.getClass();
                        if (ᛶᲀᛸᲁ.ᲁᛱᲇᛳ.get() == obj8) {
                            ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r3, null, 2);
                        }
                    } else if ((num != null && num.intValue() == 206) || (num != null && num.intValue() == 207)) {
                        r3.getClass();
                        if (ᛶᲀᛸᲁ.ᲁᛱᲇᛳ.get() == obj8) {
                            ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r3, null, 2);
                        }
                        if (ᛶᲀᛸᲁ.ᲁᛳᛵᲀ.get() == obj8) {
                            ᛶᲀᛸᲁ.ᲇᛱᲈᛵ("主页已关闭");
                        }
                        ᲁᛱᛶᛶ.ᛸᛲᲁᲀ(arrayList, new ᛸᛵᛳᛲ(obj8, (byte) 10));
                    }
                }
                return r14;
            case 2:
                ᲀᛲᲁᛸ r4 = (ᲀᛲᲁᛸ) obj;
                ᛶᲀᛸᲁ r5 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                ArrayList arrayList2 = r4.ᲈᛵᲇᛶ;
                if (arrayList2.size() == 2) {
                    Object obj11 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList2);
                    r5.getClass();
                    if (obj11 != null && (method = ᛶᲀᛸᲁ.ᛲᲁᛷᛶ) != null && (method2 = ᛶᲀᛸᲁ.ᲀᛷᛲᲈ) != null) {
                        try {
                            Class<?> clsLoadClass = r5.ᛶᛴᛵᲁ().loadClass("com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles");
                            Class<?> clsLoadClass2 = r5.ᛶᛴᛵᲁ().loadClass("com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop");
                            Object objInvoke2 = method.invoke(obj11, clsLoadClass);
                            if (objInvoke2 != null) {
                                objInvoke = method2.invoke(objInvoke2, clsLoadClass2);
                                Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                if (th3 != null) {
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 获取原生回顶组件失败", th3);
                                }
                                if (!(objInvoke instanceof ᛴᲇᛴᛶ)) {
                                    obj6 = objInvoke;
                                }
                            }
                        } catch (Throwable th4) {
                            objInvoke = new ᛴᲇᛴᛶ(th4);
                        }
                    }
                } else {
                    obj6 = r4.ᛶᛴᛵᲁ;
                }
                if (obj6 != null) {
                    r5.ᲇᛴᲈᲈ(obj6, ᲈᛴᛱᛵ.ᛳᛵᲀᛶ(arrayList2));
                }
                return r14;
            case 3:
                if (ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ) == null && ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                    ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(ᛶᲀᛸᲁ.ᛲᛲᛸᲈ, null, 2);
                }
                return r14;
            case 4:
                Object obj12 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj12 != null) {
                    ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                    ᛶᲀᛸᲁ.ᛸᲀᲇᛲ(obj12, false);
                }
                return r14;
            case 5:
                ᲁᲇᲁᛷ r6 = (ᲁᲇᲁᛷ) obj;
                if (r6.ᛶᛴᛵᲁ.get() != null && r6.ᲈᛵᲇᛶ.get() != null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 6:
                return ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(((Class) obj).getMethods());
            case 7:
                Method method3 = (Method) obj;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.getReturnType(), Boolean.TYPE) || !Arrays.equals(method3.getParameterTypes(), new Class[]{MotionEvent.class})) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 8:
                if (ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                    ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(ᛶᲀᛸᲁ.ᛲᛲᛸᲈ, null, 2);
                }
                return r14;
            case 9:
                Object obj13 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj13 != null) {
                    ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                    ᛶᲀᛸᲁ.ᛲᲁᛷᛶ(obj13);
                }
                return r14;
            case 10:
                ᲇᲀᛲᛲ r7 = (ᲇᲀᛲᛲ) obj;
                r7.ᲈᛵᲇᛶ(new ᛵᲈᛵᛷ(b2));
                r7.ᛶᛴᛵᲁ(new ᛵᲈᛵᛷ((byte) 4));
                return r14;
            case 11:
                Object obj14 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj14 != null) {
                    ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                    ᛶᲀᛸᲁ.ᛸᲀᲇᛲ(obj14, true);
                }
                return r14;
            case 12:
                ᲁᲇᲁᛷ r8 = (ᲁᲇᲁᛷ) obj;
                if (r8.ᛶᛴᛵᲁ.get() != null && r8.ᲈᛵᲇᛶ.get() != null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 13:
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "ExcitingVideoActivity onCreate after", -940568317792256L) != 0) {
                    int length = "ExcitingVideoActivity onCreate after".length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = "ExcitingVideoActivity onCreate after".substring(i, i2);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                return r14;
            case 14:
                ᲀᛶᲀᛶ r9 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1034761245560832L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛶᛵᛵᛷ()) {
                    Object obj15 = r9.ᲇᛲᛲᛳ;
                    List list = obj15 instanceof List ? (List) obj15 : null;
                    if (list != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = list.iterator();
                        while (true) {
                            long j6 = j3;
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (next != null) {
                                    ᛱᛲᲈᛷ.ᛲᛲᛸᲈ.getClass();
                                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1029336701865984L);
                                    Object[] objArr2 = new Object[0];
                                    try {
                                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                        j = j4;
                                        try {
                                            ᛷᛲᛴᛵ r10 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(next);
                                            ((ᛷᛵᲁᛶ) r10.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                            ᛱᛱᛷᛲ r11 = r10.ᛳᲈᲁᛲ();
                                            r11.ᛸᛲᛵᲁ();
                                            r11.ᲈᛵᲇᛶ = str2;
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                            ᛴᛳᲁᛳ r13 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r11.ᛶᛴᛵᲁ());
                                            Object obj16 = r13 != null ? r13.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0)) : null;
                                            if (!(obj16 instanceof Boolean)) {
                                                obj16 = null;
                                            }
                                            bool = (Boolean) obj16;
                                        } catch (Exception e) {
                                            e = e;
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                                            bool = null;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        j = j4;
                                    }
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE)) {
                                        j2 = j5;
                                    } else {
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        if (ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(next, "adData") == null && ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(next, "adModuleInfo") == null) {
                                            String str3 = (String) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(next, "adInfoList");
                                            String string = str3 != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString() : null;
                                            if (string == null || string.length() == 0 || string.equals("[]") || string.equals("{}") || string.equals("null")) {
                                                Object obj17 = ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(next, "aweme");
                                                Object[] objArr3 = new Object[0];
                                                if (obj17 != null) {
                                                    try {
                                                        int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                        ᛷᛲᛴᛵ r15 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj17);
                                                        j2 = j5;
                                                        try {
                                                            ((ᛷᛵᲁᛶ) r15.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                            ᛱᛱᛷᛲ r16 = r15.ᛳᲈᲁᛲ();
                                                            r16.ᛸᛲᛵᲁ();
                                                            r16.ᲈᛵᲇᛶ = "getAd";
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                                            ᛴᛳᲁᛳ r17 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r16.ᛶᛴᛵᲁ());
                                                            obj5 = r17 != null ? r17.ᛶᲈᛸ(Arrays.copyOf(objArr3, 0)) : null;
                                                            if (!(obj5 instanceof Boolean)) {
                                                                obj5 = null;
                                                            }
                                                            bool2 = (Boolean) obj5;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                                                            bool2 = null;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        j2 = j5;
                                                    }
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool2, Boolean.TRUE)) {
                                                        objArr = new Object[0];
                                                        if (obj17 != null) {
                                                            try {
                                                                int i5 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                                ᛷᛲᛴᛵ r18 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj17);
                                                                ((ᛷᛵᲁᛶ) r18.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                                ᛱᛱᛷᛲ r19 = r18.ᛳᲈᲁᛲ();
                                                                r19.ᛸᛲᛵᲁ();
                                                                r19.ᲈᛵᲇᛶ = "isAd";
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                                                r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r19.ᛶᛴᛵᲁ());
                                                                if (r0 != null) {
                                                                    obj3 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                                                } else {
                                                                    obj3 = null;
                                                                }
                                                            } catch (Exception e5) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e5);
                                                                bool3 = null;
                                                            }
                                                        } else {
                                                            obj3 = null;
                                                        }
                                                        if (!(obj3 instanceof Boolean)) {
                                                            obj3 = null;
                                                        }
                                                        bool3 = (Boolean) obj3;
                                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE) || ((obj4 = ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(next, "dynamicPatch")) != null && (ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(obj4, "searchAdDynamicPatchData") != null || ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(obj4, "_awemeRawAd") != null || ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(obj4, "searchAdEggData") != null || ((str = (String) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(obj4, "rawData")) != null && ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, "\"raw_ad_data\"", false))))) {
                                                        }
                                                    }
                                                } else {
                                                    j2 = j5;
                                                }
                                                if (!(obj5 instanceof Boolean)) {
                                                    obj5 = null;
                                                }
                                                bool2 = (Boolean) obj5;
                                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool2, Boolean.TRUE)) {
                                                    objArr = new Object[0];
                                                    if (obj17 != null) {
                                                        int i6 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                                        ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj17);
                                                        ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                                                        ᛱᛱᛷᛲ r111 = r110.ᛳᲈᲁᛲ();
                                                        r111.ᛸᛲᛵᲁ();
                                                        r111.ᲈᛵᲇᛶ = "isAd";
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                                                        r0 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r111.ᛶᛴᛵᲁ());
                                                        if (r0 != null) {
                                                            obj3 = r0.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                                                        } else {
                                                            obj3 = null;
                                                        }
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                    if (!(obj3 instanceof Boolean)) {
                                                        obj3 = null;
                                                    }
                                                    bool3 = (Boolean) obj3;
                                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool3, Boolean.TRUE)) {
                                                    }
                                                }
                                            } else {
                                                j2 = j5;
                                            }
                                        } else {
                                            j2 = j5;
                                        }
                                    }
                                    j3 = j6;
                                    j4 = j;
                                    j5 = j2;
                                } else {
                                    j = j4;
                                    j2 = j5;
                                }
                                arrayList3.add(next);
                                j3 = j6;
                                j4 = j;
                                j5 = j2;
                            } else {
                                long j7 = j4;
                                long j8 = j5;
                                if (arrayList3.size() != list.size()) {
                                    for (Object obj18 : ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(arrayList3)) {
                                        ᛴᲁᲀᛱ r20 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                                        Integer numValueOf = Integer.valueOf(arrayList3.size());
                                        r20.getClass();
                                        ᛴᲁᲀᛱ.ᛲᲀᛳᛶ(obj18, "actualItemCount", numValueOf);
                                    }
                                    String str4 = "Filter search ads: " + (list.size() - arrayList3.size());
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                                    Throwable th5 = new Throwable();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j8);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j7);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th5);
                                    r9.ᲇᛲᛲᛳ = new ArrayList(arrayList3);
                                }
                            }
                        }
                    }
                }
                return r14;
            case 15:
                ᲀᛲᲁᛸ r21 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛶᛵᛵᛷ()) {
                    Object obj19 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(2, r21.ᲈᛵᲇᛶ);
                    Object[] objArr4 = new Object[0];
                    if (obj19 != null) {
                        try {
                            int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                            ᛷᛲᛴᛵ r22 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj19);
                            ((ᛷᛵᲁᛶ) r22.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                            ᛱᛱᛷᛲ r23 = r22.ᛳᲈᲁᛲ();
                            r23.ᛸᛲᛵᲁ();
                            r23.ᲈᛵᲇᛶ = "onFailed";
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                            ᛴᛳᲁᛳ r24 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r23.ᛶᛴᛵᲁ());
                            if (r24 != null) {
                                r24.ᛶᲈᛸ(Arrays.copyOf(objArr4, 0));
                            }
                        } catch (Exception e6) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e6);
                        }
                    }
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940735821516800L);
                    Throwable th6 = new Throwable();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("Block mini app splash ad", th6);
                    ᛴᲁᲀᛱ.ᛳᲈᲁᛲ(r21);
                    break;
                }
                return r14;
            case 16:
                ᲀᛲᲁᛸ r25 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛶᛵᛵᛷ()) {
                    StringBuilder sb = new StringBuilder("Block interstitial ad show: ");
                    Object obj20 = r25.ᛶᛴᛵᲁ;
                    sb.append(obj20 != null ? obj20.getClass().getName() : null);
                    String string2 = sb.toString();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940735821516800L);
                    Throwable th7 = new Throwable();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(string2, th7);
                    ᛴᲁᲀᛱ.ᛳᲈᲁᛲ(r25);
                }
                return r14;
            case 17:
                ᲀᛲᲁᛸ r26 = (ᲀᛲᲁᛸ) obj;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛶᛵᛵᛷ()) {
                    ᛱᛲᲈᛷ r27 = ᛱᛲᲈᛷ.ᛲᛲᛸᲈ;
                    Object obj21 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r26.ᲈᛵᲇᛶ);
                    r27.getClass();
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛱᛲᲈᛷ.ᲀᲈᛳᲁ(obj21, 0, Collections.newSetFromMap(new IdentityHashMap())), "show")) {
                        StringBuilder sb2 = new StringBuilder("Block mini game banner ad show: ");
                        Object obj22 = r26.ᛶᛴᛵᲁ;
                        sb2.append(obj22 != null ? obj22.getClass().getName() : null);
                        String string3 = sb2.toString();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940735821516800L);
                        Throwable th8 = new Throwable();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(string3, th8);
                        ᛴᲁᲀᛱ.ᛳᲈᲁᛲ(r26);
                    }
                }
                return r14;
            case 18:
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᛵᲈᛵᛷ((byte) 15));
                return r14;
            case 19:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛵᲈᛵᛷ((byte) 14));
                return r14;
            case 20:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᛵᲈᛵᛷ((byte) 13));
                return r14;
            case 21:
                throw new ᛶᛳᛵᛵ();
            case 22:
                return obj;
            case 23:
                List list2 = (List) obj;
                Object obj23 = list2.get(0);
                ᲀᛸᲁᛱ r28 = (ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ;
                Boolean bool4 = Boolean.FALSE;
                ᛳᛸᛶᛶ r29 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj23, bool4) || obj23 == null) ? null : (ᛳᛸᛶᛶ) r28.ᲁᲈᲁᛶ(obj23);
                Object obj24 = list2.get(1);
                ᛳᛸᛶᛶ r30 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj24, bool4) || obj24 == null) ? null : (ᛳᛸᛶᛶ) r28.ᲁᲈᲁᛶ(obj24);
                Object obj25 = list2.get(2);
                ᛳᛸᛶᛶ r31 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj25, bool4) || obj25 == null) ? null : (ᛳᛸᛶᛶ) r28.ᲁᲈᲁᛶ(obj25);
                Object obj26 = list2.get(3);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj26, bool4) && obj26 != null) {
                    r12 = (ᛳᛸᛶᛶ) r28.ᲁᲈᲁᛶ(obj26);
                }
                return new ᲈᲇᛱᛷ(r29, r30, r31, r12);
            case 24:
                List list3 = (List) obj;
                Object obj27 = list3.get(1);
                List list4 = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj27, Boolean.FALSE) || obj27 == null) ? null : (List) ((ᲀᛸᲁᛱ) ᛵᛴᲈᛴ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ).ᲁᲈᲁᛶ(obj27);
                Object obj28 = list3.get(0);
                return new ᲇᛶᛷᛵ(list4, obj28 != null ? (String) obj28 : null);
            case 25:
                return new ᛳᛲᛶᲈ(((Integer) obj).intValue());
            case 26:
                List list5 = (List) obj;
                return new ᲁᛳᛱ(((Number) list5.get(0)).floatValue(), ((Number) list5.get(1)).floatValue());
            case 27:
                List list6 = (List) obj;
                Object obj29 = list6.get(0);
                ᛲᛴᲈᛶ[] r32 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
                ᲀᛸᲁᛱ r33 = ᛵᛴᲈᛴ.ᛸᛴᲈᛳ.ᛲᛲᛸᲈ;
                Boolean bool5 = Boolean.FALSE;
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj29, bool5);
                long j9 = (obj29 != null ? (ᛲᛲᛳᛸ) r33.ᲁᲈᲁᛶ(obj29) : null).ᛶᛴᛵᲁ;
                Object obj30 = list6.get(1);
                ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj30, bool5);
                return new ᲀᛴᛱᲈ(j9, (obj30 != null ? (ᛲᛲᛳᛸ) r33.ᲁᲈᲁᛶ(obj30) : null).ᛶᛴᛵᲁ);
            case 28:
                return new ᛷᛲᲀᛸ(((Integer) obj).intValue());
            default:
                return new ᛱᲇᲇᲁ(((Float) obj).floatValue());
        }
    }

    public /* synthetic */ ᛵᲈᛵᛷ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
