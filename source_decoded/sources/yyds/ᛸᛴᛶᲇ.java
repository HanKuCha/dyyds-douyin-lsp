package yyds;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛶᲇ {
    public boolean ᛲᛲᛸᲈ;
    public SocketFactory ᛲᛴᲁᛷ;
    public short ᛲᲀᛳᛶ;
    public char ᛳᲈᲁᛲ;
    public boolean ᛴᛱᛲᛵ;
    public X509TrustManager ᛵᛷᛶ;
    public ᛶᲈᲈᲇ ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public ProxySelector ᛶᛲᲁᲀ;
    public ᛴᛶᛲᲀ ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public List ᛸᛳᛶᲁ;
    public ᛶᛵᲈ ᛸᛴᲈᛳ;
    public boolean ᲀᛵᛵᲁ;
    public ᛱᲇᛵ ᲁᛱᲇᛳ;
    public ᛸᛴᲀᲈ ᲁᛵᛵᛶ;
    public List ᲁᛵᲀᛵ;
    public ᛷᲁᛱᛶ ᲁᲈᛳᛸ;
    public ᛳᲁᛶᲁ ᲁᲈᲁᛶ;
    public ᲀᛳᛱᛴ ᲇᛸᛵᛶ;
    public ᛲᲇᲀᛲ ᲇᲀᛴᛸ;
    public SSLSocketFactory ᲇᲈᛱᛵ;
    public int ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;
    public ᛶᲀᛸᛱ ᲈᛵᲇᛶ;
    public HostnameVerifier ᲈᛶᛱᛳ;
    public ᛶᛴᛲᲀ ᛶᛴᛵᲁ = new ᛶᛴᛲᲀ((byte) 8);
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();
    public final ArrayList ᛸᛲᛵᲁ = new ArrayList();

    public ᛸᛴᛶᲇ() {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        this.ᲇᛸᛵᛶ = new ᲀᛳᛱᛴ((byte) 19);
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ = true;
        ᛱᲇᛵ r1 = ᛳᲁᛶᲁ.ᛶᛴᛵᲁ;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = true;
        this.ᲀᛵᛵᲁ = true;
        this.ᛷᲈᛸᲀ = ᛴᛶᛲᲀ.ᲀᛵᛵᲁ;
        this.ᲁᲈᛳᛸ = ᲈᲈᛴᲈ.ᛶᛴᛵᲁ;
        this.ᲁᛱᲇᛳ = r1;
        ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
        this.ᛲᛴᲁᛷ = SocketFactory.getDefault();
        this.ᛸᛳᛶᲁ = ᛷᛳᛱᲁ.ᲇᛵᲀᛷ;
        this.ᲁᛵᲀᛵ = ᛷᛳᛱᲁ.ᛱᛸᛷᛸ;
        this.ᲈᛶᛱᛳ = ᛴᛵᛵᲈ.ᛶᛴᛵᲁ;
        this.ᛵᲇᛴᲇ = ᛶᲈᲈᲇ.ᲇᛲᛲᛳ;
        this.ᲈᛴᛱᲇ = 10000;
        this.ᛶᛱᛳᛸ = 10000;
        this.ᲇᲈᛷᲈ = 10000;
        this.ᛳᲈᲁᛲ = (char) 60000;
        this.ᛲᲀᛳᛶ = (short) 1024;
    }
}
