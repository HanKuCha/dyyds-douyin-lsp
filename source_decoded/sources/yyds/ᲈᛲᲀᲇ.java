package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛲᲀᲇ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᛲᲀᲇ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0328  */
    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String genericString;
        boolean z = false;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Set set = (Set) obj;
                List list = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getGenericParameterTypes());
                if (set.size() == list.size()) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it.next());
                        throw null;
                    }
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                if (((Executable) obj2).isVarArgs() == ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                if (((Executable) obj2).isVarArgs() != ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                try {
                    Boolean bool = (Boolean) ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(((Method) obj2).getReturnType());
                    bool.booleanValue();
                    obj3 = bool;
                    break;
                } catch (Throwable th) {
                    obj3 = new ᛴᲇᛴᛶ(th);
                }
                Boolean bool2 = Boolean.FALSE;
                boolean z2 = obj3 instanceof ᛴᲇᛴᛶ;
                Object obj8 = obj3;
                if (z2) {
                    obj8 = bool2;
                }
                return (Boolean) obj8;
            case 4:
                try {
                    Boolean bool3 = (Boolean) ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getParameterTypes()));
                    bool3.booleanValue();
                    obj4 = bool3;
                    break;
                } catch (Throwable th2) {
                    obj4 = new ᛴᲇᛴᛶ(th2);
                }
                Boolean bool4 = Boolean.FALSE;
                boolean z3 = obj4 instanceof ᛴᲇᛴᛶ;
                Object obj9 = obj4;
                if (z3) {
                    obj9 = bool4;
                }
                return (Boolean) obj9;
            case 5:
                if (((Method) obj2).isBridge() == ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                if (((Executable) obj2).getParameterCount() == ((Integer) obj).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                try {
                    Boolean bool5 = (Boolean) ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(Integer.valueOf(((Executable) obj2).getParameterCount()));
                    bool5.booleanValue();
                    obj5 = bool5;
                    break;
                } catch (Throwable th3) {
                    obj5 = new ᛴᲇᛴᛶ(th3);
                }
                Boolean bool6 = Boolean.FALSE;
                boolean z4 = obj5 instanceof ᛴᲇᛴᛶ;
                Object obj10 = obj5;
                if (z4) {
                    obj10 = bool6;
                }
                return (Boolean) obj10;
            case 8:
                Set set2 = (Set) obj;
                List list2 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getTypeParameters());
                if (set2.size() == list2.size()) {
                    Iterator it2 = set2.iterator();
                    if (it2.hasNext()) {
                        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it2.next());
                        throw null;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                Set set3 = (Set) obj;
                List list3 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getTypeParameters());
                if (set3.size() == list3.size()) {
                    Iterator it3 = set3.iterator();
                    if (it3.hasNext()) {
                        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it3.next());
                        throw null;
                    }
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 10:
                Set set4 = (Set) obj;
                List list4 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getGenericExceptionTypes());
                if (set4.size() == list4.size()) {
                    Iterator it4 = set4.iterator();
                    if (it4.hasNext()) {
                        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it4.next());
                        throw null;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                return Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Member) obj2).getName(), (String) obj));
            case 12:
                if (((Method) obj2).isBridge() != ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                try {
                    Boolean bool7 = (Boolean) ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(((Member) obj2).getName());
                    bool7.booleanValue();
                    obj6 = bool7;
                    break;
                } catch (Throwable th4) {
                    obj6 = new ᛴᲇᛴᛶ(th4);
                }
                Boolean bool8 = Boolean.FALSE;
                boolean z5 = obj6 instanceof ᛴᲇᛴᛶ;
                Object obj11 = obj6;
                if (z5) {
                    obj11 = bool8;
                }
                return (Boolean) obj11;
            case 14:
                Member member = (Member) obj2;
                Set set5 = (Set) obj;
                if ((set5 instanceof Collection) && set5.isEmpty()) {
                    z = true;
                } else {
                    Iterator it5 = set5.iterator();
                    while (it5.hasNext()) {
                        if ((((ᲀᛴᛷᛲ) it5.next()).ᛴᛱᛲᛵ & member.getModifiers()) != 0) {
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                Member member2 = (Member) obj2;
                Set set6 = (Set) obj;
                if ((set6 instanceof Collection) && set6.isEmpty()) {
                    z = true;
                } else {
                    Iterator it6 = set6.iterator();
                    while (it6.hasNext()) {
                        if ((((ᲀᛴᛷᛲ) it6.next()).ᛴᛱᛲᛵ & member2.getModifiers()) != 0) {
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                ᲀᛸᲁᛱ r6 = (ᲀᛸᲁᛱ) obj;
                try {
                    int modifiers = ((Member) obj2).getModifiers();
                    ᛴᛱᛳᲁ r7 = ᲀᛴᛷᛲ.ᲁᲈᛳᛸ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj12 : r7) {
                        if ((((ᲀᛴᛷᛲ) obj12).ᛴᛱᛲᛵ & modifiers) != 0) {
                            arrayList.add(obj12);
                        }
                    }
                    obj7 = (Boolean) r6.ᲁᲈᲁᛶ(ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(arrayList));
                    obj7.getClass();
                    break;
                } catch (Throwable th5) {
                    obj7 = new ᛴᲇᛴᛶ(th5);
                }
                Object obj13 = Boolean.FALSE;
                if (obj7 instanceof ᛴᲇᛴᛶ) {
                    obj7 = obj13;
                }
                return (Boolean) obj7;
            case 17:
                if (((Member) obj2).isSynthetic() == ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 18:
                if (((Member) obj2).isSynthetic() != ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                String str = (String) obj;
                Member member3 = (Member) obj2;
                if (member3 instanceof Method) {
                    genericString = ((Method) member3).toGenericString();
                } else if (member3 instanceof Constructor) {
                    genericString = ((Constructor) member3).toGenericString();
                } else {
                    if (!(member3 instanceof Field)) {
                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(member3, "Unsupported member type: ");
                        return null;
                    }
                    genericString = ((Field) member3).toGenericString();
                }
                return Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(genericString, str));
            case 20:
                if (((Method) obj2).isDefault() == ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 21:
                if (((Method) obj2).isDefault() != ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 22:
                if (((Field) obj2).isEnumConstant() == ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                if (((Field) obj2).isEnumConstant() != ((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 24:
                Boolean bool9 = (Boolean) ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(((Field) obj2).getType());
                bool9.booleanValue();
                return bool9;
            case 25:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 26:
                return obj2;
            case 27:
                ᲇᛶᛷᛵ r8 = (ᲇᛶᛷᛵ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(r8.ᛲᛲᛸᲈ, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(r8.ᛴᛱᛲᛵ, ᛵᛴᲈᛴ.ᛶᛴᛵᲁ, (ᲀᲁᛷᛳ) obj));
            case 28:
                return Integer.valueOf(((ᛳᛲᛶᲈ) obj2).ᛶᛴᛵᲁ);
            default:
                ᲁᛳᛱ r9 = (ᲁᛳᛱ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(Float.valueOf(r9.ᛶᛴᛵᲁ), Float.valueOf(r9.ᲈᛵᲇᛶ));
        }
    }
}
