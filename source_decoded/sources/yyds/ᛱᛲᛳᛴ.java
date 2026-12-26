package yyds;

import android.app.Activity;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛳᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public byte ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᛱᛴᛶ ᛵᛷᛶ;
    public ZipOutputStream ᛶᛲᲁᲀ;
    public ᛶᛱᛴᛶ ᛷᲈᛸᲀ;
    public final /* synthetic */ Uri ᛸᛳᛶᲁ;
    public OutputStream ᲀᛵᛵᲁ;
    public ZipOutputStream ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛴᛳᲁᛱ ᲁᛵᲀᛵ;
    public OutputStream ᲁᲈᛳᛸ;
    public /* synthetic */ Object ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛲᛳᛴ(Uri uri, ᛲᛲᛷ r2, ᛴᛳᲁᛱ r3, ᛶᛱᛴᛶ r4) {
        super(2, r2);
        this.ᛵᛷᛶ = r4;
        this.ᛸᛳᛶᲁ = uri;
        this.ᲁᛵᲀᛵ = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        Throwable th;
        ?? r3;
        ZipOutputStream zipOutputStream;
        Throwable th2;
        ZipOutputStream zipOutputStream2;
        Object obj2;
        Object obj3;
        OutputStream outputStream;
        OutputStream outputStream2;
        OutputStream outputStream3;
        OutputStream outputStream4;
        ᛶᛱᛴᛶ r1 = this.ᛵᛷᛶ;
        Activity activity = r1.ᛶᛴᛵᲁ;
        ?? r4 = this.ᛲᛴᲁᛷ;
        try {
            if (r4 != 0) {
                if (r4 != 1) {
                    if (r4 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    OutputStream outputStream5 = this.ᲁᲈᛳᛸ;
                    ᛶᛱᛴᛶ r2 = this.ᛷᲈᛸᲀ;
                    OutputStream outputStream6 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    outputStream4 = outputStream5;
                    r1 = r2;
                    outputStream = outputStream6;
                    obj3 = obj;
                    try {
                        ᛲᲁᛴᛸ r7 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r1.ᲁᲈᲁᛶ("正在写入插眼数据...");
                        ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(outputStream4, (JSONObject) obj3, 67108864L, "插眼数据");
                        outputStream3 = outputStream;
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(outputStream3, null);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = outputStream;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r3, th);
                            throw th4;
                        }
                    }
                }
                ZipOutputStream zipOutputStream3 = this.ᲁᛱᲇᛳ;
                zipOutputStream2 = this.ᛶᛲᲁᲀ;
                ᛶᛱᛴᛶ r5 = this.ᛷᲈᛸᲀ;
                OutputStream outputStream7 = this.ᲀᛵᛵᲁ;
                try {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    zipOutputStream = zipOutputStream3;
                    r1 = r5;
                    outputStream2 = outputStream7;
                    obj2 = obj;
                    try {
                        ᛲᲁᛴᛸ r9 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r1.ᲁᲈᲁᛶ("正在写入插眼数据...");
                        zipOutputStream.putNextEntry(new ZipEntry("ward_data.json"));
                        ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(zipOutputStream, (JSONObject) obj2, 67108864L, "插眼数据");
                        zipOutputStream.closeEntry();
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(zipOutputStream2, null);
                        outputStream3 = outputStream2;
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(outputStream3, null);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th5) {
                        th2 = th5;
                        r4 = outputStream2;
                        try {
                            throw th2;
                        } catch (Throwable th6) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(zipOutputStream2, th2);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    r4 = outputStream7;
                    throw th2;
                }
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            OutputStream outputStreamOpenOutputStream = activity.getContentResolver().openOutputStream(this.ᛸᛳᛶᲁ);
            if (outputStreamOpenOutputStream == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("无法写入选择的文件");
                return null;
            }
            int iOrdinal = this.ᲁᛵᲀᛵ.ordinal();
            ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    r1.ᲁᲈᲁᛶ("正在收集配置数据...");
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    JSONObject jSONObject = ᲈᛴ.ᲁᲈᲁᛶ();
                    r1.ᲁᲈᲁᛶ("正在写入配置数据...");
                    ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(outputStreamOpenOutputStream, jSONObject, 16777216L, "配置数据");
                    outputStream3 = outputStreamOpenOutputStream;
                } else {
                    if (iOrdinal != 2) {
                        throw new ᲀᛸᛳᲀ();
                    }
                    r1.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-341776862285824L));
                    this.ᲇᲈᛱᛵ = null;
                    this.ᲀᛵᛵᲁ = outputStreamOpenOutputStream;
                    this.ᛷᲈᛸᲀ = r1;
                    this.ᲁᲈᛳᛸ = outputStreamOpenOutputStream;
                    this.ᛲᛴᲁᛷ = (byte) 2;
                    ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                    obj3 = ᲈᛴ.ᛸᛳᛱᛷ(activity, this);
                    if (obj3 != r12) {
                        outputStream = outputStreamOpenOutputStream;
                        outputStream4 = outputStreamOpenOutputStream;
                        ᛲᲁᛴᛸ r8 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                        r1.ᲁᲈᲁᛶ("正在写入插眼数据...");
                        ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(outputStream4, (JSONObject) obj3, 67108864L, "插眼数据");
                        outputStream3 = outputStream;
                    }
                }
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(outputStream3, null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            zipOutputStream = new ZipOutputStream(outputStreamOpenOutputStream);
            try {
                r1.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-341287236014080L));
                ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                JSONObject jSONObject2 = ᲈᛴ.ᲁᲈᲁᛶ();
                r1.ᲁᲈᲁᛶ("正在写入配置数据...");
                zipOutputStream.putNextEntry(new ZipEntry("config.json"));
                ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(zipOutputStream, jSONObject2, 16777216L, "配置数据");
                zipOutputStream.closeEntry();
                r1.ᲁᲈᲁᛶ("正在收集插眼数据...");
                this.ᲇᲈᛱᛵ = null;
                this.ᲀᛵᛵᲁ = outputStreamOpenOutputStream;
                this.ᛷᲈᛸᲀ = r1;
                this.ᲁᲈᛳᛸ = null;
                this.ᛶᛲᲁᲀ = zipOutputStream;
                this.ᲁᛱᲇᛳ = zipOutputStream;
                this.ᛲᛴᲁᛷ = (byte) 1;
                obj2 = ᲈᛴ.ᛸᛳᛱᛷ(activity, this);
                if (obj2 != r12) {
                    zipOutputStream2 = zipOutputStream;
                    outputStream2 = outputStreamOpenOutputStream;
                    ᛲᲁᛴᛸ r10 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                    r1.ᲁᲈᲁᛶ("正在写入插眼数据...");
                    zipOutputStream.putNextEntry(new ZipEntry("ward_data.json"));
                    ᛶᛱᛴᛶ.ᛸᛳᛱᛷ(zipOutputStream, (JSONObject) obj2, 67108864L, "插眼数据");
                    zipOutputStream.closeEntry();
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(zipOutputStream2, null);
                    outputStream3 = outputStream2;
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(outputStream3, null);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            } catch (Throwable th8) {
                th2 = th8;
                zipOutputStream2 = zipOutputStream;
                r4 = outputStreamOpenOutputStream;
                throw th2;
            }
            return r12;
        } catch (Throwable th9) {
            th = th9;
            r3 = r4;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᛲᛳᛴ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        ᛱᛲᛳᛴ r0 = new ᛱᛲᛳᛴ(this.ᛸᛳᛶᲁ, r5, this.ᲁᛵᲀᛵ, this.ᛵᛷᛶ);
        r0.ᲇᲈᛱᛵ = obj;
        return r0;
    }
}
