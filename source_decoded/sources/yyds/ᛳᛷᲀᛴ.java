package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲀᛴ extends ᛶᛴᛸᲈ implements Parcelable, ᲇᛵᛷᛷ {
    public static final Parcelable.Creator<ᛳᛷᲀᛴ> CREATOR = new ᲈᛲᲁᲇ((byte) 0);
    public final ᛴᛶᛲᲀ ᛲᛲᛸᲈ;
    public ᛸᲁᲁᛳ ᲁᲈᲁᛶ;

    public ᛳᛷᲀᛴ(Object obj, ᛴᛶᛲᲀ r5) {
        this.ᛲᛲᛸᲈ = r5;
        ᛷᛳᲇᛲ r6 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        ᛸᲁᲁᛳ r0 = new ᛸᲁᲁᛳ(r6.ᛲᛲᛸᲈ(), obj);
        if (!(r6 instanceof ᛴᛵᛴᛱ)) {
            r0.ᲈᛵᲇᛶ = new ᛸᲁᲁᛳ(1L, obj);
        }
        this.ᲁᲈᲁᛶ = r0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return ((ᛸᲁᲁᛳ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᲁᲈᲁᛶ, this)).ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᛴᛶᛵ
    public final void setValue(Object obj) {
        ᛷᛳᲇᛲ r3;
        ᛸᲁᲁᛳ r0 = (ᛸᲁᲁᛳ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ);
        if (this.ᛲᛲᛸᲈ.ᲇᲈᛱᛵ(r0.ᲇᛲᛲᛳ, obj)) {
            return;
        }
        ᛸᲁᲁᛳ r1 = this.ᲁᲈᲁᛶ;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            r3 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ((ᛸᲁᲁᛳ) ᛲᲁᲈᲇ.ᲁᛱᲇᛳ(r1, this, r3, r0)).ᲇᛲᛲᛳ = obj;
        }
        ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r3, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((ᛸᲁᲁᛳ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ)).ᲇᛲᛲᛳ + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        ᛴᛶᛲᲀ r2 = ᛴᛶᛲᲀ.ᲇᲈᛱᛵ;
        ᛴᛶᛲᲀ r0 = this.ᛲᛲᛸᲈ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r2)) {
            i2 = 0;
        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, ᛴᛶᛲᲀ.ᛸᛳᛶᲁ)) {
            i2 = 1;
        } else {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, ᛴᛶᛲᲀ.ᛵᛷᛶ)) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᲇᛵᛷᛷ
    public final ᛴᛶᛲᲀ ᛸᛲᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r1) {
        this.ᲁᲈᲁᛶ = (ᛸᲁᲁᛳ) r1;
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᲈᛵᲇᛶ(ᛶᛶᛶᲁ r1, ᛶᛶᛶᲁ r2, ᛶᛶᛶᲁ r3) {
        if (this.ᛲᛲᛸᲈ.ᲇᲈᛱᛵ(((ᛸᲁᲁᛳ) r2).ᲇᛲᛲᛳ, ((ᛸᲁᲁᛳ) r3).ᲇᛲᛲᛳ)) {
            return r2;
        }
        return null;
    }
}
