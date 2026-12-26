package yyds;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛶᛷ implements ᲇᛲᛷᛱ, ᲈᲈᛱᛳ {
    public final ᛱᛴᛶᛲ ᛲᛲᛸᲈ;
    public final ᛷᛴᛴᛷ ᛴᛱᛲᛵ;
    public volatile ᲀᛱᛸᛷ ᛷᲈᛸᲀ;
    public volatile ᛳᲇᛱᲇ ᛸᛳᛱᛷ;
    public volatile Object ᲀᛵᛵᲁ;
    public volatile ᛵᲇᛸᲁ ᲁᲈᛳᛸ;
    public volatile int ᲁᲈᲁᛶ;

    public ᛸᛶᛶᛷ(ᛷᛴᛴᛷ r1, ᛱᛴᛶᛲ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // yyds.ᲇᛲᛷᛱ
    public final void cancel() {
        ᲀᛱᛸᛷ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ.cancel();
        }
    }

    @Override // yyds.ᲈᲈᛱᛳ
    public final void ᛶᛴᛵᲁ(ᲀᛱᲀᲀ r1, Exception exc, ᛴᛴᲁᛲ r3, int i) {
        this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r1, exc, r3, this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // yyds.ᲇᛲᛷᛱ
    public final boolean ᛸᛲᛵᲁ() {
        boolean z;
        if (this.ᲀᛵᛵᲁ == null) {
            if (this.ᛸᛳᛱᛷ != null) {
            }
            this.ᛸᛳᛱᛷ = null;
            this.ᛷᲈᛸᲀ = null;
            z = false;
            while (!z) {
                ArrayList arrayList = this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
                int i = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i + 1;
                this.ᛷᲈᛸᲀ = (ᲀᛱᛸᛷ) arrayList.get(i);
                if (this.ᛷᲈᛸᲀ == null) {
                }
            }
            return z;
        }
        Object obj = this.ᲀᛵᛵᲁ;
        this.ᲀᛵᛵᲁ = null;
        try {
            if (ᲇᛲᛲᛳ(obj)) {
                if (this.ᛸᛳᛱᛷ != null || !this.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ()) {
                    this.ᛸᛳᛱᛷ = null;
                    this.ᛷᲈᛸᲀ = null;
                    z = false;
                    while (!z && this.ᲁᲈᲁᛶ < this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ().size()) {
                        ArrayList arrayList2 = this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
                        int i2 = this.ᲁᲈᲁᛶ;
                        this.ᲁᲈᲁᛶ = i2 + 1;
                        this.ᛷᲈᛸᲀ = (ᲀᛱᛸᛷ) arrayList2.get(i2);
                        if (this.ᛷᲈᛸᲀ == null && (this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ()) || this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ()) != null)) {
                            this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ.ᛲᛴᲁᛷ, new ᲇᛱᛳᛶ((byte) 21, (Object) this, (Object) this.ᛷᲈᛸᲀ, false));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
            }
        }
        return true;
    }

    public final boolean ᲇᛲᛲᛳ(Object obj) throws Throwable {
        Throwable th;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            ᛷᛵᛳᲀ r6 = this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ(obj);
            Object obj2 = r6.ᲇᛸᛵᛶ();
            ᛵᲁᲀᲁ r8 = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ(obj2);
            ᛸᲀᲈᛷ r9 = new ᛸᲀᲈᛷ(r8, obj2, this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ, (byte) 11);
            ᲀᛱᲀᲀ r10 = this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ;
            ᛷᛴᛴᛷ r11 = this.ᛴᛱᛲᛵ;
            ᛵᲇᛸᲁ r7 = new ᛵᲇᛸᲁ(r10, r11.ᲁᛱᲇᛳ);
            ᲈᛵᛶᲈ r12 = r11.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ();
            r12.ᛶᛲᲁᲀ(r7, r9);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + r7 + ", data: " + obj + ", encoder: " + r8 + ", duration: " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
            }
            if (r12.ᲇᛲᛲᛳ(r7) != null) {
                this.ᲁᲈᛳᛸ = r7;
                this.ᛸᛳᛱᛷ = new ᛳᲇᛱᲇ(Collections.singletonList(this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ), this.ᛴᛱᛲᛵ, this);
                this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.ᲁᲈᛳᛸ + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ, r6.ᲇᛸᛵᛶ(), this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ, this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(), this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // yyds.ᲈᲈᛱᛳ
    public final void ᲈᛵᲇᛶ(ᲀᛱᲀᲀ r1, Object obj, ᛴᛴᲁᛲ r3, int i, ᲀᛱᲀᲀ r5) {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(r1, obj, r3, this.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(), r1);
    }
}
