package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᛱᛷ extends ᛶᛴᛸᲈ implements Parcelable, ᲇᛵᛷᛷ, ᛶᛴᛶᛵ, ᛷᲇᛸᛸ {
    public static final Parcelable.Creator<ᛳᛵᛱᛷ> CREATOR = new ᛸᛳᲈᛵ((byte) 5);
    public ᲀᲇᛴᛷ ᛲᛲᛸᲈ;

    public ᛳᛵᛱᛷ(float f) {
        ᛷᛳᲇᛲ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        ᲀᲇᛴᛷ r1 = new ᲀᲇᛴᛷ(r0.ᛲᛲᛸᲈ(), f);
        if (!(r0 instanceof ᛴᛵᛴᛱ)) {
            r1.ᲈᛵᲇᛶ = new ᲀᲇᛴᛷ(1L, f);
        }
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return Float.valueOf(ᛲᛲᛸᲈ());
    }

    @Override // yyds.ᛶᛴᛶᛵ
    public final void setValue(Object obj) {
        ᲁᲈᲁᛶ(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((ᲀᲇᛴᛷ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ)).ᲇᛲᛲᛳ + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(ᛲᛲᛸᲈ());
    }

    public final float ᛲᛲᛸᲈ() {
        return ((ᲀᲇᛴᛷ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ, this)).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛵᛷᛷ
    public final ᛴᛶᛲᲀ ᛸᛲᛵᲁ() {
        return ᛴᛶᛲᲀ.ᛸᛳᛶᲁ;
    }

    public final void ᲁᲈᲁᛶ(float f) {
        ᛷᛳᲇᛲ r3;
        ᲀᲇᛴᛷ r0 = (ᲀᲇᛴᛷ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ);
        if (r0.ᲇᛲᛲᛳ == f) {
            return;
        }
        ᲀᲇᛴᛷ r1 = this.ᛲᛲᛸᲈ;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ((ᲀᲇᛴᛷ) ᛲᲁᲈᲇ.ᲁᛱᲇᛳ(r1, this, r3, r0)).ᲇᛲᛲᛳ = f;
        }
        ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r3, this);
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r1) {
        this.ᛲᛲᛸᲈ = (ᲀᲇᛴᛷ) r1;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(ᛶᛶᛶᲁ r1, ᛶᛶᛶᲁ r2, ᛶᛶᛶᲁ r3) {
        if (((ᲀᲇᛴᛷ) r2).ᲇᛲᛲᛳ == ((ᲀᲇᛴᛷ) r3).ᲇᛲᛲᛳ) {
            return r2;
        }
        return null;
    }
}
