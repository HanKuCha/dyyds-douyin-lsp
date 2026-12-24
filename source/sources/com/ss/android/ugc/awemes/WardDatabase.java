package com.ss.android.ugc.awemes;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import yyds.ᛱᛲᛸᲁ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛲᛲᛷ;
import yyds.ᛲᛲᲈᛶ;
import yyds.ᛲᲁᲇᛱ;
import yyds.ᛲᲈᛴᛵ;
import yyds.ᛳᛳᛸᛴ;
import yyds.ᛴᛸᛲᛶ;
import yyds.ᛵᛱᛲᛴ;
import yyds.ᛵᛴᛸᛴ;
import yyds.ᛶᛲᲈᲁ;
import yyds.ᛶᛳᛲᲇ;
import yyds.ᛶᛳᛵᛵ;
import yyds.ᛶᛸᲁᲈ;
import yyds.ᛶᲀᲇᲁ;
import yyds.ᛶᲁᲁᲁ;
import yyds.ᛶᲇᛳᲈ;
import yyds.ᛷᛲᛲᛵ;
import yyds.ᛷᛶᛴᲁ;
import yyds.ᛷᲀ;
import yyds.ᛷᲀᛴᛱ;
import yyds.ᛷᲁᛷᛷ;
import yyds.ᛸᛲᲁᲀ;
import yyds.ᛸᛳᛴᛲ;
import yyds.ᛸᛴᛷᛷ;
import yyds.ᛸᲀᲈᛷ;
import yyds.ᛸᲁᛴᲇ;
import yyds.ᛸᲁᲇᛱ;
import yyds.ᲀᛷᛷᛱ;
import yyds.ᲁᛱᛶᛷ;
import yyds.ᲁᛳᲀᛸ;
import yyds.ᲁᲇᛷᛱ;
import yyds.ᲈᛴᛱᛵ;
import yyds.ᲈᲀᲇᛳ;
import yyds.ᲈᲁᛲᛱ;
import yyds.ᲈᲇᛱᲁ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class WardDatabase {
    public static final ᲈᲁᛲᛱ ᛲᛴᲁᛷ;
    public static final ᲈᲁᛲᛱ ᛶᛲᲁᲀ;
    public static final ᲁᛳᲀᛸ ᛷᲈᛸᲀ;
    public static final ᲈᲁᛲᛱ ᲁᛱᲇᛳ;
    public static volatile WardDatabase ᲁᲈᛳᛸ;
    public ᛷᛲᛲᛵ ᛴᛱᛲᛵ;
    public ᛲᲁᲇᛱ ᛶᛴᛵᲁ;
    public ᛴᛸᛲᛶ ᛸᛲᛵᲁ;
    public Executor ᲇᛲᛲᛳ;
    public ᲈᲇᛱᲁ ᲇᛸᛵᛶ;
    public ᲁᲇᛷᛱ ᲈᛵᲇᛶ;
    public final ᛸᲀᲈᛷ ᛲᛲᛸᲈ = new ᛸᲀᲈᛷ((byte) 10);
    public final ThreadLocal ᲁᲈᲁᛶ = new ThreadLocal();
    public final LinkedHashMap ᛸᛳᛱᛷ = new LinkedHashMap();
    public boolean ᲀᛵᛵᲁ = true;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343848567017472L);
        ᛷᲈᛸᲀ = new ᲁᛳᲀᛸ((byte) 21);
        ᛶᛲᲁᲀ = new ᲈᲁᛲᛱ(1, 2, (byte) 0);
        ᲁᛱᲇᛳ = new ᲈᲁᛲᛱ(2, 3, (byte) 1);
        ᛲᛴᲁᛷ = new ᲈᲁᛲᛱ(3, 4, (byte) 2);
    }

    public LinkedHashMap ᛲᛲᛸᲈ() {
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(ᛳᛳᛸᛴ.ᛴᛱᛲᛵ, 10));
        if (i < 16) {
            i = 16;
        }
        return new LinkedHashMap(i);
    }

    public Set ᛴᛱᛲᛵ() {
        return ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(ᛳᛳᛸᛴ.ᛴᛱᛲᛵ, 10)));
    }

    public final Object ᛶᛲᲁᲀ(boolean z, ᛶᲀᲇᲁ r5, ᛲᛲᛷ r6) {
        ᛲᛲᛷ r0 = null;
        if (((AtomicBoolean) this.ᛲᛲᛸᲈ.ᛸᛳᛱᛷ).get()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Database is closed");
            return null;
        }
        ᲈᲇᛱᲁ r3 = this.ᲇᛸᛵᛶ;
        if (r3 == null) {
            r3 = null;
        }
        ᛷᛶᛴᲁ r4 = (ᛷᛶᛴᲁ) r3.ᲀᛵᛵᲁ;
        r4.getClass();
        ᛷᲀ r7 = (ᛷᲀ) r6.ᛶᛴᛵᲁ().ᛳᲈᲁᛲ(ᛷᲀ.ᛲᛲᛸᲈ);
        ᛶᛲᲈᲁ r8 = r7 != null ? r7.ᛴᛱᛲᛵ : null;
        if (r8 != null) {
            return r5.ᛴᛱᛲᛵ(r8, r6);
        }
        ᛶᛲᲈᲁ r9 = new ᛶᛲᲈᲁ(r4.ᲁᲈᲁᛶ, (ᛶᲇᛳᲈ) r4.ᛸᛳᛱᛷ.getValue());
        return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(new ᛷᲀ(r9), new ᛵᛱᛲᛴ(r5, r9, r0, (byte) 11), r6);
    }

    public final void ᛶᛴᛵᲁ() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    public final boolean ᛷᲈᛸᲀ() {
        ᲈᲇᛱᲁ r0 = this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = null;
        }
        ᛶᲁᲁᲁ r1 = (ᛶᲁᲁᲁ) r0.ᲁᲈᛳᛸ;
        if (r1 != null) {
            return r1.isOpen();
        }
        return false;
    }

    public ᛵᛴᛸᛴ ᛸᛲᛵᲁ() {
        throw new ᛶᛳᛵᛵ();
    }

    public final boolean ᛸᛳᛱᛷ() {
        return ᛷᲈᛸᲀ() && ᲇᛸᛵᛶ().ᲇᲈᛷᲈ().ᛴᛱᛲᛵ();
    }

    public final void ᲀᛵᛵᲁ() {
        ᲇᛸᛵᛶ().ᲇᲈᛷᲈ().ᛸᛲᛵᲁ();
        if (ᛸᛳᛱᛷ()) {
            return;
        }
        ᛷᛲᛲᛵ r2 = this.ᛴᛱᛲᛵ;
        if (r2 == null) {
            r2 = null;
        }
        r2.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(r2.ᲇᛸᛵᛶ, r2.ᛴᛱᛲᛵ);
    }

    public abstract ᲈᲀᲇᛳ ᲁᛱᲇᛳ();

    public final void ᲁᲈᛳᛸ(Runnable runnable) throws Throwable {
        ᛷᲀᛴᛱ r0 = new ᛷᲀᛴᛱ(runnable, (byte) 20);
        if (!ᲁᲈᲁᛶ()) {
            ᛸᛴᛷᛷ.ᛸᛳᛶᲁ(this, new ᛸᛲᲁᲀ((Object) r0, (byte) 26));
            return;
        }
        ᛶᛴᛵᲁ();
        ᛶᛴᛵᲁ();
        ᛶᲁᲁᲁ r6 = ᲇᛸᛵᛶ().ᲇᲈᛷᲈ();
        if (!r6.ᛴᛱᛲᛵ()) {
            ᛷᛲᛲᛵ r1 = this.ᛴᛱᛲᛵ;
            if (r1 == null) {
                r1 = null;
            }
            r1.getClass();
            ᛸᲁᛴᲇ r3 = new ᛸᲁᛴᲇ(r1, null, (byte) 5);
            Thread.interrupted();
            ᲀᛷᛷᛱ.ᛶᲈᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ, new ᛷᲁᛷᛷ(r3, null, (byte) 17));
        }
        if (r6.ᛴᛱᛲᛵ.isWriteAheadLoggingEnabled()) {
            r6.ᲇᛲᛲᛳ();
        } else {
            r6.ᲈᛵᲇᛶ();
        }
        try {
            r0.ᲈᛵᲇᛶ();
            ᲇᛸᛵᛶ().ᲇᲈᛷᲈ().ᲀᛵᛵᲁ();
        } finally {
            ᲀᛵᛵᲁ();
        }
    }

    public final boolean ᲁᲈᲁᛶ() {
        ᲈᲇᛱᲁ r0 = this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = null;
        }
        return ((ᛸᛳᛴᛲ) r0.ᛷᲈᛸᲀ) != null;
    }

    public abstract ᛷᛲᛲᛵ ᲇᛲᛲᛳ();

    public final ᛸᛳᛴᛲ ᲇᛸᛵᛶ() {
        ᲈᲇᛱᲁ r1 = this.ᲇᛸᛵᛶ;
        if (r1 == null) {
            r1 = null;
        }
        ᛸᛳᛴᛲ r2 = (ᛸᛳᛴᛲ) r1.ᛷᲈᛸᲀ;
        if (r2 != null) {
            return r2;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public List ᲈᛵᲇᛶ(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(((ᛱᛲᛸᲁ) entry.getKey()).ᛶᛴᛵᲁ(), entry.getValue());
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }
}
