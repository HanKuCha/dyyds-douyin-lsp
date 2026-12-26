package yyds;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛳᛸᛳ {
    public static final int ᛶᛴᛵᲁ;
    public static final int ᲈᛵᲇᛶ;

    static {
        int i;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        int i2 = 2;
        if (property != null && !property.isEmpty()) {
            int i3 = 0;
            while (true) {
                if (i3 >= 3) {
                    i = 1;
                    break;
                } else {
                    if (strArr[i3].equalsIgnoreCase(property)) {
                        i = 2;
                        break;
                    }
                    i3++;
                }
            }
        } else {
            i = 1;
            break;
        }
        ᛶᛴᛵᲁ = i;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                i2 = 1;
            } else if (property2.equalsIgnoreCase("ERROR")) {
                i2 = 4;
            } else if (property2.equalsIgnoreCase("WARN")) {
                i2 = 3;
            }
        }
        ᲈᛵᲇᛶ = i2;
    }

    public static final void ᛶᛴᛵᲁ(String str, Throwable th) {
        ᲈᛵᲇᛶ().println("SLF4J(E): ".concat(str));
        ᲈᛵᲇᛶ().println("SLF4J(E): Reported exception:");
        th.printStackTrace(ᲈᛵᲇᛶ());
    }

    public static final void ᲇᛲᛲᛳ(String str) {
        if (ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(3) >= ᲁᛴᛸᛱ.ᛲᛲᛸᲈ(ᲈᛵᲇᛶ)) {
            ᲈᛵᲇᛶ().println("SLF4J(W): ".concat(str));
        }
    }

    public static PrintStream ᲈᛵᲇᛶ() {
        return ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(ᛶᛴᛵᲁ) != 1 ? System.err : System.out;
    }
}
