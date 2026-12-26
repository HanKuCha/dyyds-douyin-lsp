package yyds;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛶᛲ implements ᲈᲈᛱᛳ, Runnable, Comparable, ᛷᲇᛷᛳ {
    public static final ᛸᲈᛴᛸ ᲇᛱᲈᛵ = new ᛸᲈᛴᛸ("glide_thread_priority_override", null, ᛸᲈᛴᛸ.ᲇᛸᛵᛶ);
    public Object ᛱᛸᛷᛸ;
    public ᲁᛱᲀᛳ ᛲᛴᲁᛷ;
    public Thread ᛲᲀᛳᛶ;
    public Supplier ᛳᲈᲁᛲ;
    public int ᛵᛱᛲᛴ;
    public int ᛵᛷᛶ;
    public volatile boolean ᛵᛸᛵᛴ;
    public ᛸᛷᛱᛸ ᛵᲇᛴᲇ;
    public Object ᛶᛱᛳᛸ;
    public ᛱᲁᲀᲈ ᛶᛲᲁᲀ;
    public int ᛶᛲᲈᲈ;
    public volatile boolean ᛶᲈᛸ;
    public int ᛷᲀᛴᛱ;
    public final ᛳᲈᲁᛴ ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public final ᛸᲀᲈᛷ ᲀᛵᛵᲁ;
    public volatile ᲇᛲᛷᛱ ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲀᲈ;
    public ᲀᛱᲀᲀ ᲁᛱᲇᛳ;
    public ᲀᛱᲀᲀ ᲁᛵᛵᛶ;
    public ᲇᛲᛲᛵ ᲁᛵᲀᛵ;
    public ᛴᛴᲁᛲ ᲇᛵᲀᛷ;
    public ᲀᛱᲀᲀ ᲇᲀᛴᛸ;
    public ᲈᛲᲀ ᲇᲈᛱᛵ;
    public ᛷᛲᛴᛵ ᲇᲈᛷᲈ;
    public long ᲈᛴᛱᲇ;
    public ᛲᛷᛴᛶ ᲈᛶᛱᛳ;
    public final ᛷᛴᛴᛷ ᛴᛱᛲᛵ = new ᛷᛴᛴᛷ();
    public final ArrayList ᛲᛲᛸᲈ = new ArrayList();
    public final ᛳᛳᛴᛷ ᲁᲈᲁᛶ = new ᛳᛳᛴᛷ();
    public final ᛸᲀᲈᛷ ᛷᲈᛸᲀ = new ᛸᲀᲈᛷ((byte) 12, false);
    public final ᲀᲈᛲᛱ ᲁᲈᛳᛸ = new ᲀᲈᛲᛱ();

    public ᛱᛴᛶᛲ(ᛳᲈᲁᛴ r4, ᛸᲀᲈᛷ r5) {
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ᛱᛴᛶᛲ r3 = (ᛱᛴᛶᛲ) obj;
        int iCompareTo = this.ᛲᛴᲁᛷ.compareTo(r3.ᛲᛴᲁᛷ);
        return iCompareTo == 0 ? this.ᛸᛴᲈᛳ - r3.ᛸᛴᲈᛳ : iCompareTo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛴᛴᲁᛲ r2 = this.ᲇᛵᲀᛷ;
        try {
            try {
                try {
                    if (this.ᛵᛸᛵᛴ) {
                        ᛸᛳᛱᛷ();
                        if (r2 == null) {
                            return;
                        }
                    } else {
                        ᛶᛲᲁᲀ();
                        if (r2 == null) {
                            return;
                        }
                    }
                    r2.ᲈᛵᲇᛶ();
                } catch (ᛱᛵᛳᛱ e) {
                    throw e;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.ᛵᛸᛵᛴ + ", stage: " + ᲁᛸᛵᛴ.ᲇᲈᛷᲈ(this.ᛷᲀᛴᛱ), th);
                }
                if (this.ᛷᲀᛴᛱ != 5) {
                    this.ᛲᛲᛸᲈ.add(th);
                    ᛸᛳᛱᛷ();
                }
                if (!this.ᛵᛸᛵᛴ) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (r2 != null) {
                r2.ᲈᛵᲇᛶ();
            }
            throw th2;
        }
    }

    public final int ᛲᛲᛸᲈ(int i) {
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        boolean z = false;
        if (i2 == 0) {
            switch (this.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                default:
                    z = true;
                    break;
                case 1:
                case 2:
                    break;
            }
            if (z) {
                return 2;
            }
            return ᛲᛲᛸᲈ(2);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return 4;
            }
            if (i2 == 3 || i2 == 5) {
                return 6;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unrecognized stage: ".concat(ᲁᛸᛵᛴ.ᲇᲈᛷᲈ(i)));
            return 0;
        }
        switch (this.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 2:
            default:
                z = true;
                break;
            case 1:
                break;
        }
        if (z) {
            return 3;
        }
        return ᛲᛲᛸᲈ(3);
    }

    public final ᲇᛲᛷᛱ ᛴᛱᛲᛵ() {
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛷᲀᛴᛱ);
        ᛷᛴᛴᛷ r2 = this.ᛴᛱᛲᛵ;
        if (i == 1) {
            return new ᛵᲀᛱᛸ(r2, this);
        }
        if (i == 2) {
            return new ᛳᲇᛱᲇ(r2.ᛶᛴᛵᲁ(), r2, this);
        }
        if (i == 3) {
            return new ᛸᛶᛶᛷ(r2, this);
        }
        if (i == 5) {
            return null;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unrecognized stage: ".concat(ᲁᛸᛵᛴ.ᲇᲈᛷᲈ(this.ᛷᲀᛴᛱ)));
        return null;
    }

    public final void ᛶᛲᲁᲀ() {
        String str;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛵᛱᛲᛴ);
        if (i == 0) {
            this.ᛷᲀᛴᛱ = ᛲᛲᛸᲈ(1);
            this.ᲀᲈᛳᲁ = ᛴᛱᛲᛵ();
            ᲁᲈᛳᛸ();
        } else {
            if (i == 1) {
                ᲁᲈᛳᛸ();
                return;
            }
            if (i == 2) {
                ᲇᛸᛵᛶ();
                return;
            }
            int i2 = this.ᛵᛱᛲᛴ;
            if (i2 == 1) {
                str = "INITIALIZE";
            } else if (i2 != 2) {
                str = i2 != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unrecognized run reason: ".concat(str));
        }
    }

    @Override // yyds.ᲈᲈᛱᛳ
    public final void ᛶᛴᛵᲁ(ᲀᛱᲀᲀ r3, Exception exc, ᛴᛴᲁᛲ r5, int i) {
        r5.ᲈᛵᲇᛶ();
        ᛳᲈᲇᛶ r0 = new ᛳᲈᲇᛶ("Fetching data failed", Collections.singletonList(exc));
        Class cls = r5.ᛶᛴᛵᲁ();
        r0.ᛲᛲᛸᲈ = r3;
        r0.ᲁᲈᲁᛶ = i;
        r0.ᛸᛳᛱᛷ = cls;
        this.ᛲᛲᛸᲈ.add(r0);
        if (Thread.currentThread() == this.ᛲᲀᛳᛶ) {
            ᲁᲈᛳᛸ();
            return;
        }
        this.ᛵᛱᛲᛴ = 2;
        ᛸᛷᛱᛸ r4 = this.ᛵᲇᛴᲇ;
        (r4.ᛵᛷᛶ ? r4.ᛶᛲᲁᲀ : r4.ᲁᲈᛳᛸ).execute(this);
    }

    public final void ᛷᲈᛸᲀ() {
        if (!((Map) this.ᲇᲈᛷᲈ.ᛲᛲᛸᲈ).containsKey(ᛲᛸᛸᛲ.class)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("OverrideGlideThreadPriority experiment is not enabled.");
            return;
        }
        Supplier supplier = this.ᛳᲈᲁᛲ;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException e) {
            this.ᛳᲈᲁᛲ = null;
            if (Log.isLoggable("DecodeJob", 2)) {
                Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
            }
        }
    }

    public final ᛳᛶᛴᲁ ᛸᛲᛵᲁ(int i, Object obj) {
        Class<?> cls = obj.getClass();
        ᛷᛴᛴᛷ r1 = this.ᛴᛱᛲᛵ;
        ᛷᛴᲇᛴ r2 = r1.ᲇᛲᛲᛳ(cls);
        ᛲᛷᛴᛶ r0 = this.ᲈᛶᛱᛳ;
        boolean z = i == 4 || r1.ᛸᛳᛶᲁ;
        ᛸᲈᛴᛸ r4 = ᛳᛴᲈᲇ.ᛸᛳᛱᛷ;
        Boolean bool = (Boolean) r0.ᲇᛲᛲᛳ(r4);
        if (bool == null || (bool.booleanValue() && !z)) {
            r0 = new ᛲᛷᛴᛶ();
            ᛸᲁᛳᲇ r5 = this.ᲈᛶᛱᛳ.ᲈᛵᲇᛶ;
            ᛸᲁᛳᲇ r6 = r0.ᲈᛵᲇᛶ;
            r6.ᛲᛲᛸᲈ(r5);
            r6.put(r4, Boolean.valueOf(z));
        }
        ᛲᛷᛴᛶ r7 = r0;
        ᛷᛵᛳᲀ r8 = this.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ(obj);
        try {
            return r2.ᛶᛴᛵᲁ(this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, new ᛳᲇᲈᛲ(this, i, (byte) 4), r8, r7);
        } finally {
            r8.ᲈᛵᲇᛶ();
        }
    }

    public final void ᛸᛳᛱᛷ() {
        boolean z;
        if (((Map) this.ᲇᲈᛷᲈ.ᛲᛲᛸᲈ).containsKey(ᛲᛸᛸᛲ.class)) {
            ᛷᲈᛸᲀ();
        }
        ᲁᛱᲇᛳ();
        ᛳᲈᲇᛶ r0 = new ᛳᲈᲇᛶ("Failed to load resource", new ArrayList(this.ᛲᛲᛸᲈ));
        ᛸᛷᛱᛸ r1 = this.ᛵᲇᛴᲇ;
        synchronized (r1) {
            r1.ᛵᲇᛴᲇ = r0;
        }
        synchronized (r1) {
            r1.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
            if (r1.ᲇᲈᛷᲈ) {
                r1.ᛴᛱᛲᛵ();
            } else {
                if (r1.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (r1.ᛸᛴᲈᛳ) {
                    throw new IllegalStateException("Already failed once");
                }
                r1.ᛸᛴᲈᛳ = true;
                ᲈᛲᲀ r2 = r1.ᛲᛴᲁᛷ;
                ArrayList<ᲁᛷᲁᲁ> arrayList = new ArrayList(r1.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ);
                r1.ᛸᛲᛵᲁ(arrayList.size() + 1);
                r1.ᲀᛵᛵᲁ.ᲇᛸᛵᛶ(r1, r2, null);
                for (ᲁᛷᲁᲁ r3 : arrayList) {
                    r3.ᲈᛵᲇᛶ.execute(new ᛵᛷᲇᛴ(r1, r3.ᛶᛴᛵᲁ, (byte) 0));
                }
                r1.ᲈᛵᲇᛶ();
            }
        }
        ᲀᲈᛲᛱ r4 = this.ᲁᲈᛳᛸ;
        synchronized (r4) {
            r4.ᲇᛲᛲᛳ = true;
            z = r4.ᛶᛴᛵᲁ();
        }
        if (z) {
            ᲀᛵᛵᲁ();
        }
    }

    public final void ᲀᛵᛵᲁ() {
        ᲀᲈᛲᛱ r0 = this.ᲁᲈᛳᛸ;
        synchronized (r0) {
            r0.ᲈᛵᲇᛶ = false;
            r0.ᛶᛴᛵᲁ = false;
            r0.ᲇᛲᛲᛳ = false;
        }
        ᛸᲀᲈᛷ r1 = this.ᛷᲈᛸᲀ;
        r1.ᲁᲈᲁᛶ = null;
        r1.ᛲᛲᛸᲈ = null;
        r1.ᛸᛳᛱᛷ = null;
        ᛷᛴᛴᛷ r2 = this.ᛴᛱᛲᛵ;
        r2.ᲇᛲᛲᛳ = null;
        r2.ᛸᛲᛵᲁ = null;
        r2.ᲁᛱᲇᛳ = null;
        r2.ᛲᛲᛸᲈ = null;
        r2.ᛷᲈᛸᲀ = null;
        r2.ᛸᛳᛱᛷ = null;
        r2.ᛲᛴᲁᛷ = null;
        r2.ᲀᛵᛵᲁ = null;
        r2.ᲇᲈᛱᛵ = null;
        r2.ᛶᛴᛵᲁ.clear();
        r2.ᲁᲈᛳᛸ = false;
        r2.ᲈᛵᲇᛶ.clear();
        r2.ᛶᛲᲁᲀ = false;
        this.ᛶᲈᛸ = false;
        this.ᛶᛲᲁᲀ = null;
        this.ᲁᛱᲇᛳ = null;
        this.ᲈᛶᛱᛳ = null;
        this.ᛲᛴᲁᛷ = null;
        this.ᲇᲈᛱᛵ = null;
        this.ᛵᲇᛴᲇ = null;
        this.ᛷᲀᛴᛱ = 0;
        this.ᲀᲈᛳᲁ = null;
        this.ᛲᲀᛳᛶ = null;
        this.ᲁᛵᛵᛶ = null;
        this.ᛱᛸᛷᛸ = null;
        this.ᛶᛲᲈᲈ = 0;
        this.ᲇᛵᲀᛷ = null;
        this.ᲈᛴᛱᲇ = 0L;
        this.ᛵᛸᛵᛴ = false;
        this.ᛶᛱᛳᛸ = null;
        this.ᛲᛲᛸᲈ.clear();
        this.ᲀᛵᛵᲁ.ᲇᛵᲀᛷ(this);
    }

    public final void ᲁᛱᲇᛳ() {
        Throwable th;
        this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ();
        if (!this.ᛶᲈᛸ) {
            this.ᛶᲈᛸ = true;
            return;
        }
        if (this.ᛲᛲᛸᲈ.isEmpty()) {
            th = null;
        } else {
            ArrayList arrayList = this.ᛲᛲᛸᲈ;
            th = (Throwable) arrayList.get(arrayList.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public final void ᲁᲈᛳᛸ() {
        this.ᛲᲀᛳᛶ = Thread.currentThread();
        this.ᲈᛴᛱᲇ = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.ᛵᛸᛵᛴ && this.ᲀᲈᛳᲁ != null && !(z = this.ᲀᲈᛳᲁ.ᛸᛲᛵᲁ())) {
            this.ᛷᲀᛴᛱ = ᛲᛲᛸᲈ(this.ᛷᲀᛴᛱ);
            this.ᲀᲈᛳᲁ = ᛴᛱᛲᛵ();
            if (this.ᛷᲀᛴᛱ == 4) {
                this.ᛵᛱᛲᛴ = 2;
                ᛸᛷᛱᛸ r0 = this.ᛵᲇᛴᲇ;
                (r0.ᛵᛷᛶ ? r0.ᛶᛲᲁᲀ : r0.ᲁᲈᛳᛸ).execute(this);
                return;
            }
        }
        if ((this.ᛷᲀᛴᛱ == 6 || this.ᛵᛸᛵᛴ) && !z) {
            ᛸᛳᛱᛷ();
        }
    }

    public final void ᲁᲈᲁᛶ(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(" in ");
        sb.append(ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(j));
        sb.append(", load key: ");
        sb.append(this.ᲇᲈᛱᛵ);
        sb.append(str2 != null ? ", ".concat(str2) : "");
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    @Override // yyds.ᛷᲇᛷᛳ
    public final ᛳᛳᛴᛷ ᲇᛲᛲᛳ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᲇᛸᛵᛶ() {
        ᛳᛶᛴᲁ r0;
        boolean z;
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            ᲁᲈᲁᛶ(this.ᲈᛴᛱᲇ, "Retrieved data", "data: " + this.ᛱᛸᛷᛸ + ", cache key: " + this.ᲁᛵᛵᛶ + ", fetcher: " + this.ᲇᛵᲀᛷ);
        }
        ᛱᛲᛳᛷ r2 = null;
        if (((Map) this.ᲇᲈᛷᲈ.ᛲᛲᛸᲈ).containsKey(ᛲᛸᛸᛲ.class) && (supplier = this.ᛳᲈᲁᛲ) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.ᛳᲈᲁᛲ.get()).intValue());
            } catch (IllegalArgumentException | SecurityException e) {
                this.ᛳᲈᲁᛲ = null;
                if (Log.isLoggable("DecodeJob", 2)) {
                    Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
                }
            }
        }
        try {
            ᛴᛴᲁᛲ r3 = this.ᲇᛵᲀᛷ;
            Object obj = this.ᛱᛸᛷᛸ;
            int i = this.ᛶᛲᲈᲈ;
            if (obj == null) {
                r3.ᲈᛵᲇᛶ();
                r0 = null;
            } else {
                try {
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    r0 = ᛸᛲᛵᲁ(i, obj);
                    if (Log.isLoggable("DecodeJob", 2)) {
                        ᲁᲈᲁᛶ(jElapsedRealtimeNanos, "Decoded result " + r0, null);
                    }
                    r3.ᲈᛵᲇᛶ();
                } catch (Throwable th) {
                    r3.ᲈᛵᲇᛶ();
                    throw th;
                }
            }
        } catch (ᛳᲈᲇᛶ e2) {
            ᲀᛱᲀᲀ r1 = this.ᲇᲀᛴᛸ;
            int i2 = this.ᛶᛲᲈᲈ;
            e2.ᛲᛲᛸᲈ = r1;
            e2.ᲁᲈᲁᛶ = i2;
            e2.ᛸᛳᛱᛷ = null;
            this.ᛲᛲᛸᲈ.add(e2);
        }
        if (r0 == null) {
            ᲁᲈᛳᛸ();
            return;
        }
        int i3 = this.ᛶᛲᲈᲈ;
        if (r0 instanceof ᲁᛶᛵᲇ) {
            ((ᲁᛶᛵᲇ) r0).ᛶᛴᛵᲁ();
        }
        byte b = 1;
        if (((ᛱᛲᛳᛷ) this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ) != null) {
            r2 = (ᛱᛲᛳᛷ) ᛱᛲᛳᛷ.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ();
            r2.ᛸᛳᛱᛷ = false;
            r2.ᲁᲈᲁᛶ = true;
            r2.ᛲᛲᛸᲈ = r0;
            r0 = r2;
        }
        if (((Map) this.ᲇᲈᛷᲈ.ᛲᛲᛸᲈ).containsKey(ᛲᛸᛸᛲ.class)) {
            ᛷᲈᛸᲀ();
        }
        ᲁᛱᲇᛳ();
        ᛸᛷᛱᛸ r4 = this.ᛵᲇᛴᲇ;
        synchronized (r4) {
            r4.ᛸᛳᛶᲁ = r0;
            r4.ᲁᛵᲀᛵ = i3;
        }
        synchronized (r4) {
            r4.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
            if (r4.ᲇᲈᛷᲈ) {
                r4.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ();
                r4.ᛴᛱᛲᛵ();
            } else {
                if (r4.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (r4.ᲈᛶᛱᛳ) {
                    throw new IllegalStateException("Already have resource");
                }
                r4.ᲈᛴᛱᲇ = new ᛴᛸᛴᛴ(r4.ᛸᛳᛶᲁ, r4.ᲇᲈᛱᛵ, true, r4.ᛲᛴᲁᛷ, r4.ᲁᲈᲁᛶ);
                r4.ᲈᛶᛱᛳ = true;
                ArrayList<ᲁᛷᲁᲁ> arrayList = new ArrayList(r4.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ);
                r4.ᛸᛲᛵᲁ(arrayList.size() + 1);
                r4.ᲀᛵᛵᲁ.ᲇᛸᛵᛶ(r4, r4.ᛲᛴᲁᛷ, r4.ᲈᛴᛱᲇ);
                for (ᲁᛷᲁᲁ r5 : arrayList) {
                    r5.ᲈᛵᲇᛶ.execute(new ᛵᛷᲇᛴ(r4, r5.ᛶᛴᛵᲁ, b));
                }
                r4.ᲈᛵᲇᛶ();
            }
        }
        this.ᛷᲀᛴᛱ = 5;
        try {
            ᛸᲀᲈᛷ r6 = this.ᛷᲈᛸᲀ;
            if (((ᛱᛲᛳᛷ) r6.ᛸᛳᛱᛷ) != null) {
                try {
                    this.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ().ᛶᛲᲁᲀ((ᲀᛱᲀᲀ) r6.ᲁᲈᲁᛶ, new ᛸᲀᲈᛷ(r6.ᛲᛲᛸᲈ, r6.ᛸᛳᛱᛷ, (Object) this.ᲈᛶᛱᛳ, (byte) 11));
                    ((ᛱᛲᛳᛷ) r6.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ();
                } catch (Throwable th2) {
                    ((ᛱᛲᛳᛷ) r6.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ();
                    throw th2;
                }
            }
            if (r2 != null) {
                r2.ᛶᛴᛵᲁ();
            }
            ᲀᲈᛲᛱ r7 = this.ᲁᲈᛳᛸ;
            synchronized (r7) {
                r7.ᲈᛵᲇᛶ = true;
                z = r7.ᛶᛴᛵᲁ();
            }
            if (z) {
                ᲀᛵᛵᲁ();
            }
        } catch (Throwable th3) {
            if (r2 == null) {
                throw th3;
            }
            r2.ᛶᛴᛵᲁ();
            throw th3;
        }
    }

    @Override // yyds.ᲈᲈᛱᛳ
    public final void ᲈᛵᲇᛶ(ᲀᛱᲀᲀ r1, Object obj, ᛴᛴᲁᛲ r3, int i, ᲀᛱᲀᲀ r5) {
        this.ᲁᛵᛵᛶ = r1;
        this.ᛱᛸᛷᛸ = obj;
        this.ᲇᛵᲀᛷ = r3;
        this.ᛶᛲᲈᲈ = i;
        this.ᲇᲀᛴᛸ = r5;
        this.ᲁᛱᲀᲈ = r1 != this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ().get(0);
        if (Thread.currentThread() == this.ᛲᲀᛳᛶ) {
            ᲇᛸᛵᛶ();
            return;
        }
        this.ᛵᛱᛲᛴ = 3;
        ᛸᛷᛱᛸ r2 = this.ᛵᲇᛴᲇ;
        (r2.ᛵᛷᛶ ? r2.ᛶᛲᲁᲀ : r2.ᲁᲈᛳᛸ).execute(this);
    }
}
