package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛸᛲ extends ᛵᛸᛵᛴ {
    public static final Parcelable.Creator<ᛳᲀᛸᛲ> CREATOR = new ᛵᛲᲁᛳ((byte) 1);
    public Parcelable ᲁᲈᲁᛶ;

    public ᛳᲀᛸᛲ(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.ᲁᲈᲁᛶ = parcel.readParcelable(classLoader == null ? ᛵᛷᲇᛶ.class.getClassLoader() : classLoader);
    }

    @Override // yyds.ᛵᛸᛵᛴ, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.ᲁᲈᲁᛶ, 0);
    }
}
