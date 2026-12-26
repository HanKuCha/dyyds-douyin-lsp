package yyds;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛱᲈ implements ComponentCallbacks2, ᲈᛵᲈᲈ {
    public static final ᲁᛸᲁᛳ ᲁᛱᲇᛳ;
    public final Context ᛲᛲᛸᲈ;
    public final com.bumptech.glide.ᛶᛴᛵᲁ ᛴᛱᛲᛵ;
    public final ᲁᛸᲁᛳ ᛶᛲᲁᲀ;
    public final ᲁᲀᛵᲀ ᛷᲈᛸᲀ;
    public final ᛶᛲᛲᛶ ᛸᛳᛱᛷ;
    public final ᛴᛳᛳᛵ ᲀᛵᛵᲁ;
    public final CopyOnWriteArrayList ᲁᲈᛳᛸ;
    public final ᛶᲀᲇᛶ ᲁᲈᲁᛶ;

    static {
        ᲁᛸᲁᛳ r0 = (ᲁᛸᲁᛳ) new ᲁᛸᲁᛳ().ᛸᛲᛵᲁ(Bitmap.class);
        r0.ᲁᛵᲀᛵ = true;
        ᲁᛱᲇᛳ = r0;
        ((ᲁᛸᲁᛳ) new ᲁᛸᲁᛳ().ᛸᛲᛵᲁ(ᛵᲁᲈᛴ.class)).ᲁᛵᲀᛵ = true;
    }

    public ᛵᛵᛱᲈ(com.bumptech.glide.ᛶᛴᛵᲁ r7, ᛶᲀᲇᛶ r8, ᛴᛳᛳᛵ r9, Context context) {
        ᲁᛸᲁᛳ r10;
        ᛶᛲᛲᛶ r0 = new ᛶᛲᛲᛶ();
        ᛶᲀᲇᛶ r1 = r7.ᛷᲈᛸᲀ;
        this.ᛷᲈᛸᲀ = new ᲁᲀᛵᲀ((byte) 11);
        ᛵᲁᲈᲁ r2 = new ᛵᲁᲈᲁ(this, (byte) 16);
        this.ᛴᛱᛲᛵ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᲀᛵᛵᲁ = r9;
        this.ᛸᛳᛱᛷ = r0;
        this.ᛲᛲᛸᲈ = context;
        Context applicationContext = context.getApplicationContext();
        ᛱᲈᛲᛴ r11 = new ᛱᲈᛲᛴ(this, r0);
        r1.getClass();
        boolean z = applicationContext.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        ᲈᛵᲈᲈ r3 = z ? new ᛸᛴᲇ(applicationContext, r11) : new ᛲᛸᛲᲈ((byte) 9);
        synchronized (r7.ᲁᲈᛳᛸ) {
            if (r7.ᲁᲈᛳᛸ.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            r7.ᲁᲈᛳᛸ.add(this);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            r8.ᛷᲈᛸᲀ(this);
        } else {
            ᲀᛵᛴᛶ.ᲈᛶᛱᛳ().post(r2);
        }
        r8.ᛷᲈᛸᲀ(r3);
        this.ᲁᲈᛳᛸ = new CopyOnWriteArrayList(r7.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ);
        ᛱᲁᲀᲈ r12 = r7.ᲁᲈᲁᛶ;
        synchronized (r12) {
            r10 = r12.ᲀᛵᛵᲁ;
            if (r10 == null) {
                r12.ᛸᛲᛵᲁ.getClass();
                r10 = new ᲁᛸᲁᛳ();
                r10.ᲁᛵᲀᛵ = true;
                r12.ᲀᛵᛵᲁ = r10;
            }
        }
        synchronized (this) {
            ᲁᛸᲁᛳ r13 = (ᲁᛸᲁᛳ) r10.clone();
            if (r13.ᲁᛵᲀᛵ && !r13.ᲈᛶᛱᛳ) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            r13.ᲈᛶᛱᛳ = true;
            r13.ᲁᛵᲀᛵ = true;
            this.ᛶᛲᲁᲀ = r13;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.ᛸᛳᛱᛷ + ", treeNode=" + this.ᲀᛵᛵᲁ + "}";
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final synchronized void ᛶᛱᛳᛸ() {
        ᛸᛲᛵᲁ();
        this.ᛷᲈᛸᲀ.ᛶᛱᛳᛸ();
    }

    public final void ᛶᛴᛵᲁ(ᛶᲈᲁᛱ r4) {
        if (r4 != null) {
            boolean z = ᲇᛸᛵᛶ(r4);
            ᛸᛴᲁ r1 = r4.ᛸᛳᛶᲁ();
            if (z) {
                return;
            }
            com.bumptech.glide.ᛶᛴᛵᲁ r3 = this.ᛴᛱᛲᛵ;
            synchronized (r3.ᲁᲈᛳᛸ) {
                Iterator it = r3.ᲁᲈᛳᛸ.iterator();
                while (it.hasNext()) {
                    if (((ᛵᛵᛱᲈ) it.next()).ᲇᛸᛵᛶ(r4)) {
                        return;
                    }
                }
                if (r1 != null) {
                    r4.ᲈᛴᛱᲇ(null);
                    r1.clear();
                }
            }
        }
    }

    public final synchronized void ᛸᛲᛵᲁ() {
        ᛶᛲᛲᛶ r0 = this.ᛸᛳᛱᛷ;
        r0.ᛲᛲᛸᲈ = false;
        for (ᛸᛴᲁ r2 : ᲀᛵᛴᛶ.ᲁᛵᲀᛵ((Set) r0.ᲁᲈᲁᛶ)) {
            if (!r2.ᲁᲈᲁᛶ() && !r2.isRunning()) {
                r2.ᛴᛱᛲᛵ();
            }
        }
        ((HashSet) r0.ᛸᛳᛱᛷ).clear();
    }

    public final ᛱᲁᛸᲇ ᲇᛲᛲᛳ(String str) {
        return new ᛱᲁᛸᲇ(this.ᛴᛱᛲᛵ, this, Drawable.class, this.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(str);
    }

    public final synchronized boolean ᲇᛸᛵᛶ(ᛶᲈᲁᛱ r6) {
        boolean z;
        ᛸᛴᲁ r0 = r6.ᛸᛳᛶᲁ();
        if (r0 == null) {
            return true;
        }
        ᛶᛲᛲᛶ r2 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r2.getClass();
            z = true;
        } else {
            z = ((HashSet) r2.ᛸᛳᛱᛷ).remove(r0) || ((Set) r2.ᲁᲈᲁᛶ).remove(r0);
            if (z) {
                r0.clear();
            }
        }
        if (!z) {
            return false;
        }
        ((Set) this.ᛷᲈᛸᲀ.ᛴᛱᛲᛵ).remove(r6);
        r6.ᲈᛴᛱᲇ(null);
        return true;
    }
}
