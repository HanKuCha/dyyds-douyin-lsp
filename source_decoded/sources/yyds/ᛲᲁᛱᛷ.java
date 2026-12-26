package yyds;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲁᛱᛷ {
    public static final ConcurrentHashMap ᛶᛴᛵᲁ = new ConcurrentHashMap();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void ᛶᛴᛵᲁ(Class cls) {
        Class clsLoadClass;
        ᛵᛸᛳᛸ r6;
        int i;
        int i2;
        char c;
        int i3;
        String str;
        if (ᛶᛴᛵᲁ.get(cls) != null) {
            throw new ClassCastException();
        }
        HashMap map = new HashMap();
        Class superclass = cls;
        while (true) {
            int i4 = 1;
            char c2 = 2;
            if (superclass == Object.class) {
                break;
            }
            Field[] declaredFields = superclass.getDeclaredFields();
            int length = declaredFields.length;
            int i5 = 0;
            while (i5 < length) {
                Field field = declaredFields[i5];
                String name = field.getName();
                if (map.containsKey(name)) {
                    i3 = i4;
                    c = c2;
                } else {
                    ᲈᲇᛳᛴ r12 = new ᲈᲇᛳᛴ();
                    r12.ᲇᛸᛵᛶ = field.getName();
                    int modifiers = field.getModifiers();
                    if ((modifiers & 136) > 0) {
                        i3 = i4;
                        c = c2;
                    } else {
                        if ((modifiers & 1) > 0) {
                            r12.ᛶᛴᛵᲁ = field;
                        }
                        String name2 = field.getName();
                        int length2 = name2.length();
                        char[] cArr = new char[length2 + 3];
                        cArr[0] = 's';
                        cArr[i4] = 'e';
                        cArr[c2] = 't';
                        c = c2;
                        char cCharAt = name2.charAt(0);
                        i3 = i4;
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            cCharAt = (char) (cCharAt - ' ');
                        }
                        cArr[3] = cCharAt;
                        for (int i6 = i3; i6 < length2; i6++) {
                            cArr[i6 + 3] = name2.charAt(i6);
                        }
                        try {
                            r12.ᲈᛵᲇᛶ = superclass.getDeclaredMethod(new String(cArr), field.getType());
                        } catch (Exception unused) {
                        }
                        boolean zEquals = field.getType().equals(Boolean.TYPE);
                        if (zEquals) {
                            String name3 = field.getName();
                            int length3 = name3.length();
                            char[] cArr2 = new char[length3 + 2];
                            cArr2[0] = 'i';
                            cArr2[i3] = 's';
                            char cCharAt2 = name3.charAt(0);
                            if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                                cCharAt2 = (char) (cCharAt2 - ' ');
                            }
                            cArr2[c] = cCharAt2;
                            for (int i7 = i3; i7 < length3; i7++) {
                                cArr2[i7 + 2] = name3.charAt(i7);
                            }
                            str = new String(cArr2);
                        } else {
                            str = ᛱᛶᲀᲁ.ᛵᛷᛶ(field.getName());
                        }
                        try {
                            r12.ᲇᛲᛲᛳ = superclass.getDeclaredMethod(str, null);
                        } catch (Exception unused2) {
                        }
                        if (r12.ᲇᛲᛲᛳ == null && zEquals) {
                            try {
                                r12.ᲇᛲᛲᛳ = superclass.getDeclaredMethod(ᛱᛶᲀᲁ.ᛵᛷᛶ(field.getName()), null);
                            } catch (Exception unused3) {
                            }
                        }
                        if (r12.ᛶᛴᛵᲁ != null || r12.ᲇᛲᛲᛳ != null || r12.ᲈᛵᲇᛶ != null) {
                            Method method = r12.ᲇᛲᛲᛳ;
                            if (method != null) {
                                ᛱᛱᲈᛴ r4 = (ᛱᛱᲈᛴ) method.getAnnotation(ᛱᛱᲈᛴ.class);
                                if (((r4 == null || !r4.value()) ? i3 : 0) == 0) {
                                    r12.ᲇᛲᛲᛳ = null;
                                }
                            }
                            Method method2 = r12.ᲈᛵᲇᛶ;
                            if (method2 != null) {
                                ᛱᛱᲈᛴ r5 = (ᛱᛱᲈᛴ) method2.getAnnotation(ᛱᛱᲈᛴ.class);
                                if (((r5 == null || !r5.value()) ? i3 : 0) == 0) {
                                    r12.ᲈᛵᲇᛶ = null;
                                }
                            }
                            if (r12.ᲇᛲᛲᛳ != null || r12.ᲈᛵᲇᛶ != null || r12.ᛶᛴᛵᲁ != null) {
                                r12.ᛸᛲᛵᲁ = field.getType();
                                field.getGenericType();
                            }
                        }
                    }
                    if (r12.ᛶᛴᛵᲁ != null || r12.ᲇᛲᛲᛳ != null || r12.ᲈᛵᲇᛶ != null) {
                        map.put(name, r12);
                    }
                }
                i5++;
                c2 = c;
                i4 = i3;
            }
            superclass = superclass.getSuperclass();
        }
        int i8 = 1;
        ᲈᲇᛳᛴ[] r1 = (ᲈᲇᛳᛴ[]) map.values().toArray(new ᲈᲇᛳᛴ[map.size()]);
        String name4 = cls.getName();
        String str2 = name4.startsWith("java.util.") ? ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("net.minidev.asm.", name4, "AccAccess") : name4.concat("AccAccess");
        ᛱᛲᲇᲈ r7 = new ᛱᛲᲇᲈ(cls.getClassLoader());
        try {
            clsLoadClass = r7.loadClass(str2);
        } catch (ClassNotFoundException unused4) {
            clsLoadClass = null;
        }
        LinkedList linkedList = new LinkedList();
        for (Class superclass2 = cls; superclass2 != null && !superclass2.equals(Object.class); superclass2 = superclass2.getSuperclass()) {
            linkedList.addLast(superclass2);
            for (Class<?> cls2 : superclass2.getInterfaces()) {
                linkedList.addLast(cls2);
            }
        }
        linkedList.addLast(Object.class);
        if (clsLoadClass == null) {
            ᛴᛳᛲᲇ r8 = new ᛴᛳᛲᲇ(cls, r1, r7);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                Iterable<Class> iterable = (Iterable) ᛷᲇᲇᛶ.ᛶᛴᛵᲁ.get((Class) it.next());
                if (iterable != null) {
                    for (Class cls3 : iterable) {
                        if (cls3 != null) {
                            Method[] methods = cls3.getMethods();
                            int length4 = methods.length;
                            int i9 = 0;
                            while (i9 < length4) {
                                Method method3 = methods[i9];
                                if ((method3.getModifiers() & 8) != 0) {
                                    Class<?>[] parameterTypes = method3.getParameterTypes();
                                    if (parameterTypes.length == i8 && parameterTypes[0].equals(Object.class)) {
                                        Class<?> returnType = method3.getReturnType();
                                        if (!returnType.equals(Void.TYPE)) {
                                            r8.ᛲᛲᛸᲈ.put(returnType, method3);
                                        }
                                    }
                                }
                                i9++;
                                i8 = 1;
                            }
                        }
                        i8 = 1;
                    }
                }
                i8 = 1;
            }
            ᛴᛵᛸᛷ r9 = new ᛴᛵᛸᛷ();
            ᲈᲇᛳᛴ[] r0 = r8.ᛶᛴᛵᲁ;
            boolean z = r0.length > 10;
            String str3 = r8.ᛴᛱᛲᛵ;
            String str4 = ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Lnet/minidev/asm/BeansAccess<L", str3, ";>;");
            String str5 = ᛴᛳᛲᲇ.ᲁᲈᲁᛶ;
            r9.ᲇᛲᛲᛳ(50, 33, r8.ᲇᛸᛵᛶ, str4, str5, null);
            ᛵᛸᛳᛸ r10 = r9.ᛸᛲᛵᲁ(1, "<init>", "()V", null, null);
            r10.ᲈᛴᛱᲇ(25, 0);
            r10.ᲁᛵᲀᛵ(183, str5, "<init>", "()V", false);
            r10.ᲀᛵᛵᲁ(177);
            r10.ᛸᛳᛶᲁ(1, 1);
            ᛵᛸᛳᛸ r11 = r9.ᛸᛲᛵᲁ(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
            if (r0.length != 0) {
                if (r0.length > 14) {
                    r11.ᲈᛴᛱᲇ(21, 2);
                    ᲇᲈᲁᛱ[] r13 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                    ᲇᲈᲁᛱ r14 = new ᲇᲈᲁᛱ();
                    r11.ᛵᲇᛴᲇ(0, r13.length - 1, r14, r13);
                    int length5 = r0.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length5) {
                        ᲈᲇᛳᛴ r15 = r0[i10];
                        int i12 = i11 + 1;
                        r11.ᲁᛱᲇᛳ(r13[i11]);
                        if (r15.ᛶᛴᛵᲁ == null && r15.ᲈᛵᲇᛶ == null) {
                            r11.ᲀᛵᛵᲁ(177);
                        } else {
                            r8.ᲈᛵᲇᛶ(r11, r15);
                        }
                        i10++;
                        i11 = i12;
                    }
                    r11.ᲁᛱᲇᛳ(r14);
                } else {
                    ᲇᲈᲁᛱ[] r16 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                    int i13 = 0;
                    for (ᲈᲇᛳᛴ r17 : r0) {
                        ᛴᛳᛲᲇ.ᛶᛴᛵᲁ(r11, i13, r16[i13]);
                        r8.ᲈᛵᲇᛶ(r11, r17);
                        r11.ᲁᛱᲇᛳ(r16[i13]);
                        r11.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                        i13++;
                    }
                }
            }
            r8.ᲇᛲᛲᛳ(r11);
            r11.ᛸᛳᛶᲁ(0, 0);
            ᛵᛸᛳᛸ r20 = r9.ᛸᛲᛵᲁ(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
            int i14 = 176;
            if (r0.length == 0) {
                r20.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                r6 = r20;
            } else {
                r6 = r20;
                if (r0.length > 14) {
                    r6.ᲈᛴᛱᲇ(21, 2);
                    ᲇᲈᲁᛱ[] r18 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                    ᲇᲈᲁᛱ r19 = new ᲇᲈᲁᛱ();
                    r6.ᛵᲇᛴᲇ(0, r18.length - 1, r19, r18);
                    int length6 = r0.length;
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < length6) {
                        ᲈᲇᛳᛴ r3 = r0[i15];
                        int i17 = i16 + 1;
                        r6.ᲁᛱᲇᛳ(r18[i16]);
                        r6.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                        Field field2 = r3.ᛶᛴᛵᲁ;
                        Method method4 = r3.ᲇᛲᛲᛳ;
                        if (field2 == null) {
                            if (method4 != null) {
                                i2 = 25;
                                i = 1;
                            } else {
                                r6.ᲀᛵᛵᲁ(1);
                                r6.ᲀᛵᛵᲁ(i14);
                            }
                            i15++;
                            i16 = i17;
                            i14 = 176;
                        } else {
                            i = 1;
                            i2 = 25;
                        }
                        r6.ᲈᛴᛱᲇ(i2, i);
                        r6.ᛸᛴᲈᛳ(192, str3);
                        ᛷᲀᛲ r110 = ᛷᲀᛲ.ᛲᛲᛸᲈ(r3.ᛸᛲᛵᲁ);
                        if ((r3.ᲈᛵᲇᛶ == null && method4 == null) || method4 == null) {
                            r6.ᲇᛸᛵᛶ(180, str3, r3.ᲇᛸᛵᛶ, r110.ᛸᛲᛵᲁ());
                        } else {
                            r6.ᲁᛵᲀᛵ(182, r8.ᛴᛱᛲᛵ, method4.getName(), ᛷᲀᛲ.ᛴᛱᛲᛵ(method4), false);
                        }
                        ᛱᛶᲀᲁ.ᲇᛸᛵᛶ(r6, r110);
                        r6.ᲀᛵᛵᲁ(176);
                        i15++;
                        i16 = i17;
                        i14 = 176;
                    }
                    r6.ᲁᛱᲇᛳ(r19);
                    r6.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                } else {
                    ᲇᲈᲁᛱ[] r21 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                    int i18 = 0;
                    for (ᲈᲇᛳᛴ r111 : r0) {
                        ᛴᛳᛲᲇ.ᛶᛴᛵᲁ(r6, i18, r21[i18]);
                        r6.ᲈᛴᛱᲇ(25, 1);
                        r6.ᛸᛴᲈᛳ(192, str3);
                        Class cls4 = r111.ᛸᛲᛵᲁ;
                        Method method5 = r111.ᲇᛲᛲᛳ;
                        String str6 = r111.ᲇᛸᛵᛶ;
                        ᛷᲀᛲ r112 = ᛷᲀᛲ.ᛲᛲᛸᲈ(cls4);
                        if ((r111.ᲈᛵᲇᛶ == null && method5 == null) || method5 == null) {
                            r6.ᲇᛸᛵᛶ(180, str3, str6, r112.ᛸᛲᛵᲁ());
                        } else {
                            r6.ᲁᛵᲀᛵ(182, r8.ᛴᛱᛲᛵ, method5.getName(), ᛷᲀᛲ.ᛴᛱᛲᛵ(method5), false);
                        }
                        ᛱᛶᲀᲁ.ᲇᛸᛵᛶ(r6, r112);
                        r6.ᲀᛵᛵᲁ(176);
                        r6.ᲁᛱᲇᛳ(r21[i18]);
                        r6.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                        i18++;
                    }
                }
            }
            r8.ᲇᛲᛲᛳ(r6);
            r6.ᛸᛳᛶᲁ(0, 0);
            int i19 = 153;
            if (!z) {
                ᛵᛸᛳᛸ r22 = r9.ᛸᛲᛵᲁ(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
                ᲇᲈᲁᛱ[] r113 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                int length7 = r0.length;
                int i20 = 0;
                int i21 = 0;
                while (i20 < length7) {
                    ᲈᲇᛳᛴ r114 = r0[i20];
                    r22.ᲈᛴᛱᲇ(25, 2);
                    r22.ᛲᛴᲁᛷ(r114.ᲇᛸᛵᛶ);
                    ᛵᛸᛳᛸ r23 = r22;
                    r23.ᲁᛵᲀᛵ(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                    r23.ᛶᛲᲁᲀ(153, r113[i21]);
                    r8.ᲈᛵᲇᛶ(r23, r114);
                    r23.ᲁᛱᲇᛳ(r113[i21]);
                    r23.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                    i21++;
                    i20++;
                    r22 = r23;
                }
                ᛵᛸᛳᛸ r24 = r22;
                r8.ᛸᛲᛵᲁ(r24);
                r24.ᛸᛳᛶᲁ(0, 0);
            }
            if (!z) {
                ᛵᛸᛳᛸ r2 = r9.ᛸᛲᛵᲁ(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
                ᲇᲈᲁᛱ[] r25 = ᛱᛶᲀᲁ.ᛶᛱᛳᛸ(r0.length);
                int length8 = r0.length;
                int i22 = 0;
                int i23 = 0;
                while (i22 < length8) {
                    ᲈᲇᛳᛴ r115 = r0[i22];
                    r2.ᲈᛴᛱᲇ(25, 2);
                    String str7 = r115.ᲇᛸᛵᛶ;
                    Method method6 = r115.ᲇᛲᛲᛳ;
                    r2.ᛲᛴᲁᛷ(str7);
                    r2.ᲁᛵᲀᛵ(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                    r2.ᛶᛲᲁᲀ(i19, r25[i23]);
                    r2.ᲈᛴᛱᲇ(25, 1);
                    r2.ᛸᛴᲈᛳ(192, str3);
                    ᛷᲀᛲ r116 = ᛷᲀᛲ.ᛲᛲᛸᲈ(r115.ᛸᛲᛵᲁ);
                    if ((r115.ᲈᛵᲇᛶ == null && method6 == null) || method6 == null) {
                        r2.ᲇᛸᛵᛶ(180, str3, r115.ᲇᛸᛵᛶ, r116.ᛸᛲᛵᲁ());
                    } else {
                        r2.ᲁᛵᲀᛵ(182, r8.ᛴᛱᛲᛵ, method6.getName(), ᛷᲀᛲ.ᛴᛱᛲᛵ(method6), false);
                    }
                    ᛱᛶᲀᲁ.ᲇᛸᛵᛶ(r2, r116);
                    r2.ᲀᛵᛵᲁ(176);
                    r2.ᲁᛱᲇᛳ(r25[i23]);
                    r2.ᛴᛱᛲᛵ(3, 0, 0, null, null);
                    i23++;
                    i22++;
                    i19 = 153;
                }
                r8.ᛸᛲᛵᲁ(r2);
                r2.ᛸᛳᛶᲁ(0, 0);
            }
            ᛵᛸᛳᛸ r26 = r9.ᛸᛲᛵᲁ(1, "newInstance", "()Ljava/lang/Object;", null, null);
            r26.ᛸᛴᲈᛳ(187, str3);
            r26.ᲀᛵᛵᲁ(89);
            r26.ᲁᛵᲀᛵ(183, r8.ᛴᛱᛲᛵ, "<init>", "()V", false);
            r26.ᲀᛵᛵᲁ(176);
            r26.ᛸᛳᛶᲁ(2, 1);
            clsLoadClass = r8.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r8.ᛸᛲᛵᲁ, r9.ᲈᛵᲇᛶ());
        }
        try {
            if (clsLoadClass.newInstance() != null) {
                throw new ClassCastException();
            }
            throw null;
        } catch (Exception e) {
            throw new RuntimeException("Error constructing accessor class: ".concat(str2), e);
        }
    }
}
