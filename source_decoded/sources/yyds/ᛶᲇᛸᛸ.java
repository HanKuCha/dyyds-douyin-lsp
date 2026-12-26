package yyds;

import java.lang.annotation.Annotation;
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
public final /* synthetic */ class ᛶᲇᛸᛸ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛷᛵᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᲇᛸᛸ(ᛷᛵᲁᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛴᛱᛲᛵ;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        ᛷᛵᲁᛶ r10 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Method) obj2).getReturnType(), ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj, r10, "Method: returnType")));
            case 1:
                List list = (List) obj;
                List list2 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getParameterTypes());
                if (list.size() == list2.size()) {
                    int i = 0;
                    for (Object obj3 : list) {
                        int i2 = i + 1;
                        Class cls = (Class) list2.get(i);
                        Class cls2 = ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj3, r10, null);
                        Class cls3 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
                        if (cls3 == null) {
                            cls3 = ᛸᛷᛲᛳ.class;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls2, cls3) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls, cls2)) {
                            i = i2;
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                List list3 = (List) obj;
                Annotation[][] parameterAnnotations = ((Executable) obj2).getParameterAnnotations();
                ArrayList arrayList = new ArrayList(parameterAnnotations.length);
                for (Annotation[] annotationArr : parameterAnnotations) {
                    ArrayList arrayList2 = new ArrayList(annotationArr.length);
                    for (Annotation annotation : annotationArr) {
                        arrayList2.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation).ᛶᛴᛵᲁ());
                    }
                    arrayList.add(arrayList2);
                }
                if (list3.size() == arrayList.size()) {
                    Iterator it = list3.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        int i4 = i3 + 1;
                        if (ᛵᛸᲁᲇ.ᲇᛸᛵᛶ((Collection) it.next(), (List) arrayList.get(i3), r10)) {
                            i3 = i4;
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                List list4 = (List) obj;
                Annotation[][] parameterAnnotations2 = ((Executable) obj2).getParameterAnnotations();
                ArrayList arrayList3 = new ArrayList(parameterAnnotations2.length);
                for (Annotation[] annotationArr2 : parameterAnnotations2) {
                    ArrayList arrayList4 = new ArrayList(annotationArr2.length);
                    for (Annotation annotation2 : annotationArr2) {
                        arrayList4.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation2).ᛶᛴᛵᲁ());
                    }
                    arrayList3.add(arrayList4);
                }
                if (list4.size() == arrayList3.size()) {
                    Iterator it2 = list4.iterator();
                    int i5 = 0;
                    while (it2.hasNext()) {
                        int i6 = i5 + 1;
                        if (ᛵᛸᲁᲇ.ᲇᛸᛵᛶ((Collection) it2.next(), (List) arrayList3.get(i5), r10)) {
                            i5 = i6;
                        }
                    }
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            case 4:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᲁᲈᲁᛶ(r10, (Set) obj, (Executable) obj2));
            case 5:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᛸᛳᛱᛷ(r10, (Set) obj, (Executable) obj2));
            case 6:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᲀᛵᛵᲁ(r10, (Set) obj, (Executable) obj2));
            case 7:
                List list5 = (List) obj;
                List list6 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getParameterTypes());
                if (list5.size() == list6.size()) {
                    int i7 = 0;
                    for (Object obj4 : list5) {
                        int i8 = i7 + 1;
                        Class cls4 = (Class) list6.get(i7);
                        Class cls5 = ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj4, r10, null);
                        Class cls6 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
                        if (cls6 == null) {
                            cls6 = ᛸᛷᛲᛳ.class;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls5, cls6) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls4, cls5)) {
                            i7 = i8;
                        }
                    }
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            case 8:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᛷᲈᛸᲀ(r10, (Set) obj, (Executable) obj2));
            case 9:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᲁᲈᛳᛸ(r10, (Set) obj, (Executable) obj2));
            case 10:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᛶᛲᲁᲀ(r10, (Set) obj, (Executable) obj2));
            case 11:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᲁᛱᲇᛳ(r10, (Set) obj, (Executable) obj2));
            case 12:
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᛲᛴᲁᛷ(r10, (Set) obj, (Executable) obj2));
            case 13:
                Set set = (Set) obj;
                List list7 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getExceptionTypes());
                if (set.size() == list7.size()) {
                    int i9 = 0;
                    for (Object obj5 : set) {
                        int i10 = i9 + 1;
                        Class cls7 = (Class) list7.get(i9);
                        Class cls8 = ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj5, r10, null);
                        Class cls9 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
                        if (cls9 == null) {
                            cls9 = ᛸᛷᛲᛳ.class;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls8, cls9) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls7, cls8)) {
                            i9 = i10;
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                Set set2 = (Set) obj;
                List list8 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(((Executable) obj2).getExceptionTypes());
                if (set2.size() == list8.size()) {
                    int i11 = 0;
                    for (Object obj6 : set2) {
                        int i12 = i11 + 1;
                        Class cls10 = (Class) list8.get(i11);
                        Class cls11 = ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj6, r10, null);
                        Class cls12 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛸᛷᛲᛳ.class));
                        if (cls12 == null) {
                            cls12 = ᛸᛷᛲᛳ.class;
                        }
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls11, cls12) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(cls10, cls11)) {
                            i11 = i12;
                        }
                    }
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            case 15:
                Set set3 = (Set) obj;
                Annotation[] annotationArr3 = ᛵᛸᲁᲇ.ᛵᛷᛶ((Member) obj2);
                ArrayList arrayList5 = new ArrayList(annotationArr3.length);
                for (Annotation annotation3 : annotationArr3) {
                    arrayList5.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation3).ᛶᛴᛵᲁ());
                }
                return Boolean.valueOf(ᛵᛸᲁᲇ.ᲇᛸᛵᛶ(set3, arrayList5, r10));
            case 16:
                Set set4 = (Set) obj;
                Annotation[] annotationArr4 = ᛵᛸᲁᲇ.ᛵᛷᛶ((Member) obj2);
                ArrayList arrayList6 = new ArrayList(annotationArr4.length);
                for (Annotation annotation4 : annotationArr4) {
                    arrayList6.add(ᛸᲁᲇᛱ.ᛶᛲᲁᲀ(annotation4).ᛶᛴᛵᲁ());
                }
                return Boolean.valueOf(!ᛵᛸᲁᲇ.ᲇᛸᛵᛶ(set4, arrayList6, r10));
            default:
                return Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Field) obj2).getType(), ᛵᛸᲁᲇ.ᲈᛶᛱᛳ(obj, r10, "Field: type")));
        }
    }
}
