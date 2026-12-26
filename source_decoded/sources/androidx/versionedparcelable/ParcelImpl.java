package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import yyds.ᛶᲇᛱᛷ;
import yyds.ᛷᛱᛲᛵ;
import yyds.ᛸᛳᲈᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new ᛸᛳᲈᛵ((byte) 4);
    public final ᛷᛱᛲᛵ ᛴᛱᛲᛵ;

    public ParcelImpl(Parcel parcel) {
        this.ᛴᛱᛲᛵ = new ᛶᲇᛱᛷ(parcel).ᛲᛲᛸᲈ();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new ᛶᲇᛱᛷ(parcel).ᛸᛳᛱᛷ(this.ᛴᛱᛲᛵ);
    }
}
