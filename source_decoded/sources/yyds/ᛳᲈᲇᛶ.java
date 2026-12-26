package yyds;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᲇᛶ extends Exception {
    public static final StackTraceElement[] ᛷᲈᛸᲀ = new StackTraceElement[0];
    public ᲀᛱᲀᲀ ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;
    public Class ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛳᲈᲇᛶ(String str, List list) {
        this.ᲀᛵᛵᲁ = str;
        setStackTrace(ᛷᲈᛸᲀ);
        this.ᛴᛱᛲᛵ = list;
    }

    public static void ᛶᛴᛵᲁ(Throwable th, ArrayList arrayList) {
        if (th instanceof ᛳᲈᲇᛶ) {
            Iterator it = ((ᛳᲈᲇᛶ) th).ᛴᛱᛲᛵ.iterator();
            while (it.hasNext()) {
                ᛶᛴᛵᲁ((Throwable) it.next(), arrayList);
            }
        } else if (th != null) {
            arrayList.add(th);
        }
    }

    public static void ᲇᛲᛲᛳ(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public static void ᲈᛵᲇᛶ(List list, ᛶᛴᲁᲀ r5) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            r5.append("Cause (");
            int i2 = i + 1;
            r5.append(String.valueOf(i2));
            r5.append(" of ");
            r5.append(String.valueOf(size));
            r5.append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof ᛳᲈᲇᛶ) {
                ((ᛳᲈᲇᛶ) th).ᲇᛸᛵᛶ(r5);
            } else {
                ᲇᛲᛲᛳ(th, r5);
            }
            i = i2;
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.ᲀᛵᛵᲁ);
        sb.append(this.ᛸᛳᛱᛷ != null ? ", " + this.ᛸᛳᛱᛷ : "");
        sb.append(this.ᲁᲈᲁᛶ != 0 ? ", ".concat(ᲁᛸᛵᛴ.ᛶᛱᛳᛸ(this.ᲁᲈᲁᛶ)) : "");
        sb.append(this.ᛲᛲᛸᲈ != null ? ", " + this.ᛲᛲᛸᲈ : "");
        ArrayList<Throwable> arrayList = new ArrayList();
        ᛶᛴᛵᲁ(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        for (Throwable th : arrayList) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        ᲇᛸᛵᛶ(System.err);
    }

    public final void ᛸᛲᛵᲁ() {
        ArrayList arrayList = new ArrayList();
        ᛶᛴᛵᲁ(this, arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i("Glide", sb.toString(), (Throwable) arrayList.get(i));
            i = i2;
        }
    }

    public final void ᲇᛸᛵᛶ(Appendable appendable) {
        ᲇᛲᛲᛳ(this, appendable);
        try {
            ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, new ᛶᛴᲁᲀ(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        ᲇᛸᛵᛶ(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        ᲇᛸᛵᛶ(printWriter);
    }

    public ᛳᲈᲇᛶ(String str) {
        this(str, Collections.EMPTY_LIST);
    }
}
