package yyds;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᛲᛳ implements ᛷᛵᛳᲀ, ᛴᲁᛷ, ᛲᛳᲁᛱ {
    public final ByteBuffer ᛴᛱᛲᛵ;

    public ᛴᛱᛲᛳ(ByteBuffer byteBuffer, byte b) {
        switch (b) {
            case 1:
                this.ᛴᛱᛲᛵ = byteBuffer;
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                break;
            default:
                this.ᛴᛱᛲᛵ = byteBuffer;
                break;
        }
    }

    @Override // yyds.ᛴᲁᛷ
    public final long skip(long j) {
        ByteBuffer byteBuffer = this.ᛴᛱᛲᛵ;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    @Override // yyds.ᛴᲁᛷ
    public final short ᛲᛲᛸᲈ() throws ᲁᲈᛱᲀ {
        ByteBuffer byteBuffer = this.ᛴᛱᛲᛵ;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new ᲁᲈᛱᲀ();
    }

    @Override // yyds.ᛴᲁᛷ
    public final int ᛶᛲᲁᲀ(int i, byte[] bArr) {
        ByteBuffer byteBuffer = this.ᛴᛱᛲᛵ;
        int iMin = Math.min(i, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // yyds.ᛴᲁᛷ
    public final int ᲀᛵᛵᲁ() {
        return (ᛲᛲᛸᲈ() << 8) | ᛲᛲᛸᲈ();
    }

    @Override // yyds.ᛲᛳᲁᛱ
    public final void ᲇᛲᛲᛳ(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.ᛴᛱᛲᛵ) {
            this.ᛴᛱᛲᛵ.position(0);
            messageDigest.update(this.ᛴᛱᛲᛵ.putInt(num.intValue()).array());
        }
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final Object ᲇᛸᛵᛶ() {
        ByteBuffer byteBuffer = this.ᛴᛱᛲᛵ;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final void ᲈᛵᲇᛶ() {
    }

    public ᛴᛱᛲᛳ() {
        this.ᛴᛱᛲᛵ = ByteBuffer.allocate(4);
    }
}
