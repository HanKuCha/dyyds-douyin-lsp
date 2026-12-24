package yyds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛴᲈᛸ implements ᛸᛴᲁ {
    public static final boolean ᲇᲀᛴᛸ = Log.isLoggable("GlideRequest", 2);
    public final Object ᛲᛲᛸᲈ;
    public final ᲁᛳᲀᛸ ᛲᛴᲁᛷ;
    public final RuntimeException ᛲᲀᛳᛶ;
    public boolean ᛳᲈᲁᛲ;
    public final ᛱᲁᲀᲈ ᛴᛱᛲᛵ;
    public ᛳᛶᛴᲁ ᛵᛷᛶ;
    public Drawable ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public final ᛶᲈᲁᛱ ᛶᛲᲁᲀ;
    public final String ᛶᛴᛵᲁ;
    public final int ᛷᲈᛸᲀ;
    public final ᛷᲈᛱᛴ ᛸᛲᛵᲁ;
    public final ᲇᛶᲀᲈ ᛸᛳᛱᛷ;
    public ᛸᲀᲈᛷ ᛸᛳᛶᲁ;
    public Drawable ᛸᛴᲈᛳ;
    public final int ᲀᛵᛵᲁ;
    public final ArrayList ᲁᛱᲇᛳ;
    public int ᲁᛵᛵᛶ;
    public long ᲁᛵᲀᛵ;
    public final ᲁᛱᲀᛳ ᲁᲈᛳᛸ;
    public final Class ᲁᲈᲁᛶ;
    public final Object ᲇᛲᛲᛳ;
    public final Context ᲇᛸᛵᛶ;
    public final ᲇᛵᛲᛴ ᲇᲈᛱᛵ;
    public int ᲇᲈᛷᲈ;
    public Drawable ᲈᛴᛱᲇ;
    public final ᛳᛳᛴᛷ ᲈᛵᲇᛶ;
    public volatile ᛱᛸᲈ ᲈᛶᛱᛳ;

    public ᛲᛴᲈᛸ(Context context, ᛱᲁᲀᲈ r5, Object obj, Object obj2, Class cls, ᲇᛶᲀᲈ r9, int i, int i2, ᲁᛱᲀᛳ r12, ᛶᲈᲁᛱ r13, ArrayList arrayList, ᛷᲈᛱᛴ r15, ᛱᛸᲈ r16) {
        ᲁᛳᲀᛸ r0 = ᲈᛴᛳ.ᛶᛴᛵᲁ;
        ᲇᛵᛲᛴ r1 = ᛴᛵᲈᛷ.ᲈᛵᲇᛶ;
        this.ᛶᛴᛵᲁ = ᲇᲀᛴᛸ ? String.valueOf(System.identityHashCode(this)) : null;
        this.ᲈᛵᲇᛶ = new ᛳᛳᛴᛷ();
        this.ᲇᛲᛲᛳ = obj;
        this.ᲇᛸᛵᛶ = context;
        this.ᛴᛱᛲᛵ = r5;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲁᲈᲁᛶ = cls;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = i;
        this.ᛷᲈᛸᲀ = i2;
        this.ᲁᲈᛳᛸ = r12;
        this.ᛶᛲᲁᲀ = r13;
        this.ᲁᛱᲇᛳ = arrayList;
        this.ᛸᛲᛵᲁ = r15;
        this.ᲈᛶᛱᛳ = r16;
        this.ᛲᛴᲁᛷ = r0;
        this.ᲇᲈᛱᛵ = r1;
        this.ᲁᛵᛵᛶ = 1;
        if (this.ᛲᲀᛳᛶ == null && ((Map) r5.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ).containsKey(ᛸᛴᛷᛷ.class)) {
            this.ᛲᲀᛳᛶ = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // yyds.ᛸᛴᲁ
    public final void clear() {
        synchronized (this.ᲇᛲᛲᛳ) {
            if (this.ᛳᲈᲁᛲ) {
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
            if (this.ᲁᛵᛵᛶ == 6) {
                return;
            }
            ᲈᛵᲇᛶ();
            ᛳᛶᛴᲁ r1 = this.ᛵᛷᛶ;
            if (r1 != null) {
                this.ᛵᛷᛶ = null;
            } else {
                r1 = null;
            }
            ᛷᲈᛱᛴ r3 = this.ᛸᛲᛵᲁ;
            if (r3 == null || r3.ᛸᛳᛱᛷ(this)) {
                this.ᛶᛲᲁᲀ.ᲁᛵᲀᛵ(ᛸᛲᛵᲁ());
            }
            this.ᲁᛵᛵᛶ = 6;
            if (r1 != null) {
                this.ᲈᛶᛱᛳ.getClass();
                ᛱᛸᲈ.ᛲᛲᛸᲈ(r1);
            }
        }
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean isRunning() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            int i = this.ᲁᛵᛵᛶ;
            z = i == 2 || i == 3;
        }
        return z;
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.ᲇᛲᛲᛳ) {
            obj = this.ᛲᛲᛸᲈ;
            cls = this.ᲁᲈᲁᛶ;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᛲᛲᛸᲈ(ᛸᛴᲁ r15) {
        int i;
        int i2;
        Object obj;
        Class cls;
        ᲇᛶᲀᲈ r6;
        ᲁᛱᲀᛳ r7;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        ᲇᛶᲀᲈ r12;
        ᲁᛱᲀᛳ r13;
        int size2;
        boolean zEquals;
        boolean z;
        if (r15 instanceof ᛲᛴᲈᛸ) {
            synchronized (this.ᲇᛲᛲᛳ) {
                i = this.ᲀᛵᛵᲁ;
                i2 = this.ᛷᲈᛸᲀ;
                obj = this.ᛲᛲᛸᲈ;
                cls = this.ᲁᲈᲁᛶ;
                r6 = this.ᛸᛳᛱᛷ;
                r7 = this.ᲁᲈᛳᛸ;
                ArrayList arrayList = this.ᲁᛱᲇᛳ;
                size = arrayList != null ? arrayList.size() : 0;
            }
            ᛲᛴᲈᛸ r16 = (ᛲᛴᲈᛸ) r15;
            synchronized (r16.ᲇᛲᛲᛳ) {
                i3 = r16.ᲀᛵᛵᲁ;
                i4 = r16.ᛷᲈᛸᲀ;
                obj2 = r16.ᛲᛲᛸᲈ;
                cls2 = r16.ᲁᲈᲁᛶ;
                r12 = r16.ᛸᛳᛱᛷ;
                r13 = r16.ᲁᲈᛳᛸ;
                ArrayList arrayList2 = r16.ᲁᛱᲇᛳ;
                size2 = arrayList2 != null ? arrayList2.size() : 0;
            }
            if (i == i3 && i2 == i4) {
                if (obj == null) {
                    zEquals = obj2 == null;
                } else {
                    zEquals = obj.equals(obj2);
                }
                if (zEquals && cls.equals(cls2)) {
                    if (r6 == null) {
                        z = r12 == null;
                    } else {
                        z = r6.ᛲᛲᛸᲈ(r12);
                    }
                    if (z && r7 == r13 && size == size2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // yyds.ᛸᛴᲁ
    public final void ᛴᛱᛲᛵ() {
        synchronized (this.ᲇᛲᛲᛳ) {
            if (this.ᛳᲈᲁᛲ) {
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
            this.ᲁᛵᲀᛵ = SystemClock.elapsedRealtimeNanos();
            if (this.ᛲᛲᛸᲈ == null) {
                if (ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ)) {
                    this.ᛶᛱᛳᛸ = this.ᲀᛵᛵᲁ;
                    this.ᲇᲈᛷᲈ = this.ᛷᲈᛸᲀ;
                }
                Drawable drawable = this.ᲈᛴᛱᲇ;
                if (drawable == null) {
                    this.ᛸᛳᛱᛷ.getClass();
                    drawable = null;
                    this.ᲈᛴᛱᲇ = null;
                }
                ᛸᛳᛱᛷ(new ᛳᲈᲇᛶ("Received null model"), drawable == null ? 5 : 3);
                return;
            }
            int i = this.ᲁᛵᛵᛶ;
            if (i == 2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (i == 4) {
                ᲀᛵᛵᲁ(this.ᛵᛷᛶ, 5);
                return;
            }
            ArrayList<ᛴᛵᛳᛸ> arrayList = this.ᲁᛱᲇᛳ;
            if (arrayList != null) {
                for (ᛴᛵᛳᛸ r3 : arrayList) {
                }
            }
            this.ᲁᛵᛵᛶ = 3;
            if (ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ)) {
                ᲁᲈᛳᛸ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ);
            } else {
                this.ᛶᛲᲁᲀ.ᛷᲈᛸᲀ(this);
            }
            int i2 = this.ᲁᛵᛵᛶ;
            if (i2 == 2 || i2 == 3) {
                ᛷᲈᛱᛴ r1 = this.ᛸᛲᛵᲁ;
                if (r1 == null || r1.ᛸᛲᛵᲁ(this)) {
                    this.ᛶᛲᲁᲀ.ᛲᛴᲁᛷ(ᛸᛲᛵᲁ());
                }
            }
            if (ᲇᲀᛴᛸ) {
                ᲇᛸᛵᛶ("finished run method in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(this.ᲁᛵᲀᛵ));
            }
        }
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᛶᛴᛵᲁ() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            z = this.ᲁᛵᛵᛶ == 4;
        }
        return z;
    }

    public final void ᛷᲈᛸᲀ(ᛳᛶᛴᲁ r4, Object obj, int i) {
        boolean z;
        ᛷᲈᛱᛴ r0 = this.ᛸᛲᛵᲁ;
        if (r0 != null) {
            r0.getRoot().ᛶᛴᛵᲁ();
        }
        this.ᲁᛵᛵᛶ = 4;
        this.ᛵᛷᛶ = r4;
        if (this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + ᲁᛸᛵᛴ.ᛶᛱᛳᛸ(i) + " for " + this.ᛲᛲᛸᲈ + " with size [" + this.ᛶᛱᛳᛸ + "x" + this.ᲇᲈᛷᲈ + "] in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(this.ᲁᛵᲀᛵ) + " ms");
        }
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ(this);
        }
        this.ᛳᲈᲁᛲ = true;
        try {
            ArrayList arrayList = this.ᲁᛱᲇᛳ;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                z = false;
                while (it.hasNext()) {
                    z |= ((ᛴᛵᛳᛸ) it.next()).ᲈᛵᲇᛶ(obj);
                }
            } else {
                z = false;
            }
            if (!z) {
                this.ᛲᛴᲁᛷ.getClass();
                this.ᛶᛲᲁᲀ.ᲈᛵᲇᛶ(obj);
            }
        } finally {
            this.ᛳᲈᲁᛲ = false;
        }
    }

    public final Drawable ᛸᛲᛵᲁ() {
        Drawable drawable = this.ᛸᛴᲈᛳ;
        if (drawable != null) {
            return drawable;
        }
        ᲇᛶᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        r0.getClass();
        this.ᛸᛴᲈᛳ = null;
        int i = r0.ᲀᛵᛵᲁ;
        if (i <= 0) {
            return null;
        }
        r0.getClass();
        Context context = this.ᲇᛸᛵᛶ;
        Drawable drawable2 = ᛷᛴᛱᲀ.ᛵᛷᛶ(context, context, i, context.getTheme());
        this.ᛸᛴᲈᛳ = drawable2;
        return drawable2;
    }

    public final void ᛸᛳᛱᛷ(ᛳᲈᲇᛶ r7, int i) {
        Drawable drawable;
        this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
        synchronized (this.ᲇᛲᛲᛳ) {
            r7.getClass();
            byte b = this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ;
            if (b <= i) {
                Log.w("Glide", "Load failed for [" + this.ᛲᛲᛸᲈ + "] with dimensions [" + this.ᛶᛱᛳᛸ + "x" + this.ᲇᲈᛷᲈ + "]", r7);
                if (b <= 4) {
                    r7.ᛸᛲᛵᲁ();
                }
            }
            Drawable drawable2 = null;
            this.ᛸᛳᛶᲁ = null;
            this.ᲁᛵᛵᛶ = 5;
            ᛷᲈᛱᛴ r0 = this.ᛸᛲᛵᲁ;
            if (r0 != null) {
                r0.ᲇᛸᛵᛶ(this);
            }
            boolean z = true;
            this.ᛳᲈᲁᛲ = true;
            try {
                ArrayList<ᛴᛵᛳᛸ> arrayList = this.ᲁᛱᲇᛳ;
                if (arrayList != null) {
                    for (ᛴᛵᛳᛸ r4 : arrayList) {
                        ᛷᲈᛱᛴ r5 = this.ᛸᛲᛵᲁ;
                        if (r5 != null) {
                            r5.getRoot().ᛶᛴᛵᲁ();
                        }
                        r4.ᲇᛲᛲᛳ(r7);
                    }
                }
                ᛷᲈᛱᛴ r8 = this.ᛸᛲᛵᲁ;
                if (r8 != null && !r8.ᛸᛲᛵᲁ(this)) {
                    z = false;
                }
                if (z) {
                    if (this.ᛲᛲᛸᲈ != null) {
                        drawable = null;
                    } else {
                        drawable = this.ᲈᛴᛱᲇ;
                        if (drawable == null) {
                            this.ᛸᛳᛱᛷ.getClass();
                            this.ᲈᛴᛱᲇ = null;
                            drawable = null;
                        }
                    }
                    if (drawable == null) {
                        Drawable drawable3 = this.ᛵᲇᛴᲇ;
                        if (drawable3 == null) {
                            ᲇᛶᲀᲈ r9 = this.ᛸᛳᛱᛷ;
                            r9.getClass();
                            this.ᛵᲇᛴᲇ = null;
                            int i2 = r9.ᛸᛳᛱᛷ;
                            if (i2 > 0) {
                                Context context = this.ᲇᛸᛵᛶ;
                                this.ᛸᛳᛱᛷ.getClass();
                                drawable2 = ᛷᛴᛱᲀ.ᛵᛷᛶ(context, context, i2, context.getTheme());
                                this.ᛵᲇᛴᲇ = drawable2;
                            }
                        } else {
                            drawable2 = drawable3;
                        }
                        drawable = drawable2;
                    }
                    if (drawable == null) {
                        drawable = ᛸᛲᛵᲁ();
                    }
                    this.ᛶᛲᲁᲀ.ᛴᛱᛲᛵ(drawable);
                }
                this.ᛳᲈᲁᛲ = false;
            } catch (Throwable th) {
                this.ᛳᲈᲁᛲ = false;
                throw th;
            }
        }
    }

    public final void ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r8, int i) {
        this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
        ᛳᛶᛴᲁ r2 = null;
        try {
            synchronized (this.ᲇᛲᛲᛳ) {
                try {
                    this.ᛸᛳᛶᲁ = null;
                    if (r8 == null) {
                        ᛸᛳᛱᛷ(new ᛳᲈᲇᛶ("Expected to receive a Resource<R> with an object of " + this.ᲁᲈᲁᛶ + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = r8.get();
                    try {
                        if (obj == null || !this.ᲁᲈᲁᛶ.isAssignableFrom(obj.getClass())) {
                            this.ᛵᛷᛶ = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.ᲁᲈᲁᛶ);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(r8);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            ᛸᛳᛱᛷ(new ᛳᲈᲇᛶ(sb.toString()), 5);
                        } else {
                            ᛷᲈᛱᛴ r0 = this.ᛸᛲᛵᲁ;
                            if (r0 == null || r0.ᲀᛵᛵᲁ(this)) {
                                ᛷᲈᛸᲀ(r8, obj, i);
                                return;
                            } else {
                                this.ᛵᛷᛶ = null;
                                this.ᲁᛵᛵᛶ = 4;
                            }
                        }
                        this.ᲈᛶᛱᛳ.getClass();
                        ᛱᛸᲈ.ᛲᛲᛸᲈ(r8);
                    } catch (Throwable th) {
                        r2 = r8;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (r2 != null) {
                this.ᲈᛶᛱᛳ.getClass();
                ᛱᛸᲈ.ᛲᛲᛸᲈ(r2);
            }
            throw th3;
        }
    }

    public final void ᲁᲈᛳᛸ(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
        Object obj2 = this.ᲇᛲᛲᛳ;
        synchronized (obj2) {
            try {
                try {
                    boolean z = ᲇᲀᛴᛸ;
                    if (z) {
                        ᲇᛸᛵᛶ("Got onSizeReady in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(this.ᲁᛵᲀᛵ));
                    }
                    if (this.ᲁᛵᛵᛶ != 3) {
                        return;
                    }
                    this.ᲁᛵᛵᛶ = 2;
                    this.ᛸᛳᛱᛷ.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.ᛶᛱᛳᛸ = iRound;
                    this.ᲇᲈᛷᲈ = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                    if (z) {
                        ᲇᛸᛵᛶ("finished setup for calling load in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(this.ᲁᛵᲀᛵ));
                    }
                    ᛱᛸᲈ r2 = this.ᲈᛶᛱᛳ;
                    ᛱᲁᲀᲈ r3 = this.ᛴᛱᛲᛵ;
                    Object obj3 = this.ᛲᛲᛸᲈ;
                    ᲇᛶᲀᲈ r7 = this.ᛸᛳᛱᛷ;
                    try {
                        try {
                            try {
                                try {
                                    this.ᛸᛳᛶᲁ = r2.ᛶᛴᛵᲁ(r3, obj3, r7.ᲁᛱᲇᛳ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, r7.ᛸᛳᛶᲁ, this.ᲁᲈᲁᛶ, this.ᲁᲈᛳᛸ, r7.ᛲᛲᛸᲈ, r7.ᛵᛷᛶ, r7.ᛲᛴᲁᛷ, r7.ᛵᲇᛴᲇ, r7.ᲇᲈᛱᛵ, r7.ᛷᲈᛸᲀ, r7.ᛸᛴᲈᛳ, this, this.ᲇᲈᛱᛵ);
                                    if (this.ᲁᛵᛵᛶ != 2) {
                                        this.ᛸᛳᛶᲁ = null;
                                    }
                                    if (z) {
                                        ᲇᛸᛵᛶ("finished onSizeReady in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(this.ᲁᛵᲀᛵ));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲁᲈᲁᛶ() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            z = this.ᲁᛵᛵᛶ == 4;
        }
        return z;
    }

    @Override // yyds.ᛸᛴᲁ
    public final boolean ᲇᛲᛲᛳ() {
        boolean z;
        synchronized (this.ᲇᛲᛲᛳ) {
            z = this.ᲁᛵᛵᛶ == 6;
        }
        return z;
    }

    public final void ᲇᛸᛵᛶ(String str) {
        Log.v("GlideRequest", str + " this: " + this.ᛶᛴᛵᲁ);
    }

    public final void ᲈᛵᲇᛶ() {
        if (this.ᛳᲈᲁᛲ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ();
        this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ(this);
        ᛸᲀᲈᛷ r0 = this.ᛸᛳᛶᲁ;
        if (r0 != null) {
            synchronized (((ᛱᛸᲈ) r0.ᛸᛳᛱᛷ)) {
                ((ᛸᛷᛱᛸ) r0.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ((ᛲᛴᲈᛸ) r0.ᛲᛲᛸᲈ);
            }
            this.ᛸᛳᛶᲁ = null;
        }
    }
}
