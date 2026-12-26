package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛷᛱ extends View.BaseSavedState {
    public static final Parcelable.Creator<ᛷᲇᛷᛱ> CREATOR = new ᛸᛳᲈᛵ((byte) 0);
    public boolean ᛴᛱᛲᛵ;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.ᛴᛱᛲᛵ ? (byte) 1 : (byte) 0);
    }
}
