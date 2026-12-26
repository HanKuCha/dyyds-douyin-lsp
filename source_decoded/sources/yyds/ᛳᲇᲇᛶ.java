package yyds;

import android.app.Activity;
import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᲇᲇᛶ extends ᛱᛴᲀᲁ {
    protected ᲇᲇᛶᲀ dialogImpl;
    public ᲈᲇᛱᲀ ᛱᛸᛷᛸ;
    public int ᛳᛱᲈᛳ;
    public ᛷᲁᲁᛶ ᛳᲁᲇ;
    public String ᛵᛱᛲᛴ;
    public ᛳᛱᛶᛸ ᛵᛸᛵᛴ;
    public ᛳᲈᛵᛱ ᛶᛱᛸᛲ;
    public String ᛶᛲᲈᲈ;
    public String ᛶᛵ;
    public ᲀᲀᛳᛴ ᛶᛷᛷᛶ;
    public int ᛶᲈᛸ;
    public CharSequence ᛷᲀᛴᛱ;
    public ᛲᲀᛶᛵ ᛸᛲᲁᲀ;
    public ᲇᛳᛴᛵ ᲀᛱᛶ;
    public int ᲀᲈᛳᲁ;
    public String ᲁᛱᲀᲈ;
    public String ᲁᛳᛵᲀ;
    public String ᲇᛱᲈᛵ;
    public boolean ᲇᲀᛴᛸ = true;
    public ᛳᲇᲇᛶ ᲇᛵᲀᛷ = this;
    public float ᛴᛸᲁᛷ = ᛱᲇᲇᲈ.ᛲᛲᛸᲈ;

    public static ᛳᲇᲇᛶ ᲁᛳᛵᲀ(Context context) {
        ᛳᲇᲇᛶ r0 = new ᛳᲇᲇᛶ();
        r0.ᲇᲀᛴᛸ = true;
        r0.ᲇᛵᲀᛷ = r0;
        r0.ᛴᛸᲁᛷ = ᛱᲇᲇᲈ.ᛲᛲᛸᲈ;
        r0.ᛶᛲᲁᲀ = context;
        return r0;
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public String ᛲᛲᛸᲈ() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public final void ᛳᛱᲈᛳ() {
        int i;
        ᲇᛲᛲᛳ();
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(ᛲᛴᲁᛷ());
            return;
        }
        int i2 = 1712062607;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        } else {
            boolean z = ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            i = z ? 1712062606 : 1712062607;
        }
        if (i != 0) {
            i2 = i;
        } else if (ᛲᲀᛳᛶ()) {
            i2 = 1712062606;
        }
        View view = ᛸᛲᛵᲁ(i2);
        this.dialogImpl = new ᲇᲇᛶᲀ(this, view);
        if (view != null) {
            view.setTag(this.ᲇᛵᲀᛷ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }

    public boolean ᛳᲁᲇ() {
        return false;
    }

    public boolean ᛴᛸᲁᛷ() {
        int i = this.ᛳᛱᲈᛳ;
        if (i != 0) {
            return i == 1;
        }
        return this.ᲁᛱᲇᛳ;
    }

    public void ᛶᛱᛸᛲ() {
        if (ᛶᛵ() == null) {
            return;
        }
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛵᛲᛷᛳ(this, (byte) 0));
    }

    public ᲇᲇᛶᲀ ᛶᛵ() {
        return this.dialogImpl;
    }

    public final void ᛶᛷᛷᛶ(Activity activity) {
        int i;
        ᲇᛲᛲᛳ();
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛷᲀᛴᛱ(activity, ᛲᛴᲁᛷ());
            return;
        }
        int i2 = 1712062607;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        } else {
            boolean z = ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            i = z ? 1712062606 : 1712062607;
        }
        if (i != 0) {
            i2 = i;
        } else if (ᛲᲀᛳᛶ()) {
            i2 = 1712062606;
        }
        View view = ᛸᛲᛵᲁ(i2);
        this.dialogImpl = new ᲇᲇᛶᲀ(this, view);
        if (view != null) {
            view.setTag(this.ᲇᛵᲀᛷ);
        }
        ᛱᛴᲀᲁ.ᛷᲀᛴᛱ(activity, view);
    }

    public ᛳᲇᲇᛶ ᛸᛲᲁᲀ(CharSequence charSequence, ᲀᲀᛳᛴ r2) {
        this.ᛵᛱᛲᛴ = (String) charSequence;
        this.ᛸᛲᲁᲀ = r2;
        ᛶᛱᛸᛲ();
        return this;
    }

    public final void ᲀᛱᛶ(Context context) {
        int i;
        this.ᛶᛲᲁᲀ = context;
        ᲇᛲᛲᛳ();
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(ᛲᛴᲁᛷ());
            return;
        }
        int i2 = 1712062607;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        } else {
            boolean z = ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            i = z ? 1712062606 : 1712062607;
        }
        if (i != 0) {
            i2 = i;
        } else if (ᛲᲀᛳᛶ()) {
            i2 = 1712062606;
        }
        View view = ᛴᛱᛲᛵ(context, i2);
        this.dialogImpl = new ᲇᲇᛶᲀ(this, view);
        if (view != null) {
            view.setTag(this.ᲇᛵᲀᛷ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public void ᲀᲈᛳᲁ() {
        int i;
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(ᛲᛴᲁᛷ());
            this.ᛲᛴᲁᛷ = false;
        }
        if (ᛶᛵ().ᛲᛲᛸᲈ != null) {
            ᛶᛵ().ᛲᛲᛸᲈ.removeAllViews();
        }
        if (ᛶᛵ().ᛴᛱᛲᛵ != null) {
            ᛶᛵ().ᛴᛱᛲᛵ.removeAllViews();
        }
        int i2 = 1712062607;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        } else {
            boolean z = ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            i = z ? 1712062606 : 1712062607;
        }
        if (i != 0) {
            i2 = i;
        } else if (ᛲᲀᛳᛶ()) {
            i2 = 1712062606;
        }
        this.ᛸᛳᛶᲁ = 0L;
        View view = ᛸᛲᛵᲁ(i2);
        this.dialogImpl = new ᲇᲇᛶᲀ(this, view);
        if (view != null) {
            view.setTag(this.ᲇᛵᲀᛷ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
    }
}
