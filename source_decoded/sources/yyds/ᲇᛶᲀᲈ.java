package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛶᲀᲈ implements Cloneable {
    public boolean ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public boolean ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public boolean ᲁᛵᲀᛵ;
    public boolean ᲈᛶᛱᛳ;
    public ᲇᛲᛲᛵ ᛲᛲᛸᲈ = ᲇᛲᛲᛵ.ᲇᛸᛵᛶ;
    public ᲁᛱᲀᛳ ᲁᲈᲁᛶ = ᲁᛱᲀᛳ.ᲁᲈᲁᛶ;
    public boolean ᛷᲈᛸᲀ = true;
    public int ᲁᲈᛳᛸ = -1;
    public int ᛶᛲᲁᲀ = -1;
    public ᲀᛱᲀᲀ ᲁᛱᲇᛳ = ᲇᛳᲇᲁ.ᲈᛵᲇᛶ;
    public ᛲᛷᛴᛶ ᲇᲈᛱᛵ = new ᛲᛷᛴᛶ();
    public ᛸᲁᛳᲇ ᛵᛷᛶ = new ᛸᲁᛳᲇ(0);
    public Class ᛸᛳᛶᲁ = Object.class;
    public boolean ᛵᲇᛴᲇ = true;

    public static boolean ᲁᲈᲁᛶ(int i, int i2) {
        return (i & i2) != 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ᲇᛶᲀᲈ) {
            return ᛲᛲᛸᲈ((ᲇᛶᲀᲈ) obj);
        }
        return false;
    }

    public int hashCode() {
        return ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(0, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(0, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(1, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᛲᛴᲁᛷ ? 1 : 0, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᛶᛲᲁᲀ, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᲁᲈᛳᛸ, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᛷᲈᛸᲀ ? 1 : 0, ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(0, ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᲀᛵᛵᲁ, ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᛸᛳᛱᛷ, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(1065353216, 17)), null)), null)), null)))))))), this.ᛲᛲᛸᲈ), this.ᲁᲈᲁᛶ), this.ᲇᲈᛱᛵ), this.ᛵᛷᛶ), this.ᛸᛳᛶᲁ), this.ᲁᛱᲇᛳ), null);
    }

    public final boolean ᛲᛲᛸᲈ(ᲇᛶᲀᲈ r3) {
        r3.getClass();
        return this.ᛸᛳᛱᛷ == r3.ᛸᛳᛱᛷ && this.ᲀᛵᛵᲁ == r3.ᲀᛵᛵᲁ && this.ᛷᲈᛸᲀ == r3.ᛷᲈᛸᲀ && this.ᲁᲈᛳᛸ == r3.ᲁᲈᛳᛸ && this.ᛶᛲᲁᲀ == r3.ᛶᛲᲁᲀ && this.ᛲᛴᲁᛷ == r3.ᛲᛴᲁᛷ && this.ᛲᛲᛸᲈ.equals(r3.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ && this.ᲇᲈᛱᛵ.equals(r3.ᲇᲈᛱᛵ) && this.ᛵᛷᛶ.equals(r3.ᛵᛷᛶ) && this.ᛸᛳᛶᲁ.equals(r3.ᛸᛳᛶᲁ) && this.ᲁᛱᲇᛳ.equals(r3.ᲁᛱᲇᛳ);
    }

    public final ᲇᛶᲀᲈ ᛲᛴᲁᛷ(ᲇᛸᛷᛳ r2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛲᛴᲁᛷ(r2);
        }
        this.ᲁᛱᲇᛳ = r2;
        this.ᛴᛱᛲᛵ |= 1024;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᛴᛱᛲᛵ() {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛴᛱᛲᛵ();
        }
        this.ᛸᛳᛱᛷ = 1711800775;
        this.ᛴᛱᛲᛵ = (this.ᛴᛱᛲᛵ | 32) & (-17);
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᛵᛷᛶ(Class cls, ᛵᛷᛱᛲ r3, boolean z) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛵᛷᛶ(cls, r3, z);
        }
        ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(r3);
        this.ᛵᛷᛶ.put(cls, r3);
        int i = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = 67584 | i;
        this.ᛵᲇᛴᲇ = false;
        if (z) {
            this.ᛴᛱᛲᛵ = i | 198656;
            this.ᛲᛴᲁᛷ = true;
        }
        ᛶᛲᲁᲀ();
        return this;
    }

    public final void ᛶᛲᲁᲀ() {
        if (this.ᲁᛵᲀᛵ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You cannot modify locked T, consider clone()");
        }
    }

    public ᲇᛶᲀᲈ ᛶᛴᛵᲁ(ᲇᛶᲀᲈ r4) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛶᛴᛵᲁ(r4);
        }
        int i = r4.ᛴᛱᛲᛵ;
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 1048576)) {
            this.ᛸᛴᲈᛳ = r4.ᛸᛴᲈᛳ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 4)) {
            this.ᛲᛲᛸᲈ = r4.ᛲᛲᛸᲈ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 8)) {
            this.ᲁᲈᲁᛶ = r4.ᲁᲈᲁᛶ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 16)) {
            this.ᛸᛳᛱᛷ = 0;
            this.ᛴᛱᛲᛵ &= -33;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 32)) {
            this.ᛸᛳᛱᛷ = r4.ᛸᛳᛱᛷ;
            this.ᛴᛱᛲᛵ &= -17;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 64)) {
            this.ᲀᛵᛵᲁ = 0;
            this.ᛴᛱᛲᛵ &= -129;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 128)) {
            this.ᲀᛵᛵᲁ = r4.ᲀᛵᛵᲁ;
            this.ᛴᛱᛲᛵ &= -65;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 256)) {
            this.ᛷᲈᛸᲀ = r4.ᛷᲈᛸᲀ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 512)) {
            this.ᛶᛲᲁᲀ = r4.ᛶᛲᲁᲀ;
            this.ᲁᲈᛳᛸ = r4.ᲁᲈᛳᛸ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 1024)) {
            this.ᲁᛱᲇᛳ = r4.ᲁᛱᲇᛳ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 4096)) {
            this.ᛸᛳᛶᲁ = r4.ᛸᛳᛶᲁ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 8192)) {
            this.ᛴᛱᛲᛵ &= -16385;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 16384)) {
            this.ᛴᛱᛲᛵ &= -8193;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 131072)) {
            this.ᛲᛴᲁᛷ = r4.ᛲᛴᲁᛷ;
        }
        if (ᲁᲈᲁᛶ(r4.ᛴᛱᛲᛵ, 2048)) {
            this.ᛵᛷᛶ.putAll(r4.ᛵᛷᛶ);
            this.ᛵᲇᛴᲇ = r4.ᛵᲇᛴᲇ;
        }
        this.ᛴᛱᛲᛵ |= r4.ᛴᛱᛲᛵ;
        this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(r4.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ);
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᛷᲈᛸᲀ() {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛷᲈᛸᲀ();
        }
        this.ᲀᛵᛵᲁ = 1711800775;
        this.ᛴᛱᛲᛵ = (this.ᛴᛱᛲᛵ | 128) & (-65);
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᛸᛲᛵᲁ(Class cls) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛸᛲᛵᲁ(cls);
        }
        this.ᛸᛳᛶᲁ = cls;
        this.ᛴᛱᛲᛵ |= 4096;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᛸᛳᛱᛷ(ᲁᛲᛷᲇ r2, ᛳᛸᛴᲀ r3) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛸᛳᛱᛷ(r2, r3);
        }
        ᲁᛱᲇᛳ(ᲁᛲᛷᲇ.ᛲᛲᛸᲈ, r2);
        return ᲁᛵᲀᛵ(r3, false);
    }

    public final ᲇᛶᲀᲈ ᛸᛳᛶᲁ(ᲁᛲᛷᲇ r2, ᛳᛸᛴᲀ r3) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛸᛳᛶᲁ(r2, r3);
        }
        ᲁᛱᲇᛳ(ᲁᛲᛷᲇ.ᛲᛲᛸᲈ, r2);
        return ᲁᛵᲀᛵ(r3, true);
    }

    public final ᲇᛶᲀᲈ ᲀᛵᛵᲁ(int i, int i2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲀᛵᛵᲁ(i, i2);
        }
        this.ᛶᛲᲁᲀ = i;
        this.ᲁᲈᛳᛸ = i2;
        this.ᛴᛱᛲᛵ |= 512;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᲁᛱᲇᛳ(ᛸᲈᛴᛸ r2, Object obj) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲁᛱᲇᛳ(r2, obj);
        }
        ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(r2);
        this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ.put(r2, obj);
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᲁᛵᲀᛵ(ᛵᛷᛱᛲ r3, boolean z) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲁᛵᲀᛵ(r3, z);
        }
        ᛴᛸᛵᛵ r0 = new ᛴᛸᛵᛵ(r3, z);
        ᛵᛷᛶ(Bitmap.class, r3, z);
        ᛵᛷᛶ(Drawable.class, r0, z);
        ᛵᛷᛶ(BitmapDrawable.class, r0, z);
        ᛵᛷᛶ(ᛵᲁᲈᛴ.class, new ᛵᛴᲁᛵ(r3), z);
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᲁᲈᛳᛸ() {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲁᲈᛳᛸ();
        }
        this.ᲁᲈᲁᛶ = ᲁᛱᲀᛳ.ᛸᛳᛱᛷ;
        this.ᛴᛱᛲᛵ |= 8;
        ᛶᛲᲁᲀ();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: ᲇᛲᛲᛳ, reason: merged with bridge method [inline-methods] */
    public ᲇᛶᲀᲈ clone() {
        try {
            ᲇᛶᲀᲈ r0 = (ᲇᛶᲀᲈ) super.clone();
            ᛲᛷᛴᛶ r1 = new ᛲᛷᛴᛶ();
            r0.ᲇᲈᛱᛵ = r1;
            r1.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(this.ᲇᲈᛱᛵ.ᲈᛵᲇᛶ);
            ᛸᲁᛳᲇ r2 = new ᛸᲁᛳᲇ(0);
            r0.ᛵᛷᛶ = r2;
            r2.putAll(this.ᛵᛷᛶ);
            r0.ᲁᛵᲀᛵ = false;
            r0.ᲈᛶᛱᛳ = false;
            return r0;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final ᲇᛶᲀᲈ ᲇᛸᛵᛶ(ᲇᛲᛲᛵ r2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲇᛸᛵᛶ(r2);
        }
        this.ᛲᛲᛸᲈ = r2;
        this.ᛴᛱᛲᛵ |= 4;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᲇᲈᛱᛵ() {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲇᲈᛱᛵ();
        }
        this.ᛷᲈᛸᲀ = false;
        this.ᛴᛱᛲᛵ |= 256;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᲇᛶᲀᲈ ᲈᛵᲇᛶ() {
        return ᛸᛳᛶᲁ(ᲁᛲᛷᲇ.ᲇᛲᛲᛳ, new ᲈᛸᛵᛵ());
    }

    public final ᲇᛶᲀᲈ ᲈᛶᛱᛳ() {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲈᛶᛱᛳ();
        }
        this.ᛸᛴᲈᛳ = true;
        this.ᛴᛱᛲᛵ |= 1048576;
        ᛶᛲᲁᲀ();
        return this;
    }
}
