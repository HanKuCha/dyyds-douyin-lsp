package yyds;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛱᛸᛷ extends Binder implements ᲁᛸᛳᛲ {
    public final /* synthetic */ MultiInstanceInvalidationService ᲇᛲᛲᛳ;

    public ᲁᛱᛸᛷ(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.ᲇᛲᛲᛳ = multiInstanceInvalidationService;
        attachInterface(this, ᲁᛸᛳᛲ.ᲈᛵᲇᛶ);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = ᲁᛸᛳᛲ.ᲈᛵᲇᛶ;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        ᲀᛳᛲᛵ r0 = null;
        ᲀᛳᛲᛵ r1 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ᲈᛵᲇᛶ(parcel.createStringArray(), parcel.readInt());
                return true;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(ᲀᛳᛲᛵ.ᛶᛴᛵᲁ);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ᲀᛳᛲᛵ)) {
                    ᲇᲈᛶᛲ r2 = new ᲇᲈᛶᛲ();
                    r2.ᲇᛲᛲᛳ = strongBinder;
                    r1 = r2;
                } else {
                    r1 = (ᲀᛳᛲᛵ) iInterfaceQueryLocalInterface;
                }
            }
            int i3 = parcel.readInt();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.ᲇᛲᛲᛳ;
            synchronized (multiInstanceInvalidationService.ᲁᲈᲁᛶ) {
                multiInstanceInvalidationService.ᲁᲈᲁᛶ.unregister(r1);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(ᲀᛳᛲᛵ.ᛶᛴᛵᲁ);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof ᲀᛳᛲᛵ)) {
                ᲇᲈᛶᛲ r3 = new ᲇᲈᛶᛲ();
                r3.ᲇᛲᛲᛳ = strongBinder2;
                r0 = r3;
            } else {
                r0 = (ᲀᛳᛲᛵ) iInterfaceQueryLocalInterface2;
            }
        }
        String string = parcel.readString();
        int i4 = 0;
        if (string != null) {
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.ᲇᛲᛲᛳ;
            synchronized (multiInstanceInvalidationService2.ᲁᲈᲁᛶ) {
                int i5 = multiInstanceInvalidationService2.ᛴᛱᛲᛵ + 1;
                multiInstanceInvalidationService2.ᛴᛱᛲᛵ = i5;
                if (multiInstanceInvalidationService2.ᲁᲈᲁᛶ.register(r0, Integer.valueOf(i5))) {
                    multiInstanceInvalidationService2.ᛲᛲᛸᲈ.put(Integer.valueOf(i5), string);
                    i4 = i5;
                } else {
                    multiInstanceInvalidationService2.ᛴᛱᛲᛵ--;
                }
            }
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }

    @Override // yyds.ᲁᛸᛳᛲ
    public final void ᲈᛵᲇᛶ(String[] strArr, int i) {
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.ᲇᛲᛲᛳ;
        synchronized (multiInstanceInvalidationService.ᲁᲈᲁᛶ) {
            try {
                String str = (String) multiInstanceInvalidationService.ᛲᛲᛸᲈ.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.ᲁᲈᲁᛶ.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        Integer num = (Integer) multiInstanceInvalidationService.ᲁᲈᲁᛶ.getBroadcastCookie(i2);
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.ᛲᛲᛸᲈ.get(num);
                        if (i != iIntValue && str.equals(str2)) {
                            try {
                                ((ᲀᛳᛲᛵ) multiInstanceInvalidationService.ᲁᲈᲁᛶ.getBroadcastItem(i2)).ᛶᛴᛵᲁ(strArr);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.ᲁᲈᲁᛶ.finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService.ᲁᲈᲁᛶ.finishBroadcast();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
