package yyds;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛷᛵᛷ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᛷᛵᛷ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    private final Object ᛲᛲᛸᲈ(Object obj) {
        if (((ᲇᲈᲁᲈ) obj) == ᲇᲈᲁᲈ.ᛲᛴᲁᛷ) {
            ᛲᲈᛶᛷ.ᛲᛲᛸᲈ.getClass();
            ArrayList<ViewGroup> arrayList = new ArrayList();
            Map map = ᛲᲈᛶᛷ.ᲁᲈᲁᛶ;
            synchronized (map) {
                arrayList.addAll(map.keySet());
            }
            for (ViewGroup viewGroup : arrayList) {
                viewGroup.post(new ᲀᛴᲁᲁ(viewGroup, (byte) 5));
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    private final Object ᛶᛴᛵᲁ(Object obj) {
        ᛷᲈᛲᲈ r1;
        ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
        ViewGroup viewGroup = obj2 instanceof ViewGroup ? (ViewGroup) obj2 : null;
        if (viewGroup == null) {
            return r6;
        }
        ᛲᲈᛶᛷ.ᛲᛲᛸᲈ.getClass();
        Map map = ᛲᲈᛶᛷ.ᲁᲈᲁᛶ;
        synchronized (map) {
            r1 = (ᛷᲈᛲᲈ) map.get(viewGroup);
        }
        if (r1 != null) {
            ᛲᲈᛶᛷ.ᲀᲈᛳᲁ(viewGroup);
            return r6;
        }
        ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            arrayList.add(new ᲇᲁᛴᛵ(new WeakReference(childAt), childAt.getAlpha()));
        }
        Map map2 = ᛲᲈᛶᛷ.ᲁᲈᲁᛶ;
        synchronized (map2) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1191811019706368L);
            map2.put(viewGroup, new ᛷᲈᛲᲈ(arrayList));
        }
        viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 3));
        ᛲᲈᛶᛷ.ᲀᲈᛳᲁ(viewGroup);
        return r6;
    }

    private final Object ᛸᛲᛵᲁ(Object obj) {
        ᛷᲈᛲᲈ r3;
        Drawable drawable;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲀᛶᲀᛶ r6 = (ᲀᛶᲀᛶ) obj;
        Object obj2 = r6.ᛶᛴᛵᲁ;
        ViewGroup viewGroup = obj2 instanceof ViewGroup ? (ViewGroup) obj2 : null;
        if (viewGroup != null) {
            Object obj3 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r6.ᲈᛵᲇᛶ);
            Number number = obj3 instanceof Number ? (Number) obj3 : null;
            if (number != null) {
                float fFloatValue = number.floatValue();
                ᛲᲈᛶᛷ.ᛲᛲᛸᲈ.getClass();
                Map map = ᛲᲈᛶᛷ.ᲁᲈᲁᛶ;
                synchronized (map) {
                    r3 = (ᛷᲈᛲᲈ) map.get(viewGroup);
                }
                if (r3 != null) {
                    Float fValueOf = Math.abs(fFloatValue) <= Float.MAX_VALUE ? Float.valueOf(fFloatValue) : null;
                    r3.ᲇᛲᛲᛳ = fValueOf != null ? ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fValueOf.floatValue(), 0.0f, 1.0f) : 1.0f;
                    WeakReference weakReference = r3.ᛸᛲᛵᲁ;
                    if (weakReference != null && (drawable = (Drawable) weakReference.get()) != null) {
                        drawable.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᛶᛵᲈ.ᲇᛵᲀᛷ(r3.ᲇᛲᛲᛳ * 255.0f), 0, 255));
                        viewGroup.invalidate();
                        return r5;
                    }
                }
            }
        }
        return r5;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:178:0x0318 A[Catch: all -> 0x031e, TRY_LEAVE, TryCatch #6 {, blocks: (B:173:0x0306, B:176:0x0310, B:178:0x0318), top: B:317:0x0306 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:245:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:251:0x0411  */
    /* JADX WARN: Code duplicated, block: B:256:0x0423  */
    /* JADX WARN: Code duplicated, block: B:259:0x0433  */
    /* JADX WARN: Code duplicated, block: B:264:0x0444  */
    /* JADX WARN: Code duplicated, block: B:265:0x0448  */
    /* JADX WARN: Code duplicated, block: B:267:0x044e  */
    /* JADX WARN: Code duplicated, block: B:315:0x043b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:? A[LOOP:6: B:249:0x040b->B:343:?, LOOP_END, SYNTHETIC] */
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
        ArrayList arrayList;
        String str;
        String string;
        Map map;
        ᲈᛷᛵᲁ r2;
        ᲈᛷᛵᲁ r3;
        ᲈᛷᛵᲁ r0;
        Object obj2;
        ᛳᲀᲁᛳ r1;
        String str2;
        Object obj3;
        Object obj4;
        byte b = 4;
        int i = 2;
        boolean z = false;
        Object obj5 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{b2}, 1, "%02x", -614923897409536L);
            case 1:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᲈᛷᛵᛷ((byte) 3));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᲈᛷᛵᛷ(b));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 3:
                ᲀᛶᲀᛶ r10 = (ᲀᛶᲀᛶ) obj;
                String str3 = (String) r10.ᲇᛲᛲᛳ;
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, "xposed", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, "hook", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str3, "com.ss.android.ugc.awemes", false)) {
                    r10.ᲇᛲᛲᛳ = "android.os.Handler";
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ᲀᛶᲀᛶ r11 = (ᲀᛶᲀᛶ) obj;
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) r11.ᲇᛲᛲᛳ;
                ArrayList arrayList2 = new ArrayList();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(stackTraceElement.getClassName(), "xposed", false) && !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(stackTraceElement.getClassName(), "hook", false) && !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(stackTraceElement.getClassName(), "com.ss.android.ugc.awemes", false)) {
                        arrayList2.add(stackTraceElement);
                    }
                }
                r11.ᲇᛲᛲᛳ = (StackTraceElement[]) arrayList2.toArray(new StackTraceElement[0]);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲀᛶᲀᛶ r12 = (ᲀᛶᲀᛶ) obj;
                Object obj6 = r12.ᛶᛴᛵᲁ;
                ViewGroup viewGroup = obj6 instanceof ViewGroup ? (ViewGroup) obj6 : null;
                if (viewGroup != null) {
                    Object obj7 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, r12.ᲈᛵᲇᛶ);
                    String str4 = obj7 instanceof String ? (String) obj7 : null;
                    if (str4 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str4).toString()) == null) {
                        ArrayList arrayList3 = r12.ᲈᛵᲇᛶ;
                        arrayList = new ArrayList();
                        for (Object obj8 : arrayList3) {
                            if (obj8 instanceof String) {
                                arrayList.add(obj8);
                            }
                        }
                        for (Object obj9 : arrayList) {
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj9)) {
                                obj5 = obj9;
                                str = (String) obj5;
                                if (str != null) {
                                    string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                                    if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(string, "PUBLISH")) {
                                        ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                                        map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                                        synchronized (map) {
                                            r2 = (ᲈᛷᛵᲁ) map.get(viewGroup);
                                        }
                                        if (r2 != null) {
                                            ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                        } else {
                                            r3 = new ᲈᛷᛵᲁ(string);
                                            synchronized (map) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1233120015159296L);
                                                map.put(viewGroup, r3);
                                            }
                                            viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 2));
                                            ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                        }
                                    }
                                }
                            }
                        }
                        str = (String) obj5;
                        if (str != null) {
                            string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                            if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(string, "PUBLISH")) {
                                ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                                map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                                synchronized (map) {
                                    r2 = (ᲈᛷᛵᲁ) map.get(viewGroup);
                                    if (r2 != null) {
                                        ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                    } else {
                                        r3 = new ᲈᛷᛵᲁ(string);
                                        synchronized (map) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1233120015159296L);
                                            map.put(viewGroup, r3);
                                            viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 2));
                                            ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null) {
                            ArrayList arrayList4 = r12.ᲈᛵᲇᛶ;
                            arrayList = new ArrayList();
                            while (r10.hasNext()) {
                                if (obj8 instanceof String) {
                                    arrayList.add(obj8);
                                }
                            }
                            while (r10.hasNext()) {
                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj9)) {
                                    obj5 = obj9;
                                    str = (String) obj5;
                                    if (str != null) {
                                        string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                                        if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(string, "PUBLISH")) {
                                            ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                                            map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                                            synchronized (map) {
                                                r2 = (ᲈᛷᛵᲁ) map.get(viewGroup);
                                                if (r2 != null) {
                                                    ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                                } else {
                                                    r3 = new ᲈᛷᛵᲁ(string);
                                                    synchronized (map) {
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1233120015159296L);
                                                        map.put(viewGroup, r3);
                                                        viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 2));
                                                        ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str = (String) obj5;
                            if (str != null) {
                                string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString();
                                if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(string, "PUBLISH")) {
                                    ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                                    map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                                    synchronized (map) {
                                        r2 = (ᲈᛷᛵᲁ) map.get(viewGroup);
                                        if (r2 != null) {
                                            ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                        } else {
                                            r3 = new ᲈᛷᛵᲁ(string);
                                            synchronized (map) {
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1233120015159296L);
                                                map.put(viewGroup, r3);
                                                viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 2));
                                                ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(string, "PUBLISH")) {
                            ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                            map = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                            synchronized (map) {
                                r2 = (ᲈᛷᛵᲁ) map.get(viewGroup);
                                if (r2 != null) {
                                    ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                } else {
                                    r3 = new ᲈᛷᛵᲁ(string);
                                    synchronized (map) {
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1233120015159296L);
                                        map.put(viewGroup, r3);
                                        viewGroup.addOnLayoutChangeListener(new ᲈᲈᛴᛲ((byte) 2));
                                        ᛵᛱᲁᛴ.ᛶᛵ(viewGroup);
                                    }
                                }
                            }
                        }
                    }
                }
                return r9;
            case 6:
                ᛲᛱᛴᲀ r13 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj10 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ViewGroup viewGroup2 = obj10 instanceof ViewGroup ? (ViewGroup) obj10 : null;
                if (viewGroup2 != null) {
                    ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                    ᛵᛱᲁᛴ.ᲇᛱᲈᛵ(viewGroup2);
                }
                return r13;
            case 7:
                ᛲᛱᛴᲀ r14 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj11 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ViewGroup viewGroup3 = obj11 instanceof ViewGroup ? (ViewGroup) obj11 : null;
                if (viewGroup3 != null) {
                    ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                    ᛵᛱᲁᛴ.ᲇᛱᲈᛵ(viewGroup3);
                }
                return r14;
            case 8:
                ᛲᛱᛴᲀ r15 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj12 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                ViewGroup viewGroup4 = obj12 instanceof ViewGroup ? (ViewGroup) obj12 : null;
                if (viewGroup4 != null) {
                    Map map2 = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                    synchronized (map2) {
                        r0 = (ᲈᛷᛵᲁ) map2.get(viewGroup4);
                    }
                    if (r0 != null && r0.ᲇᛲᛲᛳ) {
                        ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                        ᛵᛱᲁᛴ.ᛷᲀᛴᛱ(r0);
                        ᛵᛱᲁᛴ.ᲁᛱᲀᲈ(viewGroup4, r0);
                    }
                }
                return r15;
            case 9:
                ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.getClass();
                ArrayList<ViewGroup> arrayList5 = new ArrayList();
                Map map3 = ᛵᛱᲁᛴ.ᲁᲈᲁᛶ;
                synchronized (map3) {
                    arrayList5.addAll(map3.keySet());
                }
                for (ViewGroup viewGroup5 : arrayList5) {
                    viewGroup5.post(new ᲀᛴᲁᲁ(viewGroup5, (byte) 4));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᛲᛱᛴᲀ r16 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲀᛲᲁᛸ r17 = (ᲀᛲᲁᛸ) obj;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛲᛷᲇᛸ.ᲀᛵᛵᲁ.get(), Boolean.TRUE) && (obj2 = r17.ᛶᛴᛵᲁ) != null && (r1 = ᛲᛷᲇᛸ.ᲁᲈᛳᛸ) != null) {
                    int iOrdinal = r1.ordinal();
                    if (iOrdinal == 0) {
                        Object obj13 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(2, r17.ᲈᛵᲇᛶ);
                        if (obj13 instanceof String) {
                            str2 = (String) obj13;
                        } else {
                            str2 = null;
                        }
                    } else if (iOrdinal == 1) {
                        Object obj14 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, r17.ᲈᛵᲇᛶ);
                        if (obj14 instanceof String) {
                            str2 = (String) obj14;
                        } else {
                            str2 = null;
                        }
                    } else {
                        if (iOrdinal != 2) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        Object obj15 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, r17.ᲈᛵᲇᛶ);
                        if (obj15 instanceof String) {
                            str2 = (String) obj15;
                        } else {
                            str2 = null;
                        }
                    }
                    if (str2 != null && str2.equals("homepage_notification")) {
                        int iOrdinal2 = r1.ordinal();
                        if (iOrdinal2 == 0) {
                            i = 0;
                        } else if (iOrdinal2 == 1) {
                            i = 1;
                        } else if (iOrdinal2 != 2) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        Object obj16 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(i, r17.ᲈᛵᲇᛶ);
                        Number number = obj16 instanceof Number ? (Number) obj16 : null;
                        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                        WeakHashMap weakHashMap = ᛲᛷᲇᛸ.ᛸᛳᛱᛷ;
                        synchronized (weakHashMap) {
                            ᲇᛲᛴᛶ r4 = (ᲇᛲᛴᛶ) weakHashMap.get(obj2);
                            if (r4 != null) {
                                if (numValueOf == null) {
                                    weakHashMap.remove(obj2);
                                } else if (numValueOf.intValue() == r4.ᲇᛲᛲᛳ) {
                                    weakHashMap.remove(obj2);
                                }
                            }
                        }
                    }
                    break;
                }
                return r16;
            case 11:
                return ᛶᛴᛵᲁ(obj);
            case 12:
                return ᛸᛲᛵᲁ(obj);
            case 13:
                return ᛲᛲᛸᲈ(obj);
            case 14:
                return ((Class) obj).getSuperclass();
            case 15:
                try {
                    obj3 = ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(((Class) obj).getDeclaredFields());
                    break;
                } catch (Throwable th) {
                    obj3 = new ᛴᲇᛴᛶ(th);
                }
                ᲁᲀ r18 = ᲁᲀ.ᛶᛴᛵᲁ;
                boolean z2 = obj3 instanceof ᛴᲇᛴᛶ;
                Object obj17 = obj3;
                if (z2) {
                    obj17 = r18;
                }
                return (ᲁᛳᛷᛲ) obj17;
            case 16:
                Field field = (Field) obj;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field.getType(), String.class) && !Modifier.isStatic(field.getModifiers())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 17:
                ᲀᛶᲀᛶ r19 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r20 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                List list = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[0]), new String[]{"|"}, 6);
                Object obj18 = r19.ᲇᛲᛲᛳ;
                List list2 = obj18 instanceof List ? (List) obj18 : null;
                if (list2 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj19 : list2) {
                        if (!ᲈᛴᛱᛵ.ᲀᛱᛶ(list, ᛳᛱᛸᛲ.ᲁᲈᛳᛸ.get(obj19))) {
                            arrayList6.add(obj19);
                        }
                    }
                    r19.ᲇᛲᛲᛳ = arrayList6;
                }
                return r20;
            case 18:
                ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.ᛶᛲᲈᲈ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 19:
                return Boolean.valueOf(Modifier.isStatic(((Field) obj).getModifiers()));
            case 20:
                Field field2 = (Field) obj;
                try {
                    field2.setAccessible(true);
                    obj4 = field2.get(null);
                    break;
                } catch (Throwable th2) {
                    obj4 = new ᛴᲇᛴᛶ(th2);
                }
                if (obj4 instanceof ᛴᲇᛴᛶ) {
                    return null;
                }
                return obj4;
            case 21:
                ᲀᛶᲀᛶ r110 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r21 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                List list3 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[2]), new String[]{"|"}, 6);
                HashSet hashSet = new HashSet();
                for (Object obj20 : list3) {
                    if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj20)) {
                        hashSet.add(obj20);
                    }
                }
                Object obj21 = r110.ᲇᛲᛲᛳ;
                List list4 = obj21 instanceof List ? (List) obj21 : null;
                if (list4 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it = list4.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!ᲈᛴᛱᛵ.ᲀᛱᛶ(hashSet, ᛳᛲᲈᲇ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(next != null ? next.toString() : null))) {
                            arrayList7.add(next);
                        }
                    }
                    r110.ᲇᛲᛲᛳ = arrayList7;
                }
                return r21;
            case 22:
                ᲇᲀᛲᛲ r111 = (ᲇᲀᛲᛲ) obj;
                r111.ᲈᛵᲇᛶ(new ᲈᛷᛵᛷ((byte) 23));
                r111.ᛶᛴᛵᲁ(new ᲈᛷᛵᛷ((byte) 24));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 23:
                ᲀᛲᲁᛸ r112 = (ᲀᛲᲁᛸ) obj;
                ArrayList arrayList8 = r112.ᲈᛵᲇᛶ;
                ᛳᛲᲈᲇ r5 = ᛳᛲᲈᲇ.ᛶᛴᛵᲁ;
                r5.ᛶᛴᛵᲁ(r112.ᛶᛴᛵᲁ, ᛳᛱᛸᛲ.ᲁᛱᲇᛳ);
                Method method = ᛳᛱᛸᛲ.ᲁᛱᲇᛳ;
                Class<?>[] parameterTypes = method != null ? method.getParameterTypes() : null;
                boolean z3 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes != null ? (Class) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(parameterTypes) : null, Boolean.class);
                if (parameterTypes != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(0, parameterTypes), String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(1, parameterTypes), Boolean.TYPE)) {
                    z = true;
                }
                if (!z3 && !z) {
                    i = 1;
                }
                Object obj22 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(z3 ? 1 : 0, arrayList8);
                String str5 = obj22 instanceof String ? (String) obj22 : null;
                Object obj23 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(i, arrayList8);
                String str6 = r5.ᲇᛸᛵᛶ(str5, obj23 instanceof String ? (String) obj23 : null);
                if (str6 != null) {
                    r5.ᛴᛱᛲᛵ(str5, str6);
                    if (arrayList8.size() > i) {
                        arrayList8.set(i, str6);
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 24:
                ᛵᛱᲁᛴ.ᛲᛲᛸᲈ.ᛶᛲᲈᲈ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 25:
                ᲀᛶᲀᛶ r113 = (ᲀᛶᲀᛶ) obj;
                Object obj24 = r113.ᛶᛴᛵᲁ;
                if (obj24 != null) {
                    ᛳᛱᛸᛲ.ᛶᛲᲁᲀ = new WeakReference(obj24);
                }
                Object obj25 = r113.ᲇᛲᛲᛳ;
                List list5 = obj25 instanceof List ? (List) obj25 : null;
                if (list5 != null) {
                    Iterator it2 = list5.iterator();
                    while (it2.hasNext()) {
                        ᛳᛱᛸᛲ.ᛵᛸᛵᛴ(ᛳᛱᛸᛲ.ᛲᛲᛸᲈ, it2.next(), ᛳᛱᛸᛲ.ᲁᲈᛳᛸ, "home_top");
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 26:
                Integer num = (Integer) obj;
                num.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31], num);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 27:
                Integer num2 = (Integer) obj;
                num2.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[28], num2);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 28:
                Integer num3 = (Integer) obj;
                num3.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲁᛵᛵᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[25], num3);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                Integer num4 = (Integer) obj;
                num4.getClass();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[26], num4);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
