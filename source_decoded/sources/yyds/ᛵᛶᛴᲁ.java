package yyds;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛴᲁ implements ᲁᛷᲀᛵ {
    public IBinder ᲇᛲᛲᛳ;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ᲇᛲᛲᛳ;
    }

    public final void ᲇᛲᛲᛳ(Bundle bundle, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.ᲇᛲᛲᛳ.transact(22, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
