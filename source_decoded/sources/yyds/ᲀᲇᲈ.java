package yyds;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.net.SocketException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᲈ implements ᛴᛴᛱᛵ {
    public boolean ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public Object ᲈᛵᲇᛶ;

    public ᲀᲇᲈ(ᲈᛲᛵᛷ r4) {
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = new Object();
        ᛶᛸᲁᲁ r0 = new ᛶᛸᲁᲁ();
        this.ᛸᛲᛵᲁ = r0;
        if (r4.isAttachedToWindow()) {
            Context context = r4.getContext();
            if (!this.ᛶᛴᛵᲁ) {
                context.getApplicationContext().registerComponentCallbacks(r0);
                this.ᛶᛴᛵᲁ = true;
            }
        }
        r4.addOnAttachStateChangeListener(new ᛴᛸᛳᛸ(this, (byte) 0));
    }

    public static IOException ᛸᛲᛵᲁ(ᲀᲇᲈ r11, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            r11.ᛸᛳᛱᛷ(iOException);
        }
        if (z3) {
            ᲁᛸᛲᲈ r3 = ((ᛸᛸᲇᛴ) r11.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ;
            if (iOException != null) {
                r3.getClass();
            } else {
                r3.getClass();
            }
        }
        if (z2) {
            ᲁᛸᛲᲈ r4 = ((ᛸᛸᲇᛴ) r11.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ;
            if (iOException != null) {
                r4.getClass();
            } else {
                r4.getClass();
            }
        }
        return ((ᛸᛸᲇᛴ) r11.ᲈᛵᲇᛶ).ᛲᛲᛸᲈ(r11, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    public final ᲀᛸᲁᛲ ᛲᛲᛸᲈ(ᛸᲈᛸᛷ r9) throws IOException {
        ᲀᲇᲈ r3;
        try {
            String str = r9.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Content-Type");
            if (str == null) {
                str = null;
            }
            long j = ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᲁᲈᲁᛶ(r9);
            r3 = this;
            try {
                return new ᲀᛸᲁᛲ(str, j, new ᲁᛴᛸᛳ(new ᛸᲈᛷᛲ(r3, ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᛸᛳᛱᛷ(r9), j, false)));
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                ((ᛸᛸᲇᛴ) r3.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ.getClass();
                r3.ᛸᛳᛱᛷ(iOException);
                throw iOException;
            }
        } catch (IOException e2) {
            e = e2;
            r3 = this;
        }
    }

    public final File ᛴᛱᛲᛵ() {
        File file;
        synchronized (((ᲇᛸᲀᛶ) this.ᛸᛲᛵᲁ)) {
            ᛱᲁᛴᛴ r1 = (ᛱᲁᛴᛴ) this.ᲈᛵᲇᛶ;
            if (r1.ᛴᛱᛲᛵ != this) {
                throw new IllegalStateException();
            }
            if (!r1.ᲇᛸᛵᛶ) {
                ((boolean[]) this.ᲇᛲᛲᛳ)[0] = true;
            }
            file = r1.ᲈᛵᲇᛶ(0);
            ((ᲇᛸᲀᛶ) this.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ.mkdirs();
        }
        return file;
    }

    @Override // yyds.ᛴᛴᛱᛵ
    public final void ᛶᛴᛵᲁ(ᛸᛷᲀᲁ r2) {
        synchronized (this.ᲇᛲᛲᛳ) {
            if (!r2.ᲁᛵᲀᛵ) {
                r2.ᲁᛵᲀᛵ = true;
                r2.ᲈᛵᲇᛶ();
            }
        }
    }

    public final void ᛸᛳᛱᛷ(IOException iOException) {
        this.ᛶᛴᛵᲁ = true;
        ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ().ᛸᛲᛵᲁ((ᛸᛸᲇᛴ) this.ᲈᛵᲇᛶ, iOException);
    }

    public final ᛸᛴᲇ ᲀᛵᛵᲁ() throws SocketException {
        ᛸᛸᲇᛴ r0 = (ᛸᛸᲇᛴ) this.ᲈᛵᲇᛶ;
        if (r0.ᛲᛴᲁᛷ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            return null;
        }
        r0.ᛲᛴᲁᛷ = true;
        r0.ᲀᛵᛵᲁ.ᛸᛳᛱᛷ();
        synchronized (r0) {
            if (r0.ᲈᛴᛱᲇ == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (r0.ᲁᛵᲀᛵ || r0.ᲈᛶᛱᛳ) {
                throw new IllegalStateException("Check failed.");
            }
            if (r0.ᛵᛷᛶ) {
                throw new IllegalStateException("Check failed.");
            }
            if (!r0.ᛸᛳᛶᲁ) {
                throw new IllegalStateException("Check failed.");
            }
            r0.ᛸᛳᛶᲁ = false;
            r0.ᲁᛵᲀᛵ = true;
            r0.ᲈᛶᛱᛳ = true;
        }
        ᛴᲈᲀᛳ r1 = (ᛴᲈᲀᛳ) ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ();
        r1.ᲇᛸᛵᛶ.setSoTimeout(0);
        r1.ᲁᲈᲁᛶ();
        return new ᛸᛴᲇ(this);
    }

    public final ᛳᛱᛶ ᲁᲈᲁᛶ(boolean z) throws IOException {
        try {
            ᛳᛱᛶ r2 = ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᲀᛵᛵᲁ(z);
            if (r2 != null) {
                r2.ᲁᛱᲇᛳ = this;
            }
            return r2;
        } catch (IOException e) {
            ((ᛸᛸᲇᛴ) this.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ.getClass();
            ᛸᛳᛱᛷ(e);
            throw e;
        }
    }

    public final void ᲇᛲᛲᛳ() {
        ((ᲇᛸᲀᛶ) this.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ(this, false);
    }

    public final ᛴᲈᲀᛳ ᲇᛸᛵᛶ() {
        ᛸᛷᛵᛲ r2 = ((ᲁᛳᛱᲁ) this.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ();
        ᛴᲈᲀᛳ r3 = r2 instanceof ᛴᲈᲀᛳ ? (ᛴᲈᲀᛳ) r2 : null;
        if (r3 != null) {
            return r3;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("no connection for CONNECT tunnels");
        return null;
    }

    @Override // yyds.ᛴᛴᛱᛵ
    public final ᛸᛷᲀᲁ ᲈᛵᲇᛶ() {
        ᛸᛷᲀᲁ r1;
        synchronized (this.ᲇᛲᛲᛳ) {
            ((ᲈᛲᛵᛷ) this.ᲈᛵᲇᛶ).getUniqueDrawingId();
            r1 = new ᛸᛷᲀᲁ(new ᛲᛱᛶᛶ());
        }
        return r1;
    }

    public ᲀᲇᲈ(ᛸᛸᲇᛴ r1, ᛷᲈᛳᲁ r2, ᲁᛳᛱᲁ r3) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = r3;
    }

    public ᲀᲇᲈ() {
        this.ᲇᛲᛲᛳ = new Object();
        this.ᲈᛵᲇᛶ = new ArrayList();
        this.ᛸᛲᛵᲁ = new ArrayList();
        this.ᛶᛴᛵᲁ = true;
    }

    public ᲀᲇᲈ(ᛳᲈᲁᛴ r2, ᲀᲈᲈ r3) {
        this.ᛸᛲᛵᲁ = new ᲇᛵᛸᲀ(this);
        this.ᲇᛲᛲᛳ = r2;
        this.ᲈᛵᲇᛶ = r3;
    }

    public ᲀᲇᲈ(ᲇᛸᲀᛶ r1, ᛱᲁᛴᛴ r2) {
        this.ᛸᛲᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r2.ᲇᛸᛵᛶ ? null : new boolean[r1.ᲁᲈᛳᛸ];
    }
}
