package yyds;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ss.android.ugc.awemes.MainActivity;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᛸᛴ extends Binder implements IInterface {
    public final /* synthetic */ ᛴᛲᛳᛴ ᲇᛲᛲᛳ;

    public ᛷᲁᛸᛴ(ᛴᛲᛳᛴ r1) {
        this.ᲇᛲᛲᛳ = r1;
        attachInterface(this, "io.github.libxposed.service.IXposedScopeCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("io.github.libxposed.service.IXposedScopeCallback");
        }
        ᛴᛲᛳᛴ r2 = this.ᲇᛲᛲᛳ;
        if (i == 2) {
            parcel.createStringArrayList();
            r2.getClass();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342478472450048L);
            MainActivity mainActivity = r2.ᛶᛴᛵᲁ;
            mainActivity.runOnUiThread(new ᛷᛸᛷᲀ(mainActivity, r2.ᲈᛵᲇᛶ, r2.ᲇᛲᛲᛳ, (byte) 4));
            ᛶᛵᲀᛱ.ᲇᛲᛲᛳ.remove(r2);
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        String string = parcel.readString();
        r2.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342517127155712L);
        MainActivity mainActivity2 = r2.ᛶᛴᛵᲁ;
        mainActivity2.runOnUiThread(new ᛷᛸᛷᲀ(mainActivity2, r2.ᲈᛵᲇᛶ, string, (byte) 5));
        ᛶᛵᲀᛱ.ᲇᛲᛲᛳ.remove(r2);
        return true;
    }
}
