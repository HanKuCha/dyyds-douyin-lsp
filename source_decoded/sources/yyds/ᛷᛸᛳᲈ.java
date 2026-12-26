package yyds;

import com.thegrizzlylabs.sardineandroid.model.Allprop;
import com.thegrizzlylabs.sardineandroid.model.Propfind;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛳᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᛱᛳᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛸᛳᲈ(ᲇᛱᛳᛶ r1, String str, String str2, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = str;
        this.ᛶᛲᲁᲀ = str2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws ᛵᛷᛳᲇ {
        ᛱᛷᲀᲇ r2;
        byte b = this.ᲀᛵᛵᲁ;
        int i = 0;
        String str = this.ᛶᛲᲁᲀ;
        String str2 = this.ᲁᲈᛳᛸ;
        ᲇᛱᛳᛶ r12 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                String str3 = ᲇᛱᛳᛶ.ᛶᛱᛳᛸ(((ᲈᛳᲁᲀ) r12.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ + '/' + str2 + '/' + str, false);
                String str4 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-706264966893568L, str3, -940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str4.length() != 0) {
                    int length = str4.length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str4.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                ᲁᛴᛷᛳ r13 = r12.ᛳᲈᲁᛲ();
                r13.getClass();
                ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ((byte) 8);
                r0.ᲁᛱᲇᛳ(str3);
                r0.ᛸᛳᛱᛷ("DELETE", ᛴᲇᛴᲇ.ᛶᛴᛵᲁ);
                ᛵᛳᛴᛳ r14 = new ᛵᛳᛴᛳ(r0);
                ᛷᛳᛱᲁ r15 = r13.ᛶᛴᛵᲁ;
                r15.getClass();
                ᲁᛱᛶᛷ.ᛶᲈᛸ(new ᛸᛸᲇᛴ(r15, r14).ᛸᛲᛵᲁ());
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                String str5 = ᲇᛱᛳᛶ.ᛶᛱᛳᛸ(((ᲈᛳᲁᲀ) r12.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ + '/' + str2 + '/' + str, false);
                String str6 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-736419932278784L, str5, -940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str6.length() != 0) {
                    int length2 = str6.length();
                    while (i < length2) {
                        int i3 = i + 2000;
                        if (i3 > length2) {
                            i3 = length2;
                        }
                        String strSubstring2 = str6.substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                        i = i3;
                    }
                }
                ᲁᛴᛷᛳ r16 = r12.ᛳᲈᲁᛲ();
                r16.getClass();
                Propfind propfind = new Propfind();
                propfind.setAllprop(new Allprop());
                ᛵᛶᛱᛱ r3 = ᛱᛷᲀᲇ.ᲇᛲᛲᛳ;
                try {
                    r2 = ᛴᛵᲈᛷ.ᛲᛲᛸᲈ("text/xml");
                } catch (IllegalArgumentException unused) {
                    r2 = null;
                }
                String[] strArr = ᛵᲁᛵᛵ.ᛶᛴᛵᲁ;
                StringWriter stringWriter = new StringWriter();
                try {
                    ᛵᲁᛵᛵ.ᛶᛴᛵᲁ().write(propfind, stringWriter);
                    String string = stringWriter.toString();
                    Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
                    if (r2 != null) {
                        Charset charset2 = ᛱᛷᲀᲇ.ᛶᛴᛵᲁ(r2);
                        if (charset2 == null) {
                            try {
                                r2 = ᛴᛵᲈᛷ.ᛲᛲᛸᲈ(r2 + "; charset=utf-8");
                            } catch (IllegalArgumentException unused2) {
                                r2 = null;
                            }
                        } else {
                            charset = charset2;
                        }
                        break;
                    }
                    byte[] bytes = string.getBytes(charset);
                    int length3 = bytes.length;
                    ᛷᲇᛱᛳ.ᛶᛴᛵᲁ(bytes.length, 0L, length3);
                    ᛴᲇᛸᲇ r5 = new ᛴᲇᛸᲇ(r2, length3, bytes);
                    ᛲᛷᛷᲈ r1 = new ᛲᛷᛷᲈ((byte) 8);
                    r1.ᲁᛱᲇᛳ(str5);
                    ((ᲇᛳᛵᛶ) r1.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Depth", "1");
                    r1.ᛸᛳᛱᛷ("PROPFIND", r5);
                    ᛵᛳᛴᛳ r17 = new ᛵᛳᛴᛳ(r1);
                    ᲁᛷᛱᲀ r4 = new ᲁᛷᛱᲀ((byte) 13);
                    ᛷᛳᛱᲁ r18 = r16.ᛶᛴᛵᲁ;
                    r18.getClass();
                    List list = (List) r4.ᛴᛱᛲᛵ(new ᛸᛸᲇᛴ(r18, r17).ᛸᛲᛵᲁ());
                    if (list.isEmpty()) {
                        return null;
                    }
                    return ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
                } catch (Exception e) {
                    throw new RuntimeException(e.getMessage(), e);
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) throws ᛵᛷᛳᲇ {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛷᛸᛳᲈ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            default:
                return ((ᛷᛸᛳᲈ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᛸᛳᲈ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 0);
            default:
                return new ᛷᛸᛳᲈ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 1);
        }
    }
}
