package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛵᛲᲈ {
    public final ᛷᛲᛴᛲ ᛶᛴᛵᲁ;
    public final ᛷᛲᛴᛲ ᲇᛲᛲᛳ;
    public final ᛷᛲᛴᛲ ᲈᛵᲇᛶ;

    public ᛱᛵᛲᲈ(ᛷᛲᛴᛲ r1, ᛷᛲᛴᛲ r2, ᛷᛲᛴᛲ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    public final ᛷᛱᛲᛵ ᛲᛲᛸᲈ() {
        String string = ((ᛶᲇᛱᛷ) this).ᲇᛸᛵᛶ.readString();
        if (string == null) {
            return null;
        }
        try {
            return (ᛷᛱᛲᛵ) ᲇᛲᛲᛳ(string).invoke(null, ᛶᛴᛵᲁ());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public final Parcelable ᛴᛱᛲᛵ(Parcelable parcelable, int i) {
        if (!ᲇᛸᛵᛶ(i)) {
            return parcelable;
        }
        return ((ᛶᲇᛱᛷ) this).ᲇᛸᛵᛶ.readParcelable(ᛶᲇᛱᛷ.class.getClassLoader());
    }

    public abstract ᛶᲇᛱᛷ ᛶᛴᛵᲁ();

    public final Method ᛸᛲᛵᲁ(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ᛷᛲᛴᛲ r1 = this.ᲈᛵᲇᛶ;
        Method method = (Method) r1.get(name);
        if (method != null) {
            return method;
        }
        Class cls2 = ᲈᛵᲇᛶ(cls);
        System.currentTimeMillis();
        Method declaredMethod = cls2.getDeclaredMethod("write", cls, ᛱᛵᛲᲈ.class);
        r1.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public final void ᛸᛳᛱᛷ(ᛷᛱᛲᛵ r4) {
        if (r4 == null) {
            ((ᛶᲇᛱᛷ) this).ᲇᛸᛵᛶ.writeString(null);
            return;
        }
        try {
            ((ᛶᲇᛱᛷ) this).ᲇᛸᛵᛶ.writeString(ᲈᛵᲇᛶ(r4.getClass()).getName());
            ᛶᲇᛱᛷ r1 = ᛶᛴᛵᲁ();
            try {
                ᛸᛲᛵᲁ(r4.getClass()).invoke(null, r4, r1);
                Parcel parcel = r1.ᲇᛸᛵᛶ;
                int i = r1.ᛸᛳᛱᛷ;
                if (i >= 0) {
                    int i2 = r1.ᛸᛲᛵᲁ.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(r4.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }

    public abstract void ᲁᲈᲁᛶ(int i);

    public final Method ᲇᛲᛲᛳ(String str) throws NoSuchMethodException {
        ᛷᛲᛴᛲ r3 = this.ᛶᛴᛵᲁ;
        Method method = (Method) r3.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ᛱᛵᛲᲈ.class.getClassLoader()).getDeclaredMethod("read", ᛱᛵᛲᲈ.class);
        r3.put(str, declaredMethod);
        return declaredMethod;
    }

    public abstract boolean ᲇᛸᛵᛶ(int i);

    public final Class ᲈᛵᲇᛶ(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ᛷᛲᛴᛲ r3 = this.ᲇᛲᛲᛳ;
        Class cls2 = (Class) r3.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        r3.put(cls.getName(), cls3);
        return cls3;
    }
}
