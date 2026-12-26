package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᲈᛶ implements Parcelable {
    public static final Parcelable.Creator<ᛸᛳᲈᛶ> CREATOR = new ᛸᛳᲈᛵ((byte) 14);
    public int ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public int[] ᛷᲈᛸᲀ;
    public int[] ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public ArrayList ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ᛴᛱᛲᛵ);
        parcel.writeInt(this.ᛲᛲᛸᲈ);
        parcel.writeInt(this.ᲁᲈᲁᛶ);
        if (this.ᲁᲈᲁᛶ > 0) {
            parcel.writeIntArray(this.ᛸᛳᛱᛷ);
        }
        parcel.writeInt(this.ᲀᛵᛵᲁ);
        if (this.ᲀᛵᛵᲁ > 0) {
            parcel.writeIntArray(this.ᛷᲈᛸᲀ);
        }
        parcel.writeInt(this.ᛶᛲᲁᲀ ? 1 : 0);
        parcel.writeInt(this.ᲁᛱᲇᛳ ? 1 : 0);
        parcel.writeInt(this.ᛲᛴᲁᛷ ? 1 : 0);
        parcel.writeList(this.ᲁᲈᛳᛸ);
    }
}
