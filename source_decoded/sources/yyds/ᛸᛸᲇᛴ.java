package yyds;

import android.util.CloseGuard;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᲇᛴ implements Cloneable {
    public final ᛵᛳᛴᛳ ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public final ᛷᛳᛱᲁ ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public boolean ᛵᲇᛴᲇ;
    public final CopyOnWriteArrayList ᛶᛱᛳᛸ;
    public ᛷᲈᛳᲁ ᛶᛲᲁᲀ;
    public final AtomicBoolean ᛷᲈᛸᲀ;
    public volatile ᲁᛸᛲᲈ ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public volatile boolean ᛸᛴᲈᛳ;
    public final ᲈᛳᲈᲇ ᲀᛵᛵᲁ;
    public ᛴᲈᲀᛳ ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public CloseGuard ᲁᲈᛳᛸ;
    public final ᲈᛵᛱᲁ ᲁᲈᲁᛶ;
    public ᲀᲇᲈ ᲇᲈᛱᛵ;
    public volatile ᲀᲇᲈ ᲈᛴᛱᲇ;
    public boolean ᲈᛶᛱᛳ;

    static {
        AtomicReferenceFieldUpdater.newUpdater(ᛸᛸᲇᛴ.class, ᲁᛸᛲᲈ.class, "ᛸᛳᛱᛷ");
    }

    public ᛸᛸᲇᛴ(ᛷᛳᛱᲁ r3, ᛵᛳᛴᛳ r4) {
        this.ᛴᛱᛲᛵ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = (ᲈᛵᛱᲁ) r3.ᲇᲀᛴᛸ.ᛲᛲᛸᲈ;
        r3.ᛸᛲᛵᲁ.getClass();
        this.ᛸᛳᛱᛷ = ᲁᛸᛲᲈ.ᛶᛴᛵᲁ;
        ᲈᛳᲈᲇ r5 = new ᲈᛳᲈᲇ(this);
        r5.ᛲᛲᛸᲈ(0L);
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = new AtomicBoolean();
        this.ᛵᲇᛴᲇ = true;
        this.ᛶᛱᛳᛸ = new CopyOnWriteArrayList();
        new AtomicReference(r4.ᲇᛸᛵᛶ);
    }

    public final Object clone() {
        return new ᛸᛸᲇᛴ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0023 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0051, TryCatch #0 {, blocks: (B:7:0x000d, B:19:0x0025, B:21:0x0029, B:23:0x002d, B:25:0x0031, B:26:0x0033, B:28:0x0037, B:30:0x003b, B:32:0x003f, B:37:0x0048, B:10:0x0013, B:13:0x0019, B:16:0x001f), top: B:60:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0029 A[Catch: all -> 0x0051, TryCatch #0 {, blocks: (B:7:0x000d, B:19:0x0025, B:21:0x0029, B:23:0x002d, B:25:0x0031, B:26:0x0033, B:28:0x0037, B:30:0x003b, B:32:0x003f, B:37:0x0048, B:10:0x0013, B:13:0x0019, B:16:0x001f), top: B:60:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x002d A[Catch: all -> 0x0051, TryCatch #0 {, blocks: (B:7:0x000d, B:19:0x0025, B:21:0x0029, B:23:0x002d, B:25:0x0031, B:26:0x0033, B:28:0x0037, B:30:0x003b, B:32:0x003f, B:37:0x0048, B:10:0x0013, B:13:0x0019, B:16:0x001f), top: B:60:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[Catch: all -> 0x0051, TryCatch #0 {, blocks: (B:7:0x000d, B:19:0x0025, B:21:0x0029, B:23:0x002d, B:25:0x0031, B:26:0x0033, B:28:0x0037, B:30:0x003b, B:32:0x003f, B:37:0x0048, B:10:0x0013, B:13:0x0019, B:16:0x001f), top: B:60:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0045  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final IOException ᛲᛲᛸᲈ(ᲀᲇᲈ r4, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        if (r4.equals(this.ᲈᛴᛱᲇ)) {
            synchronized (this) {
                z5 = false;
                if (!z) {
                    z6 = !z2 ? false : false;
                } else if (this.ᛵᛷᛶ) {
                    if (z) {
                        this.ᛵᛷᛶ = false;
                    }
                    if (z2) {
                        this.ᛸᛳᛶᲁ = false;
                    }
                    if (z4) {
                        this.ᲁᛵᲀᛵ = false;
                    }
                    if (z3) {
                        this.ᲈᛶᛱᛳ = false;
                    }
                    if (this.ᛵᛷᛶ) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        z5 = true;
                    }
                    boolean z8 = z5;
                    z5 = z7;
                    z6 = z8;
                } else if ((!z2 && this.ᛸᛳᛶᲁ) || ((z4 && this.ᲁᛵᲀᛵ) || (z3 && this.ᲈᛶᛱᛳ))) {
                    if (z) {
                        this.ᛵᛷᛶ = false;
                    }
                    if (z2) {
                        this.ᛸᛳᛶᲁ = false;
                    }
                    if (z4) {
                        this.ᲁᛵᲀᛵ = false;
                    }
                    if (z3) {
                        this.ᲈᛶᛱᛳ = false;
                    }
                    if (this.ᛵᛷᛶ || this.ᛸᛳᛶᲁ || this.ᲁᛵᲀᛵ || this.ᲈᛶᛱᛳ) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7 && !this.ᛵᲇᛴᲇ) {
                        z5 = true;
                    }
                    boolean z9 = z5;
                    z5 = z7;
                    z6 = z9;
                }
            }
            if (z5) {
                this.ᲈᛴᛱᲇ = null;
                ᛴᲈᲀᛳ r6 = this.ᲁᛱᲇᛳ;
                if (r6 != null) {
                    synchronized (r6) {
                        r6.ᛶᛲᲁᲀ++;
                    }
                }
            }
            if (z6) {
                return ᲈᛵᲇᛶ(iOException);
            }
        }
        return iOException;
    }

    public final ᛸᲈᛸᛷ ᛴᛱᛲᛵ() {
        ArrayList arrayList = new ArrayList();
        ᲁᛱᛶᛶ.ᛳᲁᲇ(this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ, arrayList);
        arrayList.add(new ᛴᛵᛵᛴ((byte) 4));
        arrayList.add(new ᛴᛵᛵᛴ((byte) 2));
        arrayList.add(new ᛴᛵᛵᛴ((byte) 3));
        arrayList.add(ᛴᛵᛵᛴ.ᲇᛲᛲᛳ);
        ᲁᛱᛶᛶ.ᛳᲁᲇ(this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ, arrayList);
        arrayList.add(ᛴᛵᛵᛴ.ᲈᛵᲇᛶ);
        ᛵᛳᛴᛳ r5 = this.ᛲᛲᛸᲈ;
        ᛷᛳᛱᲁ r3 = this.ᛴᛱᛲᛵ;
        try {
            try {
                ᛸᲈᛸᛷ r0 = new ᲁᛵᛴᛸ(this, arrayList, 0, null, r5, r3.ᛸᛴᲈᛳ, r3.ᲈᛴᛱᲇ, r3.ᛶᛱᛳᛸ, r3.ᛲᛲᛸᲈ, r3.ᲈᛶᛱᛳ, r3.ᲇᲀᛴᛸ, r3.ᲀᛵᛵᲁ, r3.ᛷᲈᛸᲀ, r3.ᲁᛵᲀᛵ, r3.ᛶᛲᲁᲀ, r3.ᲁᲈᛳᛸ, r3.ᲇᛸᛵᛶ, r3.ᲁᛱᲇᛳ, r3.ᛲᛴᲁᛷ, r3.ᲇᲈᛱᛵ, r3.ᛵᲇᛴᲇ).ᲈᛵᲇᛶ(r5);
                if (this.ᛸᛴᲈᛳ) {
                    ᛷᲇᛱᛳ.ᲈᛵᲇᛶ(r0);
                    throw new IOException("Canceled");
                }
                ᲁᲈᲁᛶ(null);
                return r0;
            } catch (IOException e) {
                throw ᲁᲈᲁᛶ(e);
            }
        } catch (Throwable th) {
            if (0 == 0) {
                ᲁᲈᲁᛶ(null);
            }
            throw th;
        }
    }

    public final void ᛶᛴᛵᲁ(ᛴᲈᲀᛳ r3) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        if (this.ᲁᛱᲇᛳ != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
        } else {
            this.ᲁᛱᲇᛳ = r3;
            r3.ᲇᲈᛱᛵ.add(new ᲁᛷᛴᲈ(this, this.ᲁᲈᛳᛸ));
        }
    }

    public final ᛸᲈᛸᛷ ᛸᛲᛵᲁ() {
        if (!this.ᛷᲈᛸᲀ.compareAndSet(false, true)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already Executed");
            return null;
        }
        this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ();
        ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        this.ᲁᲈᛳᛸ = closeGuard;
        this.ᛸᛳᛱᛷ.getClass();
        try {
            ᛶᛴᛲᲀ r1 = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
            synchronized (r1) {
                ((ArrayDeque) r1.ᲀᛵᛵᲁ).add(this);
            }
            ᛸᲈᛸᛷ r2 = ᛴᛱᛲᛵ();
            this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(this);
            return r2;
        } catch (Throwable th) {
            this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(this);
            throw th;
        }
    }

    public final Socket ᛸᛳᛱᛷ() {
        ᛴᲈᲀᛳ r0 = this.ᲁᛱᲇᛳ;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        ArrayList arrayList = r0.ᲇᲈᛱᛵ;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.ᲁᛱᲇᛳ = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        r0.ᛵᛷᛶ = System.nanoTime();
        ᲈᛵᛱᲁ r6 = this.ᲁᲈᲁᛶ;
        ConcurrentLinkedQueue concurrentLinkedQueue = r6.ᛸᛲᛵᲁ;
        TimeZone timeZone2 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        if (!r0.ᲀᛵᛵᲁ) {
            r6.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(r6.ᲇᛲᛲᛳ, 0L);
            return null;
        }
        r0.ᲀᛵᛵᲁ = true;
        concurrentLinkedQueue.remove(r0);
        if (concurrentLinkedQueue.isEmpty()) {
            ᛵᛲᛳᛵ r7 = r6.ᲈᛵᲇᛶ;
            synchronized (r7.ᛶᛴᛵᲁ) {
                if (r7.ᛶᛴᛵᲁ()) {
                    r7.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r7);
                }
            }
        }
        return r0.ᲇᛸᛵᛶ;
    }

    public final IOException ᲁᲈᲁᛶ(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.ᛵᲇᛴᲇ) {
                this.ᛵᲇᛴᲇ = false;
                if (!this.ᛵᛷᛶ && !this.ᛸᛳᛶᲁ && !this.ᲁᛵᲀᛵ && !this.ᲈᛶᛱᛳ) {
                    z = true;
                }
            }
        }
        return z ? ᲈᛵᲇᛶ(iOException) : iOException;
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᛸᛴᲈᛳ) {
            return;
        }
        this.ᛸᛴᲈᛳ = true;
        ᲀᲇᲈ r0 = this.ᲈᛴᛱᲇ;
        if (r0 != null) {
            ((ᲁᛳᛱᲁ) r0.ᛸᛲᛵᲁ).cancel();
        }
        Iterator it = this.ᛶᛱᛳᛸ.iterator();
        while (it.hasNext()) {
            ((ᛴᲁᛵᛱ) it.next()).cancel();
        }
        this.ᛸᛳᛱᛷ.getClass();
    }

    public final void ᲇᛸᛵᛶ(boolean z) {
        ᲀᲇᲈ r2;
        synchronized (this) {
            if (!this.ᛵᲇᛴᲇ) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (r2 = this.ᲈᛴᛱᲇ) != null) {
            ((ᲁᛳᛱᲁ) r2.ᛸᛲᛵᲁ).cancel();
            ((ᛸᛸᲇᛴ) r2.ᲈᛵᲇᛶ).ᛲᛲᛸᲈ(r2, true, true, true, true, null);
        }
        this.ᲇᲈᛱᛵ = null;
    }

    public final IOException ᲈᛵᲇᛶ(IOException iOException) {
        IOException interruptedIOException;
        Socket socket;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        ᛴᲈᲀᛳ r0 = this.ᲁᛱᲇᛳ;
        if (r0 != null) {
            synchronized (r0) {
                socket = ᛸᛳᛱᛷ();
            }
            if (this.ᲁᛱᲇᛳ == null) {
                if (socket != null) {
                    ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                }
                this.ᛸᛳᛱᛷ.getClass();
            } else if (socket != null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
                return null;
            }
        }
        if (this.ᛲᛴᲁᛷ || !this.ᲀᛵᛵᲁ.ᛸᛳᛱᛷ()) {
            interruptedIOException = iOException;
        } else {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        }
        ᲁᛸᛲᲈ r2 = this.ᛸᛳᛱᛷ;
        if (iOException != null) {
            r2.getClass();
            return interruptedIOException;
        }
        r2.getClass();
        return interruptedIOException;
    }
}
