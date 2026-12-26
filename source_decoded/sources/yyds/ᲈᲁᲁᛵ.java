package yyds;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᲁᛵ extends ᛵᛸᛵᛴ {
    public static final Parcelable.Creator<ᲈᲁᲁᛵ> CREATOR = new ᲈᛲᲁᲇ((byte) 2);
    public boolean ᲁᲈᲁᛶ;

    public ᲈᲁᲁᛵ(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.ᲁᲈᲁᛶ = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.ᲁᲈᲁᛶ + "}";
    }

    @Override // yyds.ᛵᛸᛵᛴ, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.ᲁᲈᲁᛶ));
    }
}
