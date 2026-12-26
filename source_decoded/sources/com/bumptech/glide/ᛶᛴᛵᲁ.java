package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import yyds.ᛱᛲᲇᛶ;
import yyds.ᛱᛵᲀᛸ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᛸᲈ;
import yyds.ᛱᲁᲀᲈ;
import yyds.ᛲᛸᛲᲈ;
import yyds.ᛳᛲᛵᲁ;
import yyds.ᛴᛳᛶᲇ;
import yyds.ᛵᛵᛱᲈ;
import yyds.ᛶᛲᛲᛶ;
import yyds.ᛶᛸᲀᲀ;
import yyds.ᛶᲀᲇᛶ;
import yyds.ᛷᛲᛴᛲ;
import yyds.ᛷᛲᛴᛵ;
import yyds.ᛷᛵᛳᛱ;
import yyds.ᛷᛵᛷᛳ;
import yyds.ᛷᲇᛸᛳ;
import yyds.ᛸᛶᛵᲀ;
import yyds.ᲀᛳᛱᛵ;
import yyds.ᲀᛵᛴᛶ;
import yyds.ᲁᛳᲀᛸ;
import yyds.ᲁᛸᛳᛴ;
import yyds.ᲁᛸᲈᲁ;
import yyds.ᲇᛷᛴᛴ;
import yyds.ᲈᲀᛴᲁ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛵᲁ implements ComponentCallbacks2 {
    public static volatile ᛶᛴᛵᲁ ᛶᛲᲁᲀ;
    public static volatile boolean ᲁᛱᲇᛳ;
    public final ᛷᲇᛸᛳ ᛲᛲᛸᲈ;
    public final ᲇᛷᛴᛴ ᛴᛱᛲᛵ;
    public final ᛶᲀᲇᛶ ᛷᲈᛸᲀ;
    public final ᛶᛸᲀᲀ ᛸᛳᛱᛷ;
    public final ᲁᛸᛳᛴ ᲀᛵᛵᲁ;
    public final ArrayList ᲁᲈᛳᛸ = new ArrayList();
    public final ᛱᲁᲀᲈ ᲁᲈᲁᛶ;

    public ᛶᛴᛵᲁ(Context context, ᛱᛸᲈ r3, ᛷᲇᛸᛳ r4, ᲇᛷᛴᛴ r5, ᛶᛸᲀᲀ r6, ᲁᛸᛳᛴ r7, ᛶᲀᲇᛶ r8, ᛲᛸᛲᲈ r9, ᛷᛲᛴᛲ r10, List list, ArrayList arrayList, ᛷᛵᛷᛳ r13, ᛷᛲᛴᛵ r14) {
        this.ᛴᛱᛲᛵ = r5;
        this.ᛸᛳᛱᛷ = r6;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲀᛵᛵᲁ = r7;
        this.ᛷᲈᛸᲀ = r8;
        if (((Map) r14.ᛲᛲᛸᲈ).get(ᛱᛵᲀᛸ.class) == null) {
            this.ᲁᲈᲁᛶ = new ᛱᲁᲀᲈ(context, r6, new ᛶᛲᛲᛶ(this, arrayList, r13), new ᲁᛳᲀᛸ((byte) 4), r9, r10, list, r3, r14);
        } else {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            throw null;
        }
    }

    public static ᛶᛴᛵᲁ ᛶᛴᛵᲁ(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (ᛶᛲᲁᲀ == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (ᛶᛴᛵᲁ.class) {
                if (ᛶᛲᲁᲀ == null) {
                    if (ᲁᛱᲇᛳ) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    ᲁᛱᲇᛳ = true;
                    try {
                        ᲇᛲᛲᛳ(context, generatedAppGlideModule);
                        ᲁᛱᲇᛳ = false;
                    } catch (Throwable th) {
                        ᲁᛱᲇᛳ = false;
                        throw th;
                    }
                }
            }
        }
        return ᛶᛲᲁᲀ;
    }

    public static ᛵᛵᛱᲈ ᛸᛲᛵᲁ(Context context) {
        return ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context);
    }

    public static void ᲇᛲᛲᛳ(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        ᛷᛲᛴᛲ r9 = new ᛷᛲᛴᛲ(0);
        ᲀᛳᛱᛵ r2 = new ᲀᛳᛱᛵ((byte) 0);
        ᛲᛸᛲᲈ r8 = new ᛲᛸᛲᲈ((byte) 3);
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        ᛳᛲᛵᲁ.ᲈᛴᛱᲇ(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e);
            }
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return;
        }
        byte b = 1;
        ᛴᛳᛶᲇ r0 = new ᛴᛳᛶᲇ(b);
        if (ᛷᛵᛳᛱ.ᛲᛲᛸᲈ == 0) {
            ᛷᛵᛳᛱ.ᛲᛲᛸᲈ = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i = ᛷᛵᛳᛱ.ᛲᛲᛸᲈ;
        ᲁᛸᲈᲁ r5 = new ᲁᛸᲈᲁ(r0, "source", false);
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ᛷᛵᛳᛱ r1 = new ᛷᛵᛳᛱ(new ThreadPoolExecutor(i, i, 0L, timeUnit, priorityBlockingQueue, r5));
        ᛷᛵᛳᛱ r10 = new ᛷᛵᛳᛱ(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new ᲁᛸᲈᲁ(new ᛴᛳᛶᲇ(b), "disk-cache", true)));
        if (ᛷᛵᛳᛱ.ᛲᛲᛸᲈ == 0) {
            ᛷᛵᛳᛱ.ᛲᛲᛸᲈ = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i2 = ᛷᛵᛳᛱ.ᛲᛲᛸᲈ >= 4 ? 2 : 1;
        ᛷᛵᛳᛱ r6 = new ᛷᛵᛳᛱ(new ThreadPoolExecutor(i2, i2, 0L, timeUnit, new PriorityBlockingQueue(), new ᲁᛸᲈᲁ(new ᛴᛳᛶᲇ(b), "animation", true)));
        ᛸᛶᛵᲀ r7 = new ᛸᛶᛵᲀ(new ᲈᲀᛴᲁ(applicationContext));
        ᛶᲀᲇᛶ r11 = new ᛶᲀᲇᛶ((byte) 25);
        int i3 = r7.ᛶᛴᛵᲁ;
        ᲇᛷᛴᛴ r12 = i3 > 0 ? new ᛱᛲᲇᛶ(i3) : new ᛶᲀᲇᛶ((byte) 20);
        ᛶᛸᲀᲀ r13 = new ᛶᛸᲀᲀ(r7.ᲇᛲᛲᛳ);
        ᛷᲇᛸᛳ r14 = new ᛷᲇᛸᛳ(r7.ᲈᛵᲇᛶ);
        ᛶᛴᛵᲁ r3 = new ᛶᛴᛵᲁ(applicationContext, new ᛱᛸᲈ(r14, new ᛷᛲᛴᛵ(applicationContext), r10, r1, new ᛷᛵᛳᛱ(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, timeUnit, new SynchronousQueue(), new ᲁᛸᲈᲁ(new ᛴᛳᛶᲇ(b), "source-unlimited", false))), r6), r14, r12, r13, new ᲁᛸᛳᛴ(), r11, r8, r9, Collections.EMPTY_LIST, arrayList, generatedAppGlideModule, new ᛷᛲᛴᛵ(r2));
        applicationContext.registerComponentCallbacks(r3);
        ᛶᛲᲁᲀ = r3;
    }

    public static ᛵᛵᛱᲈ ᲇᛸᛵᛶ(View view) {
        ᲁᛸᛳᛴ r0 = ᲈᛵᲇᛶ(view.getContext());
        r0.getClass();
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return r0.ᲈᛵᲇᛶ(view.getContext().getApplicationContext());
        }
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activity = ᲁᛸᛳᛴ.ᛶᛴᛵᲁ(view.getContext());
        if (activity == null) {
            return r0.ᲈᛵᲇᛶ(view.getContext().getApplicationContext());
        }
        if (!(activity instanceof FragmentActivity)) {
            return r0.ᲈᛵᲇᛶ(view.getContext().getApplicationContext());
        }
        r0.ᲈᛵᲇᛶ.clear();
        throw null;
    }

    public static ᲁᛸᛳᛴ ᲈᛵᲇᛶ(Context context) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return ᛶᛴᛵᲁ(context).ᲀᛵᛵᲁ;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ᲀᛵᛴᛶ.ᛴᛱᛲᛵ();
        this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ(0L);
        this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ();
        ᛶᛸᲀᲀ r3 = this.ᛸᛳᛱᛷ;
        synchronized (r3) {
            r3.ᲈᛵᲇᛶ(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j;
        ᲀᛵᛴᛶ.ᛴᛱᛲᛵ();
        synchronized (this.ᲁᲈᛳᛸ) {
            Iterator it = this.ᲁᲈᛳᛸ.iterator();
            while (it.hasNext()) {
                ((ᛵᛵᛱᲈ) it.next()).getClass();
            }
        }
        ᛷᲇᛸᛳ r1 = this.ᛲᛲᛸᲈ;
        r1.getClass();
        if (i >= 40) {
            r1.ᲇᛸᛵᛶ(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (r1) {
                j = r1.ᲈᛵᲇᛶ;
            }
            r1.ᲇᛸᛵᛶ(j / 2);
        }
        this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(i);
        ᛶᛸᲀᲀ r8 = this.ᛸᛳᛱᛷ;
        synchronized (r8) {
            if (i >= 40) {
                synchronized (r8) {
                    try {
                        r8.ᲈᛵᲇᛶ(0);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (i >= 20 || i == 15) {
                r8.ᲈᛵᲇᛶ(r8.ᲇᛸᛵᛶ / 2);
            }
        }
    }
}
