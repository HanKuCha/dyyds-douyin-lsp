package yyds;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛲᲀ {
    public static final HashMap ᲇᛸᛵᛶ = new HashMap();
    public final boolean ᛶᛴᛵᲁ;
    public FileChannel ᛸᛲᛵᲁ;
    public final Lock ᲇᛲᛲᛳ;
    public final File ᲈᛵᲇᛶ;

    public ᛷᛵᛲᲀ(String str, File file, boolean z) {
        Lock lock;
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = ᲇᛸᛵᛶ;
        synchronized (map) {
            Object reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            lock = (Lock) reentrantLock;
        }
        this.ᲇᛲᛲᛳ = lock;
    }

    public final void ᛶᛴᛵᲁ(boolean z) {
        this.ᲇᛲᛲᛳ.lock();
        if (z) {
            File file = this.ᲈᛵᲇᛶ;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.ᛸᛲᛵᲁ = channel;
            } catch (IOException e) {
                this.ᛸᛲᛵᲁ = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e);
            }
        }
    }

    public final void ᲈᛵᲇᛶ() {
        try {
            FileChannel fileChannel = this.ᛸᛲᛵᲁ;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.ᲇᛲᛲᛳ.unlock();
    }
}
