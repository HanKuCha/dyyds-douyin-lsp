package yyds;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᛶᛲ implements ᲀᛳᛲᛵ {
    public IBinder ᲇᛲᛲᛳ;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᲀᛳᛲᛵ
    public final void ᛶᛴᛵᲁ(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(ᲀᛳᛲᛵ.ᛶᛴᛵᲁ);
            parcelObtain.writeStringArray(strArr);
            this.ᲇᛲᛲᛳ.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
