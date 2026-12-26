package yyds;

import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᲀᛱᛴ {
    public static void ᛶᛴᛵᲁ(FileDescriptor fileDescriptor) throws ErrnoException {
        Os.close(fileDescriptor);
    }

    public static long ᲇᛲᛲᛳ(FileDescriptor fileDescriptor, long j, int i) {
        return Os.lseek(fileDescriptor, j, i);
    }

    public static FileDescriptor ᲈᛵᲇᛶ(FileDescriptor fileDescriptor) {
        return Os.dup(fileDescriptor);
    }
}
