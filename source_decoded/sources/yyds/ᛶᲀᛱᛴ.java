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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲀᛱᛴ {
    public static Method ᛲᛲᛸᲈ;
    public static Method ᛴᛱᛲᛵ;
    public static Object ᛸᛲᛵᲁ;
    public static Method ᲇᛸᛵᛶ;
    public static final ᛶᲀᛱᛴ ᛶᛴᛵᲁ = new ᛶᲀᛱᛴ();
    public static final ᛵᛶᛱᛱ ᲈᛵᲇᛶ = new ᛵᛶᛱᛱ("\\[([^\\[\\]\\r\\n]{1,40})]");
    public static final Object ᲇᛲᛲᛳ = new Object();
    public static final ConcurrentHashMap ᲁᲈᲁᛶ = new ConcurrentHashMap();
    public static final ConcurrentHashMap ᛸᛳᛱᛷ = new ConcurrentHashMap();
    public static final AtomicBoolean ᲀᛵᛵᲁ = new AtomicBoolean(false);
    public static final ConcurrentHashMap.KeySetView ᛷᲈᛸᲀ = ConcurrentHashMap.newKeySet();

    /* JADX WARN: Code duplicated, block: B:103:0x0217 A[Catch: all -> 0x023d, TryCatch #4 {all -> 0x023d, blocks: (B:63:0x0166, B:65:0x016d, B:67:0x0173, B:69:0x0187, B:71:0x018b, B:73:0x018f, B:75:0x01a0, B:77:0x01aa, B:78:0x01bb, B:80:0x01c1, B:82:0x01c9, B:86:0x01d2, B:87:0x01d6, B:88:0x01de, B:90:0x01e4, B:92:0x01ee, B:94:0x0202, B:97:0x0208, B:99:0x020e, B:103:0x0217, B:105:0x021b, B:107:0x0227, B:111:0x022f), top: B:292:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x021b A[Catch: all -> 0x023d, TryCatch #4 {all -> 0x023d, blocks: (B:63:0x0166, B:65:0x016d, B:67:0x0173, B:69:0x0187, B:71:0x018b, B:73:0x018f, B:75:0x01a0, B:77:0x01aa, B:78:0x01bb, B:80:0x01c1, B:82:0x01c9, B:86:0x01d2, B:87:0x01d6, B:88:0x01de, B:90:0x01e4, B:92:0x01ee, B:94:0x0202, B:97:0x0208, B:99:0x020e, B:103:0x0217, B:105:0x021b, B:107:0x0227, B:111:0x022f), top: B:292:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0227 A[Catch: all -> 0x023d, TryCatch #4 {all -> 0x023d, blocks: (B:63:0x0166, B:65:0x016d, B:67:0x0173, B:69:0x0187, B:71:0x018b, B:73:0x018f, B:75:0x01a0, B:77:0x01aa, B:78:0x01bb, B:80:0x01c1, B:82:0x01c9, B:86:0x01d2, B:87:0x01d6, B:88:0x01de, B:90:0x01e4, B:92:0x01ee, B:94:0x0202, B:97:0x0208, B:99:0x020e, B:103:0x0217, B:105:0x021b, B:107:0x0227, B:111:0x022f), top: B:292:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x022a  */
    /* JADX WARN: Code duplicated, block: B:110:0x022d  */
    /* JADX WARN: Code duplicated, block: B:111:0x022f A[Catch: all -> 0x023d, TRY_LEAVE, TryCatch #4 {all -> 0x023d, blocks: (B:63:0x0166, B:65:0x016d, B:67:0x0173, B:69:0x0187, B:71:0x018b, B:73:0x018f, B:75:0x01a0, B:77:0x01aa, B:78:0x01bb, B:80:0x01c1, B:82:0x01c9, B:86:0x01d2, B:87:0x01d6, B:88:0x01de, B:90:0x01e4, B:92:0x01ee, B:94:0x0202, B:97:0x0208, B:99:0x020e, B:103:0x0217, B:105:0x021b, B:107:0x0227, B:111:0x022f), top: B:292:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0342  */
    /* JADX WARN: Code duplicated, block: B:186:0x0368  */
    /* JADX WARN: Code duplicated, block: B:222:0x0456  */
    /* JADX WARN: Code duplicated, block: B:229:0x0478  */
    /* JADX WARN: Code duplicated, block: B:246:0x04e2 A[Catch: all -> 0x0502, TRY_LEAVE, TryCatch #1 {all -> 0x0502, blocks: (B:243:0x04b6, B:244:0x04dc, B:246:0x04e2), top: B:286:0x04b6 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x04f2 A[Catch: all -> 0x0500, TryCatch #0 {all -> 0x0500, blocks: (B:248:0x04ec, B:250:0x04f2, B:254:0x04fd), top: B:284:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:263:0x050e  */
    /* JADX WARN: Code duplicated, block: B:319:0x04fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x04fd A[EDGE_INSN: B:320:0x04fd->B:254:0x04fd BREAK  A[LOOP:6: B:244:0x04dc->B:322:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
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
        String string4 = str != null ? str.toString() : null;
        if (string4 == null) {
            string4 = "";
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
                            if (spanned.getSpans(0, charSequence.length(), ReplacementSpan.class).length == 0 && spanned.getSpans(0, charSequence.length(), ImageSpan.class).length == 0) {
                                charSequence = null;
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
            if (ᲀᛵᛵᲁ.compareAndSet(false, true) && ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "小表情已使用抖音解析器", -940568317792256L) != 0) {
                int length = "小表情已使用抖音解析器".length();
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = "小表情已使用抖音解析器".substring(i2, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i2 = i3;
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
            String str7 = r2.ᛶᛴᛵᲁ;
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
                    Object obj6 = ᲇᛸᛵᛶ(str7);
                    if (obj6 != null) {
                        ᛴᲁᲀᛱ r22 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-724673196724224L);
                        r22.getClass();
                        obj3 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj6, str8);
                    } else {
                        obj3 = null;
                    }
                    String str9 = obj3 instanceof String ? (String) obj3 : null;
                    List<String> list2 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("[" + str7 + ']', str7, str9 != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str9).toString() : null);
                    ArrayList arrayList2 = new ArrayList();
                    for (String str10 : list2) {
                        if (str10 == null || str10.length() <= 0) {
                            str10 = null;
                        }
                        if (str10 != null) {
                            arrayList2.add(str10);
                        }
                    }
                    Iterator it4 = ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList2).iterator();
                    do {
                        if (!it4.hasNext()) {
                            bitmapDrawable = null;
                            break;
                        }
                        String str11 = (String) it4.next();
                        Method method3 = ᲇᛸᛵᛶ;
                        if (method3 != null) {
                            Object objInvoke3 = method3.invoke(obj5, context2, str11, Long.valueOf(System.currentTimeMillis()));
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
                                        objInvoke = method.invoke(obj5, context2, str11);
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
                                    objInvoke = method.invoke(obj5, context2, str11);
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
                                objInvoke = method.invoke(obj5, context2, str11);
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
                String str12 = r2.ᛶᛴᛵᲁ;
                r3.getClass();
                Object obj8 = ᲇᛸᛵᛶ(str12);
                if (obj8 == null) {
                    it = it3;
                    absolutePath = null;
                } else {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    Object obj9 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj8, "uri");
                    String str13 = obj9 instanceof String ? (String) obj9 : null;
                    if (str13 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str13).toString()) == null) {
                        it = it3;
                        absolutePath = null;
                    } else {
                        String str14 = string.length() > 0 ? string : null;
                        if (str14 == null) {
                            it = it3;
                        } else if (ᛴᛱᛲᛵ(str14)) {
                            it = it3;
                            absolutePath = str14;
                        } else {
                            boolean z = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                            Object obj10 = ᲈᛵᛵᲇ.ᛶᛷᛷᛶ;
                            List<String> list3 = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("resDirPath", "picFileDirPath");
                            ArrayList<String> arrayList3 = new ArrayList();
                            for (String str15 : list3) {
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
                                                    str3 = str15;
                                                    field = null;
                                                    break;
                                                }
                                                Field field2 = declaredFields[i5];
                                                int i6 = i5;
                                                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getName(), str15)) {
                                                    str3 = str15;
                                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(field2.getType(), String.class)) {
                                                        field = field2;
                                                        break;
                                                    }
                                                } else {
                                                    str3 = str15;
                                                }
                                                i5 = i6 + 1;
                                                str15 = str3;
                                            }
                                            if (field != null) {
                                                try {
                                                    field.setAccessible(true);
                                                    Object obj11 = field.get(obj10);
                                                    String str16 = obj11 instanceof String ? (String) obj11 : null;
                                                    if (str16 == null || (string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str16).toString()) == null) {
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
                                                    str15 = str3;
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
                            r6.add(new File(str14));
                            r6.add(new File(context4.getFilesDir(), str14));
                            r6.add(new File(context4.getCacheDir(), str14));
                            for (String str17 : arrayList3) {
                                r6.add(new File(str17, str14));
                                r6.add(new File(str17, ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str14, '/', str14)));
                            }
                            ListIterator listIterator = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r6).listIterator(0);
                            do {
                                ᲇᛵᲈᛸ r7 = (ᲇᛵᲈᛸ) listIterator;
                                if (!r7.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = r7.next();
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
                        Object value = map.get(str12);
                        if (value == null) {
                            value = map.get("[" + str12 + ']');
                            if (value == null) {
                                Iterator it5 = map.entrySet().iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it5.next();
                                } while (!ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ((Map.Entry) next3).getKey()).toString(), "["), "]").equals(str12));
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
                            String str18 = (String) value;
                            if (ᛴᛱᛲᛵ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str18).toString())) {
                                string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str18).toString();
                            } else {
                                str4 = ᲈᛵᛵᲇ.ᛶᛱᛸᛲ;
                                if (str4 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                                    int i7 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                                    ᲈᛳᛳᛲ r8 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(value).ᛵᲇᛴᲇ();
                                    r8.ᲈᛵᲇᛶ = str4;
                                    r0 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r8.ᛶᛴᛵᲁ());
                                    if (r0 != null && (string3 = (String) r0.ᛵᛸᛵᛴ()) != null) {
                                        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, "http://", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, "https://", false)) {
                                            string3 = null;
                                        }
                                        if (string3 != null) {
                                        }
                                    }
                                }
                                try {
                                    r5 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(value.getClass().getDeclaredFields()), new ᲀᛴᲀᲀ((byte) 17)), new ᛸᛵᛳᛲ(value, (byte) 5)));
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
                                            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "http://", false)) {
                                                break;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = new ᛴᲇᛴᛶ(th);
                                        }
                                    } while (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "https://", false));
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
                                ᲈᛳᛳᛲ r9 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(value).ᛵᲇᛴᲇ();
                                r9.ᲈᛵᲇᛶ = str4;
                                r0 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ());
                                if (r0 != null) {
                                    if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string3, "http://", false)) {
                                        string3 = null;
                                    }
                                    if (string3 != null) {
                                        absolutePath = string3;
                                        i = 0;
                                        str5 = absolutePath;
                                    }
                                }
                            }
                            r5 = new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(value.getClass().getDeclaredFields()), new ᲀᛴᲀᲀ((byte) 17)), new ᛸᛵᛳᛲ(value, (byte) 5)));
                            do {
                                if (r5.hasNext()) {
                                    i = 0;
                                    next2 = null;
                                    break;
                                }
                                next2 = r5.next();
                                str6 = (String) next2;
                                i = 0;
                                if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "http://", false)) {
                                    break;
                                    break;
                                }
                            } while (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str6, "https://", false));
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
                    ᛱᲁᛳᛱ r10 = new ᛱᲁᛳᛱ(textView, obj4, r2, i4);
                    arrayList.add(r10);
                    ᛶᛴᛵᲁ.getClass();
                    boolean z3 = ᛴᛱᛲᛵ(str5);
                    Object file2 = str5;
                    if (!z3) {
                        file2 = new File(str5);
                    }
                    ᛵᛵᛱᲈ r11 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(textView);
                    r11.getClass();
                    ᛱᲁᛸᲇ r12 = new ᛱᲁᛸᲇ(r11.ᛴᛱᛲᛵ, r11, Drawable.class, r11.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file2);
                    r12.ᛲᲀᛳᛶ(r10, r12);
                } else if (ᛷᲈᛸᲀ.add(r2.ᛶᛴᛵᲁ)) {
                    String str19 = "小表情资源未找到: " + r2.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j6);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j5);
                    if (str19.length() != 0) {
                        int length4 = str19.length();
                        int i9 = i;
                        while (i9 < length4) {
                            int i10 = i9 + 2000;
                            if (i10 > length4) {
                                i10 = length4;
                            }
                            String strSubstring2 = str19.substring(i9, i10);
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

    public static void ᛶᛴᛵᲁ(Spannable spannable, ᛶᛳᛱᛵ r5, Drawable drawable, int i) {
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
            drawableMutate = drawable.mutate();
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
                    Method[] declaredMethods = Class.forName("com.ss.android.ugc.aweme.emoji.smallemoji.utils.EmojiResHelper$Companion", false, classLoader).getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i = 0;
                    while (true) {
                        method = null;
                        if (i >= length) {
                            method2 = null;
                            break;
                        }
                        method2 = declaredMethods[i];
                        if (Modifier.isStatic(method2.getModifiers()) && method2.getParameterTypes().length == 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getReturnType(), cls)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (method2 == null) {
                        return;
                    }
                    method2.setAccessible(true);
                    ᛸᛲᛵᲁ = method2.invoke(null, null);
                    Method[] methods = cls.getMethods();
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
                    for (Method method4 : cls.getMethods()) {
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
        int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ(18.0f * textView.getContext().getResources().getDisplayMetrics().density);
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
                throw new IllegalStateException("emoji text parser not found".toString());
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
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, "display_name");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((str2 == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString()) == null) ? null : ᛷᛶᲈᛳ.ᛲᛲᛱᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string, "["), "]"), str)) {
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

    public static boolean ᛴᛱᛲᛵ(String str) {
        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "http://", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "https://", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "file://", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "content://", false) && !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "android.resource://", false)) {
            return false;
        }
        return true;
    }
}
