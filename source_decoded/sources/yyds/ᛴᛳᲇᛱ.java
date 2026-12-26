package yyds;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᲇᛱ implements ᛷᛴᛱᲈ {
    public static final ᛴᛳᛳᛵ ᲇᛸᛵᛶ = new ᛴᛳᛳᛵ(16);
    public final Class ᛶᛴᛵᲁ;
    public final Method ᛸᛲᛵᲁ;
    public final Method ᲇᛲᛲᛳ;
    public final Method ᲈᛵᲇᛶ;

    public ᛴᛳᲇᛱ(Class cls) throws NoSuchMethodException {
        this.ᛶᛴᛵᲁ = cls;
        this.ᲈᛵᲇᛶ = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        cls.getMethod("setHostname", String.class);
        this.ᲇᛲᛲᛳ = cls.getMethod("getAlpnSelectedProtocol", null);
        this.ᛸᛲᛵᲁ = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, String str, List list, ᲈᲇᛱᲈ r4) {
        if (this.ᛶᛴᛵᲁ.isInstance(sSLSocket)) {
            try {
                this.ᲈᛵᲇᛶ.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.ᛸᛲᛵᲁ;
                ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                method.invoke(sSLSocket, ᲀᛷᲇᛵ.ᛵᲇᛴᲇ(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᛸᛲᛵᲁ() {
        int i = ᛴᲇᛱᛱ.ᲈᛵᲇᛶ;
        return false;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return this.ᛶᛴᛵᲁ.isInstance(sSLSocket);
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final String ᲈᛵᲇᛶ(SSLSocket sSLSocket) {
        if (this.ᛶᛴᛵᲁ.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.ᲇᛲᛲᛳ.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e2);
                }
            }
        }
        return null;
    }
}
