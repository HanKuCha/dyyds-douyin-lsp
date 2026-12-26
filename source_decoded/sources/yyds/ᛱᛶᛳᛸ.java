package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛳᛸ extends ᛵᛸᛵᛴ {
    public static final Parcelable.Creator<ᛱᛶᛳᛸ> CREATOR = new ᛵᛲᲁᛳ((byte) 2);
    public boolean ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᛱᛶᛳᛸ(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.ᲁᲈᲁᛶ = parcel.readInt();
        this.ᛸᛳᛱᛷ = parcel.readInt() != 0;
    }

    @Override // yyds.ᛵᛸᛵᛴ, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.ᲁᲈᲁᛶ);
        parcel.writeInt(this.ᛸᛳᛱᛷ ? 1 : 0);
    }
}
