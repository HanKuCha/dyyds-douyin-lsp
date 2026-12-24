package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲀᛱᛴ {
    public static Method ᛲᛲᛸᲈ;
    public static Method ᛴᛱᛲᛵ;
    public static final ᛶᲀᛱᛴ ᛶᛴᛵᲁ;
    public static final ConcurrentHashMap.KeySetView ᛷᲈᛸᲀ;
    public static Object ᛸᛲᛵᲁ;
    public static final ConcurrentHashMap ᛸᛳᛱᛷ;
    public static final AtomicBoolean ᲀᛵᛵᲁ;
    public static final ConcurrentHashMap ᲁᲈᲁᛶ;
    public static final Object ᲇᛲᛲᛳ;
    public static Method ᲇᛸᛵᛶ;
    public static final ᛵᛶᛱᛱ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725652449267712L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725923032207360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726236564819968L);
        ᛶᛴᛵᲁ = new ᛶᲀᛱᛴ();
        ᲈᛵᲇᛶ = new ᛵᛶᛱᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-726464198086656L));
        ᲇᛲᛲᛳ = new Object();
        ᲁᲈᲁᛶ = new ConcurrentHashMap();
        ᛸᛳᛱᛷ = new ConcurrentHashMap();
        ᲀᛵᛵᲁ = new AtomicBoolean(false);
        ᛷᲈᛸᲀ = ConcurrentHashMap.newKeySet();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x023d A[Catch: all -> 0x0263, TryCatch #0 {all -> 0x0263, blocks: (B:63:0x018c, B:65:0x0193, B:67:0x0199, B:69:0x01ad, B:71:0x01b1, B:73:0x01b5, B:75:0x01c6, B:77:0x01d0, B:78:0x01e1, B:80:0x01e7, B:82:0x01ef, B:86:0x01f8, B:87:0x01fc, B:88:0x0204, B:90:0x020a, B:92:0x0214, B:94:0x0228, B:97:0x022e, B:99:0x0234, B:103:0x023d, B:105:0x0241, B:107:0x024d, B:111:0x0255), top: B:284:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0241 A[Catch: all -> 0x0263, TryCatch #0 {all -> 0x0263, blocks: (B:63:0x018c, B:65:0x0193, B:67:0x0199, B:69:0x01ad, B:71:0x01b1, B:73:0x01b5, B:75:0x01c6, B:77:0x01d0, B:78:0x01e1, B:80:0x01e7, B:82:0x01ef, B:86:0x01f8, B:87:0x01fc, B:88:0x0204, B:90:0x020a, B:92:0x0214, B:94:0x0228, B:97:0x022e, B:99:0x0234, B:103:0x023d, B:105:0x0241, B:107:0x024d, B:111:0x0255), top: B:284:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:107:0x024d A[Catch: all -> 0x0263, TryCatch #0 {all -> 0x0263, blocks: (B:63:0x018c, B:65:0x0193, B:67:0x0199, B:69:0x01ad, B:71:0x01b1, B:73:0x01b5, B:75:0x01c6, B:77:0x01d0, B:78:0x01e1, B:80:0x01e7, B:82:0x01ef, B:86:0x01f8, B:87:0x01fc, B:88:0x0204, B:90:0x020a, B:92:0x0214, B:94:0x0228, B:97:0x022e, B:99:0x0234, B:103:0x023d, B:105:0x0241, B:107:0x024d, B:111:0x0255), top: B:284:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0250  */
    /* JADX WARN: Code duplicated, block: B:110:0x0253  */
    /* JADX WARN: Code duplicated, block: B:111:0x0255 A[Catch: all -> 0x0263, TRY_LEAVE, TryCatch #0 {all -> 0x0263, blocks: (B:63:0x018c, B:65:0x0193, B:67:0x0199, B:69:0x01ad, B:71:0x01b1, B:73:0x01b5, B:75:0x01c6, B:77:0x01d0, B:78:0x01e1, B:80:0x01e7, B:82:0x01ef, B:86:0x01f8, B:87:0x01fc, B:88:0x0204, B:90:0x020a, B:92:0x0214, B:94:0x0228, B:97:0x022e, B:99:0x0234, B:103:0x023d, B:105:0x0241, B:107:0x024d, B:111:0x0255), top: B:284:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:126:0x029c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0385  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:222:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:229:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:246:0x0549 A[Catch: all -> 0x0577, TRY_LEAVE, TryCatch #3 {all -> 0x0577, blocks: (B:243:0x0515, B:244:0x0543, B:246:0x0549), top: B:290:0x0515 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0560 A[Catch: all -> 0x0575, TryCatch #1 {all -> 0x0575, blocks: (B:248:0x055a, B:250:0x0560, B:254:0x0572), top: B:286:0x055a }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0583  */
    /* JADX WARN: Code duplicated, block: B:319:0x0570 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x0572 A[EDGE_INSN: B:320:0x0572->B:254:0x0572 BREAK  A[LOOP:6: B:244:0x0543->B:322:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    public static void ᛲᛲᛸᲈ(TextView textView, String str) {
        CharSequence charSequence;
        Drawable drawable;
        String string;
        Iterator it;
        Object next;
        String absolutePath;
        Iterator it2;
        Context context;
        String str2;
        String str3;
        Field field;
        Object obj;
        String string2;
        String str4;
        int i;
        Object obj2;
        String str5;
        ᛵᛱᲇᲇ r5;
        Object next2;
        String str6;
        ᲀᛱᲀᲈ r0;
        String string3;
        Object next3;
        Object bitmapDrawable;
        Object obj3;
        Method method;
        Object objInvoke;
        Bitmap bitmap;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-722925145034752L);
        String string4 = str != null ? str.toString() : null;
        if (string4 == null) {
            string4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-722946619871232L);
        }
        ᲈᛵᲇᛶ(textView);
        Object obj4 = new Object();
        textView.setTag(1711866356, obj4);
        if (string4.length() == 0 || !ᛷᛶᲈᛳ.ᛳᲁᲇ(string4, '[')) {
            textView.setText(string4);
            return;
        }
        ᛵᛶᛱᛱ r4 = ᲈᛵᲇᛶ;
        r4.getClass();
        if (string4.length() < 0) {
            throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + string4.length());
        }
        List list = ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(new ᛶᲁᛵᛷ(new ᲇᲈᲇᛴ(new ᲀᛶᛱᲀ((Object) r4, (Object) string4, (byte) 15), ᲇᛸᲀᲀ.ᛶᛲᲁᲀ, (byte) 1), new ᲀᛴᲀᲀ((byte) 18)));
        if (list.isEmpty()) {
            textView.setText(string4);
            return;
        }
        ConcurrentHashMap concurrentHashMap = ᛸᛳᛱᛷ;
        ClassLoader classLoader = textView.getContext().getClassLoader();
        int i2 = 0;
        if (classLoader == null || concurrentHashMap.containsKey(classLoader)) {
            charSequence = null;
        } else {
            try {
                ᲇᛲᛲᛳ(classLoader);
                Method method2 = ᛲᛲᛸᲈ;
                if (method2 != null) {
                    Object objInvoke2 = method2.invoke(null, textView.getContext(), string4, Integer.valueOf(ᲁᲈᲁᛶ(textView)));
                    charSequence = objInvoke2 instanceof CharSequence ? (CharSequence) objInvoke2 : null;
                    if (charSequence != null) {
                        ᛶᛴᛵᲁ.getClass();
                        if (!(charSequence instanceof Spanned) || charSequence.length() == 0) {
                            charSequence = null;
                        } else {
                            Spanned spanned = (Spanned) charSequence;
                            Object[] spans = spanned.getSpans(0, charSequence.length(), ReplacementSpan.class);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723264447451136L);
                            if (spans.length == 0) {
                                Object[] spans2 = spanned.getSpans(0, charSequence.length(), ImageSpan.class);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723324576993280L);
                                if (spans2.length == 0) {
                                    charSequence = null;
                                }
                            }
                        }
                    } else {
                        charSequence = null;
                    }
                } else {
                    charSequence = null;
                }
            } catch (Throwable unused) {
                concurrentHashMap.put(classLoader, Boolean.TRUE);
            }
        }
        long j = -940602677530624L;
        long j2 = -940568317792256L;
        long j3 = -940667102040064L;
        if (charSequence != null) {
            if (ᲀᛵᛵᲁ.compareAndSet(false, true)) {
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-722950914838528L);
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str7, -940568317792256L) != 0) {
                    int length = str7.length();
                    while (i2 < length) {
                        int i3 = i2 + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str7.substring(i2, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i3;
                    }
                }
            }
            textView.setText(charSequence);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string4);
        textView.setText(spannableStringBuilder);
        ArrayList arrayList = new ArrayList();
        textView.setTag(1711866357, arrayList);
        int i4 = ᲁᲈᲁᛶ(textView);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ᛶᛳᛱᛵ r2 = (ᛶᛳᛱᛵ) it3.next();
            ᛶᲀᛱᛴ r1 = ᛶᛴᛵᲁ;
            long j4 = j;
            Context context2 = textView.getContext();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723002454446080L);
            String str8 = r2.ᛶᛴᛵᲁ;
            r1.getClass();
            long j5 = j2;
            ConcurrentHashMap concurrentHashMap2 = ᲁᲈᲁᛶ;
            ClassLoader classLoader2 = context2.getClassLoader();
            long j6 = j3;
            if (classLoader2 == null || concurrentHashMap2.containsKey(classLoader2)) {
                drawable = null;
            } else {
                try {
                    ᛸᛲᛵᲁ(classLoader2);
                    Object obj5 = ᛸᛲᛵᲁ;
                    if (obj5 == null) {
                        bitmapDrawable = null;
                        break;
                    }
                    Object obj6 = ᲇᛸᛵᛶ(str8);
                    if (obj6 != null) {
                        ᛴᲁᲀᛱ r22 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724673196724224L);
                        r22.getClass();
                        obj3 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj6, str9);
                    } else {
                        obj3 = null;
                    }
                    String str10 = obj3 instanceof String ? (String) obj3 : null;
                    List<String> list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("[" + str8 + ']', str8, str10 != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str10).toString() : null);
                    ArrayList arrayList2 = new ArrayList();
                    for (String str11 : list2) {
                        if (str11 == null || str11.length() <= 0) {
                            str11 = null;
                        }
                        if (str11 != null) {
                            arrayList2.add(str11);
                        }
                    }
                    Iterator it4 = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList2).iterator();
                    do {
                        if (!it4.hasNext()) {
                            bitmapDrawable = null;
                            break;
                        }
                        String str12 = (String) it4.next();
                        Method method3 = ᲇᛸᛵᛶ;
                        if (method3 != null) {
                            Object objInvoke3 = method3.invoke(obj5, context2, str12, Long.valueOf(System.currentTimeMillis()));
                            Drawable drawable2 = objInvoke3 instanceof Drawable ? (Drawable) objInvoke3 : null;
                            if (drawable2 != null) {
                                int intrinsicWidth = drawable2.getIntrinsicWidth();
                                bitmapDrawable = drawable2;
                                if (intrinsicWidth <= 0) {
                                    int intrinsicHeight = drawable2.getIntrinsicHeight();
                                    bitmapDrawable = drawable2;
                                    if (intrinsicHeight <= 0) {
                                        bitmapDrawable = null;
                                    }
                                }
                                if (bitmapDrawable == null) {
                                    method = ᛴᛱᛲᛵ;
                                    if (method != null) {
                                        objInvoke = method.invoke(obj5, context2, str12);
                                        if (objInvoke instanceof Bitmap) {
                                            bitmap = (Bitmap) objInvoke;
                                        } else {
                                            bitmap = null;
                                        }
                                        if (bitmap == null) {
                                            bitmapDrawable = null;
                                        } else {
                                            bitmapDrawable = new BitmapDrawable(context2.getResources(), bitmap);
                                        }
                                    } else {
                                        bitmapDrawable = null;
                                    }
                                }
                            } else {
                                method = ᛴᛱᛲᛵ;
                                if (method != null) {
                                    objInvoke = method.invoke(obj5, context2, str12);
                                    if (objInvoke instanceof Bitmap) {
                                        bitmap = (Bitmap) objInvoke;
                                    } else {
                                        bitmap = null;
                                    }
                                    if (bitmap == null) {
                                        bitmapDrawable = null;
                                    } else {
                                        bitmapDrawable = new BitmapDrawable(context2.getResources(), bitmap);
                                    }
                                } else {
                                    bitmapDrawable = null;
                                }
                            }
                        } else {
                            method = ᛴᛱᛲᛵ;
                            if (method != null) {
                                objInvoke = method.invoke(obj5, context2, str12);
                                if (objInvoke instanceof Bitmap) {
                                    bitmap = (Bitmap) objInvoke;
                                } else {
                                    bitmap = null;
                                }
                                if (bitmap == null) {
                                    bitmapDrawable = null;
                                } else {
                                    bitmapDrawable = new BitmapDrawable(context2.getResources(), bitmap);
                                }
                            } else {
                                bitmapDrawable = null;
                            }
                        }
                    } while (bitmapDrawable == null);
                } catch (Throwable th) {
                    bitmapDrawable = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(bitmapDrawable);
                Object obj7 = bitmapDrawable;
                if (th2 != null) {
                    concurrentHashMap2.put(classLoader2, Boolean.TRUE);
                    obj7 = null;
                }
                drawable = (Drawable) obj7;
            }
            ᛶᲀᛱᛴ r3 = ᛶᛴᛵᲁ;
            if (drawable != null) {
                r3.getClass();
                ᛶᛴᛵᲁ(spannableStringBuilder, r2, drawable, i4);
                it = it3;
            } else {
                Context context3 = textView.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723071173922816L);
                String str13 = r2.ᛶᛴᛵᲁ;
                r3.getClass();
                Object obj8 = ᲇᛸᛵᛶ(str13);
                if (obj8 == null) {
                    it = it3;
                    absolutePath = null;
                } else {
                    ᛴᲁᲀᛱ r7 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723870037839872L);
                    r7.getClass();
                    Object obj9 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj8, str14);
                    String str15 = obj9 instanceof String ? (String) obj9 : null;
                    if (str15 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str15).toString()) == null) {
                        it = it3;
                        absolutePath = null;
                    } else {
                        String str16 = string.length() > 0 ? string : null;
                        if (str16 == null) {
                            it = it3;
                        } else if (ᛴᛱᛲᛵ(str16)) {
                            it = it3;
                            absolutePath = str16;
                        } else {
                            boolean z = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                            Object obj10 = ᲈᛵᛵᲇ.ᛶᛷᛷᛶ;
                            List<String> list3 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723887217709056L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723934462349312L));
                            ArrayList<String> arrayList3 = new ArrayList();
                            for (String str17 : list3) {
                                ᛶᛴᛵᲁ.getClass();
                                if (obj10 != null) {
                                    Class<?> superclass = obj10.getClass();
                                    it2 = it3;
                                    while (true) {
                                        if (!superclass.equals(Object.class)) {
                                            Field[] declaredFields = superclass.getDeclaredFields();
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723998886858752L);
                                            context = context3;
                                            int length2 = declaredFields.length;
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 >= length2) {
                                                    str3 = str17;
                                                    field = null;
                                                    break;
                                                }
                                                Field field2 = declaredFields[i5];
                                                int i6 = i5;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getName(), str17)) {
                                                    str3 = str17;
                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getType(), String.class)) {
                                                        field = field2;
                                                        break;
                                                    }
                                                } else {
                                                    str3 = str17;
                                                }
                                                i5 = i6 + 1;
                                                str17 = str3;
                                            }
                                            if (field != null) {
                                                try {
                                                    field.setAccessible(true);
                                                    Object obj11 = field.get(obj10);
                                                    String str18 = obj11 instanceof String ? (String) obj11 : null;
                                                    if (str18 == null || (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str18).toString()) == null) {
                                                        obj = null;
                                                    } else {
                                                        int length3 = string2.length();
                                                        obj = string2;
                                                        if (length3 <= 0) {
                                                            obj = null;
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    obj = new ᛴᲇᛴᛶ(th3);
                                                }
                                                boolean z2 = obj instanceof ᛴᲇᛴᛶ;
                                                Object obj12 = obj;
                                                if (z2) {
                                                    obj12 = null;
                                                }
                                                str2 = (String) obj12;
                                            } else {
                                                superclass = superclass.getSuperclass();
                                                if (superclass != null) {
                                                    context3 = context;
                                                    str17 = str3;
                                                } else {
                                                    str2 = null;
                                                }
                                            }
                                        }
                                        if (str2 != null) {
                                            arrayList3.add(str2);
                                        }
                                        it3 = it2;
                                        context3 = context;
                                    }
                                } else {
                                    it2 = it3;
                                }
                                context = context3;
                                str2 = null;
                                if (str2 != null) {
                                    arrayList3.add(str2);
                                }
                                it3 = it2;
                                context3 = context;
                            }
                            it = it3;
                            Context context4 = context3;
                            ᛸᛴᛵᲈ r6 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
                            r6.add(new File(str16));
                            r6.add(new File(context4.getFilesDir(), str16));
                            r6.add(new File(context4.getCacheDir(), str16));
                            for (String str19 : arrayList3) {
                                r6.add(new File(str19, str16));
                                r6.add(new File(str19, ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str16, '/', str16)));
                            }
                            ListIterator listIterator = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r6).listIterator(0);
                            do {
                                ᲇᛵᲈᛸ r8 = (ᲇᛵᲈᛸ) listIterator;
                                if (!r8.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = r8.next();
                            } while (!((File) next).isFile());
                            File file = (File) next;
                            if (file != null) {
                                absolutePath = file.getAbsolutePath();
                            }
                        }
                        absolutePath = null;
                    }
                }
                if (absolutePath == null) {
                    Map map = ᲈᛵᛵᲇ.ᛳᲁᲇ;
                    if (map == null) {
                        absolutePath = null;
                        i = 0;
                        str5 = absolutePath;
                    } else {
                        Object value = map.get(str13);
                        if (value == null) {
                            value = map.get("[" + str13 + ']');
                            if (value == null) {
                                Iterator it5 = map.entrySet().iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it5.next();
                                } while (!ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ((Map.Entry) next3).getKey()).toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724411203719168L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724419793653760L)).equals(str13));
                                Map.Entry entry = (Map.Entry) next3;
                                value = entry != null ? entry.getValue() : null;
                                if (value == null) {
                                    absolutePath = null;
                                }
                                i = 0;
                                str5 = absolutePath;
                            }
                        }
                        if (value instanceof String) {
                            String str20 = (String) value;
                            if (ᛴᛱᛲᛵ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str20).toString())) {
                                string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str20).toString();
                            } else {
                                str4 = ᲈᛵᛵᲇ.ᛶᛱᛸᛲ;
                                if (str4 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                                    int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᲈᛳᛳᛲ r9 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(value).ᛵᲇᛴᲇ();
                                    r9.ᲈᛵᲇᛶ = str4;
                                    r0 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                    if (r0 != null && (string3 = (String) r0.ᛵᛸᛵᛴ()) != null) {
                                        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724428383588352L), false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724462743326720L), false)) {
                                            string3 = null;
                                        }
                                        if (string3 != null) {
                                        }
                                    }
                                }
                                try {
                                    Field[] declaredFields2 = value.getClass().getDeclaredFields();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724501398032384L);
                                    r5 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(declaredFields2), new ᲀᛴᲀᲀ((byte) 17)), new ᛸᛵᛳᛲ(value, (byte) 5)));
                                    do {
                                        if (r5.hasNext()) {
                                            i = 0;
                                            next2 = null;
                                            break;
                                        }
                                        next2 = r5.next();
                                        str6 = (String) next2;
                                        i = 0;
                                        try {
                                            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724600182280192L), false)) {
                                                break;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = new ᛴᲇᛴᛶ(th);
                                        }
                                    } while (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724634542018560L), false));
                                    obj2 = (String) next2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i = 0;
                                }
                                if (obj2 instanceof ᛴᲇᛴᛶ) {
                                    obj2 = null;
                                }
                                str5 = (String) obj2;
                            }
                            absolutePath = string3;
                            i = 0;
                            str5 = absolutePath;
                        } else {
                            str4 = ᲈᛵᛵᲇ.ᛶᛱᛸᛲ;
                            if (str4 != null) {
                                int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                ᲈᛳᛳᛲ r10 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(value).ᛵᲇᛴᲇ();
                                r10.ᲈᛵᲇᛶ = str4;
                                r0 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r10.ᛶᛴᛵᲁ());
                                if (r0 != null) {
                                    if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724428383588352L), false)) {
                                        string3 = null;
                                    }
                                    if (string3 != null) {
                                        absolutePath = string3;
                                        i = 0;
                                        str5 = absolutePath;
                                    }
                                }
                            }
                            Field[] declaredFields3 = value.getClass().getDeclaredFields();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724501398032384L);
                            r5 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(declaredFields3), new ᲀᛴᲀᲀ((byte) 17)), new ᛸᛵᛳᛲ(value, (byte) 5)));
                            do {
                                if (r5.hasNext()) {
                                    i = 0;
                                    next2 = null;
                                    break;
                                }
                                next2 = r5.next();
                                str6 = (String) next2;
                                i = 0;
                                if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724600182280192L), false)) {
                                    break;
                                    break;
                                }
                            } while (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724634542018560L), false));
                            obj2 = (String) next2;
                            if (obj2 instanceof ᛴᲇᛴᛶ) {
                                obj2 = null;
                            }
                            str5 = (String) obj2;
                        }
                    }
                } else {
                    i = 0;
                    str5 = absolutePath;
                }
                if (str5 != null) {
                    ᛱᲁᛳᛱ r11 = new ᛱᲁᛳᛱ(textView, obj4, r2, i4);
                    arrayList.add(r11);
                    ᛶᛴᛵᲁ.getClass();
                    boolean z3 = ᛴᛱᛲᛵ(str5);
                    Object file2 = str5;
                    if (!z3) {
                        file2 = new File(str5);
                    }
                    ᛵᛵᛱᲈ r12 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(textView);
                    r12.getClass();
                    ᛱᲁᛸᲇ r13 = new ᛱᲁᛸᲇ(r12.ᛴᛱᛲᛵ, r12, Drawable.class, r12.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file2);
                    r13.ᛲᲀᛳᛶ(r11, r13);
                } else if (ᛷᲈᛸᲀ.add(r2.ᛶᛴᛵᲁ)) {
                    String str21 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723139893399552L) + r2.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                    if (str21.length() != 0) {
                        int length4 = str21.length();
                        int i9 = i;
                        while (i9 < length4) {
                            int i10 = i9 + 2000;
                            if (i10 > length4) {
                                i10 = length4;
                            }
                            String strSubstring2 = str21.substring(i9, i10);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j4);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i9 = i10;
                        }
                    }
                }
            }
            j = j4;
            j2 = j5;
            j3 = j6;
            it3 = it;
        }
    }

    public static boolean ᛴᛱᛲᛵ(String str) {
        return ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724170685550592L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724205045288960L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724243699994624L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724278059732992L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724325304373248L), false);
    }

    public static void ᛶᛴᛵᲁ(Spannable spannable, ᛶᛳᛱᛵ r5, Drawable drawable, int i) {
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
            drawableMutate = drawable.mutate();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723212907843584L);
        }
        int intrinsicWidth = drawableMutate.getIntrinsicWidth();
        Integer numValueOf = Integer.valueOf(intrinsicWidth);
        if (intrinsicWidth <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i;
        int intrinsicHeight = drawableMutate.getIntrinsicHeight();
        Integer numValueOf2 = intrinsicHeight > 0 ? Integer.valueOf(intrinsicHeight) : null;
        int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ((i * iIntValue) / (numValueOf2 != null ? numValueOf2.intValue() : i));
        int i3 = i / 2;
        if (i2 < i3) {
            i2 = i3;
        }
        drawableMutate.setBounds(0, 0, i2, i);
        spannable.setSpan(new ImageSpan(drawableMutate, 1), r5.ᲈᛵᲇᛶ, r5.ᲇᛲᛲᛳ, 33);
    }

    public static void ᛸᛲᛵᲁ(ClassLoader classLoader) {
        Method method;
        Method method2;
        Method method3;
        if (ᛸᛲᛵᲁ == null || (ᲇᛸᛵᛶ == null && ᛴᛱᛲᛵ == null)) {
            synchronized (ᲇᛲᛲᛳ) {
                if (ᛸᛲᛵᲁ == null || (ᲇᛸᛵᛶ == null && ᛴᛱᛲᛵ == null)) {
                    Class<?> cls = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724690376593408L), false, classLoader);
                    Method[] declaredMethods = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724960959533056L), false, classLoader).getDeclaredMethods();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725274492145664L);
                    int length = declaredMethods.length;
                    int i = 0;
                    while (true) {
                        method = null;
                        if (i >= length) {
                            method2 = null;
                            break;
                        }
                        method2 = declaredMethods[i];
                        if (Modifier.isStatic(method2.getModifiers())) {
                            Class<?>[] parameterTypes = method2.getParameterTypes();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725377571360768L);
                            if (parameterTypes.length == 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getReturnType(), cls)) {
                                break;
                            }
                        }
                        i++;
                    }
                    if (method2 == null) {
                        return;
                    }
                    method2.setAccessible(true);
                    ᛸᛲᛵᲁ = method2.invoke(null, null);
                    Method[] methods = cls.getMethods();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725476355608576L);
                    int length2 = methods.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            method3 = null;
                            break;
                        }
                        method3 = methods[i2];
                        if (Arrays.equals(method3.getParameterTypes(), new Class[]{Context.class, String.class, Long.TYPE}) && Drawable.class.isAssignableFrom(method3.getReturnType())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Method[] methods2 = cls.getMethods();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-725545075085312L);
                    for (Method method4 : methods2) {
                        if (Arrays.equals(method4.getParameterTypes(), new Class[]{Context.class, String.class}) && Bitmap.class.isAssignableFrom(method4.getReturnType())) {
                            method = method4;
                            break;
                        }
                    }
                    if (method3 != null) {
                        method3.setAccessible(true);
                    }
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    ᲇᛸᛵᛶ = method3;
                    ᛴᛱᛲᛵ = method;
                }
            }
        }
    }

    public static int ᲁᲈᲁᛶ(TextView textView) {
        int lineHeight = textView.getLineHeight();
        if (lineHeight > 0) {
            return lineHeight;
        }
        int i = ᛶᛵᲈ.ᲇᛵᲀᛷ(textView.getTextSize() * 1.2f);
        Context context = textView.getContext();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723801318363136L);
        int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ(18.0f * context.getResources().getDisplayMetrics().density);
        return i < i2 ? i2 : i;
    }

    public static void ᲇᛲᛲᛳ(ClassLoader classLoader) {
        Method method;
        if (ᛲᛲᛸᲈ != null) {
            return;
        }
        synchronized (ᲇᛲᛲᛳ) {
            if (ᛲᛲᛸᲈ != null) {
                return;
            }
            int i = 0;
            Method[] methods = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723384706535424L), false, classLoader).getMethods();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723612339802112L);
            int length = methods.length;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                if (Modifier.isStatic(method.getModifiers()) && Arrays.equals(method.getParameterTypes(), new Class[]{Context.class, CharSequence.class, Integer.TYPE}) && CharSequence.class.isAssignableFrom(method.getReturnType())) {
                    break;
                } else {
                    i++;
                }
            }
            if (method == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723681059278848L).toString());
            }
            method.setAccessible(true);
            ᛲᛲᛸᲈ = method;
        }
    }

    public static Object ᲇᛸᛵᛶ(String str) {
        String string;
        boolean z = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
        List list = ᲈᛵᛵᲇ.ᛸᛲᲁᲀ;
        if (list != null) {
            for (Object obj : list) {
                ᛴᲁᲀᛱ r3 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724097671106560L);
                r3.getClass();
                Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, str2);
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((str3 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString()) == null) ? null : ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724153505681408L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724162095616000L)), str)) {
                    return obj;
                }
            }
        }
        return null;
    }

    public static void ᲈᛵᲇᛶ(TextView textView) {
        Object tag = textView.getTag(1711866357);
        List list = tag instanceof List ? (List) tag : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(textView).ᛶᛴᛵᲁ((ᛶᲈᲁᛱ) it.next());
                } catch (Throwable unused) {
                }
            }
        }
        textView.setTag(1711866357, null);
    }
}
