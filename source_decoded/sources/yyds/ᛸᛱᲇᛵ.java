package yyds;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᲇᛵ implements ᛱᛸᲇᛳ {
    public final ᲁᛵᲈᛶ ᛲᛲᛸᲈ;
    public final ᲈᛴᛱᛶ ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public final ᲇᛲᛴᛲ ᛶᛲᲁᲀ;
    public final ArrayDeque ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public IOException ᛸᛳᛶᲁ;
    public long ᲀᛵᛵᲁ;
    public final ᛴᛴᲈᲀ ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public final ᛳᛸᛶᛲ ᲁᲈᲁᛶ;
    public final ᲈᛴᛱᛶ ᲇᲈᛱᛵ;

    public ᛸᛱᲇᛵ(int i, ᲁᛵᲈᛶ r5, boolean z, boolean z2, ᛱᛳᛸᲈ r8) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = r5;
        this.ᲁᲈᲁᛶ = new ᛳᛸᛶᛲ(i);
        this.ᲀᛵᛵᲁ = r5.ᲈᛴᛱᲇ.ᛶᛴᛵᲁ();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.ᛷᲈᛸᲀ = arrayDeque;
        this.ᛶᛲᲁᲀ = new ᲇᛲᛴᛲ(this, r5.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ(), z2);
        this.ᲁᛱᲇᛳ = new ᛴᛴᲈᲀ(this, z);
        this.ᛲᛴᲁᛷ = new ᲈᛴᛱᛶ(this);
        this.ᲇᲈᛱᛵ = new ᲈᛴᛱᛶ(this);
        if (r8 == null) {
            if (ᛲᛲᛸᲈ()) {
                return;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("remotely-initiated streams should have headers");
            throw null;
        }
        if (ᛲᛲᛸᲈ()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(r8);
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛳᛵᛳᲁ getSource() {
        return this.ᛶᛲᲁᲀ;
    }

    public final boolean ᛲᛲᛸᲈ() {
        boolean z = (this.ᛴᛱᛲᛵ & 1) == 1;
        this.ᛲᛲᛸᲈ.getClass();
        return true == z;
    }

    public final int ᛴᛱᛲᛵ() {
        int i;
        synchronized (this) {
            i = this.ᛵᛷᛶ;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void ᛶᛴᛵᲁ() {
        boolean z;
        boolean z2;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (this) {
            ᲇᛲᛴᛲ r0 = this.ᛶᛲᲁᲀ;
            if (r0.ᛲᛲᛸᲈ || !r0.ᲀᛵᛵᲁ) {
                z = false;
            } else {
                ᛴᛴᲈᲀ r1 = this.ᲁᛱᲇᛳ;
                if (r1.ᛴᛱᛲᛵ || r1.ᲁᲈᲁᛶ) {
                    z = true;
                } else {
                    z = false;
                }
            }
            z2 = ᲁᲈᲁᛶ();
        }
        if (z) {
            ᲇᛲᛲᛳ(9, null);
        } else {
            if (z2) {
                return;
            }
            this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ);
        }
    }

    public final boolean ᛸᛲᛵᲁ(int i, IOException iOException) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (this) {
            if (ᛴᛱᛲᛵ() == 0) {
                this.ᛵᛷᛶ = i;
                this.ᛸᛳᛶᲁ = iOException;
                notifyAll();
                if (!this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ || !this.ᲁᛱᲇᛳ.ᛴᛱᛲᛵ) {
                    this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ);
                    return true;
                }
            }
            return false;
        }
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛶᲇᲇᛲ ᛸᛳᛱᛷ() {
        return this.ᲁᛱᲇᛳ;
    }

    public final void ᲀᛵᛵᲁ(ᛱᛳᛸᲈ r3, boolean z) {
        boolean z2;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (this) {
            if (this.ᲁᲈᛳᛸ && r3.ᛶᛴᛵᲁ(":status") == null && r3.ᛶᛴᛵᲁ(":method") == null) {
                this.ᛶᛲᲁᲀ.getClass();
            } else {
                this.ᲁᲈᛳᛸ = true;
                this.ᛷᲈᛸᲀ.add(r3);
            }
            if (z) {
                this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ = true;
            }
            z2 = ᲁᲈᲁᛶ();
            notifyAll();
        }
        if (z2) {
            return;
        }
        this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0012, B:11:0x0018, B:13:0x001c), top: B:23:0x0001 }] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (r3.ᲁᲈᛳᛸ == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ᲁᲈᲁᛶ() {
        synchronized (this) {
            if (ᛴᛱᛲᛵ() == 0) {
                ᲇᛲᛴᛲ r0 = this.ᛶᛲᲁᲀ;
                if (r0.ᛲᛲᛸᲈ || r0.ᲀᛵᛵᲁ) {
                    ᛴᛴᲈᲀ r1 = this.ᲁᛱᲇᛳ;
                    if (!r1.ᛴᛱᛲᛵ) {
                        if (r1.ᲁᲈᲁᛶ) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
    }

    public final void ᲇᛲᛲᛳ(int i, IOException iOException) {
        if (ᛸᛲᛵᲁ(i, iOException)) {
            this.ᛲᛲᛸᲈ.ᲁᛵᛵᛶ.ᲁᛱᲇᛳ(this.ᛴᛱᛲᛵ, i);
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        if (ᛸᛲᛵᲁ(i, null)) {
            this.ᛲᛲᛸᲈ.ᲁᛱᲇᛳ(this.ᛴᛱᛲᛵ, i);
        }
    }

    public final void ᲈᛵᲇᛶ() throws IOException {
        ᛴᛴᲈᲀ r0 = this.ᲁᛱᲇᛳ;
        if (r0.ᲁᲈᲁᛶ) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("stream closed");
            return;
        }
        if (r0.ᛴᛱᛲᛵ) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("stream finished");
        } else if (ᛴᛱᛲᛵ() != 0) {
            IOException iOException = this.ᛸᛳᛶᲁ;
            if (iOException != null) {
                throw iOException;
            }
            throw new ᛴᛴᛵᲀ(ᛴᛱᛲᛵ());
        }
    }
}
