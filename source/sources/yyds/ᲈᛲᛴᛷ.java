package yyds;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛲᛴᛷ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 1;
    public final /* synthetic */ ᲁᛸᛲᛶ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛲᛴᛷ(String str, ᲁᛸᛲᛶ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws IOException {
        File[] fileArrListFiles;
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᛷᲈᛸᲀ;
        int i = 0;
        ᲁᛸᛲᛶ r10 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛲᛷᛷᲈ r11 = new ᛲᛷᛷᲈ((byte) 8);
                r11.ᲁᛱᲇᛳ(str);
                ᛵᛳᛴᛳ r0 = new ᛵᛳᛴᛳ(r11);
                ᲇᲈᲀᛸ r12 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᛷᛳᛱᲁ r13 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
                r13.getClass();
                ᛸᲈᛸᛷ r14 = new ᛸᛸᲇᛴ(r13, r0).ᛸᛲᛵᲁ();
                try {
                    if (!r14.ᛵᲇᛴᲇ) {
                        throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106129186623488L) + r14.ᛸᛳᛱᛷ);
                    }
                    ᛳᛷᛶᛱ r1 = ᛳᛷᛶᛱ.ᛶᛴᛵᲁ;
                    Context context = r10.ᛶᛴᛵᲁ;
                    r1.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895320837328896L);
                    File file = new File(context.getFilesDir(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-895355197067264L));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106159251394560L) + System.currentTimeMillis() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106180726231040L));
                    InputStream inputStream = r14.ᲁᲈᛳᛸ.ᲈᛵᲇᛶ();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            ᛲᛸᛸᛲ.ᛸᛳᛱᛷ(inputStream, fileOutputStream, 8192);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            inputStream.close();
                            if (!file2.exists() || file2.length() == 0) {
                                throw new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106202201067520L));
                            }
                            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106240855773184L) + file2.length() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-106305280282624L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (str2.length() != 0) {
                                int length = str2.length();
                                while (i < length) {
                                    int i2 = i + 2000;
                                    if (i2 > length) {
                                        i2 = length;
                                    }
                                    String strSubstring = str2.substring(i, i2);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i = i2;
                                }
                            }
                            r14.close();
                            return new ᲇᲀᛶᛲ(file2, new Long(r10.ᛸᛳᛱᛷ(file2)));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(inputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r14, th5);
                        throw th6;
                    }
                }
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                File file3 = new File(str);
                if (!file3.exists() || !file3.isDirectory()) {
                    return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                ArrayList arrayList = new ArrayList();
                File parentFile = file3.getParentFile();
                if (parentFile != null && parentFile.canRead()) {
                    arrayList.add(new ᛵᛶᛷᲁ(parentFile, true));
                }
                try {
                    fileArrListFiles = file3.listFiles();
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    break;
                } catch (SecurityException unused) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList2 = new ArrayList();
                for (File file4 : fileArrListFiles) {
                    if (file4.isDirectory() && file4.canRead()) {
                        arrayList2.add(file4);
                    }
                }
                Iterator it = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList2, r10.ᛴᛸᲁᛷ ? new ᲁᛶᛳᲈ((byte) 12) : new ᲁᛶᛳᲈ((byte) 10)).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ᛵᛶᛷᲁ((File) it.next(), true));
                }
                ArrayList arrayList3 = new ArrayList();
                for (File file5 : fileArrListFiles) {
                    if (file5.isFile()) {
                        String name = file5.getName();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384936988643328L);
                        Locale locale = Locale.ROOT;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107430561714176L);
                        String lowerCase = name.toLowerCase(locale);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107452036550656L);
                        if (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107525050994688L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107546525831168L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107568000667648L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107589475504128L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107610950340608L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107632425177088L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107658194980864L), false) || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(lowerCase, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107679669817344L), false)) {
                            arrayList3.add(file5);
                        }
                    }
                }
                Iterator it2 = ᲈᛴᛱᛵ.ᛲᛶᲀᲀ(arrayList3, r10.ᛴᛸᲁᛷ ? new ᲁᛶᛳᲈ((byte) 13) : new ᲁᛶᛳᲈ((byte) 11)).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new ᛵᛶᛷᲁ((File) it2.next(), false));
                }
                return arrayList;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᲈᛲᛴᛷ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲁᛸᛲᛶ r0 = this.ᲁᲈᛳᛸ;
        String str = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᛲᛴᛷ(r0, str, r3);
            default:
                return new ᲈᛲᛴᛷ(str, r0, r3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛲᛴᛷ(ᲁᛸᛲᛶ r2, String str, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲁᲈᛳᛸ = r2;
        this.ᛷᲈᛸᲀ = str;
    }
}
