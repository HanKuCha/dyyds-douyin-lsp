package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛵᛴ extends ᛶᛴᛸᲈ implements Parcelable, ᲇᛵᛷᛷ, ᛶᛴᛶᛵ, ᛷᲇᛸᛸ {
    public static final Parcelable.Creator<ᛱᛳᛵᛴ> CREATOR = new ᛸᛳᲈᛵ((byte) 6);
    public ᛱᛸᛵᛳ ᛲᛲᛸᲈ;

    public ᛱᛳᛵᛴ(int i) {
        ᛷᛳᲇᛲ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        ᛱᛸᛵᛳ r1 = new ᛱᛸᛵᛳ(i, r0.ᛲᛲᛸᲈ());
        if (!(r0 instanceof ᛴᛵᛴᛱ)) {
            r1.ᲈᛵᲇᛶ = new ᛱᛸᛵᛳ(i, 1L);
        }
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return Integer.valueOf(ᛲᛲᛸᲈ());
    }

    @Override // yyds.ᛶᛴᛶᛵ
    public final void setValue(Object obj) {
        ᲁᲈᲁᛶ(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((ᛱᛸᛵᛳ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ)).ᲇᛲᛲᛳ + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ᛲᛲᛸᲈ());
    }

    public final int ᛲᛲᛸᲈ() {
        return ((ᛱᛸᛵᛳ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ, this)).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛵᛷᛷ
    public final ᛴᛶᛲᲀ ᛸᛲᛵᲁ() {
        return ᛴᛶᛲᲀ.ᛸᛳᛶᲁ;
    }

    public final void ᲁᲈᲁᛶ(int i) {
        ᛷᛳᲇᛲ r3;
        ᛱᛸᛵᛳ r0 = (ᛱᛸᛵᛳ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ);
        if (r0.ᲇᛲᛲᛳ != i) {
            ᛱᛸᛵᛳ r1 = this.ᛲᛲᛸᲈ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                ((ᛱᛸᛵᛳ) ᛲᲁᲈᲇ.ᲁᛱᲇᛳ(r1, this, r3, r0)).ᲇᛲᛲᛳ = i;
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r3, this);
        }
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r1) {
        this.ᛲᛲᛸᲈ = (ᛱᛸᛵᛳ) r1;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(ᛶᛶᛶᲁ r1, ᛶᛶᛶᲁ r2, ᛶᛶᛶᲁ r3) {
        if (((ᛱᛸᛵᛳ) r2).ᲇᛲᛲᛳ == ((ᛱᛸᛵᛳ) r3).ᲇᛲᛲᛳ) {
            return r2;
        }
        return null;
    }
}
