package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.NativeUtil;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛱᲀᲈ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛱᲀᲈ(MainActivity mainActivity, PackageManager packageManager, LinkedHashMap linkedHashMap) {
        this.ᛴᛱᛲᛵ = (byte) 23;
        this.ᛲᛲᛸᲈ = packageManager;
        this.ᲁᲈᲁᛶ = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    private final Object ᛶᛴᛵᲁ(Object obj) {
        ?? r15;
        long j;
        long j2;
        Object next;
        ᛱᲁᛱᛸ r9;
        Object obj2;
        Object objInvoke;
        Object next2;
        Object next3;
        Object obj3;
        Class cls = (Class) this.ᛲᛲᛸᲈ;
        Method method = (Method) this.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287910912954368L);
        Object obj4 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ);
        if (obj4 != null) {
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1287979632431104L));
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            sb.append(ᛷᛸᛵᛴ.ᲈᛴᛸᲀ());
            String string = sb.toString();
            long j3 = -940667102040064L;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            long j4 = -940602677530624L;
            if (string.length() != 0) {
                int length = string.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = string.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
            ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.getClass();
            int i3 = ᛷᛸᛵᛴ.ᲈᛴᛸᲀ();
            if (i3 != 0) {
                Field[] declaredFields = cls.getDeclaredFields();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274708183486464L);
                ᛵᛱᲇᲇ r12 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(declaredFields), new ᲁᛴᛶᛳ((byte) 5)));
                while (true) {
                    boolean zHasNext = r12.hasNext();
                    r15 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                    if (!zHasNext) {
                        j = j4;
                        break;
                    }
                    Field field = (Field) r12.next();
                    field.setAccessible(true);
                    try {
                        Object obj5 = field.get(null);
                        j = j4;
                        try {
                            obj3 = obj5 instanceof List ? (List) obj5 : null;
                        } catch (Throwable th) {
                            th = th;
                            obj3 = new ᛴᲇᛴᛶ(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = j4;
                    }
                    if (obj3 instanceof ᛴᲇᛴᛶ) {
                        obj3 = null;
                    }
                    List list = (List) obj3;
                    ?? r16 = r15;
                    if (list != null) {
                        r16 = list;
                    }
                    r15 = ᲈᛴᛱᛵ.ᛷᲇᛲᛷ(r16);
                    if (!r15.isEmpty() && ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r15)) != null) {
                        break;
                    }
                    j4 = j;
                }
                if (r15.isEmpty()) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274038168588288L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                        int length2 = str.length();
                        int i4 = 0;
                        while (i4 < length2) {
                            int i5 = i4 + 2000;
                            if (i5 > length2) {
                                i5 = length2;
                            }
                            String strSubstring2 = str.substring(i4, i5);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i4 = i5;
                        }
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = r15.iterator();
                    while (it.hasNext()) {
                        ᛱᲁᛱᛸ r10 = ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(it.next());
                        if (r10 != null) {
                            arrayList.add(r10);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        if (((ᛱᲁᛱᛸ) obj6).ᛸᛲᛵᲁ) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = new ArrayList();
                        Iterator it2 = r15.iterator();
                        while (it2.hasNext()) {
                            ᛱᲁᛱᛸ r11 = ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(it2.next());
                            if (r11 != null) {
                                arrayList2.add(r11);
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274115477999616L);
                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                            int length3 = str2.length();
                            int i6 = 0;
                            while (i6 < length3) {
                                int i7 = i6 + 2000;
                                if (i7 > length3) {
                                    i7 = length3;
                                }
                                String strSubstring3 = str2.substring(i6, i7);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                i6 = i7;
                            }
                        }
                    } else {
                        final byte b = 2;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                Iterator it3 = arrayList2.iterator();
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (it3.hasNext()) {
                                        int i8 = ((ᛱᲁᛱᛸ) next2).ᲇᛲᛲᛳ;
                                        do {
                                            Object next4 = it3.next();
                                            int i9 = ((ᛱᲁᛱᛸ) next4).ᲇᛲᛲᛳ;
                                            if (i8 < i9) {
                                                next2 = next4;
                                                i8 = i9;
                                            }
                                        } while (it3.hasNext());
                                    }
                                } else {
                                    next2 = null;
                                }
                                r9 = (ᛱᲁᛱᛸ) next2;
                            } else if (i3 != 3) {
                                j2 = -940667102040064L;
                                r9 = null;
                            } else {
                                Iterator it4 = arrayList2.iterator();
                                if (it4.hasNext()) {
                                    next3 = it4.next();
                                    if (it4.hasNext()) {
                                        int i10 = ((ᛱᲁᛱᛸ) next3).ᲇᛲᛲᛳ;
                                        do {
                                            Object next5 = it4.next();
                                            int i11 = ((ᛱᲁᛱᛸ) next5).ᲇᛲᛲᛳ;
                                            if (i10 > i11) {
                                                i10 = i11;
                                                next3 = next5;
                                            }
                                        } while (it4.hasNext());
                                    }
                                } else {
                                    next3 = null;
                                }
                                r9 = (ᛱᲁᛱᛸ) next3;
                            }
                            j2 = -940667102040064L;
                        } else {
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            String str3 = ᛷᛸᛵᛴ.ᛸᲁᲈᲀ();
                            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274188492443648L);
                                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str4, -940568317792256L) != 0) {
                                    int length4 = str4.length();
                                    int i12 = 0;
                                    while (i12 < length4) {
                                        long j5 = j3;
                                        int i13 = i12 + 2000;
                                        if (i13 > length4) {
                                            i13 = length4;
                                        }
                                        String strSubstring4 = str4.substring(i12, i13);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                        i12 = i13;
                                        j3 = j5;
                                    }
                                }
                            }
                            j2 = j3;
                            Iterator it5 = arrayList2.iterator();
                            do {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                            } while (!((ᛱᲁᛱᛸ) next).ᲈᛵᲇᛶ.equals(str3));
                            r9 = (ᛱᲁᛱᛸ) next;
                        }
                        if (r9 == null) {
                            StringBuilder sb2 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274261506887680L));
                            ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb2, i3, -1274355996168192L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            sb2.append(ᛷᛸᛵᛴ.ᛸᲁᲈᲀ());
                            String string2 = sb2.toString();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (string2.length() != 0) {
                                int length5 = string2.length();
                                int i14 = 0;
                                while (i14 < length5) {
                                    int i15 = i14 + 2000;
                                    if (i15 > length5) {
                                        i15 = length5;
                                    }
                                    String strSubstring5 = string2.substring(i14, i15);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                    i14 = i15;
                                }
                            }
                        } else {
                            String str5 = r9.ᲈᛵᲇᛶ;
                            final Class<?> cls2 = r9.ᛶᛴᛵᲁ.getClass();
                            Field[] declaredFields2 = cls.getDeclaredFields();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1275343838646272L);
                            ᛵᛱᲇᲇ r1 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(declaredFields2), new ᲀᛸᲁᛱ() { // from class: yyds.ᛴᛳᛷᲀ
                                static {
                                    NativeUtil.classesInit0(132);
                                }

                                @Override // yyds.ᲀᛸᲁᛱ
                                public final native Object ᲁᲈᲁᛶ(Object obj7);
                            }));
                            do {
                                if (!r1.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                Field field2 = (Field) r1.next();
                                field2.setAccessible(true);
                                try {
                                    obj2 = field2.get(null);
                                } catch (Throwable th3) {
                                    obj2 = new ᛴᲇᛴᛶ(th3);
                                }
                                if (obj2 instanceof ᛴᲇᛴᛶ) {
                                    obj2 = null;
                                }
                            } while (obj2 == null);
                            ᛱᲁᛱᛸ r0 = obj2 != null ? ᲁᛵᛵᲈ.ᲀᛷᛲᲈ(obj2) : null;
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0 != null ? r0.ᲈᛵᲇᛶ : null, str5)) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274416125710336L) + str5 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274476255252480L) + i3;
                                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(j2, str6, -940568317792256L) != 0) {
                                    int length6 = str6.length();
                                    int i16 = 0;
                                    while (i16 < length6) {
                                        int i17 = i16 + 2000;
                                        if (i17 > length6) {
                                            i17 = length6;
                                        }
                                        String strSubstring6 = str6.substring(i16, i17);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                        i16 = i17;
                                    }
                                }
                            } else {
                                try {
                                    objInvoke = method.invoke(null, obj4, str5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274510614990848L), Boolean.FALSE);
                                } catch (Throwable th4) {
                                    objInvoke = new ᛴᲇᛴᛶ(th4);
                                }
                                if (!(objInvoke instanceof ᛴᲇᛴᛶ)) {
                                    String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274587924402176L) + str5 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274626579107840L) + i3;
                                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str7, -940568317792256L) != 0) {
                                        int length7 = str7.length();
                                        int i18 = 0;
                                        while (i18 < length7) {
                                            int i19 = i18 + 2000;
                                            if (i19 > length7) {
                                                i19 = length7;
                                            }
                                            String strSubstring7 = str7.substring(i18, i19);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                                            i18 = i19;
                                        }
                                    }
                                }
                                Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                                if (th5 != null) {
                                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1274660938846208L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, th5);
                                }
                            }
                        }
                    }
                }
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:238:0x0503  */
    /* JADX WARN: Code duplicated, block: B:246:0x0514  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba A[LOOP:0: B:19:0x0083->B:29:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x07d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:377:0x07db  */
    /* JADX WARN: Code duplicated, block: B:381:0x07ea A[Catch: all -> 0x0861, TryCatch #1 {, blocks: (B:379:0x07e0, B:381:0x07ea, B:382:0x07f2), top: B:471:0x07e0 }] */
    /* JADX WARN: Code duplicated, block: B:387:0x07fe A[Catch: all -> 0x085e, TryCatch #10 {, blocks: (B:385:0x07f6, B:387:0x07fe, B:389:0x0806), top: B:488:0x07f6 }] */
    /* JADX WARN: Code duplicated, block: B:389:0x0806 A[Catch: all -> 0x085e, TRY_LEAVE, TryCatch #10 {, blocks: (B:385:0x07f6, B:387:0x07fe, B:389:0x0806), top: B:488:0x07f6 }] */
    /* JADX WARN: Code duplicated, block: B:390:0x080b  */
    /* JADX WARN: Code duplicated, block: B:391:0x080d  */
    /* JADX WARN: Code duplicated, block: B:394:0x0811  */
    /* JADX WARN: Code duplicated, block: B:396:0x0822  */
    /* JADX WARN: Code duplicated, block: B:398:0x0839  */
    /* JADX WARN: Code duplicated, block: B:400:0x0842  */
    /* JADX WARN: Code duplicated, block: B:402:0x0848  */
    /* JADX WARN: Code duplicated, block: B:404:0x084c  */
    /* JADX WARN: Code duplicated, block: B:471:0x07e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x07f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x084d A[SYNTHETIC] */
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
    public final Object ᲁᲈᲁᛶ(Object obj) throws IllegalAccessException {
        boolean zBooleanValue;
        Object next;
        Object objValueOf;
        Object obj2;
        Object obj3;
        Object obj4;
        WeakHashMap weakHashMap;
        Object obj5;
        Object obj6;
        ᛴᲁᲈᛷ r13;
        boolean z;
        String str;
        int length;
        int i;
        Object obj7;
        Object obj8;
        Object objInvoke;
        Object obj9;
        Object obj10;
        ViewGroup viewGroup;
        Object objInvoke2;
        Object obj11;
        ᲀᛱᛷᛸ r5;
        Object obj12;
        Object objValueOf2;
        Object obj13;
        PackageInfo packageInfo;
        List list;
        Object obj14;
        byte b = 2;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᛵᲁᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((ᲇᛳᛷᛸ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᛳᛷᲈᛴ r2 = (ᛳᛷᲈᛴ) this.ᛲᛲᛸᲈ;
                ᲇᲇᛱᛱ r0 = (ᲇᲇᛱᛱ) this.ᲁᲈᲁᛶ;
                z2 = r0.ᛴᛱᛲᛵ || ((ᛵᛶᛸᛶ) obj).ᛴᛸᲁᛷ(r2);
                r0.ᛴᛱᛲᛵ = z2;
                return Boolean.valueOf(!z2);
            case 2:
                ᲈᛱᛴᲀ r3 = (ᲈᛱᛴᲀ) this.ᛲᛲᛸᲈ;
                ᲇᲇᛱᛱ r1 = (ᲇᲇᛱᛱ) this.ᲁᲈᲁᛶ;
                boolean z4 = r1.ᛴᛱᛲᛵ || ((ᛵᛶᛸᛶ) obj).ᛳᲈᲁᛲ(r3);
                r1.ᛴᛱᛲᛵ = z4;
                return Boolean.valueOf(!z4);
            case 3:
                ᲈᲀᲈᲀ r4 = (ᲈᲀᲈᲀ) this.ᛲᛲᛸᲈ;
                ᛳᲇᛱᲀ r6 = (ᛳᛲᲇᲇ) this.ᲁᲈᲁᛶ;
                ᲈᲀᲈᲀ.ᛸᛲᛵᲁ = System.currentTimeMillis();
                r4.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(((ᲁᲇᲇᛲ) r6).ᛸᛳᛱᛷ, obj);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ᛶᲀᛳᛲ r7 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                Class cls = (Class) this.ᲁᲈᲁᛶ;
                ᛶᲇᲈᛴ r8 = ᛶᲇᲈᛴ.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1093559347843072L);
                if (r7.ᛴᛱᛲᛵ == null) {
                    Class<?> cls2 = obj.getClass();
                    r8.getClass();
                    ᛴᛸᲇᛶ r9 = new ᛴᛸᲇᛶ(ᛶᲇᲈᛴ.ᲀᲈᛳᲁ(cls2));
                    while (r9.hasNext()) {
                        Field field = (Field) r9.next();
                        if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
                            zBooleanValue = false;
                        } else {
                            try {
                                field.setAccessible(true);
                                Object obj15 = field.get(obj);
                                objValueOf = Boolean.valueOf(ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj15 != null ? obj15.getClass() : null, cls));
                            } catch (Throwable th) {
                                objValueOf = new ᛴᲇᛴᛶ(th);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z5 = objValueOf instanceof ᛴᲇᛴᛶ;
                            Object obj16 = objValueOf;
                            if (z5) {
                                obj16 = bool;
                            }
                            zBooleanValue = ((Boolean) obj16).booleanValue();
                        }
                        if (zBooleanValue) {
                            ᛴᛸᲇᛶ r10 = new ᛴᛸᲇᛶ(ᛶᲇᲈᛴ.ᛶᲈᛸ(obj.getClass()));
                            while (true) {
                                if (r10.hasNext()) {
                                    next = r10.next();
                                    Method method = (Method) next;
                                    if (Modifier.isStatic(method.getModifiers()) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getReturnType(), Void.TYPE) || method.getParameterTypes().length != 1 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getParameterTypes()[0], cls)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            Method method2 = (Method) next;
                            if (method2 != null) {
                                r7.ᛴᛱᛲᛵ = new ᲇᲀᛶᛲ(obj, method2);
                            }
                        }
                    }
                }
                return null;
            case 5:
                ᛲᛱᛴᲀ r11 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛲᛷᛷᲈ r12 = (ᛲᛷᛷᲈ) this.ᛲᛲᛸᲈ;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r14 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1190969206116352L);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r14.ᲇᛲᛲᛳ, Boolean.TRUE) && (obj2 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r14.ᲈᛵᲇᛶ)) != null && (obj3 = r14.ᛶᛴᛵᲁ) != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    boolean zBooleanValue2 = ((Boolean) ᛷᛸᛵᛴ.ᛷᲇᛲᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[48])).booleanValue();
                    ᲀᲈᛶᛵ.ᛲᛲᛸᲈ.getClass();
                    Set set = ᲀᲈᛶᛵ.ᲁᲈᲁᛶ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231754215559168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231779985362944L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231801460199424L);
                    if ((zBooleanValue2 || (((Field) r12.ᲀᛵᛵᲁ) != null && !set.isEmpty())) && (obj4 = ((Field) r12.ᛲᛲᛸᲈ).get(obj2)) != null) {
                        Object obj17 = ((Field) r12.ᲁᲈᲁᛶ).get(obj4);
                        String str2 = obj17 instanceof String ? (String) obj17 : null;
                        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                            if (((Field) r12.ᲀᛵᛵᲁ) != null && !set.isEmpty() && ((Field) r12.ᲀᛵᛵᲁ).getBoolean(obj4)) {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it = set2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str2, (String) it.next(), false)) {
                                            }
                                        } else if (zBooleanValue2) {
                                            synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                                weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                                obj5 = weakHashMap.get(obj3);
                                                obj6 = obj5;
                                                if (obj5 == null) {
                                                    ᛴᲁᲈᛷ r15 = new ᛴᲁᲈᛷ();
                                                    weakHashMap.put(obj3, r15);
                                                    obj6 = r15;
                                                }
                                                r13 = (ᛴᲁᲈᛷ) obj6;
                                                synchronized (r13) {
                                                    if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                                        z = false;
                                                    } else if (r13.ᛶᛴᛵᲁ.add(str2)) {
                                                        r13.ᲈᛵᲇᛶ.add(obj2);
                                                        z = false;
                                                    } else {
                                                        z = true;
                                                    }
                                                    if (z) {
                                                    }
                                                }
                                            }
                                        }
                                        ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                        r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                        if (atomicBoolean.compareAndSet(false, true)) {
                                            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1191037925593088L);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                if (str.length() != 0) {
                                                    length = str.length();
                                                    while (i3 < length) {
                                                        i = i3 + 2000;
                                                        if (i > length) {
                                                            i = length;
                                                        }
                                                        String strSubstring = str.substring(i3, i);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                        i3 = i;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (zBooleanValue2) {
                                    synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                        weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                        obj5 = weakHashMap.get(obj3);
                                        obj6 = obj5;
                                        if (obj5 == null) {
                                            ᛴᲁᲈᛷ r16 = new ᛴᲁᲈᛷ();
                                            weakHashMap.put(obj3, r16);
                                            obj6 = r16;
                                        }
                                        r13 = (ᛴᲁᲈᛷ) obj6;
                                        synchronized (r13) {
                                            if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                                z = false;
                                            } else if (r13.ᛶᛴᛵᲁ.add(str2)) {
                                                r13.ᲈᛵᲇᛶ.add(obj2);
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            if (z) {
                                                ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                                r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                                if (atomicBoolean.compareAndSet(false, true)) {
                                                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1191037925593088L);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                    if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                        if (str.length() != 0) {
                                                            length = str.length();
                                                            while (i3 < length) {
                                                                i = i3 + 2000;
                                                                if (i > length) {
                                                                    i = length;
                                                                }
                                                                String strSubstring2 = str.substring(i3, i);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                                                i3 = i;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (zBooleanValue2) {
                                synchronized (((WeakHashMap) r12.ᛷᲈᛸᲀ)) {
                                    weakHashMap = (WeakHashMap) r12.ᛷᲈᛸᲀ;
                                    obj5 = weakHashMap.get(obj3);
                                    obj6 = obj5;
                                    if (obj5 == null) {
                                        ᛴᲁᲈᛷ r17 = new ᛴᲁᲈᛷ();
                                        weakHashMap.put(obj3, r17);
                                        obj6 = r17;
                                    }
                                    r13 = (ᛴᲁᲈᛷ) obj6;
                                }
                                synchronized (r13) {
                                    if (r13.ᲈᛵᲇᛶ.contains(obj2)) {
                                        z = false;
                                    } else if (r13.ᛶᛴᛵᲁ.add(str2)) {
                                        r13.ᲈᛵᲇᛶ.add(obj2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    ((Field) r12.ᛸᛳᛱᛷ).setBoolean(obj2, true);
                                    r14.ᲇᛲᛲᛳ = Boolean.TRUE;
                                    if (atomicBoolean.compareAndSet(false, true)) {
                                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1191037925593088L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                        if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                            if (str.length() != 0) {
                                                length = str.length();
                                                while (i3 < length) {
                                                    i = i3 + 2000;
                                                    if (i > length) {
                                                        i = length;
                                                    }
                                                    String strSubstring3 = str.substring(i3, i);
                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                                    i3 = i;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return r11;
            case 6:
                String str3 = (String) this.ᛲᛲᛸᲈ;
                Field field2 = (Field) this.ᲁᲈᲁᛶ;
                ᛲᛱᛴᲀ r18 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320428110352384L);
                Object obj18 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ);
                if (obj18 != null && obj18.getClass().getName().equals(str3)) {
                    try {
                        Object obj19 = field2.get(obj18);
                        obj7 = obj19 instanceof Set ? (Set) obj19 : null;
                    } catch (Throwable th2) {
                        obj7 = new ᛴᲇᛴᛶ(th2);
                    }
                    Set set3 = (Set) (obj7 instanceof ᛴᲇᛴᛶ ? null : obj7);
                    if (set3 != null) {
                        ᲀᲈᛶᛵ.ᛲᛲᛸᲈ.getClass();
                        ᲀᲈᛶᛵ.ᲀᲈᛳᲁ();
                        LinkedHashSet linkedHashSet = new LinkedHashSet(set3.size());
                        for (Object obj20 : set3) {
                            if ((obj20 instanceof String) && ((CharSequence) obj20).length() > 0) {
                                linkedHashSet.add(obj20);
                            }
                        }
                        try {
                            field2.set(obj18, new ᛵᲇᲇᛷ(linkedHashSet, new ᛸᛴᛴᲁ(b)));
                            obj8 = r18;
                        } catch (Throwable th3) {
                            obj8 = new ᛴᲇᛴᛶ(th3);
                        }
                        if (!(obj8 instanceof ᛴᲇᛴᛶ)) {
                            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320501124796416L) + linkedHashSet.size();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str4.length() != 0) {
                                    int length2 = str4.length();
                                    int i4 = 0;
                                    while (i4 < length2) {
                                        int i5 = i4 + 2000;
                                        if (i5 > length2) {
                                            i5 = length2;
                                        }
                                        String strSubstring4 = str4.substring(i4, i5);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                        i4 = i5;
                                    }
                                }
                            }
                        }
                        Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj8);
                        if (th4 != null) {
                            String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320604204011520L) + th4.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str5.length() != 0) {
                                    int length3 = str5.length();
                                    while (i2 < length3) {
                                        int i6 = i2 + 2000;
                                        if (i6 > length3) {
                                            i6 = length3;
                                        }
                                        String strSubstring5 = str5.substring(i2, i6);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                        i2 = i6;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return r18;
            case 7:
                Method method3 = (Method) this.ᛲᛲᛸᲈ;
                Object obj21 = this.ᲁᲈᲁᛶ;
                if (method3 == null) {
                    return null;
                }
                try {
                    objInvoke = method3.invoke(obj, obj21);
                    break;
                } catch (Throwable th5) {
                    objInvoke = new ᛴᲇᛴᛶ(th5);
                }
                if (objInvoke instanceof ᛴᲇᛴᛶ) {
                    return null;
                }
                return objInvoke;
            case 8:
                Field field3 = (Field) this.ᛲᛲᛸᲈ;
                Class cls3 = (Class) this.ᲁᲈᲁᛶ;
                ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r20 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1322876241711104L);
                ArrayList arrayList = r19.ᲈᛵᲇᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᛴᲈᲈ() && (obj9 = r19.ᛶᛴᛵᲁ) != null) {
                    Object obj22 = field3.get(obj9);
                    View view = obj22 instanceof View ? (View) obj22 : null;
                    if (view != null) {
                        Object obj23 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, arrayList);
                        Boolean bool2 = obj23 instanceof Boolean ? (Boolean) obj23 : null;
                        boolean z6 = ᛷᛸᛵᛴ.ᲇᛴᲈᲈ();
                        boolean z7 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲈᛵᛵᲇ.ᛶᛱᲇᛶ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-422200124903424L));
                        Map map = ᛷᛴᛱᛶ.ᛶᛴᛵᲁ;
                        Activity activity = ᛷᛴᛱᛶ.ᛸᛲᛵᲁ(view.getContext());
                        if (z6 && z7 && cls3.isInstance(activity)) {
                            bool2 = Boolean.FALSE;
                        }
                        if (bool2 != null) {
                            arrayList.set(0, bool2);
                        }
                    }
                }
                return r20;
            case 9:
                ᛲᲀᲀᛶ r21 = (ᛲᲀᲀᛶ) this.ᛲᛲᛸᲈ;
                ᲁᲁᲀᛶ r22 = (ᲁᲁᲀᛶ) this.ᲁᲈᲁᛶ;
                long j = ᛳᛵᛸᛲ.ᲇᛸᛵᛶ(((ᛶᛱᛱ) obj).ᛶᛴᛵᲁ, 1.0f);
                int i7 = r22.ᛶᛵ;
                ᛲᲈᛵᲇ r23 = ᛷᲁᛸᛲ.ᛶᛴᛵᲁ;
                r21.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(Float.valueOf(Float.intBitsToFloat((int) (i7 == 1 ? j & 4294967295L : j >> 32))));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᛶᲀᛳᛲ r24 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                IBinder iBinder = (IBinder) this.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392826843566080L);
                try {
                    int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᲈᛳᛳᛲ r25 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj).ᛵᲇᛴᲇ();
                    r25.ᲁᲈᲁᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392856908337152L);
                    r25.ᛸᛲᛵᲁ();
                    ᲀᛱᲀᲈ r26 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r25.ᛶᛴᛵᲁ());
                    if (r26 == null || (viewGroup = (ViewGroup) r26.ᛵᛸᛵᛴ()) == null) {
                        obj10 = null;
                    } else {
                        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                        obj10 = viewGroup;
                        if (!zIsAttachedToWindow) {
                            obj10 = null;
                        } else if (iBinder != null) {
                            boolean z8 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(viewGroup.getWindowToken(), iBinder);
                            obj10 = viewGroup;
                            if (!z8) {
                                obj10 = null;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    obj10 = new ᛴᲇᛴᛶ(th6);
                }
                Object obj24 = obj10 instanceof ᛴᲇᛴᛶ ? null : obj10;
                r24.ᛴᛱᛲᛵ = obj24;
                if (obj24 != null) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 11:
                Class cls4 = (Class) this.ᛲᛲᛸᲈ;
                try {
                    objInvoke2 = ((Method) obj).invoke(this.ᲁᲈᲁᛶ, null);
                    break;
                } catch (Throwable th7) {
                    objInvoke2 = new ᛴᲇᛴᛶ(th7);
                }
                if (objInvoke2 instanceof ᛴᲇᛴᛶ) {
                    objInvoke2 = null;
                }
                if (objInvoke2 == null || !cls4.isInstance(objInvoke2)) {
                    return null;
                }
                return objInvoke2;
            case 12:
                ᲀᛱᛷᛸ r27 = (ᲀᛱᛷᛸ) this.ᛲᛲᛸᲈ;
                String str6 = (String) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r28 = (ᲀᛶᲀᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1206890649882624L);
                try {
                    Object obj25 = r28.ᲇᛲᛲᛳ;
                    ViewGroup viewGroup2 = obj25 instanceof ViewGroup ? (ViewGroup) obj25 : null;
                    if (viewGroup2 != null) {
                        Object obj26 = r28.ᛶᛴᛵᲁ;
                        if (obj26 != null) {
                            ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.getClass();
                            ᲀᛱᛷᛸ r29 = ᛵᲈᲁᛴ.ᛸᲀᲇᛲ(obj26);
                            if (r29 != null) {
                                r27 = r29;
                            }
                        }
                        ᛵᲈᲁᛴ r30 = ᛵᲈᲁᛴ.ᛲᛲᛸᲈ;
                        r30.getClass();
                        Map map2 = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1200224860639232L);
                        synchronized (map2) {
                            r5 = (ᲀᛱᛷᛸ) map2.put(viewGroup2, r27);
                        }
                        if (r5 != null && r5 != r27) {
                            ᛵᲈᲁᛴ.ᲇᛱᲈᛵ(viewGroup2);
                        }
                        r30.ᲀᲈᛳᲁ(viewGroup2, r27, true, true);
                    }
                    obj11 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th8) {
                    obj11 = new ᛴᲇᛴᛶ(th8);
                }
                Throwable th9 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj11);
                if (th9 != null) {
                    String str7 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-1206959369359360L, str6, -940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, th9);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                ᲇᲈᲁᲈ r31 = (ᲇᲈᲁᲈ) this.ᛲᛲᛸᲈ;
                String str8 = (String) this.ᲁᲈᲁᛶ;
                ᲀᛶᲀᛶ r32 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r33 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛸᲀᲇᲁ r34 = ᛸᲀᲇᲁ.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-962691694333952L);
                try {
                    Object obj27 = r32.ᲇᛲᛲᛳ;
                    ViewGroup viewGroup3 = obj27 instanceof ViewGroup ? (ViewGroup) obj27 : null;
                    if (viewGroup3 != null) {
                        Object obj28 = r32.ᛶᛴᛵᲁ;
                        if (obj28 != null) {
                            r34.getClass();
                            ᲇᲈᲁᲈ r35 = ᛸᲀᲇᲁ.ᛸᛲᲁᲀ(obj28);
                            if (r35 != null) {
                                r31 = r35;
                            }
                        }
                        r34.getClass();
                        ᛸᲀᲇᲁ.ᛶᲈᛸ(viewGroup3, r31);
                    }
                    obj12 = r33;
                    break;
                } catch (Throwable th10) {
                    obj12 = new ᛴᲇᛴᛶ(th10);
                }
                Throwable th11 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj12);
                if (th11 != null) {
                    String str9 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-962760413810688L, str8, -940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, th11);
                }
                return r33;
            case 14:
                Object obj29 = this.ᛲᛲᛸᲈ;
                ImageView imageView = (ImageView) this.ᲁᲈᲁᛶ;
                Field field4 = (Field) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-973811364663296L);
                if (ImageView.class.isAssignableFrom(field4.getType())) {
                    try {
                        field4.setAccessible(true);
                        objValueOf2 = Boolean.valueOf(field4.get(obj29) == imageView);
                    } catch (Throwable th12) {
                        objValueOf2 = new ᛴᲇᛴᛶ(th12);
                    }
                    Boolean bool3 = Boolean.FALSE;
                    boolean z9 = objValueOf2 instanceof ᛴᲇᛴᛶ;
                    Object obj30 = objValueOf2;
                    if (z9) {
                        obj30 = bool3;
                    }
                    if (((Boolean) obj30).booleanValue()) {
                        z3 = true;
                    }
                    break;
                }
                return Boolean.valueOf(z3);
            case 15:
                ((ᛶᛵᲁᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ((ᲇᛵᲈᛷ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 16:
                ArrayList arrayList2 = (ArrayList) this.ᛲᛲᛸᲈ;
                Class cls5 = (Class) this.ᲁᲈᲁᛶ;
                if (obj != null && !arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        try {
                            obj13 = ((Field) it2.next()).get(obj);
                        } catch (Throwable th13) {
                            obj13 = new ᛴᲇᛴᛶ(th13);
                        }
                        if (obj13 instanceof ᛴᲇᛴᛶ) {
                            obj13 = null;
                        }
                        if (cls5.isInstance(obj13)) {
                            z3 = true;
                        }
                        break;
                    }
                }
                return Boolean.valueOf(z3);
            case 17:
                ((ᛶᛴᛴᲇ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.removeCallbacks((ᛲᲀᛱᲁ) this.ᲁᲈᲁᛶ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 18:
                ᛶᛵᛲᛱ r36 = (ᛶᛵᛲᛱ) this.ᛲᛲᛸᲈ;
                Context context = (Context) this.ᲁᲈᲁᛶ;
                ᲇᲈᲁᲈ r37 = (ᲇᲈᲁᲈ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301408464670720L);
                if (r37 == ᲇᲈᲁᲈ.ᛲᛴᲁᛷ) {
                    ᲇᲇᛶ.ᲁᲈᲁᛶ(r36, context);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 19:
                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) this.ᛲᛲᛸᲈ, (ArrayList) this.ᲁᲈᲁᛶ, ((Integer) obj).intValue());
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 20:
                ᛶᲀᛳᛲ r38 = (ᛶᲀᛳᛲ) this.ᛲᛲᛸᲈ;
                ᲁᲀᛵᲇ r39 = (ᲁᲀᛵᲇ) this.ᲁᲈᲁᛶ;
                List list2 = (List) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337748182962176L);
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                String str10 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
                Iterable iterable = (Iterable) r38.ᛴᛱᛲᛵ;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj31 : iterable) {
                    ᛳᛵᛳ r40 = (ᛳᛵᛳ) obj31;
                    String str11 = r40.ᛸᛲᛵᲁ();
                    if (str11 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r40.ᛸᛲᛵᲁ(), str10)) {
                        arrayList3.add(obj31);
                    }
                }
                ArrayList arrayList4 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList3, list2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj32 : arrayList4) {
                    ᛳᛵᛳ r41 = (ᛳᛵᛳ) obj32;
                    if (hashSet.add(r41.ᛸᛲᛵᲁ() + ':' + r41.ᲇᛲᛲᛳ())) {
                        arrayList5.add(obj32);
                    }
                }
                r38.ᛴᛱᛲᛵ = new ArrayList(arrayList5);
                ᛳᛷᲁᲈ.ᛲᛲᛸᲈ(r39, r38);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 21:
                ᛵᛴᛶᛲ r42 = (ᛵᛴᛶᛲ) this.ᛲᛲᛸᲈ;
                ᛶᲁᛶᛴ r43 = (ᛶᲁᛶᛴ) this.ᲁᲈᲁᛶ;
                ᛲᛱᛴᲀ r44 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1308479511334912L);
                Object obj33 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛶᲀᛶ) obj).ᲈᛵᲇᛶ);
                View view2 = obj33 instanceof View ? (View) obj33 : null;
                if (view2 != null) {
                    boolean z10 = r42.ᛶᛴᛵᲁ();
                    r43.getClass();
                    if (z10) {
                        ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᲀᛶᛱᲀ((Object) view2, (Object) r42, (byte) 11));
                    } else {
                        ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᛷᲀᛴᛱ(view2, (byte) 14));
                    }
                }
                return r44;
            case 22:
                return ᛶᛴᛵᲁ(obj);
            case 23:
                PackageManager packageManager = (PackageManager) this.ᛲᛲᛸᲈ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.ᲁᲈᲁᛶ;
                ApplicationInfo applicationInfo = (ApplicationInfo) obj;
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416221530427392L);
                String str12 = applicationInfo.packageName;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416255890165760L);
                try {
                    packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str12, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(str12, 0);
                    break;
                } catch (Throwable unused) {
                    packageInfo = null;
                }
                List list4 = (List) linkedHashMap.get(applicationInfo.packageName);
                List list5 = list4;
                if (list4 == null) {
                    list5 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                Bundle bundle = applicationInfo.metaData;
                String string = (bundle == null || (obj14 = bundle.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416307429773312L))) == null) ? null : obj14.toString();
                if (string == null) {
                    string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416393329119232L);
                }
                String str13 = string;
                String string2 = applicationInfo.loadLabel(packageManager).toString();
                String str14 = applicationInfo.packageName;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416397624086528L);
                String str15 = packageInfo != null ? packageInfo.versionName : null;
                if (str15 == null) {
                    str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416449163694080L);
                }
                String str16 = str15;
                String strValueOf = packageInfo != null ? String.valueOf(packageInfo.getLongVersionCode()) : null;
                if (strValueOf == null) {
                    strValueOf = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416453458661376L);
                }
                String str17 = strValueOf;
                Drawable drawableLoadIcon = applicationInfo.loadIcon(packageManager);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416457753628672L);
                List list6 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(list5);
                if (list6.size() <= 1) {
                    list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(list6);
                } else {
                    list = ᲈᛴᛱᛵ.ᲈᛲᛵᛶ(list6);
                    Collections.reverse(list);
                }
                return new ᲈᛶᛴᛵ(string2, str14, str16, str17, str13, drawableLoadIcon, list, !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str13) && list5.contains(str13));
            case 24:
                List list7 = (List) this.ᛲᛲᛸᲈ;
                ᛱᛷᛴᛷ r45 = (ᛱᛷᛴᛷ) this.ᲁᲈᲁᛶ;
                if (list7 == null || !list7.isEmpty()) {
                    Iterator it3 = list7.iterator();
                    while (it3.hasNext()) {
                        if (((ᛱᛷᛴᛷ) it3.next()).ᛶᛴᛵᲁ == r45.ᛶᛴᛵᲁ) {
                        }
                    }
                    list7.add(r45);
                } else {
                    list7.add(r45);
                }
                return new ᛴᛴᛴ(r45, b);
            case 25:
                return new ᲈᛱᛴᛸ((ᛱᲀᲀᲈ) this.ᛲᛲᛸᲈ, (ᛱᲀᲀᲈ) this.ᲁᲈᲁᛶ);
            case 26:
                return new ᲈᛱᛴᛸ((ᛱᛷᛴᛷ) this.ᛲᛲᛸᲈ, (ᛱᲀᲀᲈ) this.ᲁᲈᲁᛶ, z2 ? (byte) 1 : (byte) 0);
            case 27:
                ((ᛴᛵᛷᛳ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ.add(new ᲈᛳᲀᛱ(obj, (ᛴᛱᛳᛱ) this.ᲁᲈᲁᛶ));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 28:
                Set set4 = (Set) this.ᛲᛲᛸᲈ;
                ᛴᛵᛷᛳ r46 = (ᛴᛵᛷᛳ) this.ᲁᲈᲁᛶ;
                if (set4.contains(obj)) {
                    ᛴᲀᛶᛷ r47 = r46.ᛲᛲᛸᲈ;
                    ᛷᛲᛱᲇ r48 = r46.ᛸᛳᛱᛷ;
                    Object obj34 = r47.ᛲᛲᛸᲈ(obj);
                    if (obj34 != null) {
                        if (obj34 instanceof ᛷᛲᛱᲇ) {
                            ᛷᛲᛱᲇ r49 = (ᛷᛲᛱᲇ) obj34;
                            Object[] objArr = r49.ᲈᛵᲇᛶ;
                            long[] jArr = r49.ᛶᛴᛵᲁ;
                            int length4 = jArr.length - 2;
                            if (length4 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j2 = jArr[i9];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i10 = 8 - ((~(i9 - length4)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((255 & j2) < 128) {
                                                r48.ᛶᛴᛵᲁ((ᲀᲈᲇᛷ) objArr[(i9 << 3) + i11]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i10 == 8) {
                                            if (i9 != length4) {
                                                i9++;
                                            }
                                        }
                                    } else if (i9 != length4) {
                                        i9++;
                                    }
                                }
                            }
                        } else {
                            r48.ᛶᛴᛵᲁ((ᲀᲈᲇᛷ) obj34);
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛲᛲᲇᲁ r50 = (ᛲᛲᲇᲁ) this.ᛲᛲᛸᲈ;
                ᛳᛱ r51 = (ᛳᛱ) this.ᲁᲈᲁᛶ;
                ᛵᲈᛸᛶ r52 = (ᛵᲈᛸᛶ) obj;
                long j3 = ((ᛷᲀᲈᛶ) r50.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ(r52)).ᛶᛴᛵᲁ;
                long j4 = j3 >> 32;
                if (r50.ᛵᲇᛴᲇ) {
                    ᛵᲈᛸᛶ.ᛶᛲᲁᲀ(r52, r51, (int) j4, (int) (j3 & 4294967295L));
                } else {
                    ᛵᲈᛸᛶ.ᲈᛶᛱᛳ(r52, r51, (int) j4, (int) (j3 & 4294967295L), null, 12);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᲁᛱᲀᲈ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᲁᛱᲀᲈ(Method method, ᲀᛲᲁᛸ r2, Object obj) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = obj;
    }
}
