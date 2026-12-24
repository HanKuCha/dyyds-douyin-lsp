package yyds;

import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᲀᛶ implements Closeable {
    public final File ᛲᛲᛸᲈ;
    public BufferedWriter ᛲᛴᲁᛷ;
    public final File ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public final File ᛸᛳᛱᛷ;
    public final File ᲁᲈᲁᛶ;
    public long ᲁᛱᲇᛳ = 0;
    public final LinkedHashMap ᲇᲈᛱᛵ = new LinkedHashMap(0, 0.75f, true);
    public long ᛸᛳᛶᲁ = 0;
    public final ThreadPoolExecutor ᲁᛵᲀᛵ = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ᛵᛴᲀᲈ());
    public final ᛳᲇᛳᛲ ᲈᛶᛱᛳ = new ᛳᲇᛳᛲ(this, 0);
    public final boolean ᲀᛵᛵᲁ = true;
    public final boolean ᲁᲈᛳᛸ = true;
    public final int ᛷᲈᛸᲀ = 262144000;
    public final boolean ᛶᛲᲁᲀ = true;

    public ᲇᛸᲀᛶ(File file) {
        this.ᛴᛱᛲᛵ = file;
        this.ᛲᛲᛸᲈ = new File(file, "journal");
        this.ᲁᲈᲁᛶ = new File(file, "journal.tmp");
        this.ᛸᛳᛱᛷ = new File(file, "journal.bkp");
    }

    public static ᲇᛸᲀᛶ ᛴᛱᛲᛵ(File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                ᛶᛱᛳᛸ(file2, file3, false);
            }
        }
        ᲇᛸᲀᛶ r0 = new ᲇᛸᲀᛶ(file);
        if (r0.ᛲᛲᛸᲈ.exists()) {
            try {
                r0.ᛵᛷᛶ();
                r0.ᲇᲈᛱᛵ();
                return r0;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                r0.close();
                ᛷᲀᛷᛸ.ᛶᛴᛵᲁ(r0.ᛴᛱᛲᛵ);
            }
        }
        file.mkdirs();
        ᲇᛸᲀᛶ r1 = new ᲇᛸᲀᛶ(file);
        r1.ᛸᛴᲈᛳ();
        return r1;
    }

    public static void ᛶᛱᛳᛸ(File file, File file2, boolean z) throws IOException {
        if (z) {
            ᛸᛲᛵᲁ(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void ᛸᛲᛵᲁ(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void ᲀᛵᛵᲁ(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void ᲈᛵᲇᛶ(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.ᛲᛴᲁᛷ == null) {
            return;
        }
        Iterator it = new ArrayList(this.ᲇᲈᛱᛵ.values()).iterator();
        while (it.hasNext()) {
            ᲀᲇᲈ r1 = ((ᛱᲁᛴᛴ) it.next()).ᛴᛱᛲᛵ;
            if (r1 != null) {
                r1.ᲇᛲᛲᛳ();
            }
        }
        ᛳᲈᲁᛲ();
        ᲈᛵᲇᛶ(this.ᛲᛴᲁᛷ);
        this.ᛲᛴᲁᛷ = null;
    }

    public final boolean ᛲᛴᲁᛷ() {
        int i = this.ᛵᛷᛶ;
        return i >= 2000 && i >= this.ᲇᲈᛱᛵ.size();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    public final void ᛳᲈᲁᛲ() {
        while (this.ᲁᛱᲇᛳ > this.ᛷᲈᛸᲀ) {
            String str = (String) ((Map.Entry) this.ᲇᲈᛱᛵ.entrySet().iterator().next()).getKey();
            synchronized (this) {
                if (this.ᛲᛴᲁᛷ == null) {
                    throw new IllegalStateException("cache is closed");
                }
                ᛱᲁᛴᛴ r1 = (ᛱᲁᛴᛴ) this.ᲇᲈᛱᛵ.get(str);
                if (r1 != null && r1.ᛴᛱᛲᛵ == null) {
                    for (int i = 0; i < this.ᲁᲈᛳᛸ; i++) {
                        File file = r1.ᛶᛴᛵᲁ(i);
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j = this.ᲁᛱᲇᛳ;
                        long[] jArr = r1.ᲈᛵᲇᛶ;
                        this.ᲁᛱᲇᛳ = j - jArr[i];
                        jArr[i] = 0;
                    }
                    this.ᛵᛷᛶ++;
                    this.ᛲᛴᲁᛷ.append((CharSequence) "REMOVE");
                    this.ᛲᛴᲁᛷ.append(' ');
                    this.ᛲᛴᲁᛷ.append((CharSequence) str);
                    this.ᛲᛴᲁᛷ.append('\n');
                    this.ᲇᲈᛱᛵ.remove(str);
                    if (ᛲᛴᲁᛷ()) {
                        this.ᲁᛵᲀᛵ.submit(this.ᲈᛶᛱᛳ);
                    }
                }
            }
        }
    }

    public final void ᛵᛷᛶ() {
        File file = this.ᛲᛲᛸᲈ;
        ᛴᲇᲀᲁ r2 = new ᛴᲇᲀᲁ(new FileInputStream(file), ᛷᲀᛷᛸ.ᛶᛴᛵᲁ);
        try {
            try {
                String str = r2.ᲈᛵᲇᛶ();
                String str2 = r2.ᲈᛵᲇᛶ();
                String str3 = r2.ᲈᛵᲇᛶ();
                String str4 = r2.ᲈᛵᲇᛶ();
                String str5 = r2.ᲈᛵᲇᛶ();
                if (!"libcore.io.DiskLruCache".equals(str) || !"1".equals(str2) || !Integer.toString(this.ᲀᛵᛵᲁ ? 1 : 0).equals(str3) || !Integer.toString(this.ᲁᲈᛳᛸ ? 1 : 0).equals(str4) || !"".equals(str5)) {
                    throw new IOException("unexpected journal header: [" + str + ", " + str2 + ", " + str4 + ", " + str5 + "]");
                }
                int i = 0;
                while (true) {
                    try {
                        ᛸᛳᛶᲁ(r2.ᲈᛵᲇᛶ());
                        i++;
                    } catch (EOFException unused) {
                        this.ᛵᛷᛶ = i - this.ᲇᲈᛱᛵ.size();
                        if (r2.ᲀᛵᛵᲁ == -1) {
                            ᛸᛴᲈᛳ();
                        } else {
                            this.ᛲᛴᲁᛷ = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), ᛷᲀᛷᛸ.ᛶᛴᛵᲁ));
                        }
                        try {
                            r2.close();
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    r2.close();
                } catch (Exception unused3) {
                }
                throw th;
            }
        } catch (RuntimeException e) {
            throw e;
        }
    }

    public final void ᛸᛳᛶᲁ(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.ᲇᲈᛱᛵ;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        ᛱᲁᛴᛴ r6 = (ᛱᲁᛴᛴ) linkedHashMap.get(strSubstring);
        if (r6 == null) {
            r6 = new ᛱᲁᛴᛴ(this, strSubstring);
            linkedHashMap.put(strSubstring, r6);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                r6.ᛴᛱᛲᛵ = new ᲀᲇᲈ(this, r6);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        r6.ᲇᛸᛵᛶ = true;
        r6.ᛴᛱᛲᛵ = null;
        if (strArrSplit.length != r6.ᛲᛲᛸᲈ.ᲁᲈᛳᛸ) {
            ᛶᲀᲁᛲ.ᛵᛷᛶ(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                r6.ᲈᛵᲇᛶ[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                ᛶᲀᲁᛲ.ᛵᛷᛶ(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    public final synchronized void ᛸᛴᲈᛳ() {
        try {
            BufferedWriter bufferedWriter = this.ᛲᛴᲁᛷ;
            if (bufferedWriter != null) {
                ᲈᛵᲇᛶ(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.ᲁᲈᲁᛶ), ᛷᲀᛷᛸ.ᛶᛴᛵᲁ));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.ᲀᛵᛵᲁ ? 1 : 0));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.ᲁᲈᛳᛸ ? 1 : 0));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (ᛱᲁᛴᛴ r2 : this.ᲇᲈᛱᛵ.values()) {
                    if (r2.ᛴᛱᛲᛵ != null) {
                        bufferedWriter2.write("DIRTY " + r2.ᛶᛴᛵᲁ + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + r2.ᛶᛴᛵᲁ + r2.ᲇᛲᛲᛳ() + '\n');
                    }
                }
                ᲈᛵᲇᛶ(bufferedWriter2);
                if (this.ᛲᛲᛸᲈ.exists()) {
                    ᛶᛱᛳᛸ(this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ, true);
                }
                ᛶᛱᛳᛸ(this.ᲁᲈᲁᛶ, this.ᛲᛲᛸᲈ, false);
                this.ᛸᛳᛱᛷ.delete();
                this.ᛲᛴᲁᛷ = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.ᛲᛲᛸᲈ, true), ᛷᲀᛷᛸ.ᛶᛴᛵᲁ));
            } catch (Throwable th) {
                ᲈᛵᲇᛶ(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    public final synchronized ᛸᲀᲈᛷ ᲁᛱᲇᛳ(String str) {
        Throwable th;
        try {
            try {
                if (this.ᛲᛴᲁᛷ == null) {
                    try {
                        throw new IllegalStateException("cache is closed");
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        throw th;
                    }
                }
                try {
                    ᛱᲁᛴᛴ r0 = (ᛱᲁᛴᛴ) this.ᲇᲈᛱᛵ.get(str);
                    if (r0 == null) {
                        return null;
                    }
                    if (!r0.ᲇᛸᛵᛶ) {
                        return null;
                    }
                    for (int i = 0; i < this.ᲁᲈᛳᛸ; i++) {
                        try {
                            if (!r0.ᛶᛴᛵᲁ(i).exists()) {
                                return null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            this = this;
                        }
                    }
                    this.ᛵᛷᛶ++;
                    this.ᛲᛴᲁᛷ.append((CharSequence) "READ");
                    this.ᛲᛴᲁᛷ.append(' ');
                    this.ᛲᛴᲁᛷ.append((CharSequence) str);
                    this.ᛲᛴᲁᛷ.append('\n');
                    if (ᛲᛴᲁᛷ()) {
                        this.ᲁᛵᲀᛵ.submit(this.ᲈᛶᛱᛳ);
                    }
                    return new ᛸᲀᲈᛷ(this, str, r0.ᲇᛲᛲᛳ, (byte) 14, false);
                } catch (Throwable th4) {
                    th = th4;
                    this = this;
                    th = th;
                }
                throw th;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    public final synchronized void ᲇᛲᛲᛳ(ᲀᲇᲈ r10, boolean z) {
        ᛱᲁᛴᛴ r0 = (ᛱᲁᛴᛴ) r10.ᲈᛵᲇᛶ;
        if (r0.ᛴᛱᛲᛵ != r10) {
            throw new IllegalStateException();
        }
        if (z && !r0.ᲇᛸᛵᛶ) {
            for (int i = 0; i < this.ᲁᲈᛳᛸ; i++) {
                if (!((boolean[]) r10.ᲇᛲᛲᛳ)[i]) {
                    r10.ᲇᛲᛲᛳ();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!r0.ᲈᛵᲇᛶ(i).exists()) {
                    r10.ᲇᛲᛲᛳ();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.ᲁᲈᛳᛸ; i2++) {
            File file = r0.ᲈᛵᲇᛶ(i2);
            if (!z) {
                ᛸᛲᛵᲁ(file);
            } else if (file.exists()) {
                File file2 = r0.ᛶᛴᛵᲁ(i2);
                file.renameTo(file2);
                long j = r0.ᲈᛵᲇᛶ[i2];
                long length = file2.length();
                r0.ᲈᛵᲇᛶ[i2] = length;
                this.ᲁᛱᲇᛳ = (this.ᲁᛱᲇᛳ - j) + length;
            }
        }
        this.ᛵᛷᛶ++;
        r0.ᛴᛱᛲᛵ = null;
        if (r0.ᲇᛸᛵᛶ || z) {
            r0.ᲇᛸᛵᛶ = true;
            this.ᛲᛴᲁᛷ.append((CharSequence) "CLEAN");
            this.ᛲᛴᲁᛷ.append(' ');
            this.ᛲᛴᲁᛷ.append((CharSequence) r0.ᛶᛴᛵᲁ);
            this.ᛲᛴᲁᛷ.append((CharSequence) r0.ᲇᛲᛲᛳ());
            this.ᛲᛴᲁᛷ.append('\n');
            if (z) {
                this.ᛸᛳᛶᲁ++;
            }
        } else {
            this.ᲇᲈᛱᛵ.remove(r0.ᛶᛴᛵᲁ);
            this.ᛲᛴᲁᛷ.append((CharSequence) "REMOVE");
            this.ᛲᛴᲁᛷ.append(' ');
            this.ᛲᛴᲁᛷ.append((CharSequence) r0.ᛶᛴᛵᲁ);
            this.ᛲᛴᲁᛷ.append('\n');
        }
        ᲀᛵᛵᲁ(this.ᛲᛴᲁᛷ);
        if (this.ᲁᛱᲇᛳ > this.ᛷᲈᛸᲀ || ᛲᛴᲁᛷ()) {
            this.ᲁᛵᲀᛵ.submit(this.ᲈᛶᛱᛳ);
        }
    }

    public final ᲀᲇᲈ ᲇᛸᛵᛶ(String str) {
        synchronized (this) {
            if (this.ᛲᛴᲁᛷ == null) {
                throw new IllegalStateException("cache is closed");
            }
            ᛱᲁᛴᛴ r0 = (ᛱᲁᛴᛴ) this.ᲇᲈᛱᛵ.get(str);
            if (r0 == null) {
                r0 = new ᛱᲁᛴᛴ(this, str);
                this.ᲇᲈᛱᛵ.put(str, r0);
            } else if (r0.ᛴᛱᛲᛵ != null) {
                return null;
            }
            ᲀᲇᲈ r1 = new ᲀᲇᲈ(this, r0);
            r0.ᛴᛱᛲᛵ = r1;
            this.ᛲᛴᲁᛷ.append((CharSequence) "DIRTY");
            this.ᛲᛴᲁᛷ.append(' ');
            this.ᛲᛴᲁᛷ.append((CharSequence) str);
            this.ᛲᛴᲁᛷ.append('\n');
            ᲀᛵᛵᲁ(this.ᛲᛴᲁᛷ);
            return r1;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    public final void ᲇᲈᛱᛵ() throws IOException {
        ᛸᛲᛵᲁ(this.ᲁᲈᲁᛶ);
        Iterator it = this.ᲇᲈᛱᛵ.values().iterator();
        while (it.hasNext()) {
            ᛱᲁᛴᛴ r1 = (ᛱᲁᛴᛴ) it.next();
            ᲀᲇᲈ r2 = r1.ᛴᛱᛲᛵ;
            ?? r3 = this.ᲁᲈᛳᛸ;
            int i = 0;
            if (r2 == null) {
                while (i < r3) {
                    this.ᲁᛱᲇᛳ += r1.ᲈᛵᲇᛶ[i];
                    i++;
                }
            } else {
                r1.ᛴᛱᛲᛵ = null;
                while (i < r3) {
                    ᛸᛲᛵᲁ(r1.ᛶᛴᛵᲁ(i));
                    ᛸᛲᛵᲁ(r1.ᲈᛵᲇᛶ(i));
                    i++;
                }
                it.remove();
            }
        }
    }
}
