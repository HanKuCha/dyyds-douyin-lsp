package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛸᛵᛴ implements Parcelable {
    public final Parcelable ᛴᛱᛲᛵ;
    public static final ᛶᲈᛸ ᛲᛲᛸᲈ = new ᛶᲈᛸ();
    public static final Parcelable.Creator<ᛵᛸᛵᛴ> CREATOR = new ᲈᛲᲁᲇ(1);

    public ᛵᛸᛵᛴ(Parcelable parcelable) {
        if (parcelable != null) {
            this.ᛴᛱᛲᛵ = parcelable == ᛲᛲᛸᲈ ? null : parcelable;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.ᛴᛱᛲᛵ, i);
    }

    public ᛵᛸᛵᛴ() {
        this.ᛴᛱᛲᛵ = null;
    }

    public ᛵᛸᛵᛴ(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.ᛴᛱᛲᛵ = parcelable == null ? ᛲᛲᛸᲈ : parcelable;
    }
}
