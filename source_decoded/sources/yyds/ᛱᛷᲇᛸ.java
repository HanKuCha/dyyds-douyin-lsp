package yyds;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᛷᲇᛸ extends ᛱᛴᲀᲁ {
    protected ᛳᛳᛸᛳ dialogImpl;
    public CharSequence ᛱᛸᛷᛸ;
    public int ᛳᛱᲈᛳ;
    public ᛳᛱᛶᛸ ᛴᛸᲁᛷ;
    public ᛲᲀᛶᛵ ᛵᛱᛲᛴ;
    public String ᛵᛸᛵᛴ;
    public ᛷᲁᲁᛶ ᛶᛱᛸᛲ;
    public ᛲᲀᛶᛵ ᛶᛲᲈᲈ;
    public ᛷᲁᲁᛶ ᛶᛷᛷᛶ;
    public String ᛶᲈᛸ;
    public ᛵᛷᛳᲁ ᛷᲀᛴᛱ;
    public ᛷᲁᲁᛶ ᛸᛲᲁᲀ;
    public ᛱᛷᲇᛸ ᲀᛱᛶ;
    public String ᲀᲈᛳᲁ;
    public ᛶᲀᲁᛲ ᲇᛱᲈᛵ;
    public String ᲇᛵᲀᛷ;
    public ᲈᲇᛱᲀ ᲇᲀᛴᛸ;
    public boolean ᲁᛱᲀᲈ = true;
    public boolean ᲁᛳᛵᲀ = true;
    public float ᛶᛵ = ᛱᲇᲇᲈ.ᲁᲈᲁᛶ;
    public int ᛷᲀᛸᛶ = 1;
    public boolean ᛳᲁᲇ = true;

    public ᛱᛷᲇᛸ() {
        ᛷᲁᲁᛶ r1 = new ᛷᲁᲁᛶ();
        r1.ᛸᛲᛵᲁ = true;
        this.ᛶᛱᛸᛲ = r1;
        ᛷᲁᲁᛶ r2 = new ᛷᲁᲁᛶ();
        r2.ᛸᛲᛵᲁ = true;
        this.ᛸᛲᲁᲀ = r2;
        ᛷᲁᲁᛶ r3 = new ᛷᲁᲁᛶ();
        r3.ᛸᛲᛵᲁ = true;
        this.ᛶᛷᛷᛶ = r3;
        this.ᲀᛱᛶ = this;
    }

    public static ᛱᛷᲇᛸ ᲁᛳᛵᲀ(Context context) {
        ᛱᛷᲇᛸ r0 = new ᛱᛷᲇᛸ();
        r0.ᲁᛱᲀᲈ = true;
        r0.ᲁᛳᛵᲀ = true;
        r0.ᛶᛵ = ᛱᲇᲇᲈ.ᲁᲈᲁᛶ;
        r0.ᛷᲀᛸᛶ = 1;
        r0.ᛳᲁᲇ = true;
        ᛷᲁᲁᛶ r2 = new ᛷᲁᲁᛶ();
        r2.ᛸᛲᛵᲁ = true;
        r0.ᛶᛱᛸᛲ = r2;
        ᛷᲁᲁᛶ r3 = new ᛷᲁᲁᛶ();
        r3.ᛸᛲᛵᲁ = true;
        r0.ᛸᛲᲁᲀ = r3;
        ᛷᲁᲁᛶ r4 = new ᛷᲁᲁᛶ();
        r4.ᛸᛲᛵᲁ = true;
        r0.ᛶᛷᛷᛶ = r4;
        r0.ᲀᛱᛶ = r0;
        r0.ᛶᛲᲁᲀ = context;
        return r0;
    }

    public void ᛳᛱᲈᛳ(String str, ᲀᲀᛳᛴ r2) {
        this.ᛶᲈᛸ = str;
        this.ᛵᛱᛲᛴ = r2;
        ᛶᛷᛷᛶ();
    }

    public final boolean ᛳᲁᲇ() {
        this.ᲇᲈᛱᛵ.getClass();
        return this.ᲁᛱᲀᲈ;
    }

    public ᛳᛳᛸᛳ ᛴᛸᲁᛷ() {
        return this.dialogImpl;
    }

    public boolean ᛶᛱᛸᛲ() {
        int i = this.ᛳᛱᲈᛳ;
        if (i != 0) {
            return i == 1;
        }
        return this.ᲁᛱᲇᛳ;
    }

    public final void ᛶᛵ() {
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᲁᛳᲁᛳ(this, (byte) 1));
    }

    public void ᛶᛷᛷᛶ() {
        if (ᛴᛸᲁᛷ() == null) {
            return;
        }
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᲁᛳᲁᛳ(this, (byte) 0));
    }

    public final void ᛷᲀᛸᛶ(Context context) {
        this.ᛶᛲᲁᲀ = context;
        ᲇᛲᛲᛳ();
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(ᛲᛴᲁᛷ());
            return;
        }
        ᛲᲀᛳᛶ();
        this.ᲇᲈᛱᛵ.getClass();
        int i = ᛲᲀᛳᛶ() ? 1712062600 : 1712062601;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        }
        View view = ᛴᛱᛲᛵ(context, i);
        this.dialogImpl = new ᛳᛳᛸᛳ(this, view);
        if (view != null) {
            view.setTag(this.ᲀᛱᛶ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }

    public boolean ᛸᛲᲁᲀ() {
        return false;
    }

    public ᛱᛷᲇᛸ ᲀᛱᛶ(CharSequence charSequence) {
        this.ᲀᲈᛳᲁ = (String) charSequence;
        ᛶᛷᛷᛶ();
        return this;
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final void ᲀᲈᛳᲁ() {
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(ᛲᛴᲁᛷ());
            this.ᛲᛴᲁᛷ = false;
        }
        if (ᛴᛸᲁᛷ().ᲀᛵᛵᲁ != null) {
            ᛴᛸᲁᛷ().ᲀᛵᛵᲁ.removeAllViews();
        }
        if (ᛴᛸᲁᛷ().ᛸᛳᛱᛷ != null) {
            ᛴᛸᲁᛷ().ᛸᛳᛱᛷ.removeAllViews();
        }
        ᛲᲀᛳᛶ();
        this.ᲇᲈᛱᛵ.getClass();
        int i = ᛲᲀᛳᛶ() ? 1712062600 : 1712062601;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        }
        this.ᛸᛳᛶᲁ = 0L;
        View view = ᛸᛲᛵᲁ(i);
        this.dialogImpl = new ᛳᛳᛸᛳ(this, view);
        if (view != null) {
            view.setTag(this.ᲀᛱᛶ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }

    public final void ᲇᛳᛸᛱ() {
        ᲇᛲᛲᛳ();
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(ᛲᛴᲁᛷ());
            return;
        }
        ᛲᲀᛳᛶ();
        this.ᲇᲈᛱᛵ.getClass();
        int i = ᛲᲀᛳᛶ() ? 1712062600 : 1712062601;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        }
        View view = ᛸᛲᛵᲁ(i);
        this.dialogImpl = new ᛳᛳᛸᛳ(this, view);
        if (view != null) {
            view.setTag(this.ᲀᛱᛶ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }
}
