package yyds;

import android.net.ssl.EchConfigList;
import android.net.ssl.InvalidEchDataException;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᲇᛵ implements ᛷᛴᛱᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛸᛲᲇᛵ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final void ᛶᛴᛵᲁ(SSLSocket sSLSocket, String str, List list, ᲈᲇᛱᲈ r7) throws IOException {
        EchConfigList echConfigListFromBytes;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    ᛴᛸᲈᲀ r5 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                    sSLParameters.setApplicationProtocols((String[]) ᲀᛷᲇᛵ.ᛸᛳᛶᲁ(list).toArray(new String[0]));
                    sSLSocket.setSSLParameters(sSLParameters);
                    return;
                } catch (IllegalArgumentException e) {
                    throw new IOException("Android internal error", e);
                }
            default:
                SSLSockets.setUseSessionTickets(sSLSocket, true);
                try {
                    SSLParameters sSLParameters2 = sSLSocket.getSSLParameters();
                    ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                    sSLParameters2.setApplicationProtocols((String[]) ᲀᛷᲇᛵ.ᛸᛳᛶᲁ(list).toArray(new String[0]));
                    sSLSocket.setSSLParameters(sSLParameters2);
                    if (str == null || r7 == null) {
                        return;
                    }
                    try {
                        byte[] bArr = r7.ᛴᛱᛲᛵ;
                        echConfigListFromBytes = EchConfigList.fromBytes(Arrays.copyOf(bArr, bArr.length));
                        break;
                    } catch (InvalidEchDataException unused) {
                        echConfigListFromBytes = null;
                    }
                    if (echConfigListFromBytes != null) {
                        SSLSockets.setEchConfigList(sSLSocket, echConfigListFromBytes);
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e2) {
                    throw new IOException("Android internal error", e2);
                }
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᛸᛲᛵᲁ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                return true;
            default:
                ᛴᛸᲈᲀ r3 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                return Build.VERSION.SDK_INT >= 37;
        }
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // yyds.ᛷᛴᛱᲈ
    public final String ᲈᛵᲇᛶ(SSLSocket sSLSocket) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                try {
                    String applicationProtocol = sSLSocket.getApplicationProtocol();
                    if (applicationProtocol == null || applicationProtocol.equals("")) {
                        return null;
                    }
                    return applicationProtocol;
                } catch (UnsupportedOperationException unused) {
                    return null;
                }
            default:
                String applicationProtocol2 = sSLSocket.getApplicationProtocol();
                if (applicationProtocol2 == null || applicationProtocol2.equals("")) {
                    return null;
                }
                return applicationProtocol2;
        }
    }
}
