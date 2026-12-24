package yyds;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.app.CustomRecyclerView;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛷᛷᲈ implements ᛷᛵᲇᛴ {
    public static Boolean ᲁᲈᛳᛸ;
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛷᲈᛸᲀ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;

    public ᛲᛷᛷᲈ(Layout layout) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᛲᛲᛸᲈ = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(((Layout) this.ᛲᛲᛸᲈ).getText(), '\n', length, 4);
            length = i < 0 ? ((Layout) this.ᛲᛲᛸᲈ).getText().length() : i + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.ᛲᛲᛸᲈ).getText().length());
        this.ᲁᲈᲁᛶ = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.ᛸᛳᛱᛷ = arrayList2;
        this.ᲀᛵᛵᲁ = new boolean[((ArrayList) this.ᲁᲈᲁᛶ).size()];
        ((ArrayList) this.ᲁᲈᲁᛶ).size();
    }

    public static void ᛶᛲᲁᲀ(Activity activity, List list, ᛸᛴᲀᲈ r5, ᛴᛳᛳᛵ r6, ᛶᲈᛴᛳ r7) {
        char c;
        if (list.isEmpty()) {
            r7.run();
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                c = 1;
                break;
            } else if (((ᲁᛱᛴᛵ) it.next()).ᲁᲈᲁᛶ(activity) != 1) {
                c = 2;
                break;
            }
        }
        r6.getClass();
        ᲇᛱᛳᛶ r1 = new ᲇᛱᛳᛶ(r6, activity, list, r7);
        ᲁᲇᛷᲀ r3 = c == 1 ? new ᛲᛸᛶᛳ() : new ᲇᲀᛸᲀ();
        int i = ᛸᲇᛳᲈ.ᛶᛴᛵᲁ(65535);
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", i);
        if (list instanceof ArrayList) {
            bundle.putParcelableArrayList("request_permissions", (ArrayList) list);
        } else {
            bundle.putParcelableArrayList("request_permissions", new ArrayList<>(list));
        }
        r3.setArguments(bundle);
        r3.setRetainInstance(true);
        r3.ᲈᛵᲇᛶ().ᛶᛴᛵᲁ = true;
        r3.ᲈᛵᲇᛶ().ᛴᛱᛲᛵ = r1;
        FragmentManager fragmentManager = (FragmentManager) r5.ᛲᛲᛸᲈ;
        if (fragmentManager != null) {
            fragmentManager.beginTransaction().add(r3, r3.toString()).commitAllowingStateLoss();
        }
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case 2:
                break;
        }
        return (LinearLayout) this.ᛲᛲᛸᲈ;
    }

    public final void ᛲᛲᛸᲈ(String str, String str2) {
        ((ᲇᛳᛵᛶ) this.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ(str, str2);
    }

    public final void ᛴᛱᛲᛵ() {
        Activity activity = (Activity) this.ᛲᛲᛸᲈ;
        ArrayList<ᲁᛱᛴᛵ> arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        if (ᲈᲀᛳᛷ.ᛵᛷᛶ(activity)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (ᲁᛱᛴᛵ r4 : arrayList) {
            if (r4.ᲁᲈᛳᛸ(activity, false)) {
                arrayList2.add(r4);
            } else {
                arrayList3.add(r4);
            }
        }
        ((ᛶᲀᛸᛲ) this.ᛷᲈᛸᲀ).ᛴᛱᛲᛵ(arrayList3);
        ᛸᛳᛸᛴ.ᛶᛴᛵᲁ.postDelayed(new ᛷᛲᛴ(activity, (byte) 2), 100L);
    }

    public final ᛴᛴᲀᛳ ᛶᛴᛵᲁ(ᲁᛱᛶᛸ r8, ᛷᛲᲁᛶ r9) {
        int i;
        int i2;
        int i3;
        ᛷᛷᛳᛸ r0 = new ᛷᛷᛳᛸ();
        r0.ᛴᛱᛲᛵ = -1;
        synchronized (this.ᛲᛲᛸᲈ) {
            Throwable th = (Throwable) this.ᲁᲈᲁᛶ;
            if (th != null) {
                r8.ᲈᛵᲇᛶ(th);
                return ᛶᲀᲇᛶ.ᛵᲇᛴᲇ;
            }
            ᲁᛳᛸᛷ r2 = (ᲁᛳᛸᛷ) this.ᛸᛳᛱᛷ;
            do {
                i = r2.get();
                i2 = i + 1;
            } while (!r2.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            r0.ᛴᛱᛲᛵ = (i2 >>> 27) & 15;
            ((ᛸᛱᛴᛸ) this.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ(r8);
            if (z) {
                try {
                    r9.ᲈᛵᲇᛶ();
                } catch (Throwable th2) {
                    synchronized (this.ᛲᛲᛸᲈ) {
                        if (((Throwable) this.ᲁᲈᲁᛶ) == null) {
                            this.ᲁᲈᲁᛶ = th2;
                            ᛸᛱᛴᛸ r3 = (ᛸᛱᛴᛸ) this.ᲀᛵᛵᲁ;
                            Object[] objArr = r3.ᛶᛴᛵᲁ;
                            int i4 = r3.ᲈᛵᲇᛶ;
                            for (int i5 = 0; i5 < i4; i5++) {
                                ((ᲁᛱᛶᛸ) objArr[i5]).ᲈᛵᲇᛶ(th2);
                            }
                            ((ᛸᛱᛴᛸ) this.ᲀᛵᛵᲁ).ᛸᛲᛵᲁ();
                            ᲁᛳᛸᛷ r10 = (ᲁᛳᛸᛷ) this.ᛸᛳᛱᛷ;
                            do {
                                i3 = r10.get();
                            } while (!r10.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                        }
                    }
                }
            }
            return new ᲇᛱᛳᛶ(new ᛱᛴᛴᛵ(r8, this, r0, (byte) 1));
        }
    }

    public final synchronized CompletableFuture ᛷᲈᛸᲀ(String str, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328360914948096L);
        ᛶᛲᛲᛸ r0 = (ᛶᛲᛲᛸ) ((ᛶᛴᛱᛳ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(str);
        if (r0 != null) {
            CompletableFuture completableFutureCompletedFuture = CompletableFuture.completedFuture(r0);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328395274686464L);
            return completableFutureCompletedFuture;
        }
        ᛷᛳᲇᲀ r1 = (ᛷᛳᲇᲀ) ((LinkedHashMap) this.ᛷᲈᛸᲀ).get(str);
        if (r1 != null && (!z || !((ThreadPoolExecutor) this.ᛸᛳᛱᛷ).remove(r1))) {
            return r1.ᛲᛲᛸᲈ;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) (z ? this.ᲀᛵᛵᲁ : this.ᛸᛳᛱᛷ);
        if (r1 == null) {
            r1 = new ᛷᛳᲇᲀ(this, str);
        }
        ((LinkedHashMap) this.ᛷᲈᛸᲀ).put(str, r1);
        if (threadPoolExecutor.getQueue().remainingCapacity() == 0) {
            Runnable runnablePoll = threadPoolExecutor.getQueue().poll();
            ᛷᛳᲇᲀ r6 = runnablePoll instanceof ᛷᛳᲇᲀ ? (ᛷᛳᲇᲀ) runnablePoll : null;
            if (r6 != null) {
                ᛲᛷᛷᲈ r2 = r6.ᲁᲈᲁᛶ;
                synchronized (r2) {
                    ((LinkedHashMap) r2.ᛷᲈᛸᲀ).remove(r6.ᛴᛱᛲᛵ, r6);
                }
                r6.ᛲᛲᛸᲈ.complete(null);
            }
        }
        threadPoolExecutor.execute(r1);
        return r1.ᛲᛲᛸᲈ;
    }

    public final float ᛸᛲᛵᲁ(int i, boolean z) {
        Layout layout = (Layout) this.ᛲᛲᛸᲈ;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public final void ᛸᛳᛱᛷ(String str, ᛴᲇᛴᲇ r4) {
        if (str.length() <= 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("method.isEmpty() == true");
            return;
        }
        if (r4 == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("method ", str, " must have a request body."));
                return;
            }
        } else if (!ᛶᛵᲈ.ᛸᛴᲈᛳ(str)) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("method ", str, " must not have a request body."));
            return;
        }
        this.ᲁᲈᲁᛶ = str;
        this.ᲀᛵᛵᲁ = r4;
    }

    public final void ᲀᛵᛵᲁ(String str) {
        ((ᲇᛳᛵᛶ) this.ᛸᛳᛱᛷ).ᲇᛸᛵᛶ(str);
    }

    public final void ᲁᛱᲇᛳ(String str) {
        if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        ᲁᛳᲇ r0 = new ᲁᛳᲇ();
        r0.ᲇᛸᛵᛶ(null, str);
        this.ᛲᛲᛸᲈ = r0.ᲈᛵᲇᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void ᲁᲈᛳᛸ(ᛶᲀᛸᛲ r24) {
        Throwable th;
        Activity activity;
        int rotation;
        int rotation2;
        List list;
        int iIntValue;
        ᲁᲁᲁᛷ r2;
        ᲁᲁᲁᛷ r5;
        ?? declaredField;
        Context context = (Context) this.ᲁᲈᲁᛶ;
        ᛱᲇᛵ r3 = (ᛱᲇᛵ) this.ᛸᛳᛱᛷ;
        byte b = 25;
        if (r3 == null) {
            r3 = new ᛱᲇᛵ((byte) 25);
            this.ᛸᛳᛱᛷ = r3;
        }
        ᛱᲇᛵ r8 = r3;
        ᛴᛳᛳᛵ r4 = (ᛴᛳᛳᛵ) this.ᲀᛵᛵᲁ;
        if (r4 == null) {
            r4 = new ᛴᛳᛳᛵ(b);
            this.ᲀᛵᛵᲁ = r4;
        }
        ᛴᛳᛳᛵ r9 = r4;
        ArrayList<ᲁᛱᛴᛵ> arrayList = new ArrayList((ArrayList) this.ᛲᛲᛸᲈ);
        Context baseContext = context;
        while (true) {
            th = null;
            if (!(baseContext instanceof Activity)) {
                if (!(baseContext instanceof ContextWrapper) || (baseContext = ((ContextWrapper) baseContext).getBaseContext()) == null) {
                    activity = null;
                    break;
                }
            } else {
                activity = (Activity) baseContext;
                break;
            }
        }
        Boolean boolValueOf = (Boolean) this.ᛷᲈᛸᲀ;
        int i = 0;
        int i2 = 1;
        if (boolValueOf == null) {
            boolValueOf = ᲁᲈᛳᛸ;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
                ᲁᲈᛳᛸ = boolValueOf;
            }
            this.ᛷᲈᛸᲀ = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            if (activity == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The instance of the context must be an activity object");
                return;
            }
            if (activity.isFinishing()) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The activity has been finishing, please manually determine the status of the activity");
                return;
            }
            if (activity.isDestroyed()) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The activity has been destroyed, please manually determine the status of the activity");
                return;
            }
            String str = context.getApplicationInfo().sourceDir;
            AssetManager assets = context.getAssets();
            try {
                int i3 = context.getApplicationInfo().targetSdkVersion;
                Integer num = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            if (iIntValue != 0) {
                try {
                    r2 = ᛸᲁᲇᛱ.ᲈᛶᛱᛳ(context, iIntValue);
                    try {
                        if (ᲈᲀᛳᛷ.ᲈᛴᛱᲇ(context.getPackageName(), (String) r2.ᛲᛲᛸᲈ)) {
                            r5 = r2;
                        } else {
                            r5 = null;
                        }
                    } catch (IOException | XmlPullParserException e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                } catch (IOException | XmlPullParserException e5) {
                    e = e5;
                    r2 = null;
                }
            } else {
                r5 = null;
            }
            if (arrayList.isEmpty()) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("The requested permission cannot be empty");
                return;
            }
            for (ᲁᛱᛴᛵ r6 : arrayList) {
                Class<?> cls = r6.getClass();
                String name = cls.getName();
                try {
                    declaredField = r6.getClass().getDeclaredField("CREATOR");
                } catch (NoSuchFieldException e6) {
                    e6.printStackTrace();
                    declaredField = th;
                }
                if (declaredField == 0) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("This permission class does not define the CREATOR field");
                    return;
                }
                try {
                    Object obj = declaredField.get(th);
                    Throwable th2 = th;
                    if (!(obj instanceof Parcelable.Creator)) {
                        ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("The CREATOR field in this ", name, " is not of type "), Parcelable.Creator.class.getName());
                        return;
                    }
                    Type genericType = declaredField.getGenericType();
                    if (!(genericType instanceof ParameterizedType)) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The generic type defined for the CREATOR field in this ", name, " is empty"));
                        return;
                    }
                    Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
                    if (actualTypeArguments.length != 1) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The number of generics defined in the CREATOR field of this ", name, " can only be one"));
                        return;
                    }
                    Type type = actualTypeArguments[0];
                    if (!(type instanceof Class) || !cls.isAssignableFrom((Class) type)) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The generic type defined in the CREATOR field of this ", name, " is incorrect"));
                        return;
                    }
                    if (((Parcelable.Creator) obj).newArray(0) == null) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The newArray method of the CREATOR field in this ", name, " returns an empty value. This method cannot return an empty value"));
                        return;
                    }
                    int i4 = r6.ᛴᛱᛲᛵ(activity);
                    if (activity.getApplicationInfo().targetSdkVersion < i4) {
                        throw new IllegalStateException("Request \"" + r6.ᲀᛵᛵᲁ() + "\" permission, The targetSdkVersion SDK must be " + i4 + " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permission");
                    }
                    if (r5 != null) {
                        ArrayList arrayList2 = (ArrayList) r5.ᲁᲈᲁᛶ;
                        r6.ᲈᛵᲇᛶ(activity, arrayList, r5, arrayList2, ᲁᛱᛴᛵ.ᛸᛲᛵᲁ(r6.ᲀᛵᛵᲁ(), arrayList2));
                    }
                    r6.ᲇᛲᛲᛳ(activity, arrayList);
                    th = th2;
                } catch (Exception unused) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The CREATOR field in the ", name, " has an access exception. Please modify CREATOR field with \"public static final\""));
                    return;
                }
            }
        }
        Throwable th3 = th;
        if (ᲈᲀᛳᛷ.ᛵᛷᛶ(activity)) {
            return;
        }
        synchronized (ᲁᛲᲇᛳ.class) {
            int i5 = -1;
            while (true) {
                i5++;
                if (i5 >= arrayList.size()) {
                    break;
                }
                ᲁᛱᛴᛵ r7 = (ᲁᛱᛴᛵ) arrayList.get(i5);
                if (Build.VERSION.SDK_INT < r7.ᲇᛸᛵᛶ() && (list = r7.ᛲᛲᛸᲈ()) != null) {
                    ArrayList<ᲁᛱᛴᛵ> arrayList3 = (ArrayList) list;
                    if (arrayList3.isEmpty()) {
                        continue;
                    } else {
                        for (ᲁᛱᛴᛵ r10 : arrayList3) {
                            if (!ᲈᲀᛳᛷ.ᛸᛳᛱᛷ(arrayList, r10)) {
                                i5++;
                                arrayList.add(i5, r10);
                            }
                        }
                    }
                }
            }
        }
        if (ᲁᛲᲇᛳ.ᲈᛶᛱᛳ(context, arrayList)) {
            r24.ᛴᛱᛲᛵ(new ArrayList());
            return;
        }
        if (activity instanceof FragmentActivity) {
            throw th3;
        }
        ᛲᛷᛷᲈ r18 = new ᛲᛷᛷᲈ(activity, arrayList, new ᛸᛴᲀᲈ(activity, activity.getFragmentManager()), r8, r9, r24);
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        ArrayList arrayList5 = new ArrayList(arrayList.size());
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ᲁᛱᛴᛵ r11 = (ᲁᛱᛴᛵ) arrayList.get(i6);
            if (!ᲈᲀᛳᛷ.ᛸᛳᛱᛷ(arrayList5, r11)) {
                arrayList5.add(r11);
                if (r11.ᛲᛴᲁᛷ(activity) && !r11.ᲁᲈᛳᛸ(activity, true)) {
                    if (r11.ᲁᲈᲁᛶ(activity) == 2) {
                        arrayList4.add(ᲈᲀᛳᛷ.ᛶᛴᛵᲁ(r11));
                    } else {
                        String str2 = r11.ᛸᛳᛱᛷ();
                        if (TextUtils.isEmpty(str2)) {
                            arrayList4.add(ᲈᲀᛳᛷ.ᛶᛴᛵᲁ(r11));
                        } else {
                            int i7 = i6;
                            ?? arrayList6 = th3;
                            while (i7 < arrayList.size()) {
                                ᲁᛱᛴᛵ r12 = (ᲁᛱᛴᛵ) arrayList.get(i7);
                                if (ᲈᲀᛳᛷ.ᲁᲈᛳᛸ(r12.ᛸᛳᛱᛷ(), str2) && r12.ᛲᛴᲁᛷ(activity)) {
                                    arrayList6 = arrayList6;
                                    if (!r12.ᲁᲈᛳᛸ(activity, true)) {
                                        if (arrayList6 == 0) {
                                            arrayList6 = new ArrayList();
                                        }
                                        arrayList6.add(r12);
                                        if (!ᲈᲀᛳᛷ.ᛸᛳᛱᛷ(arrayList5, r12)) {
                                            arrayList5.add(r12);
                                        }
                                    }
                                }
                                i7++;
                                arrayList6 = arrayList6;
                            }
                            if (arrayList6 != 0 && !arrayList6.isEmpty() && !ᲁᛲᲇᛳ.ᲈᛶᛱᛳ(activity, arrayList6)) {
                                Iterator it = arrayList6.iterator();
                                while (it.hasNext()) {
                                    ((ᲁᛱᛴᛵ) it.next()).getClass();
                                }
                                if (!arrayList6.isEmpty()) {
                                    arrayList4.add(arrayList6);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList4.isEmpty()) {
            r18.ᛴᛱᛲᛵ();
            return;
        }
        Iterator it2 = arrayList4.iterator();
        ?? r13 = th3;
        while (it2.hasNext() && (r13 == 0 || r13.isEmpty())) {
            r13 = (List) it2.next();
        }
        if (r13 == 0 || r13.isEmpty()) {
            r18.ᛴᛱᛲᛵ();
            return;
        }
        Activity activity2 = (Activity) r18.ᛲᛲᛸᲈ;
        ᛸᛴᲀᲈ r21 = (ᛸᛴᲀᲈ) r18.ᛸᛳᛱᛷ;
        ᛴᛳᛳᛵ r22 = (ᛴᛳᛳᛵ) r18.ᲀᛵᛵᲁ;
        HashMap map = ᛵᛸᛸᲀ.ᛶᛴᛵᲁ;
        synchronized (ᛵᛸᛸᲀ.class) {
            if (activity2.getRequestedOrientation() == -1) {
                try {
                    int i8 = activity2.getResources().getConfiguration().orientation;
                    if (i8 == 1) {
                        Display display = activity2.getDisplay();
                        if (display != null && ((rotation = display.getRotation()) == 2 || rotation == 3)) {
                            i = 1;
                        }
                        i2 = i != 0 ? 9 : 1;
                        activity2.setRequestedOrientation(i2);
                        ᛵᛸᛸᲀ.ᛶᛴᛵᲁ.put(Integer.valueOf(activity2.hashCode()), Integer.valueOf(i2));
                    } else if (i8 == 2) {
                        Display display2 = activity2.getDisplay();
                        if (display2 == null || ((rotation2 = display2.getRotation()) != 2 && rotation2 != 3)) {
                            i2 = 0;
                        }
                        i = i2 != 0 ? 8 : 0;
                        activity2.setRequestedOrientation(i);
                        ᛵᛸᛸᲀ.ᛶᛴᛵᲁ.put(Integer.valueOf(activity2.hashCode()), Integer.valueOf(i));
                    }
                } catch (IllegalStateException e7) {
                    e7.printStackTrace();
                }
            }
        }
        ᛶᛲᲁᲀ(activity2, r13, r21, r22, new ᛶᲈᛴᛳ(r18, it2, activity2, r21, r22));
    }

    public final int ᲁᲈᲁᛶ(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.ᛲᛲᛸᲈ).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, 8192) < 0 || ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public final void ᲇᛲᛲᛳ(ᲀᛸᲁᛱ r5) {
        int i;
        synchronized (this.ᛲᛲᛸᲈ) {
            ᛸᛱᛴᛸ r1 = (ᛸᛱᛴᛸ) this.ᲀᛵᛵᲁ;
            this.ᲀᛵᛵᲁ = (ᛸᛱᛴᛸ) this.ᛷᲈᛸᲀ;
            this.ᛷᲈᛸᲀ = r1;
            ᲁᛳᛸᛷ r4 = (ᲁᛳᛸᛷ) this.ᛸᛳᛱᛷ;
            do {
                i = r4.get();
            } while (!r4.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
            int i2 = r1.ᲈᛵᲇᛶ;
            for (int i3 = 0; i3 < i2; i3++) {
                r5.ᲁᲈᲁᛶ(r1.ᛴᛱᛲᛵ(i3));
            }
            r1.ᛸᛲᛵᲁ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:64:0x0133  */
    public final float ᲇᛸᛵᛶ(int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        Bidi bidi;
        Bidi bidi2;
        char[] cArr;
        boolean z4;
        ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        Layout layout = (Layout) this.ᛲᛲᛸᲈ;
        if (!z2) {
            return ᛸᛲᛵᲁ(i, z);
        }
        int i3 = ᛳᲁᛲᲁ.ᲁᛱᲇᛳ(layout, i, z2);
        int lineStart = layout.getLineStart(i3);
        int lineEnd = layout.getLineEnd(i3);
        if (i != lineStart && i != lineEnd) {
            return ᛸᛲᛵᲁ(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return ᛸᛲᛵᲁ(i, z);
        }
        int i4 = ᛸᲁᛴᛵ.ᲇᛲᛲᛳ(arrayList, Integer.valueOf(i));
        int i5 = i4 < 0 ? -(i4 + 1) : i4 + 1;
        if (z2 && i5 > 0) {
            int i6 = i5 - 1;
            if (i == ((Number) arrayList.get(i6)).intValue()) {
                i5 = i6;
            }
        }
        boolean z5 = layout.getParagraphDirection(layout.getLineForOffset(i5 == 0 ? 0 : ((Number) arrayList.get(i5 + (-1))).intValue())) == -1;
        int i7 = ᲁᲈᲁᛶ(lineEnd, lineStart);
        int iIntValue = i5 == 0 ? 0 : ((Number) arrayList.get(i5 - 1)).intValue();
        int i8 = lineStart - iIntValue;
        int i9 = i7 - iIntValue;
        ArrayList arrayList2 = (ArrayList) this.ᛸᛳᛱᛷ;
        boolean[] zArr = (boolean[]) this.ᲀᛵᛵᲁ;
        if (zArr[i5]) {
            bidi2 = (Bidi) arrayList2.get(i5);
            i2 = -1;
        } else {
            int iIntValue2 = i5 == 0 ? 0 : ((Number) arrayList.get(i5 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i5)).intValue();
            int i10 = iIntValue3 - iIntValue2;
            char[] cArr2 = (char[]) this.ᛷᲈᛸᲀ;
            if (cArr2 == null || cArr2.length < i10) {
                cArr2 = new char[i10];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i10)) {
                i2 = -1;
                Bidi bidi3 = new Bidi(cArr2, 0, null, 0, i10, layout.getParagraphDirection(layout.getLineForOffset(i5 == 0 ? 0 : ((Number) arrayList.get(i5 + (-1))).intValue())) == -1 ? 1 : 0);
                z3 = true;
                if (bidi3.getRunCount() != 1) {
                    bidi = bidi3;
                }
                arrayList2.set(i5, bidi);
                zArr[i5] = z3;
                if (bidi != null) {
                    cArr = (char[]) this.ᛷᲈᛸᲀ;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.ᛷᲈᛸᲀ = cArr2;
                bidi2 = bidi;
            } else {
                z3 = true;
                i2 = -1;
            }
            bidi = null;
            arrayList2.set(i5, bidi);
            zArr[i5] = z3;
            if (bidi != null) {
                cArr = (char[]) this.ᛷᲈᛸᲀ;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.ᛷᲈᛸᲀ = cArr2;
            bidi2 = bidi;
        }
        Bidi bidiCreateLineBidi = bidi2 != null ? bidi2.createLineBidi(i8, i9) : null;
        if (bidiCreateLineBidi == null) {
            z4 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                ᛷᲁᛵ[] r7 = new ᛷᲁᛵ[runCount];
                for (int i11 = 0; i11 < runCount; i11++) {
                    r7[i11] = new ᛷᲁᛵ(bidiCreateLineBidi.getRunStart(i11) + lineStart, bidiCreateLineBidi.getRunLimit(i11) + lineStart, bidiCreateLineBidi.getRunLevel(i11) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i12 = 0; i12 < runCount2; i12++) {
                    bArr[i12] = (byte) bidiCreateLineBidi.getRunLevel(i12);
                }
                Bidi.reorderVisually(bArr, 0, r7, 0, runCount);
                if (i == lineStart) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= runCount) {
                            i13 = i2;
                            break;
                        }
                        if (r7[i13].ᛶᛴᛵᲁ == i) {
                            break;
                        }
                        i13++;
                    }
                    boolean z6 = (z || z5 == r7[i13].ᲇᛲᛲᛳ) ? !z5 : z5;
                    if (i13 == 0 && z6) {
                        return layout.getLineLeft(i3);
                    }
                    if (i13 != runCount - 1 || z6) {
                        return z6 ? layout.getPrimaryHorizontal(r7[i13 - 1].ᛶᛴᛵᲁ) : layout.getPrimaryHorizontal(r7[i13 + 1].ᛶᛴᛵᲁ);
                    }
                    return layout.getLineRight(i3);
                }
                int i14 = i > i7 ? ᲁᲈᲁᛶ(i, lineStart) : i;
                int i15 = 0;
                while (true) {
                    if (i15 >= runCount) {
                        i15 = i2;
                        break;
                    }
                    if (r7[i15].ᲈᛵᲇᛶ == i14) {
                        break;
                    }
                    i15++;
                }
                boolean z7 = (z || z5 == r7[i15].ᲇᛲᛲᛳ) ? z5 : !z5;
                if (i15 == 0 && z7) {
                    return layout.getLineLeft(i3);
                }
                if (i15 != runCount - 1 || z7) {
                    return z7 ? layout.getPrimaryHorizontal(r7[i15 - 1].ᲈᛵᲇᛶ) : layout.getPrimaryHorizontal(r7[i15 + 1].ᲈᛵᲇᛶ);
                }
                return layout.getLineRight(i3);
            }
            z4 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
        if (z || z5 == zIsRtlCharAt) {
            z5 = !z5 ? z4 : false;
        }
        return i == lineStart ? z5 : !z5 ? z4 : false ? layout.getLineLeft(i3) : layout.getLineRight(i3);
    }

    public final synchronized void ᲈᛵᲇᛶ(Object obj, String str, boolean z) {
        ((LinkedHashMap) this.ᛸᛳᛱᛷ).remove(str, obj);
        if (z) {
            if (((LinkedHashSet) this.ᲀᛵᛵᲁ).size() >= 128) {
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.ᲀᛵᛵᲁ;
                linkedHashSet.remove(ᲈᛴᛱᛵ.ᛲᲁᛷᛶ(linkedHashSet));
            }
            ((LinkedHashSet) this.ᲀᛵᛵᲁ).add(str);
        }
    }

    public ᛲᛷᛷᲈ(ᛶᛴᛱᛳ r19, ᛶᛴᛱᛳ r20) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328262130700288L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328292195471360L);
        this.ᛲᛲᛸᲈ = r19;
        this.ᲁᲈᲁᛶ = r20;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(4);
        byte b = 1;
        ᲇᛴᛵᛷ r8 = new ᲇᛴᛵᛷ(b);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 30L, timeUnit, arrayBlockingQueue, r8);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.ᛸᛳᛱᛷ = threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new ArrayBlockingQueue(1), new ᲇᛴᛵᛷ(b));
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        this.ᲀᛵᛵᲁ = threadPoolExecutor2;
        this.ᛷᲈᛸᲀ = new LinkedHashMap();
    }

    public ᛲᛷᛷᲈ(ThreadPoolExecutor threadPoolExecutor, ᛴᛲᛴᛲ r4) {
        this.ᛴᛱᛲᛵ = (byte) 5;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097231544881152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097270199586816L);
        this.ᛲᛲᛸᲈ = threadPoolExecutor;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = new LinkedHashMap();
        this.ᲀᛵᛵᲁ = new LinkedHashSet();
    }

    public ᛲᛷᛷᲈ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 8:
                this.ᛷᲈᛸᲀ = ᛴᛳᛳᛵ.ᛷᲈᛸᲀ;
                this.ᲁᲈᲁᛶ = "GET";
                this.ᛸᛳᛱᛷ = new ᲇᛳᛵᛶ((byte) 3);
                break;
            default:
                this.ᛲᛲᛸᲈ = new Object();
                this.ᛸᛳᛱᛷ = new ᲁᛳᛸᛷ(0);
                this.ᲀᛵᛵᲁ = new ᛸᛱᛴᛸ();
                this.ᛷᲈᛸᲀ = new ᛸᛱᛴᛸ();
                break;
        }
    }

    public /* synthetic */ ᛲᛷᛷᲈ(boolean z) {
        this.ᛴᛱᛲᛵ = (byte) 8;
    }

    public ᛲᛷᛷᲈ(LinearLayout linearLayout, Button button, Button button2, Button button3, Button button4, ImageView imageView, CustomRecyclerView customRecyclerView, TextView textView) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = button3;
        this.ᲀᛵᛵᲁ = button4;
        this.ᛷᲈᛸᲀ = textView;
    }

    public ᛲᛷᛷᲈ(Activity activity, ArrayList arrayList, ᛸᛴᲀᲈ r3, ᛱᲇᛵ r4, ᛴᛳᛳᛵ r5, ᛶᲀᛸᛲ r6) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = arrayList;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
    }

    public ᛲᛷᛷᲈ(Field field, Field field2, Field field3, Field field4) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231599596736512L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231651136344064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231694086017024L);
        this.ᛲᛲᛸᲈ = field;
        this.ᲁᲈᲁᛶ = field2;
        this.ᛸᛳᛱᛷ = field3;
        this.ᲀᛵᛵᲁ = field4;
        this.ᛷᲈᛸᲀ = new WeakHashMap();
    }

    public ᛲᛷᛷᲈ(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5) {
        this.ᛴᛱᛲᛵ = (byte) 9;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = linearLayout2;
        this.ᛸᛳᛱᛷ = linearLayout3;
        this.ᲀᛵᛵᲁ = linearLayout4;
        this.ᛷᲈᛸᲀ = linearLayout5;
    }

    public ᛲᛷᛷᲈ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᛲᛲᛸᲈ = new ArrayList();
        this.ᲁᲈᲁᛶ = context;
    }

    public ᛲᛷᛷᲈ(ᛲᲇᲀᛲ r2) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲀᛵᛵᲁ = ᛶᲁᲈᛴ.ᛶᛴᛵᲁ;
        this.ᛷᲈᛸᲀ = ᛴᛳᲇᛶ.ᛶᛴᛵᲁ;
    }
}
