package yyds;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᛲᲀ extends ᛱᛴᲀᲁ {
    protected WeakReference<ᛳᲁᛶᛳ> dialogImpl;
    public WeakReference ᛵᛱᛲᛴ;
    public int ᛶᛲᲈᲈ;
    public CharSequence ᛶᲈᛸ;
    public ᛵᛱᛵ ᲀᲈᛳᲁ;
    public ᛳᛱᛶᛸ ᲇᛵᲀᛷ;
    public final boolean ᲇᲀᛴᛸ = true;
    public final float ᛱᛸᛷᛸ = ᛱᲇᲇᲈ.ᛸᛳᛱᛷ;
    public final short ᛵᛸᛵᛴ = 1500;
    public float ᲁᛱᲀᲈ = -1.0f;
    public int ᛷᲀᛴᛱ = -1;

    public ᛵᲀᛲᲀ() {
        this.ᛴᛱᛲᛵ = new WeakReference(ᛱᛴᲀᲁ.ᛵᲇᛴᲇ());
        this.ᲁᛱᲇᛳ = false;
    }

    public static ᛵᲀᛲᲀ ᛳᛱᲈᛳ(String str, float f) {
        ᛵᲀᛲᲀ r0 = ᛶᛱᛸᛲ();
        if (r0 == null) {
            return new ᛵᲀᛲᲀ();
        }
        r0.ᛶᛷᛷᛶ(str, 5);
        r0.ᲁᛱᲀᲈ = f;
        r0.ᛸᛲᲁᲀ();
        if (r0.ᛳᲁᲇ() == null) {
            r0.ᲇᛲᛲᛳ();
            ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛳᛸᛱᛶ(r0, (byte) 0));
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ᛵᲀᛲᲀ ᛶᛱᛸᛲ() {
        Activity activity = ᛱᛴᲀᲁ.ᛵᲇᛴᲇ();
        if (activity == 0 || activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        if ((activity instanceof ᛴᛶᛲᛲ) && ((ᛴᛶᛲᛲ) activity).ᲇᛸᛵᛶ().ᛲᛲᛸᲈ == ᲀᲈᛳᛸ.ᛴᛱᛲᛵ) {
            return null;
        }
        for (ᛱᛴᲀᲁ r2 : ᛱᛴᲀᲁ.ᛳᲈᲁᛲ == null ? new ArrayList() : new CopyOnWriteArrayList(ᛱᛴᲀᲁ.ᛳᲈᲁᛲ)) {
            if ((r2 instanceof ᛵᲀᛲᲀ) && r2.ᛲᛴᲁᛷ && r2.ᛵᛷᛶ() == activity) {
                return (ᛵᲀᛲᲀ) r2;
            }
        }
        return new ᛵᲀᛲᲀ();
    }

    public static void ᛶᛵ() {
        ᛵᲀᛲᲀ r0 = ᛶᛱᛸᛲ();
        if (r0 != null) {
            r0.ᛴᛸᲁᛷ();
        }
    }

    public static ᛵᲀᛲᲀ ᲀᛱᛶ(CharSequence charSequence) {
        ᛵᲀᛲᲀ r0 = ᛶᛱᛸᛲ();
        if (r0 == null) {
            return new ᛵᲀᛲᲀ();
        }
        r0.ᛶᛷᛷᛶ(charSequence, 1);
        if (r0.ᛳᲁᲇ() == null) {
            r0.ᲇᛲᛲᛳ();
            ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛳᛸᛱᛶ(r0, (byte) 0));
        }
        return r0;
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final String ᛲᛲᛸᲈ() {
        return ᛵᲀᛲᲀ.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final boolean ᛲᲀᛳᛶ() {
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        return super.ᛲᲀᛳᛶ();
    }

    public final ᛳᲁᛶᛳ ᛳᲁᲇ() {
        WeakReference<ᛳᲁᛶᛳ> weakReference = this.dialogImpl;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void ᛴᛸᲁᛷ() {
        this.ᛲᛴᲁᛷ = false;
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛳᛸᛱᛶ(this, (byte) 2));
    }

    public final void ᛶᛷᛷᛶ(CharSequence charSequence, int i) {
        this.ᛶᲈᛸ = charSequence;
        if (this.ᛶᛲᲈᲈ != i) {
            this.ᛷᲀᛴᛱ = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
            this.ᛶᛲᲈᲈ = i;
            if (ᛳᲁᲇ() != null) {
                ᛳᲁᛶᛳ r2 = ᛳᲁᲇ();
                r2.getClass();
                ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛱᛸᲇᛴ(r2, i));
            }
        }
        ᛸᛲᲁᲀ();
    }

    public final void ᛸᛲᲁᲀ() {
        if (ᛳᲁᲇ() == null) {
            return;
        }
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛳᛸᛱᛶ(this, (byte) 1));
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final void ᲀᲈᛳᲁ() {
        ᛸᛲᲁᲀ();
    }

    public final void ᲁᛳᛵᲀ() {
        this.ᛲᛴᲁᛷ = false;
        new ᛶᛷᛵᛴ((byte) 3).ᲇᛲᛲᛳ(this);
        ᲁᛱᲀᲈ(ᲀᲈᛳᛸ.ᛴᛱᛲᛵ);
        WeakReference<ᛳᲁᛶᛳ> weakReference = this.dialogImpl;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.dialogImpl = null;
        WeakReference weakReference2 = this.ᛵᛱᛲᛴ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.ᛵᛱᛲᛴ = null;
        WeakReference weakReference3 = this.ᛴᛱᛲᛵ;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        WeakReference weakReference4 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
    }
}
