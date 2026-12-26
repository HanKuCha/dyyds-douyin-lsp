package yyds;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛲᛲᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᛲᛲᛳ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    private final Object ᛲᛲᛸᲈ(Object obj) {
        Object obj2;
        Activity activity;
        int i;
        int iIntValue;
        View decorView;
        ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲀᛶᲀᛶ r9 = (ᲀᛶᲀᛶ) obj;
        Object obj3 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᲈᛵᲇᛶ);
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list != null && (obj2 = r9.ᛶᛴᛵᲁ) != null) {
            WeakHashMap weakHashMap = ᛵᛷ.ᛷᲈᛸᲀ;
            synchronized (weakHashMap) {
                WeakReference weakReference = (WeakReference) weakHashMap.get(obj2);
                activity = weakReference != null ? (Activity) weakReference.get() : null;
            }
            if (activity != null) {
                ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                ᲇᛶᛱ r1 = ᛵᛷ.ᛳᛱᲈᛳ(activity);
                if (r1 != null) {
                    r1.ᲇᛸᛵᛶ = new WeakReference(obj2);
                    WeakHashMap weakHashMap2 = ᛵᛷ.ᲁᲈᲁᛶ;
                    synchronized (weakHashMap2) {
                        Integer num = (Integer) weakHashMap2.get(obj2);
                        i = 0;
                        iIntValue = (num != null ? num.intValue() : 0) + list.size();
                        weakHashMap2.put(obj2, Integer.valueOf(iIntValue));
                    }
                    Boolean bool = ᛵᛷ.ᛴᛸᲁᛷ(obj2);
                    ᛵᛷ.ᲇᛳᛸᛱ(activity, iIntValue, bool);
                    Window window = activity.getWindow();
                    if (window != null && (decorView = window.getDecorView()) != null) {
                        decorView.post(new ᛴᛶᲀᛳ(activity, r1, (byte) 1));
                    }
                    StringBuilder sb = new StringBuilder("我的互动列表已加载: 本页=");
                    sb.append(list.size());
                    sb.append(", 累计=");
                    sb.append(iIntValue);
                    sb.append(", 还有更多=");
                    Object obj4 = bool;
                    if (bool == null) {
                        obj4 = "未知";
                    }
                    sb.append(obj4);
                    String string = sb.toString();
                    if (string.length() != 0) {
                        int length = string.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = string.substring(i, i2);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                }
            }
        }
        return r8;
    }

    private final Object ᛶᛴᛵᲁ(Object obj) {
        ᲇᛶᛱ r2;
        ᛲᛶᛵᛴ r0;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
        Activity activity = obj2 instanceof Activity ? (Activity) obj2 : null;
        if (activity == null) {
            return r5;
        }
        ThreadLocal threadLocal = ᛵᛷ.ᲁᲈᛳᛸ;
        if (threadLocal.get() == activity) {
            threadLocal.remove();
        }
        WeakHashMap weakHashMap = ᛵᛷ.ᛸᛳᛱᛷ;
        synchronized (weakHashMap) {
        }
        WeakHashMap weakHashMap2 = ᛵᛷ.ᲀᛵᛵᲁ;
        synchronized (weakHashMap2) {
            r2 = (ᲇᛶᛱ) weakHashMap2.remove(activity);
        }
        if (r2 != null && (r0 = r2.ᲁᛱᲇᛳ) != null) {
            r0.ᲇᛲᛲᛳ(null);
        }
        if (r2 != null) {
            ᛵᛷ.ᛲᛲᛸᲈ.getClass();
            ᛵᛷ.ᛶᛷᛷᛶ(r2);
            LinearLayout linearLayout = r2.ᛸᛳᛱᛷ;
            if (linearLayout != null) {
                ViewParent parent = linearLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(linearLayout);
                }
            }
        }
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ.clear();
            r2.ᲇᛲᛲᛳ.clear();
            r2.ᛸᛳᛱᛷ = null;
            r2.ᲀᛵᛵᲁ = null;
            r2.ᛷᲈᛸᲀ = null;
            r2.ᲁᲈᛳᛸ = null;
            r2.ᛶᛲᲁᲀ = null;
        }
        WeakHashMap weakHashMap3 = ᛵᛷ.ᛷᲈᛸᲀ;
        synchronized (weakHashMap3) {
            Iterator it = weakHashMap3.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((WeakReference) entry.getValue()).get() == activity) {
                    WeakHashMap weakHashMap4 = ᛵᛷ.ᲁᲈᲁᛶ;
                    synchronized (weakHashMap4) {
                    }
                    it.remove();
                }
            }
        }
        return r5;
    }

    private final Object ᛸᛲᛵᲁ(Object obj) {
        Activity activity;
        ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
        if (obj2 == null) {
            return r6;
        }
        Activity topActivity = (Activity) ᛵᛷ.ᲁᲈᛳᛸ.get();
        if (topActivity == null) {
            topActivity = ActivityStack.getTopActivity();
            if (topActivity == null || !topActivity.getClass().getName().equals("com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity") || topActivity.isFinishing() || topActivity.isDestroyed()) {
                topActivity = null;
            }
            if (topActivity == null) {
                WeakHashMap weakHashMap = ᛵᛷ.ᲀᛵᛵᲁ;
                synchronized (weakHashMap) {
                    Set setKeySet = weakHashMap.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : setKeySet) {
                        Activity activity2 = (Activity) obj3;
                        if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                            arrayList.add(obj3);
                        }
                    }
                    activity = (Activity) ᲈᛴᛱᛵ.ᛸᛸᛶᲈ(arrayList);
                }
                if (activity == null) {
                    return r6;
                }
                topActivity = activity;
            }
        }
        WeakHashMap weakHashMap2 = ᛵᛷ.ᛷᲈᛸᲀ;
        synchronized (weakHashMap2) {
            weakHashMap2.put(obj2, new WeakReference(topActivity));
        }
        return r6;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0355  */
    /* JADX WARN: Code duplicated, block: B:240:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:276:0x055a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0567  */
    /* JADX WARN: Code duplicated, block: B:282:0x056e  */
    /* JADX WARN: Code duplicated, block: B:284:0x0577 A[LOOP:3: B:277:0x0563->B:284:0x0577, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:287:0x057d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0580  */
    /* JADX WARN: Code duplicated, block: B:290:0x0583  */
    /* JADX WARN: Code duplicated, block: B:292:0x0593  */
    /* JADX WARN: Code duplicated, block: B:294:0x0596  */
    /* JADX WARN: Code duplicated, block: B:296:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:299:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:301:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:303:0x05c4 A[LOOP:5: B:300:0x05b6->B:303:0x05c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:307:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:310:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:311:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:313:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:317:0x05f5 A[Catch: all -> 0x0607, TRY_LEAVE, TryCatch #2 {, blocks: (B:315:0x05eb, B:317:0x05f5), top: B:378:0x05eb }] */
    /* JADX WARN: Code duplicated, block: B:378:0x05eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x0579 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0579 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x05cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x05c9 A[SYNTHETIC] */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws IllegalAccessException {
        Window window;
        View decorView;
        Object obj2;
        Object obj3;
        Context context;
        Activity activity;
        ᲇᛶᛱ r0;
        Object parent;
        View view;
        FrameLayout frameLayout;
        ᛲᛴᲁᲁ r3;
        Class<?> superclass;
        Context baseContext;
        Object obj4;
        Object objValueOf;
        Object obj5;
        View view2;
        Activity topActivity;
        Object objValueOf2;
        int iIntValue;
        ᛸᛴᲇ r1;
        int i = 0;
        num = null;
        Integer num = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        Long lValueOf = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛵᲁ r2 = (ᲇᲇᛵᲁ) obj;
                int i2 = r2.ᲈᛵᲇᛶ;
                ᛴᛵᲈ r4 = r2.ᛴᛱᛲᛵ;
                return Double.valueOf(i2 == 3 ? ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r4, 0.0d, 90.0d) : ᛴᛳᛳᛵ.ᛳᛵᲀᛶ(r4));
            case 1:
                return Boolean.valueOf(Modifier.isStatic(((Field) obj).getModifiers()));
            case 2:
                Field field = (Field) obj;
                return Boolean.valueOf(Modifier.isStatic(field.getModifiers()) || field.getType().isPrimitive());
            case 3:
                ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj6 = ((ᲀᛲᲁᛸ) obj).ᛶᛴᛵᲁ;
                Activity activity2 = obj6 instanceof Activity ? (Activity) obj6 : null;
                if (activity2 != null) {
                    ᛵᛷ.ᲁᲈᛳᛸ.set(activity2);
                    WeakHashMap weakHashMap = ᛵᛷ.ᛸᛳᛱᛷ;
                    synchronized (weakHashMap) {
                    }
                    WeakHashMap weakHashMap2 = ᛵᛷ.ᲀᛵᛵᲁ;
                    synchronized (weakHashMap2) {
                        weakHashMap2.put(activity2, new ᲇᛶᛱ(new WeakReference(activity2)));
                    }
                }
                return r5;
            case 4:
                ᛲᛱᛴᲀ r6 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj7 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                Activity activity3 = obj7 instanceof Activity ? (Activity) obj7 : null;
                if (activity3 != null) {
                    ᛵᛷ.ᲁᲈᛳᛸ.remove();
                    ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                    ᲇᛶᛱ r7 = ᛵᛷ.ᛳᛱᲈᛳ(activity3);
                    if (r7 != null && (window = activity3.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                        decorView.post(new ᛴᛶᲀᛳ(activity3, r7, (byte) 0));
                    }
                }
                return r6;
            case 5:
                return ᛶᛴᛵᲁ(obj);
            case 6:
                ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲀᛶᲀᛶ r9 = (ᲀᛶᲀᛶ) obj;
                Object obj8 = r9.ᛶᛴᛵᲁ;
                if (obj8 != null && (obj2 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(0, r9.ᲈᛵᲇᛶ)) != null) {
                    Object obj9 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, r9.ᲈᛵᲇᛶ);
                    Number number = obj9 instanceof Number ? (Number) obj9 : null;
                    if (number != null) {
                        int iIntValue2 = number.intValue();
                        ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                        if (iIntValue2 >= 0) {
                            try {
                                Object obj10 = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1225006821937152L), Integer.valueOf(iIntValue2));
                                Number number2 = obj10 instanceof Number ? (Number) obj10 : null;
                                objValueOf = number2 != null ? Integer.valueOf(number2.intValue()) : null;
                            } catch (Throwable th) {
                                objValueOf = new ᛴᲇᛴᛶ(th);
                            }
                            boolean z = objValueOf instanceof ᛴᲇᛴᛶ;
                            Object obj11 = objValueOf;
                            if (z) {
                                obj11 = null;
                            }
                            Integer num2 = (Integer) obj11;
                            if (num2 == null || num2.intValue() != 3) {
                                obj3 = null;
                            } else {
                                try {
                                    Object obj12 = ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1225097016250368L), new Object[0]);
                                    obj5 = obj12 instanceof List ? (List) obj12 : null;
                                } catch (Throwable th2) {
                                    obj5 = new ᛴᲇᛴᛶ(th2);
                                }
                                boolean z2 = obj5 instanceof ᛴᲇᛴᛶ;
                                Object obj13 = obj5;
                                if (z2) {
                                    obj13 = null;
                                }
                                List list = (List) obj13;
                                if (list == null) {
                                    obj3 = null;
                                } else {
                                    obj3 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(iIntValue2, list);
                                }
                            }
                        } else {
                            obj3 = null;
                        }
                        if (obj3 != null) {
                            ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                            String str = ᛵᛷ.ᲇᛱᲈᛵ(obj3);
                            if (str != null) {
                                View view3 = null;
                                for (Class<?> superclass2 = obj2.getClass(); superclass2 != null && !superclass2.equals(Object.class); superclass2 = superclass2.getSuperclass()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Field field2 : superclass2.getDeclaredFields()) {
                                        if (!Modifier.isStatic(field2.getModifiers()) && View.class.isAssignableFrom(field2.getType())) {
                                            try {
                                                field2.setAccessible(true);
                                                Object obj14 = field2.get(obj2);
                                                obj4 = obj14 instanceof View ? (View) obj14 : null;
                                            } catch (Throwable th3) {
                                                obj4 = new ᛴᲇᛴᛶ(th3);
                                            }
                                            if (obj4 instanceof ᛴᲇᛴᛶ) {
                                                obj4 = null;
                                            }
                                            View view4 = (View) obj4;
                                            if (view4 != null) {
                                                arrayList.add(view4);
                                            }
                                            break;
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        view3 = (View) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList);
                                        if (superclass2.getName().equals("androidx.recyclerview.widget.RecyclerView$ViewHolder")) {
                                            view3 = (View) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList);
                                            if (view3 != null) {
                                                ᛵᛷ r10 = ᛵᛷ.ᛲᛲᛸᲈ;
                                                context = view3.getContext();
                                                r10.getClass();
                                                while (true) {
                                                    if (!(context instanceof ContextWrapper)) {
                                                        if (context instanceof Activity) {
                                                            activity = (Activity) context;
                                                        } else {
                                                            baseContext = ((ContextWrapper) context).getBaseContext();
                                                            if (baseContext != context) {
                                                                context = baseContext;
                                                            }
                                                        }
                                                        if (activity != null) {
                                                            if (!activity.getClass().getName().equals("com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity")) {
                                                                activity = null;
                                                            }
                                                            if (activity != null) {
                                                                ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                                r0 = ᛵᛷ.ᛳᛱᲈᛳ(activity);
                                                                if (r0 != null) {
                                                                    r0.ᛸᛲᛵᲁ = new WeakReference(obj8);
                                                                    parent = view3.getParent();
                                                                    while (true) {
                                                                        if (parent instanceof View) {
                                                                            view = (View) parent;
                                                                            superclass = view.getClass();
                                                                            while (true) {
                                                                                if (superclass != null) {
                                                                                    parent = view.getParent();
                                                                                } else if (!superclass.getName().equals("androidx.recyclerview.widget.RecyclerView")) {
                                                                                    superclass = superclass.getSuperclass();
                                                                                }
                                                                            }
                                                                        } else {
                                                                            view = null;
                                                                        }
                                                                    }
                                                                    if (view != null) {
                                                                        r0.ᛴᛱᛲᛵ = new WeakReference(view);
                                                                    }
                                                                    ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                                    if (view3 instanceof FrameLayout) {
                                                                        frameLayout = (FrameLayout) view3;
                                                                    } else {
                                                                        frameLayout = null;
                                                                    }
                                                                    if (frameLayout != null) {
                                                                        synchronized (r0.ᲇᛲᛲᛳ) {
                                                                            r3 = (ᛲᛴᲁᲁ) r0.ᲇᛲᛲᛳ.get(view3);
                                                                            if (r3 == null) {
                                                                                r3 = ᛵᛷ.ᛵᛸᛵᛴ(r0, frameLayout);
                                                                                r0.ᲇᛲᛲᛳ.put(view3, r3);
                                                                            }
                                                                            break;
                                                                        }
                                                                        r3.ᲇᛲᛲᛳ = str;
                                                                        r3.ᛸᛲᛵᲁ = obj3;
                                                                        ᛵᛷ.ᛶᛱᛸᛲ(r0, r3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (context instanceof Activity) {
                                                        activity = (Activity) context;
                                                    } else {
                                                        activity = null;
                                                    }
                                                    if (activity != null) {
                                                        if (!activity.getClass().getName().equals("com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity")) {
                                                            activity = null;
                                                        }
                                                        if (activity != null) {
                                                            ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                            r0 = ᛵᛷ.ᛳᛱᲈᛳ(activity);
                                                            if (r0 != null) {
                                                                r0.ᛸᛲᛵᲁ = new WeakReference(obj8);
                                                                parent = view3.getParent();
                                                                while (true) {
                                                                    if (parent instanceof View) {
                                                                        view = (View) parent;
                                                                        superclass = view.getClass();
                                                                        while (true) {
                                                                            if (superclass != null) {
                                                                                parent = view.getParent();
                                                                            } else if (!superclass.getName().equals("androidx.recyclerview.widget.RecyclerView")) {
                                                                                superclass = superclass.getSuperclass();
                                                                            }
                                                                        }
                                                                    } else {
                                                                        view = null;
                                                                    }
                                                                }
                                                                if (view != null) {
                                                                    r0.ᛴᛱᛲᛵ = new WeakReference(view);
                                                                }
                                                                ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                                if (view3 instanceof FrameLayout) {
                                                                    frameLayout = (FrameLayout) view3;
                                                                } else {
                                                                    frameLayout = null;
                                                                }
                                                                if (frameLayout != null) {
                                                                    synchronized (r0.ᲇᛲᛲᛳ) {
                                                                        r3 = (ᛲᛴᲁᲁ) r0.ᲇᛲᛲᛳ.get(view3);
                                                                        if (r3 == null) {
                                                                            r3 = ᛵᛷ.ᛵᛸᛵᛴ(r0, frameLayout);
                                                                            r0.ᲇᛲᛲᛳ.put(view3, r3);
                                                                        }
                                                                        r3.ᲇᛲᛲᛳ = str;
                                                                        r3.ᛸᛲᛵᲁ = obj3;
                                                                        ᛵᛷ.ᛶᛱᛸᛲ(r0, r3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                    }
                                }
                                if (view3 != null) {
                                    ᛵᛷ r11 = ᛵᛷ.ᛲᛲᛸᲈ;
                                    context = view3.getContext();
                                    r11.getClass();
                                    while (true) {
                                        if (!(context instanceof ContextWrapper)) {
                                            if (context instanceof Activity) {
                                                activity = (Activity) context;
                                            } else {
                                                baseContext = ((ContextWrapper) context).getBaseContext();
                                                if (baseContext != context) {
                                                    context = baseContext;
                                                }
                                            }
                                            if (activity != null) {
                                                if (!activity.getClass().getName().equals("com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity")) {
                                                    activity = null;
                                                }
                                                if (activity != null) {
                                                    ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                    r0 = ᛵᛷ.ᛳᛱᲈᛳ(activity);
                                                    if (r0 != null) {
                                                        r0.ᛸᛲᛵᲁ = new WeakReference(obj8);
                                                        parent = view3.getParent();
                                                        while (true) {
                                                            if (parent instanceof View) {
                                                                view = (View) parent;
                                                                superclass = view.getClass();
                                                                while (true) {
                                                                    if (superclass != null) {
                                                                        parent = view.getParent();
                                                                    } else if (!superclass.getName().equals("androidx.recyclerview.widget.RecyclerView")) {
                                                                        superclass = superclass.getSuperclass();
                                                                    }
                                                                }
                                                            } else {
                                                                view = null;
                                                            }
                                                        }
                                                        if (view != null) {
                                                            r0.ᛴᛱᛲᛵ = new WeakReference(view);
                                                        }
                                                        ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                        if (view3 instanceof FrameLayout) {
                                                            frameLayout = (FrameLayout) view3;
                                                        } else {
                                                            frameLayout = null;
                                                        }
                                                        if (frameLayout != null) {
                                                            synchronized (r0.ᲇᛲᛲᛳ) {
                                                                r3 = (ᛲᛴᲁᲁ) r0.ᲇᛲᛲᛳ.get(view3);
                                                                if (r3 == null) {
                                                                    r3 = ᛵᛷ.ᛵᛸᛵᛴ(r0, frameLayout);
                                                                    r0.ᲇᛲᛲᛳ.put(view3, r3);
                                                                }
                                                                r3.ᲇᛲᛲᛳ = str;
                                                                r3.ᛸᛲᛵᲁ = obj3;
                                                                ᛵᛷ.ᛶᛱᛸᛲ(r0, r3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        if (context instanceof Activity) {
                                            activity = (Activity) context;
                                        } else {
                                            activity = null;
                                        }
                                        if (activity != null) {
                                            if (!activity.getClass().getName().equals("com.ss.android.ugc.aweme.archive.ArchiveInteractiveActivity")) {
                                                activity = null;
                                            }
                                            if (activity != null) {
                                                ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                r0 = ᛵᛷ.ᛳᛱᲈᛳ(activity);
                                                if (r0 != null) {
                                                    r0.ᛸᛲᛵᲁ = new WeakReference(obj8);
                                                    parent = view3.getParent();
                                                    while (true) {
                                                        if (parent instanceof View) {
                                                            view = (View) parent;
                                                            superclass = view.getClass();
                                                            while (true) {
                                                                if (superclass != null) {
                                                                    parent = view.getParent();
                                                                } else if (!superclass.getName().equals("androidx.recyclerview.widget.RecyclerView")) {
                                                                    superclass = superclass.getSuperclass();
                                                                }
                                                            }
                                                        } else {
                                                            view = null;
                                                        }
                                                    }
                                                    if (view != null) {
                                                        r0.ᛴᛱᛲᛵ = new WeakReference(view);
                                                    }
                                                    ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                                                    if (view3 instanceof FrameLayout) {
                                                        frameLayout = (FrameLayout) view3;
                                                    } else {
                                                        frameLayout = null;
                                                    }
                                                    if (frameLayout != null) {
                                                        synchronized (r0.ᲇᛲᛲᛳ) {
                                                            r3 = (ᛲᛴᲁᲁ) r0.ᲇᛲᛲᛳ.get(view3);
                                                            if (r3 == null) {
                                                                r3 = ᛵᛷ.ᛵᛸᛵᛴ(r0, frameLayout);
                                                                r0.ᲇᛲᛲᛳ.put(view3, r3);
                                                            }
                                                            r3.ᲇᛲᛲᛳ = str;
                                                            r3.ᛸᛲᛵᲁ = obj3;
                                                            ᛵᛷ.ᛶᛱᛸᛲ(r0, r3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return r8;
            case 7:
                return ᛸᛲᛵᲁ(obj);
            case 8:
                return ᛲᛲᛸᲈ(obj);
            case 9:
                return ((Class) obj).getSuperclass();
            case 10:
                return ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(((Class) obj).getDeclaredFields());
            case 11:
                return Boolean.valueOf(Modifier.isStatic(((Field) obj).getModifiers()));
            case 12:
                ᲀᛶᲀᛶ r12 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r13 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {
                    Integer num3 = (Integer) ᛲᛴᛷᛶ.ᲁᲈᲁᛶ.get();
                    if ((num3 != null ? num3.intValue() : 0) > 0) {
                        Object obj15 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r12.ᲈᛵᲇᛶ);
                        Number number3 = obj15 instanceof Number ? (Number) obj15 : null;
                        if (number3 != null) {
                            long jLongValue = number3.longValue();
                            if (jLongValue > 0) {
                                r12.ᲇᛲᛲᛳ = String.valueOf(jLongValue);
                            }
                        }
                    }
                }
                return r13;
            case 13:
                ᲀᛶᲀᛶ r14 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r15 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {
                    Object obj16 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r14.ᲈᛵᲇᛶ);
                    Number number4 = obj16 instanceof Number ? (Number) obj16 : null;
                    if (number4 != null) {
                        long jLongValue2 = number4.longValue();
                        if (jLongValue2 > 0) {
                            r14.ᲇᛲᛲᛳ = String.valueOf(jLongValue2);
                        }
                    }
                }
                return r15;
            case 14:
                return ((Class) obj).getSuperclass();
            case 15:
                return Boolean.valueOf(!((Class) obj).equals(Object.class));
            case 16:
                return ᲁᲇᲁᲈ.ᲁᛱᲀᲈ(((Class) obj).getDeclaredFields());
            case 17:
                Object obj17 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                if (obj17 != null) {
                    int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r16 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj17);
                    ((ᛷᛵᲁᛶ) r16.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᲈᛳᛳᛲ r17 = r16.ᛵᲇᛴᲇ();
                    r17.ᲁᲈᲁᛶ = "android.widget.FrameLayout";
                    ᲀᛱᲀᲈ r18 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r17.ᛶᛴᛵᲁ());
                    if (r18 != null) {
                        view2 = (View) r18.ᛵᛸᛵᛴ();
                    } else {
                        view2 = null;
                    }
                } else {
                    view2 = null;
                }
                boolean z3 = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                ᲈᛵᛵᲇ.ᲁᛱᲀᲈ = view2 != null ? Integer.valueOf(view2.getId()) : null;
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 18:
                ᲀᛲᲁᛸ r19 = (ᲀᛲᲁᛸ) obj;
                ArrayList arrayList2 = r19.ᲈᛵᲇᛶ;
                View view5 = (View) r19.ᛶᛴᛵᲁ;
                Integer num4 = ᲈᛵᛵᲇ.ᲁᛱᲀᲈ;
                if (num4 != null && view5.getId() == num4.intValue() && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(arrayList2.get(0), Float.valueOf(1.0f))) {
                    arrayList2.set(0, Float.valueOf(ᛷᛸᛵᛴ.ᛲᲈᛷᛳ(ᛷᛸᛵᛴ.ᛶᛴᛵᲁ)));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 19:
                ((ᲀᛶᲀᛶ) obj).ᲇᛲᛲᛳ = Boolean.TRUE;
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 20:
                ((ᲇᲀᛲᛲ) obj).ᛶᛴᛵᲁ(new ᲈᲈᛶᛱ((byte) 11));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 21:
                ᲀᛶᲀᛶ r20 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r21 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                if (r20.ᲇᛲᛲᛳ == null) {
                    ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                    int i4 = ᛳᛵᛵᛵ.ᲁᛱᲀᲈ();
                    if (i4 != 0 && (topActivity = ActivityStack.getTopActivity()) != null) {
                        Configuration configuration = topActivity.getResources().getConfiguration();
                        if (configuration.orientation == 1 && configuration.screenWidthDp < 600 && configuration.smallestScreenWidthDp < 600 && !topActivity.isInMultiWindowMode()) {
                            try {
                                WindowMetrics currentWindowMetrics = topActivity.getWindowManager().getCurrentWindowMetrics();
                                Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                                objValueOf2 = Integer.valueOf((currentWindowMetrics.getBounds().height() - insets.top) - insets.bottom);
                            } catch (Throwable th4) {
                                objValueOf2 = new ᛴᲇᛴᛶ(th4);
                            }
                            boolean z4 = objValueOf2 instanceof ᛴᲇᛴᛶ;
                            Object obj18 = objValueOf2;
                            if (z4) {
                                obj18 = 0;
                            }
                            int iIntValue3 = ((Number) obj18).intValue();
                            Object obj19 = obj18;
                            if (iIntValue3 <= 0) {
                                obj19 = null;
                            }
                            Integer num5 = (Integer) obj19;
                            if (num5 != null) {
                                iIntValue = num5.intValue();
                            } else {
                                View viewFindViewById = topActivity.findViewById(R.id.content);
                                if (viewFindViewById != null) {
                                    int height = viewFindViewById.getHeight();
                                    Integer numValueOf = Integer.valueOf(height);
                                    if (height > 0) {
                                        num = numValueOf;
                                    }
                                }
                                iIntValue = num != null ? num.intValue() : topActivity.getResources().getDisplayMetrics().heightPixels;
                            }
                            long j = iIntValue;
                            lValueOf = Long.valueOf(ᛲᛸᛸᛲ.ᲇᛸᛵᛶ((((long) i4) * j) / 100, 1L, j));
                        }
                    }
                    if (lValueOf != null) {
                        r20.ᲇᛲᛲᛳ = Long.valueOf(lValueOf.longValue());
                    }
                    break;
                }
                return r21;
            case 22:
                ᲀᛶᲀᛶ r22 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r23 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj20 = r22.ᛶᛴᛵᲁ;
                if (obj20 != null) {
                    ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                    Field field3 = (Field) ᛳᛵᛵᛵ.ᲁᛱᲇᛳ.getValue();
                    if (field3 != null) {
                        Object obj21 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r22.ᲈᛵᲇᛶ);
                        if (obj21 != null) {
                            if (!field3.getDeclaringClass().isInstance(obj21)) {
                                obj21 = null;
                            }
                            if (obj21 != null) {
                                Object obj22 = field3.get(obj21);
                                File file = obj22 instanceof File ? (File) obj22 : null;
                                if (file != null) {
                                    ᛳᛵᛵᛵ.ᲁᲈᛳᛸ.put(obj20, file);
                                }
                            }
                        }
                    } else {
                        boolean z5 = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                        ᲈᛵᛵᲇ.ᛵᛱᛲᛴ = new WeakReference(obj20);
                    }
                    ViewGroup viewGroup = (ViewGroup) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj20, "com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView");
                    if (viewGroup != null) {
                        int i5 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                        View view6 = ᛴᛵᛲᲈ.ᛲᛲᛸᲈ(viewGroup, "content_layout");
                        if (view6 == null) {
                            view6 = (View) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(viewGroup, "android.widget.LinearLayout");
                        }
                        ViewParent parent2 = view6 != null ? view6.getParent() : null;
                        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                        if (viewGroup2 != null) {
                            View viewFindViewWithTag = viewGroup2.findViewWithTag("comment_audio_replace");
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            byte b = 8;
                            if (((Boolean) ᛷᛸᛵᛴ.ᛵᲇᛳᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[145])).booleanValue()) {
                                if (viewFindViewWithTag != null) {
                                    r1 = ᛸᛴᲇ.ᲀᛵᛵᲁ(viewFindViewWithTag);
                                } else {
                                    ᛴᲁᲀᛱ r24 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                                    Context context2 = viewGroup.getContext();
                                    r24.getClass();
                                    ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                                    r1 = ᛸᛴᲇ.ᲀᛵᛵᲁ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062492, viewGroup2, false));
                                    LinearLayout linearLayout = (LinearLayout) r1.ᛲᛲᛸᲈ;
                                    linearLayout.setTag("comment_audio_replace");
                                    viewGroup2.addView(linearLayout);
                                }
                                ImageView imageView = (ImageView) r1.ᲁᲈᲁᛶ;
                                ((LinearLayout) r1.ᛲᛲᛸᲈ).setVisibility(0);
                                WeakReference weakReference = new WeakReference(obj20);
                                if (field3 != null) {
                                    ᛳᛵᛵᛵ.ᛷᲈᛸᲀ.put(imageView, weakReference);
                                }
                                imageView.setOnClickListener(new ᛲᛲᛸᲈ(field3, weakReference, b));
                            } else if (viewFindViewWithTag != null) {
                                viewFindViewWithTag.setVisibility(8);
                            }
                        } else if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, "评论语音替换入口未注入：未找到语音预览同行容器", -940568317792256L) != 0) {
                            int length = "评论语音替换入口未注入：未找到语音预览同行容器".length();
                            while (i < length) {
                                int i6 = i + 2000;
                                if (i6 > length) {
                                    i6 = length;
                                }
                                String strSubstring = "评论语音替换入口未注入：未找到语音预览同行容器".substring(i, i6);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i = i6;
                            }
                        }
                    }
                }
                return r23;
            case 23:
                ᛲᛱᛴᲀ r25 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛳᛵᛵᛵ r26 = ᛳᛵᛵᛵ.ᛲᛲᛸᲈ;
                Object obj23 = ((ᲀᛶᲀᛶ) obj).ᛶᛴᛵᲁ;
                r26.getClass();
                File file2 = (File) ᛳᛲᛴᲀ.ᛸᛲᛵᲁ(obj23, "java.io.File");
                if (file2 != null) {
                    boolean z6 = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
                    ᲈᛵᛵᲇ.ᛷᲀᛴᛱ = file2.getAbsolutePath();
                }
                return r25;
            case 24:
                ᲀᛶᲀᛶ r27 = (ᲀᛶᲀᛶ) obj;
                ᛲᛱᛴᲀ r28 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                Object obj24 = r27.ᲇᛲᛲᛳ;
                View view7 = obj24 instanceof View ? (View) obj24 : null;
                if (view7 != null) {
                    Object obj25 = ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, r27.ᲈᛵᲇᛶ);
                    WeakReference weakReference2 = obj25 != null ? new WeakReference(obj25) : null;
                    Map map = ᛳᛵᛵᛵ.ᛷᲈᛸᲀ;
                    if (weakReference2 != null) {
                        map.put(view7, weakReference2);
                    } else {
                        map.remove(view7);
                    }
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (ᛷᛸᛵᛴ.ᲁᛵᛵᛶ()) {
                        Object obj26 = r27.ᛶᛴᛵᲁ;
                        view7.setOnLongClickListener(new ᛷᛳᛸᛲ(weakReference2, obj26 != null ? new WeakReference(obj26) : null, true ? 1 : 0));
                    }
                }
                return r28;
            case 25:
                ((ᲇᲀᛲᛲ) obj).ᲈᛵᲇᛶ(new ᲈᲈᛶᛱ((byte) 12));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 26:
                ᲇᲀᛲᛲ r29 = (ᲇᲀᛲᛲ) obj;
                r29.ᲈᛵᲇᛶ(new ᲈᲈᛶᛱ((byte) 18));
                r29.ᛶᛴᛵᲁ(new ᲈᲈᛶᛱ((byte) 19));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 27:
                Object obj27 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(((ᲀᛲᲁᛸ) obj).ᲈᛵᲇᛶ);
                Boolean bool = obj27 instanceof Boolean ? (Boolean) obj27 : null;
                if (bool != null ? bool.booleanValue() : true) {
                    ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                    ᛳᛵᛵᛵ.ᛷᲀᛴᛱ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 28:
                ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                ᛳᛵᛵᛵ.ᛵᛱᛲᛴ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛷᲈᛱᲈ) ᲁᲇᲇᛵ.ᛸᛲᛵᲁ.getValue(), new ᛷᛵᲇᛸ(2, null));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
