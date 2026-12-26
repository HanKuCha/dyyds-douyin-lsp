package yyds;

import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.RemoteException;
import com.android.NativeUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲀᛱ {
    public static final ConcurrentHashMap ᲇᛲᛲᛳ = new ConcurrentHashMap();
    public final ᲁᛷᲀᛵ ᛶᛴᛵᲁ;
    public final HashMap ᲈᛵᲇᛶ = new HashMap();

    static {
        ConcurrentHashMap.newKeySet();
    }

    public ᛶᛵᲀᛱ(ᲁᛷᲀᛵ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    public final ArrayList ᛲᛲᛸᲈ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(11, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.createStringArrayList();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final synchronized SharedPreferences ᛴᛱᛲᛵ(String str) {
        final byte b;
        b = 1;
        return (SharedPreferences) this.ᲈᛵᲇᛶ.computeIfAbsent(str, new Function() { // from class: yyds.ᛶᲈᛲᛴ
            static {
                NativeUtil.classesInit0(173);
            }

            @Override // java.util.function.Function
            public final native Object apply(Object obj);
        });
    }

    public final int ᛶᛴᛵᲁ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final String ᛸᛲᛵᲁ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(4, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final void ᲁᲈᲁᛶ(List list, ᛴᛲᛳᛴ r4) {
        try {
            ᲁᛷᲀᛵ r2 = this.ᛶᛴᛵᲁ;
            ᛷᲁᛸᛴ r5 = (ᛷᲁᛸᛴ) ᲇᛲᛲᛳ.computeIfAbsent(r4, new ᛴᛵᲁᲁ());
            ᛵᛶᛴᲁ r3 = (ᛵᛶᛴᲁ) r2;
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                parcelObtain.writeStringList(list);
                parcelObtain.writeStrongInterface(r5);
                r3.ᲇᛲᛲᛳ.transact(12, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final long ᲇᛲᛲᛳ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(6, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readLong();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final long ᲇᛸᛵᛶ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(5, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readLong();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    public final String ᲈᛵᲇᛶ() {
        try {
            ᛵᛶᛴᲁ r4 = (ᛵᛶᛴᲁ) this.ᛶᛴᛵᲁ;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
                r4.ᲇᛲᛲᛳ.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }
}
