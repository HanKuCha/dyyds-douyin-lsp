package yyds;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛲᲁᛳ {
    public static final boolean ᛶᛴᛵᲁ;
    public static /* synthetic */ Class ᲈᛵᲇᛶ;

    static {
        try {
            ᛶᛴᛵᲁ = System.getProperty("xml.stream.debug") != null;
        } catch (Exception unused) {
        }
    }

    public static void ᛶᛴᛵᲁ(String str) {
        if (ᛶᛴᛵᲁ) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer("STREAM: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
    }

    public static Object ᲈᛵᲇᛶ(ClassLoader classLoader, String str) {
        try {
            return (classLoader == null ? Class.forName(str) : classLoader.loadClass(str)).newInstance();
        } catch (ClassNotFoundException e) {
            StringBuffer stringBuffer = new StringBuffer("Provider ");
            stringBuffer.append(str);
            stringBuffer.append(" not found");
            throw new ᲀᲈᲀᛳ(stringBuffer.toString(), e);
        } catch (Exception e2) {
            StringBuffer stringBuffer2 = new StringBuffer("Provider ");
            stringBuffer2.append(str);
            stringBuffer2.append(" could not be instantiated: ");
            stringBuffer2.append(e2);
            throw new ᲀᲈᲀᛳ(stringBuffer2.toString(), e2);
        }
    }
}
