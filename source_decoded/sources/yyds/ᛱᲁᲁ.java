package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᲁ implements Parcelable {
    public static final Parcelable.Creator<ᛱᲁᲁ> CREATOR = new ᛸᛳᲈᛵ((byte) 13);
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public int[] ᲁᲈᲁᛶ;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.ᛴᛱᛲᛵ + ", mGapDir=" + this.ᛲᛲᛸᲈ + ", mHasUnwantedGapAfter=" + this.ᛸᛳᛱᛷ + ", mGapPerSpan=" + Arrays.toString(this.ᲁᲈᲁᛶ) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ᛴᛱᛲᛵ);
        parcel.writeInt(this.ᛲᛲᛸᲈ);
        parcel.writeInt(this.ᛸᛳᛱᛷ ? 1 : 0);
        int[] iArr = this.ᲁᲈᲁᛶ;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.ᲁᲈᲁᛶ);
        }
    }
}
