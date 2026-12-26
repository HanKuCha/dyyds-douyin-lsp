package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲈ {
    public static final boolean ᲁᲈᲁᛶ = Log.isLoggable("Engine", 2);
    public final ᛸᲀᲈᛷ ᛲᛲᛸᲈ;
    public final ᛲᛸᛱᲇ ᛴᛱᛲᛵ;
    public final ᲀᛳᛱᛵ ᛶᛴᛵᲁ;
    public final ᲁᲁᲁᛷ ᛸᛲᛵᲁ;
    public final ᛷᲇᛸᛳ ᲇᛲᛲᛳ;
    public final ᛷᛲᲈᛲ ᲇᛸᛵᛶ;
    public final ᛴᛶᛲᲀ ᲈᛵᲇᛶ;

    public ᛱᛸᲈ(ᛷᲇᛸᛳ r10, ᛷᛲᛴᛵ r11, ᛷᛵᛳᛱ r12, ᛷᛵᛳᛱ r13, ᛷᛵᛳᛱ r14, ᛷᛵᛳᛱ r15) throws Throwable {
        this.ᲇᛲᛲᛳ = r10;
        ᛳᲈᲁᛴ r0 = new ᛳᲈᲁᛴ(r11);
        ᛸᲀᲈᛷ r16 = new ᛸᲀᲈᛷ((byte) 2);
        this.ᛲᛲᛸᲈ = r16;
        synchronized (this) {
            try {
                try {
                    synchronized (r16) {
                        try {
                            r16.ᛸᛳᛱᛷ = this;
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    this.ᲈᛵᲇᛶ = new ᛴᛶᛲᲀ((byte) 29);
                    this.ᛶᛴᛵᲁ = new ᲀᛳᛱᛵ((byte) 2);
                    this.ᛸᛲᛵᲁ = new ᲁᲁᲁᛷ(r12, r13, r14, r15, this, this);
                    this.ᛴᛱᛲᛵ = new ᛲᛸᛱᲇ(r0);
                    this.ᲇᛸᛵᛶ = new ᛷᛲᲈᛲ((byte) 2);
                    r10.ᛸᛲᛵᲁ = this;
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public static void ᛲᛲᛸᲈ(ᛳᛶᛴᲁ r1) {
        if (r1 instanceof ᛴᛸᛴᛴ) {
            ((ᛴᛸᛴᛴ) r1).ᲇᛲᛲᛳ();
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Cannot release anything but an EngineResource");
        }
    }

    public static void ᛸᛲᛵᲁ(String str, long j, ᲈᛲᲀ r4) {
        Log.v("Engine", str + " in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(j) + "ms, key: " + r4);
    }

    public static void ᲇᛲᛲᛳ(String str, ᛴᛸᛴᛴ r5) {
        Bitmap bitmap;
        if (Log.isLoggable("GlideMemoryTracking", 3)) {
            Object obj = r5.ᲁᲈᲁᛶ.get();
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            } else {
                bitmap = obj instanceof BitmapDrawable ? ((BitmapDrawable) obj).getBitmap() : null;
            }
            if (bitmap == null) {
                return;
            }
            Log.d("GlideMemoryTracking", "Engine [Device: " + Build.DEVICE + "]: Loaded bitmap [ID: " + System.identityHashCode(bitmap) + "] from memory cache (" + str + "). Size: [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] (" + ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap) + " bytes)");
        }
    }

    public final void ᛴᛱᛲᛵ(ᲈᛲᲀ r4, ᛴᛸᛴᛴ r5) {
        ᛸᲀᲈᛷ r0 = this.ᛲᛲᛸᲈ;
        synchronized (r0) {
            ᛵᛵᛵᛱ r1 = (ᛵᛵᛵᛱ) ((HashMap) r0.ᲁᲈᲁᛶ).remove(r4);
            if (r1 != null) {
                r1.ᲇᛲᛲᛳ = null;
                r1.clear();
            }
        }
        if (r5.ᛴᛱᛲᛵ) {
        } else {
            this.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(r5, false);
        }
    }

    public final ᛸᲀᲈᛷ ᛶᛴᛵᲁ(ᛱᲁᲀᲈ r24, Object obj, ᲀᛱᲀᲀ r26, int i, int i2, Class cls, Class cls2, ᲁᛱᲀᛳ r31, ᲇᛲᛲᛵ r32, ᛸᲁᛳᲇ r33, boolean z, boolean z2, ᛲᛷᛴᛶ r36, boolean z3, boolean z4, ᛲᛴᲈᛸ r39, ᲇᛵᛲᛴ r40) {
        long jElapsedRealtimeNanos = ᲁᲈᲁᛶ ? SystemClock.elapsedRealtimeNanos() : 0L;
        this.ᲈᛵᲇᛶ.getClass();
        ᲈᛲᲀ r4 = new ᲈᛲᲀ(obj, r26, i, i2, r33, cls, cls2, r36);
        synchronized (this) {
            ᛴᛸᛴᛴ r5 = ᲈᛵᲇᛶ(r4, z3, jElapsedRealtimeNanos);
            if (r5 == null) {
                return ᲁᲈᲁᛶ(r24, obj, r26, i, i2, cls, cls2, r31, r32, r33, z, z2, r36, z3, z4, r39, r40, r4, jElapsedRealtimeNanos);
            }
            r39.ᲀᛵᛵᲁ(r5, 5);
            return null;
        }
    }

    public final ᛸᲀᲈᛷ ᲁᲈᲁᛶ(ᛱᲁᲀᲈ r17, Object obj, ᲀᛱᲀᲀ r19, int i, int i2, Class cls, Class cls2, ᲁᛱᲀᛳ r24, ᲇᛲᛲᛵ r25, ᛸᲁᛳᲇ r26, boolean z, boolean z2, ᛲᛷᛴᛶ r29, boolean z3, boolean z4, ᛲᛴᲈᛸ r32, ᲇᛵᛲᛴ r33, ᲈᛲᲀ r34, long j) {
        ᛷᛵᛳᛱ r1;
        ᛸᛷᛱᛸ r14 = (ᛸᛷᛱᛸ) this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.get(r34);
        if (r14 != null) {
            r14.ᛶᛴᛵᲁ(r32, r33);
            if (ᲁᲈᲁᛶ) {
                ᛸᛲᛵᲁ("Added to existing load", j, r34);
            }
            return new ᛸᲀᲈᛷ(this, r32, r14);
        }
        ᛸᛷᛱᛸ r15 = (ᛸᛷᛱᛸ) ((ᛸᲀᲈᛷ) this.ᛸᛲᛵᲁ.ᛶᛲᲁᲀ).ᛶᛴᛵᲁ();
        synchronized (r15) {
            r15.ᛲᛴᲁᛷ = r34;
            r15.ᲇᲈᛱᛵ = z3;
            r15.ᛵᛷᛶ = z4;
        }
        ᛲᛸᛱᲇ r16 = this.ᛴᛱᛲᛵ;
        ᛱᛴᛶᛲ r12 = (ᛱᛴᛶᛲ) ((ᛸᲀᲈᛷ) r16.ᛸᛲᛵᲁ).ᛶᛴᛵᲁ();
        int i3 = r16.ᲈᛵᲇᛶ;
        r16.ᲈᛵᲇᛶ = i3 + 1;
        ᛷᛴᛴᛷ r9 = r12.ᛴᛱᛲᛵ;
        ᛳᲈᲁᛴ r18 = r12.ᛸᛳᛱᛷ;
        r9.ᲇᛲᛲᛳ = r17;
        r9.ᛸᛲᛵᲁ = obj;
        r9.ᲁᛱᲇᛳ = r19;
        r9.ᲇᛸᛵᛶ = i;
        r9.ᛴᛱᛲᛵ = i2;
        r9.ᲇᲈᛱᛵ = r25;
        r9.ᛲᛲᛸᲈ = cls;
        r9.ᲁᲈᲁᛶ = r18;
        r9.ᛷᲈᛸᲀ = cls2;
        r9.ᛲᛴᲁᛷ = r24;
        r9.ᛸᛳᛱᛷ = r29;
        r9.ᲀᛵᛵᲁ = r26;
        r9.ᛵᛷᛶ = z;
        r9.ᛸᛳᛶᲁ = z2;
        r12.ᛶᛲᲁᲀ = r17;
        r12.ᲁᛱᲇᛳ = r19;
        r12.ᛲᛴᲁᛷ = r24;
        r12.ᲇᲈᛱᛵ = r34;
        r12.ᛵᛷᛶ = i;
        r12.ᛸᛳᛶᲁ = i2;
        r12.ᲁᛵᲀᛵ = r25;
        r12.ᲈᛶᛱᛳ = r29;
        r12.ᛵᲇᛴᲇ = r15;
        r12.ᛸᛴᲈᛳ = i3;
        r12.ᛵᛱᛲᛴ = 1;
        r12.ᛶᛱᛳᛸ = obj;
        r12.ᲇᲈᛷᲈ = r17.ᲁᲈᲁᛶ;
        r12.ᛳᲈᲁᛲ = (Supplier) r29.ᲇᛲᛲᛳ(ᛱᛴᛶᛲ.ᲇᛱᲈᛵ);
        ᲀᛳᛱᛵ r2 = this.ᛶᛴᛵᲁ;
        r2.getClass();
        r2.ᛶᛴᛵᲁ.put(r34, r15);
        r15.ᛶᛴᛵᲁ(r32, r33);
        synchronized (r15) {
            r15.ᛶᛱᛳᛸ = r12;
            int i4 = r12.ᛲᛲᛸᲈ(1);
            if (i4 == 2 || i4 == 3) {
                r1 = r15.ᛷᲈᛸᲀ;
            } else {
                r1 = r15.ᛵᛷᛶ ? r15.ᛶᛲᲁᲀ : r15.ᲁᲈᛳᛸ;
            }
            r1.execute(r12);
        }
        if (ᲁᲈᲁᛶ) {
            ᛸᛲᛵᲁ("Started new load", j, r34);
        }
        return new ᛸᲀᲈᛷ(this, r32, r15);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x001c), top: B:16:0x0003 }] */
    public final synchronized void ᲇᛸᛵᛶ(ᛸᛷᛱᛸ r2, ᲈᛲᲀ r3, ᛴᛸᛴᛴ r4) {
        HashMap map;
        if (r4 != null) {
            if (r4.ᛴᛱᛲᛵ) {
                this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r3, r4);
            }
            ᲀᛳᛱᛵ r5 = this.ᛶᛴᛵᲁ;
            r5.getClass();
            r2.getClass();
            map = r5.ᛶᛴᛵᲁ;
            if (r2 == map.get(r3)) {
                map.remove(r3);
            }
        } else {
            ᲀᛳᛱᛵ r6 = this.ᛶᛴᛵᲁ;
            r6.getClass();
            r2.getClass();
            map = r6.ᛶᛴᛵᲁ;
            if (r2 == map.get(r3)) {
                map.remove(r3);
            }
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ᛴᛸᛴᛴ ᲈᛵᲇᛶ(ᲈᛲᲀ r10, boolean z, long j) {
        ᛴᛸᛴᛴ r2;
        Object obj;
        ᛱᛸᲈ r8;
        ᲈᛲᲀ r7;
        ᛴᛸᛴᛴ r4;
        if (z) {
            ᛸᲀᲈᛷ r11 = this.ᛲᛲᛸᲈ;
            synchronized (r11) {
                ᛵᛵᛵᛱ r1 = (ᛵᛵᛵᛱ) ((HashMap) r11.ᲁᲈᲁᛶ).get(r10);
                if (r1 == null) {
                    r2 = null;
                } else {
                    r2 = (ᛴᛸᛴᛴ) r1.get();
                    if (r2 == null) {
                        r11.ᲁᲈᲁᛶ(r1);
                    }
                }
            }
            if (r2 != null) {
                r2.ᛶᛴᛵᲁ();
                if (ᲁᲈᲁᛶ) {
                    ᛸᛲᛵᲁ("Loaded resource from active resources", j, r10);
                }
                if (Log.isLoggable("GlideMemoryTracking", 3)) {
                    ᲇᛲᛲᛳ("active", r2);
                }
                return r2;
            }
            ᛷᲇᛸᛳ r3 = this.ᲇᛲᛲᛳ;
            synchronized (r3) {
                ᲈᛴᛸᛳ r5 = (ᲈᛴᛸᛳ) r3.ᛶᛴᛵᲁ.remove(r10);
                if (r5 == null) {
                    obj = null;
                } else {
                    r3.ᲇᛲᛲᛳ -= (long) r5.ᲈᛵᲇᛶ;
                    obj = r5.ᛶᛴᛵᲁ;
                }
            }
            ᛳᛶᛴᲁ r6 = (ᛳᛶᛴᲁ) obj;
            if (r6 == null) {
                r8 = this;
                r7 = r10;
                r4 = null;
            } else if (r6 instanceof ᛴᛸᛴᛴ) {
                r4 = (ᛴᛸᛴᛴ) r6;
                r8 = this;
                r7 = r10;
            } else {
                r8 = this;
                r7 = r10;
                r4 = new ᛴᛸᛴᛴ(r6, true, true, r7, r8);
            }
            if (r4 != null) {
                r4.ᛶᛴᛵᲁ();
                r8.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r7, r4);
                if (ᲁᲈᲁᛶ) {
                    ᛸᛲᛵᲁ("Loaded resource from cache", j, r7);
                }
                if (Log.isLoggable("GlideMemoryTracking", 3)) {
                    ᲇᛲᛲᛳ("cache", r4);
                }
                return r4;
            }
        }
        return null;
    }
}
