package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛸᛲ implements Parcelable {
    public static final Parcelable.Creator<ᛴᛵᛸᛲ> CREATOR = new ᛸᛳᲈᛵ((byte) 2);
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ᛴᛱᛲᛵ);
        parcel.writeInt(this.ᛲᛲᛸᲈ);
        parcel.writeInt(this.ᲁᲈᲁᛶ ? 1 : 0);
    }
}
