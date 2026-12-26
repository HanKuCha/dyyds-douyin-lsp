package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛴᲀ extends ᛶᛴᛸᲈ implements Parcelable, ᲇᛵᛷᛷ, ᛷᲇᛸᛸ, ᛶᛴᛶᛵ {
    public static final Parcelable.Creator<ᲁᛶᛴᲀ> CREATOR = new ᛸᛳᲈᛵ((byte) 7);
    public ᛷᛱᛲᲈ ᛲᛲᛸᲈ;

    public ᲁᛶᛴᲀ(long j) {
        ᛷᛳᲇᛲ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        ᛷᛱᛲᲈ r1 = new ᛷᛱᛲᲈ(r0.ᛲᛲᛸᲈ(), j);
        if (!(r0 instanceof ᛴᛵᛴᛱ)) {
            r1.ᲈᛵᲇᛶ = new ᛷᛱᛲᲈ(1L, j);
        }
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return Long.valueOf(ᛲᛲᛸᲈ());
    }

    @Override // yyds.ᛶᛴᛶᛵ
    public final void setValue(Object obj) {
        ᲁᲈᲁᛶ(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((ᛷᛱᛲᲈ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ)).ᲇᛲᛲᛳ + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(ᛲᛲᛸᲈ());
    }

    public final long ᛲᛲᛸᲈ() {
        return ((ᛷᛱᛲᲈ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ, this)).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛵᛷᛷ
    public final ᛴᛶᛲᲀ ᛸᛲᛵᲁ() {
        return ᛴᛶᛲᲀ.ᛸᛳᛶᲁ;
    }

    public final void ᲁᲈᲁᛶ(long j) {
        ᛷᛳᲇᛲ r3;
        ᛷᛱᛲᲈ r0 = (ᛷᛱᛲᲈ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ);
        if (r0.ᲇᛲᛲᛳ != j) {
            ᛷᛱᛲᲈ r1 = this.ᛲᛲᛸᲈ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                ((ᛷᛱᛲᲈ) ᛲᲁᲈᲇ.ᲁᛱᲇᛳ(r1, this, r3, r0)).ᲇᛲᛲᛳ = j;
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r3, this);
        }
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r1) {
        this.ᛲᛲᛸᲈ = (ᛷᛱᛲᲈ) r1;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(ᛶᛶᛶᲁ r3, ᛶᛶᛶᲁ r4, ᛶᛶᛶᲁ r5) {
        if (((ᛷᛱᛲᲈ) r4).ᲇᛲᛲᛳ == ((ᛷᛱᛲᲈ) r5).ᲇᛲᛲᛳ) {
            return r4;
        }
        return null;
    }
}
