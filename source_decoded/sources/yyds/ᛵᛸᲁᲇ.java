package yyds;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛸᲁᲇ {
    public static final ᲁᛷᛱᲀ ᛶᛴᛵᲁ = new ᲁᛷᛱᲀ((byte) 8);

    public static ᲈᛶᛴᲁ ᛲᛲᛸᲈ(ᲈᛶᛴᲁ r10, ᲇᲁᛸᛶ r11, ᛷᛵᲁᛶ r12) {
        byte b = 1;
        byte b2 = 7;
        byte b3 = 4;
        byte b4 = 6;
        byte b5 = 8;
        byte b6 = 9;
        byte b7 = 10;
        ᲈᛶᛴᲁ r13 = ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(r10, r12, "parameters", r11.ᲁᲈᲁᛶ, new ᛶᲇᛸᛸ(r12, b)), r12, "parametersNot", r11.ᛸᛳᛱᛷ, new ᛶᲇᛸᛸ(r12, b2)), r12, "parametersCondition", null, new ᲈᛲᲀᲇ(b3)), r12, "parameterCount", r11.ᲁᲈᛳᛸ, new ᲈᛲᲀᲇ(b4)), r12, "parameterCountCondition", null, new ᲈᛲᲀᲇ(b2)), r12, "typeParameters", r11.ᲀᛵᛵᲁ, new ᲈᛲᲀᲇ(b5)), r12, "typeParametersNot", r11.ᛷᲈᛸᲀ, new ᲈᛲᲀᲇ(b6)), r12, "exceptionTypes", r11.ᛶᛲᲁᲀ, new ᛶᲇᛸᛸ(r12, (byte) 13)), r12, "exceptionTypesNot", r11.ᲁᛱᲇᛳ, new ᛶᲇᛸᛸ(r12, (byte) 14)), r12, "genericExceptionTypes", r11.ᛲᛴᲁᛷ, new ᲈᛲᲀᲇ(b7)), r12, "genericExceptionTypesNot", r11.ᲇᲈᛱᛵ, new ᛴᛶᲈᛱ((byte) 28)), r12, "genericParameters", r11.ᛵᛷᛶ, new ᛴᛶᲈᛱ((byte) 29)), r12, "genericParametersNot", r11.ᛸᛳᛶᲁ, new ᲈᛲᲀᲇ((byte) 0)), r12, "isVarArgs", null, new ᲈᛲᲀᲇ(b));
        byte b8 = 2;
        return ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(r13, r12, "isVarArgsNot", null, new ᲈᛲᲀᲇ(b8)), r12, "parameterAnnotations", r11.ᲁᛵᲀᛵ, new ᛶᲇᛸᛸ(r12, b8)), r12, "parameterAnnotationsNot", r11.ᲈᛶᛱᛳ, new ᛶᲇᛸᛸ(r12, (byte) 3)), r12, "annotatedReturnType", r11.ᛵᲇᛴᲇ, new ᛶᲇᛸᛸ(r12, b3)), r12, "annotatedReturnTypeNot", r11.ᛸᛴᲈᛳ, new ᛶᲇᛸᛸ(r12, (byte) 5)), r12, "annotatedReceiverType", r11.ᲈᛴᛱᲇ, new ᛶᲇᛸᛸ(r12, b4)), r12, "annotatedReceiverTypeNot", r11.ᛶᛱᛳᛸ, new ᛶᲇᛸᛸ(r12, b5)), r12, "annotatedParameterTypes", r11.ᲇᲈᛷᲈ, new ᛶᲇᛸᛸ(r12, b6)), r12, "annotatedParameterTypesNot", r11.ᛳᲈᲁᛲ, new ᛶᲇᛸᛸ(r12, b7)), r12, "annotatedExceptionTypes", r11.ᛲᲀᛳᛶ, new ᛶᲇᛸᛸ(r12, (byte) 11)), r12, "annotatedExceptionTypesNot", r11.ᲁᛵᛵᛶ, new ᛶᲇᛸᛸ(r12, (byte) 12));
    }

    public static final boolean ᛲᛴᲁᛷ(ᛷᛵᲁᛶ r0, Set set, Executable executable) {
        return !ᲇᛸᛵᛶ(set, ᛸᛲᛵᲁ(executable.getAnnotatedExceptionTypes()), r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [yyds.ᛴᲇᛴᛶ] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static List ᛴᛱᛲᛵ(ᛵᛵᛸᲁ r6, ᛷᛵᲁᛶ r7) {
        ?? arrayList;
        ᛶᲁᛵᛷ r8;
        r7.getClass();
        try {
            Constructor<?>[] declaredConstructors = r7.ᛶᛴᛵᲁ.getDeclaredConstructors();
            arrayList = new ArrayList();
            for (Constructor<?> constructor : declaredConstructors) {
                if (constructor != null) {
                    arrayList.add(constructor);
                }
            }
        } catch (Throwable th) {
            arrayList = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(arrayList);
        if (th2 != null) {
            ᛷᲀᛲᛶ r3 = ᛲᛴᛶᛷ.ᛶᛴᛵᲁ;
            ᛲᛴᛶᛷ.ᛶᛴᛵᲁ("Failed to get declared constructors in " + ᛶᛴᛵᲁ + " because got an exception.", th2);
        }
        boolean z = arrayList instanceof ᛴᲇᛴᛶ;
        ?? r2 = arrayList;
        if (z) {
            r2 = 0;
        }
        Object obj = (List) r2;
        if (obj == null) {
            obj = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        ᲈᛶᛴᲁ r9 = ᛲᛲᛸᲈ(ᛶᛴᛵᲁ(new ᛵᛴᛲᛷ(obj, (byte) 1), r6, r7), r6, r7);
        ᛱᛲᛸᲁ r4 = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Constructor.class);
        if (r4.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Method.class))) {
            r8 = new ᛶᲁᛵᛷ(r9, new ᲀᛷᛳᛵ(r7, (byte) 0));
        } else if (r4.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Constructor.class))) {
            r8 = new ᛶᲁᛵᛷ(r9, new ᲀᛷᛳᛵ(r7, (byte) 1));
        } else {
            if (!r4.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Field.class))) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r9, "Unsupported member type: ");
                return null;
            }
            r8 = new ᛶᲁᛵᛷ(r9, new ᲀᛷᛳᛵ(r7, (byte) 2));
        }
        return ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(r8);
    }

    public static Annotation[] ᛵᛷᛶ(Member member) {
        if (member instanceof AnnotatedElement) {
            return ((AnnotatedElement) member).getDeclaredAnnotations();
        }
        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(member, "Unsupported member type: ");
        return null;
    }

    public static final boolean ᛶᛲᲁᲀ(ᛷᛵᲁᛶ r0, Set set, Executable executable) {
        return !ᲇᛸᛵᛶ(set, ᛸᛲᛵᲁ(executable.getAnnotatedParameterTypes()), r0);
    }

    public static ᲈᛶᛴᲁ ᛶᛴᛵᲁ(ᛵᛴᛲᛷ r5, ᲇᲈᲈᛸ r6, ᛷᛵᲁᛶ r7) {
        byte b = 15;
        byte b2 = 16;
        return ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(ᲇᲈᛱᛵ(r5, r7, "name", r6.ᲈᛵᲇᛶ, new ᲈᛲᲀᲇ((byte) 11)), r7, "nameCondition", r6.ᲇᛲᛲᛳ, new ᲈᛲᲀᲇ((byte) 13)), r7, "modifiers", r6.ᛸᛲᛵᲁ, new ᲈᛲᲀᲇ((byte) 14)), r7, "modifiersNot", r6.ᲇᛸᛵᛶ, new ᲈᛲᲀᲇ(b)), r7, "modifiersCondition", null, new ᲈᛲᲀᲇ(b2)), r7, "isSynthetic", null, new ᲈᛲᲀᲇ((byte) 17)), r7, "isSyntheticNot", null, new ᲈᛲᲀᲇ((byte) 18)), r7, "annotations", r6.ᛴᛱᛲᛵ, new ᛶᲇᛸᛸ(r7, b)), r7, "annotationsNot", r6.ᛲᛲᛸᲈ, new ᛶᲇᛸᛸ(r7, b2)), r7, "genericString", null, new ᲈᛲᲀᲇ((byte) 19));
    }

    public static final boolean ᛷᲈᛸᲀ(ᛷᛵᲁᛶ r4, Set set, Executable executable) {
        Annotation[] annotations = executable.getAnnotatedReceiverType().getAnnotations();
        ArrayList arrayList = new ArrayList(annotations.length);
        for (Annotation annotation : annotations) {
            arrayList.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
        }
        return !ᲇᛸᛵᛶ(set, arrayList, r4);
    }

    public static List ᛸᛲᛵᲁ(AnnotatedElement[] annotatedElementArr) {
        int length = 0;
        for (AnnotatedElement annotatedElement : annotatedElementArr) {
            length += annotatedElement.getAnnotations().length;
        }
        if (length == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        ᛸᛴᛵᲈ r0 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        for (AnnotatedElement annotatedElement2 : annotatedElementArr) {
            for (Annotation annotation : annotatedElement2.getAnnotations()) {
                r0.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
            }
        }
        return ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r0);
    }

    public static final boolean ᛸᛳᛱᛷ(ᛷᛵᲁᛶ r4, Set set, Executable executable) {
        Annotation[] annotations = executable.getAnnotatedReturnType().getAnnotations();
        ArrayList arrayList = new ArrayList(annotations.length);
        for (Annotation annotation : annotations) {
            arrayList.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
        }
        return !ᲇᛸᛵᛶ(set, arrayList, r4);
    }

    public static List ᛸᛳᛶᲁ(ᲇᲈᲈᛸ r3, ᛷᛵᲁᛶ r4, Class cls, ᲀᛸᲁᛱ r6) throws NoSuchFieldException, NoSuchMethodException {
        List list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (cls != null) {
            Class<Object> cls2 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Object.class));
            if (!cls.equals(cls2 != null ? cls2 : Object.class)) {
                Collection collection = (Collection) r6.ᲁᲈᲁᛶ(cls);
                if (collection.isEmpty()) {
                    if (r4.ᲇᛲᛲᛳ) {
                        list = ᛸᛳᛶᲁ(r3, r4, cls.getSuperclass(), r6);
                    } else {
                        ᲁᛵᲀᛵ(r3, r4);
                    }
                    collection = list;
                }
                return (List) collection;
            }
        }
        ᲁᛵᲀᛵ(r3, r4);
        return list;
    }

    public static final boolean ᲀᛵᛵᲁ(ᛷᛵᲁᛶ r4, Set set, Executable executable) {
        Annotation[] annotations = executable.getAnnotatedReceiverType().getAnnotations();
        ArrayList arrayList = new ArrayList(annotations.length);
        for (Annotation annotation : annotations) {
            arrayList.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
        }
        return ᲇᛸᛵᛶ(set, arrayList, r4);
    }

    public static final boolean ᲁᛱᲇᛳ(ᛷᛵᲁᛶ r0, Set set, Executable executable) {
        return ᲇᛸᛵᛶ(set, ᛸᛲᛵᲁ(executable.getAnnotatedExceptionTypes()), r0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    public static void ᲁᛵᲀᛵ(ᲇᲈᲈᛸ r19, ᛷᛵᲁᛶ r20) throws NoSuchFieldException, NoSuchMethodException {
        String str;
        String str2;
        Object string;
        String str3;
        String str4;
        boolean z = r20.ᲇᛲᛲᛳ;
        Class cls = r20.ᛶᛴᛵᲁ;
        if (z) {
            str = "Check if the conditions are correct and valid, and try again. ";
            str2 = " (Also tried for superclass)";
        } else {
            str = "Members in superclass are not reflected in the current class, you can try adding superclass() in your condition and try again. ";
            str2 = "";
        }
        try {
            Map map = r19.ᲇᛲᛲᛳ();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str5 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    str4 = null;
                } else if (value instanceof ᛵᛲᛱᛴ) {
                    str4 = "(Runtime Condition)";
                } else if ((value instanceof Collection) && ((Collection) value).isEmpty()) {
                    str4 = null;
                } else {
                    str4 = ᛸᛷᛲᛳ.ᛶᛴᛵᲁ(value);
                }
                String str6 = str4 != null ? ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str4.toString(), " (Kotlin reflection is not available)", "") : null;
                ᲇᲀᛶᛲ r15 = str6 != null ? new ᲇᲀᛶᛲ(str5, str6) : null;
                if (r15 != null) {
                    arrayList.add(r15);
                }
            }
            if (arrayList.isEmpty()) {
                string = cls.toString();
            } else {
                Iterator it = arrayList.iterator();
                try {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    final int i = ᲈᛵᲇᛶ((String) ((ᲇᲀᛶᛲ) it.next()).ᛴᛱᛲᛵ);
                    while (it.hasNext()) {
                        int i2 = ᲈᛵᲇᛶ((String) ((ᲇᲀᛶᛲ) it.next()).ᛴᛱᛲᛵ);
                        if (i < i2) {
                            i = i2;
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i3 = ᲈᛵᲇᛶ((String) ((ᲇᲀᛶᛲ) it2.next()).ᛲᛲᛸᲈ);
                    while (it2.hasNext()) {
                        int i4 = ᲈᛵᲇᛶ((String) ((ᲇᲀᛶᛲ) it2.next()).ᛲᛲᛸᲈ);
                        if (i3 < i4) {
                            i3 = i4;
                        }
                    }
                    String str7 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(cls.toString(), " (Kotlin reflection is not available)", "");
                    int i5 = ᲈᛵᲇᛶ(str7) - ((i + i3) + 3);
                    if (i5 < 0) {
                        i5 = 0;
                    }
                    final int i6 = i3 + i5;
                    String str8 = "+-" + ᲇᛱᛴᛱ.ᛵᛱᛲᛴ(i, "-") + "-+-" + ᲇᛱᛴᛱ.ᛵᛱᛲᛴ(i6, "-") + "-+";
                    int i7 = i + i6 + 3;
                    string = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("+-" + ᲇᛱᛴᛱ.ᛵᛱᛲᛴ(i7, "-") + "-+", "| " + ᲇᛲᛲᛳ(i7, str7) + " |", str8, ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "\n", null, null, new ᲀᛸᲁᛱ() { // from class: yyds.ᛴᲈᲈᛳ
                        @Override // yyds.ᲀᛸᲁᛱ
                        public final Object ᲁᲈᲁᛶ(Object obj) {
                            ᲇᲀᛶᛲ r3 = (ᲇᲀᛶᛲ) obj;
                            String str9 = (String) r3.ᛴᛱᛲᛵ;
                            String str10 = (String) r3.ᛲᛲᛸᲈ;
                            return "| " + ᛵᛸᲁᲇ.ᲇᛲᛲᛳ(i, str9) + " | " + ᛵᛸᲁᲇ.ᲇᛲᛲᛳ(i6, str10) + " |";
                        }
                    }, 30), str8), "\n", null, null, null, 62);
                } catch (Throwable th) {
                    th = th;
                    string = new ᛴᲇᛴᛶ(th);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Object objConcat = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(cls.toString(), " (Kotlin reflection is not available)", "").concat("\nFailed to build condition table.");
        if (string instanceof ᛴᲇᛴᛶ) {
            string = objConcat;
        }
        String str9 = (String) string;
        boolean z2 = r19 instanceof ᛱᛱᛷᛲ;
        if (z2) {
            str3 = "No method found matching the condition for current class" + str2 + ".\n" + str9 + "\nSuggestion: " + str;
        } else if (r19 instanceof ᛵᛵᛸᲁ) {
            str3 = ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("No constructor found matching the condition for current class.\n", str9, "\nSuggestion: Constructors are not inherited from superclass, check if the conditions are correct and valid, and try again. ");
        } else {
            if (!(r19 instanceof ᲈᛳᛳᛲ)) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r19, "Unsupported condition type: ");
                return;
            }
            str3 = "No field found matching the condition for current class" + str2 + ".\n" + str9 + "\nSuggestion: " + str;
        }
        int i8 = r20.ᛸᛲᛵᲁ;
        if (i8 != 1) {
            if (i8 == 2) {
                ᛷᲀᛲᛶ r1 = ᛲᛴᛶᛷ.ᛶᛴᛵᲁ;
                ᛲᛴᛶᛷ.ᛶᛴᛵᲁ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString(), null);
                return;
            }
            return;
        }
        if (z2) {
            throw new NoSuchMethodException(str3.concat("\nIf you want to ignore this exception, adding optional() in your condition.\n\n====== Generated by KavaRef 1.0.3 ======\n"));
        }
        if (r19 instanceof ᛵᛵᛸᲁ) {
            throw new NoSuchMethodException(str3.concat("\nIf you want to ignore this exception, adding optional() in your condition.\n\n====== Generated by KavaRef 1.0.3 ======\n"));
        }
        if (r19 instanceof ᲈᛳᛳᛲ) {
            throw new NoSuchFieldException(str3.concat("\nIf you want to ignore this exception, adding optional() in your condition.\n\n====== Generated by KavaRef 1.0.3 ======\n"));
        }
        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r19, "Unsupported condition type: ");
    }

    public static final boolean ᲁᲈᛳᛸ(ᛷᛵᲁᛶ r0, Set set, Executable executable) {
        return ᲇᛸᛵᛶ(set, ᛸᛲᛵᲁ(executable.getAnnotatedParameterTypes()), r0);
    }

    public static final boolean ᲁᲈᲁᛶ(ᛷᛵᲁᛶ r4, Set set, Executable executable) {
        Annotation[] annotations = executable.getAnnotatedReturnType().getAnnotations();
        ArrayList arrayList = new ArrayList(annotations.length);
        for (Annotation annotation : annotations) {
            arrayList.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
        }
        return ᲇᛸᛵᛶ(set, arrayList, r4);
    }

    public static final String ᲇᛲᛲᛳ(int i, String str) {
        int i2 = i - ᲈᛵᲇᛶ(str);
        if (i2 <= 0) {
            return str;
        }
        return str + ᲇᛱᛴᛱ.ᛵᛱᛲᛴ(i2, " ");
    }

    public static boolean ᲇᛸᛵᛶ(Collection collection, List list, ᛷᛵᲁᛶ r8) {
        if (collection.size() == list.size()) {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                Class cls = (Class) list.get(i);
                Class cls2 = ᲈᛶᛱᛳ(obj, r8, null);
                Class<ᛸᛷᛲᛳ> cls3 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls2, cls3 != null ? cls3 : ᛸᛷᛲᛳ.class) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls, cls2)) {
                    i = i2;
                }
            }
            return true;
        }
        return false;
    }

    public static ᲈᛶᛴᲁ ᲇᲈᛱᛵ(ᲁᛳᛷᛲ r6, ᛷᛵᲁᛶ r7, String str, Object obj, ᛶᲀᲇᲁ r10) {
        return ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(r6, new ᲇᲁᛶᛷ(obj, r10, r7, str, (byte) 3));
    }

    public static final int ᲈᛵᲇᛶ(String str) {
        long j = 0;
        for (int i = 0; i < str.length(); i++) {
            j += ((long) str.charAt(i)) > 127 ? 2L : 1L;
        }
        return (int) j;
    }

    public static Class ᲈᛶᛱᛳ(Object obj, ᛷᛵᲁᛶ r4, String str) {
        Class cls;
        if (obj instanceof Class) {
            cls = (Class) obj;
        } else if (obj instanceof ᛱᛲᛸᲁ) {
            cls = ((ᛱᛲᛸᲁ) obj).ᛶᛴᛵᲁ();
        } else if (obj instanceof String) {
            int i = r4.ᛸᛲᛵᲁ;
            Class cls2 = r4.ᛶᛴᛵᲁ;
            if (i == 1) {
                cls = ᲈᛱᛳᛳ.ᲈᛵᲇᛶ((String) obj, cls2.getClassLoader(), 2);
            } else {
                cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ((String) obj, cls2.getClassLoader(), 2);
                if (cls == null) {
                    cls = ᛷᛵᛷᛳ.class;
                    Class cls3 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls));
                    if (cls3 != null) {
                        cls = cls3;
                    }
                }
            }
        } else {
            if (!(obj instanceof ᛸᛷᛲᛳ)) {
                throw new IllegalStateException(("Unsupported type: " + obj + ", supported types are Class, KClass, String and VagueType.").toString());
            }
            cls = obj.getClass();
        }
        Class<ᛸᛷᛲᛳ> cls4 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls, cls4 != null ? cls4 : ᛸᛷᛲᛳ.class) || str == null) {
            return cls;
        }
        throw new IllegalStateException(("VagueType is not supported for \"" + str + "\".").toString());
    }
}
