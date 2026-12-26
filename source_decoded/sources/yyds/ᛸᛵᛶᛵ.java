package yyds;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛶᛵ {
    public final int ᛶᛴᛵᲁ;
    public final long ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᛵᛶᛵ(int i, int i2, long j, long j2) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = j;
        this.ᛸᛲᛵᲁ = j2;
    }

    public static ᛸᛵᛶᛵ ᛶᛴᛵᲁ(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            ᛸᛵᛶᛵ r2 = new ᛸᛵᛶᛵ(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return r2;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ᛸᛵᛶᛵ)) {
            ᛸᛵᛶᛵ r7 = (ᛸᛵᛶᛵ) obj;
            if (this.ᲈᛵᲇᛶ == r7.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r7.ᲇᛲᛲᛳ && this.ᛶᛴᛵᲁ == r7.ᛶᛴᛵᲁ && this.ᛸᛲᛵᲁ == r7.ᛸᛲᛵᲁ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.ᲈᛵᲇᛶ), Long.valueOf(this.ᲇᛲᛲᛳ), Integer.valueOf(this.ᛶᛴᛵᲁ), Long.valueOf(this.ᛸᛲᛵᲁ));
    }

    public final void ᲈᛵᲇᛶ(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.ᛶᛴᛵᲁ);
            dataOutputStream.writeInt(this.ᲈᛵᲇᛶ);
            dataOutputStream.writeLong(this.ᲇᛲᛲᛳ);
            dataOutputStream.writeLong(this.ᛸᛲᛵᲁ);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
