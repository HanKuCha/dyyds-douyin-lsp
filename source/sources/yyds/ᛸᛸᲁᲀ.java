package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.util.LruCache;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛸᲁᲀ {
    public static final ᛸᛸᲁᲀ ᛶᛴᛵᲁ;
    public static final LruCache ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-818273419005952L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-818303483777024L);
        ᛶᛴᛵᲁ = new ᛸᛸᲁᲀ();
        ᲈᛵᲇᛶ = new LruCache(128);
    }

    public static Uri ᛲᛲᛸᲈ(Context context, ᛲᲇᛸᛱ r5, List list) throws IOException {
        Uri uri = r5.ᛶᛴᛵᲁ;
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817577634304000L);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817444490317824L);
            ᛶᛴᛵᲁ.getClass();
            uriBuildDocumentUriUsingTree = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str, str2);
            if (uriBuildDocumentUriUsingTree == null) {
                return null;
            }
        }
        return uriBuildDocumentUriUsingTree;
    }

    public static Uri ᛴᛱᛲᛵ(Context context, ᛲᲇᛸᛱ r5) {
        Uri uri;
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(r5.ᲇᛲᛲᛳ, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList.add(obj);
            }
        }
        String str = (String) ᲈᛴᛱᛵ.ᛳᛵᲀᛶ(arrayList);
        if (str == null || (uri = ᛲᛲᛸᲈ(context, r5, ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList))) == null) {
            return null;
        }
        return ᛸᛲᛵᲁ(context, r5.ᛶᛴᛵᲁ, uri, str, null);
    }

    public static void ᛶᛲᲁᲀ(String str, Uri uri) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814279099420672L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814313459159040L);
        ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        String string = uri.toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814360703799296L);
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15419477331968L);
        ᲈᲀᲈᲀ r1 = ᛷᛸᛵᛴ.ᲈᲀᛸᛲ;
        ᛳᛲᲇᲇ[] r2 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
        r1.ᲇᛲᛲᛳ(r2[112], string);
        String str2 = ᛷᲈᛸᲀ(str);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15453837070336L);
        ᛷᛸᛵᛴ.ᲇᛵᲀᛸ.ᲇᛲᛲᛳ(r2[113], str2);
    }

    public static boolean ᛶᛴᛵᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814420833341440L);
        return ᲀᛵᛵᲁ(str) != null;
    }

    public static String ᛷᲈᛸᲀ(String str) {
        return ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().replace('\\', '/'), '/');
    }

    public static Uri ᛸᛲᛵᲁ(Context context, Uri uri, Uri uri2, String str, String str2) throws IOException {
        boolean z;
        Cursor cursorQuery = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri2)), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817710778290176L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817762317897728L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817822447439872L)}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            int columnIndex = cursorQuery.getColumnIndex(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817865397112832L));
            int columnIndex2 = cursorQuery.getColumnIndex(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817916936720384L));
            int columnIndex3 = cursorQuery.getColumnIndex(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817977066262528L));
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex2);
                String string2 = cursorQuery.getString(columnIndex3);
                if (str2 == null) {
                    z = !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-818020015935488L));
                } else {
                    z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, str2);
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string, str) && z) {
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(columnIndex));
                    cursorQuery.close();
                    return uriBuildDocumentUriUsingTree;
                }
            }
            cursorQuery.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(cursorQuery, th);
                throw th2;
            }
        }
    }

    public static ᛲᲇᛸᛱ ᛸᛳᛱᛷ(Uri uri, String str, String str2) {
        String str3 = ᛷᲈᛸᲀ(str);
        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str3, str2.concat("/"), false)) {
            return null;
        }
        String str4 = ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(str3, str2.concat("/")), '/');
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
            return null;
        }
        return new ᛲᲇᛸᛱ(uri, str2, str4);
    }

    public static ᛲᲇᛸᛱ ᲀᛵᛵᲁ(String str) {
        Object obj;
        String str2;
        String str3;
        String str4;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str5 = (String) ᛷᛸᛵᛴ.ᲈᲀᛸᛲ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[112]);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
            str5 = null;
        }
        if (str5 != null) {
            try {
                obj = Uri.parse(str5);
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            Uri uri = (Uri) obj;
            if (uri != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getScheme(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816271964246016L)) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getAuthority(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816306323984384L))) {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str6 = (String) ᛷᛸᛵᛴ.ᲇᛵᲀᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[113]);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                    str6 = null;
                }
                if (str6 != null && (str2 = ᛷᲈᛸᲀ(str6)) != null && (str3 = ᲁᛱᲇᛳ(uri)) != null && (str4 = ᛷᲈᛸᲀ(str3)) != null && str4.equals(str2)) {
                    return ᛸᛳᛱᛷ(uri, str, str2);
                }
            }
        }
        return null;
    }

    public static String ᲁᛱᲇᛳ(Uri uri) {
        Object treeDocumentId;
        String strConcat;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815765158105088L);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getScheme(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815782337974272L))) {
            String path = uri.getPath();
            if (path != null) {
                return ᛷᲈᛸᲀ(path);
            }
        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getAuthority(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815803812810752L))) {
            try {
                treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
            } catch (Throwable th) {
                treeDocumentId = new ᛴᲇᛴᛶ(th);
            }
            if (treeDocumentId instanceof ᛴᲇᛴᛶ) {
                treeDocumentId = null;
            }
            String str = (String) treeDocumentId;
            if (str != null) {
                if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815967021568000L), false)) {
                    return ᛷᲈᛸᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815988496404480L)));
                }
                List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(str, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816009971240960L)}, 2);
                String str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
                if (str2 == null) {
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816018561175552L);
                }
                String str3 = (String) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, list);
                if (str3 == null) {
                    str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816022856142848L);
                }
                String str4 = ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(str3, '/');
                if (str2.equalsIgnoreCase(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816027151110144L))) {
                    strConcat = Environment.getExternalStorageDirectory().getAbsolutePath();
                } else if (str2.equalsIgnoreCase(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816061510848512L))) {
                    strConcat = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
                } else if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816082985684992L).concat(str2);
                }
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                    strConcat = strConcat + '/' + str4;
                }
                return ᛷᲈᛸᲀ(strConcat);
            }
        }
        return null;
    }

    public static OutputStream ᲁᲈᛳᛸ(Context context, String str) throws IOException {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814459488047104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814493847785472L);
        ᛲᲇᛸᛱ r0 = ᲀᛵᛵᲁ(str);
        if (r0 == null) {
            return null;
        }
        Uri uri = r0.ᛶᛴᛵᲁ;
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(r0.ᲇᛲᛲᛳ, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList.add(obj);
            }
        }
        String str2 = (String) ᲈᛴᛱᛵ.ᛳᛵᲀᛶ(arrayList);
        if (str2 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816469532741632L));
            return null;
        }
        List<String> list2 = ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList);
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817577634304000L);
        for (String str3 : list2) {
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816976338882560L);
            ᛶᛴᛵᲁ.getClass();
            Uri uri2 = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str3, str4);
            if (uri2 != null) {
                uriBuildDocumentUriUsingTree = uri2;
            } else {
                if (ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str3, null) != null) {
                    ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817109482868736L));
                    return null;
                }
                uriBuildDocumentUriUsingTree = DocumentsContract.createDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817178202345472L), str3);
                if (uriBuildDocumentUriUsingTree == null) {
                    ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817311346331648L));
                    return null;
                }
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲈᲁᛶ(context, uriBuildDocumentUriUsingTree), str3)) {
                    try {
                        DocumentsContract.deleteDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree);
                    } catch (Throwable unused) {
                    }
                    ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817350001037312L));
                    return null;
                }
            }
        }
        Uri uriCreateDocument = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str2, null);
        if (uriCreateDocument == null) {
            if (ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816495302545408L)) != null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816628446531584L).concat(str2));
                return null;
            }
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str2);
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816697166008320L);
            }
            uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree, strGuessContentTypeFromName, str2);
            if (uriCreateDocument == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816804540190720L).concat(str2));
                return null;
            }
        }
        ᲈᛵᲇᛶ.put(ᛷᲈᛸᲀ(str), new ᲁᲇᲈᲇ(uriCreateDocument, r0));
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriCreateDocument, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814532502491136L));
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814549682360320L));
        return null;
    }

    public static String ᲁᲈᲁᛶ(Context context, Uri uri) throws IOException {
        int columnIndex;
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-818153159921664L)}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-818213289463808L))) < 0) {
                cursorQuery.close();
                return null;
            }
            String string = cursorQuery.getString(columnIndex);
            cursorQuery.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(cursorQuery, th);
                throw th2;
            }
        }
    }

    public static void ᲇᛲᛲᛳ(Context context, String str) throws FileNotFoundException {
        Uri uri;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814596927000576L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814631286738944L);
        ᲁᲇᲈᲇ r0 = (ᲁᲇᲈᲇ) ᲈᛵᲇᛶ.remove(ᛷᲈᛸᲀ(str));
        if (r0 != null) {
            uri = r0.ᛶᛴᛵᲁ;
        } else {
            ᛲᲇᛸᛱ r3 = ᲀᛵᛵᲁ(str);
            if (r3 == null || (uri = ᛴᛱᛲᛵ(context, r3)) == null) {
                return;
            }
        }
        DocumentsContract.deleteDocument(context.getContentResolver(), uri);
    }

    public static Uri ᲇᛸᛵᛶ(Context context, ᛲᲇᛸᛱ r5) {
        Uri uri;
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(r5.ᲇᛲᛲᛳ, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList.add(obj);
            }
        }
        String str = (String) ᲈᛴᛱᛵ.ᛳᛵᲀᛶ(arrayList);
        if (str == null || (uri = ᛲᛲᛸᲈ(context, r5, ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList))) == null) {
            return null;
        }
        return ᛸᛲᛵᲁ(context, r5.ᛶᛴᛵᲁ, uri, str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-816843194896384L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026a  */
    /* JADX WARN: Code duplicated, block: B:102:0x026c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0271 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0295 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x029b A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x029f  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b1 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02d5 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02db A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02df  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f1 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x022e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x02e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[Catch: all -> 0x035d, SYNTHETIC, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:169:? A[Catch: all -> 0x035d, SYNTHETIC, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:170:? A[Catch: all -> 0x035d, SYNTHETIC, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01dd A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0209  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211 A[Catch: all -> 0x035d, TRY_LEAVE, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x021d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0240 A[Catch: all -> 0x035d, TryCatch #6 {, blocks: (B:5:0x000a, B:7:0x002f, B:10:0x0038, B:12:0x0042, B:13:0x0059, B:15:0x005f, B:17:0x006c, B:18:0x0070, B:19:0x0083, B:21:0x0089, B:23:0x0096, B:24:0x009a, B:26:0x00a2, B:28:0x00ac, B:30:0x00ba, B:32:0x00c0, B:34:0x00cb, B:37:0x00d4, B:40:0x00e2, B:42:0x00f8, B:44:0x011a, B:45:0x0128, B:51:0x013c, B:53:0x0142, B:63:0x016d, B:65:0x0173, B:62:0x0167, B:68:0x019b, B:69:0x01a9, B:72:0x01b2, B:73:0x01c0, B:81:0x01d7, B:83:0x01dd, B:84:0x0203, B:87:0x020a, B:96:0x023a, B:98:0x0240, B:99:0x0266, B:103:0x026d, B:105:0x0271, B:107:0x0295, B:109:0x029b, B:112:0x02a0, B:113:0x02b1, B:115:0x02d5, B:117:0x02db, B:120:0x02e0, B:95:0x0234, B:121:0x02f1, B:88:0x0211, B:80:0x01d1, B:35:0x00ce, B:122:0x02f2, B:123:0x0300, B:124:0x0301, B:125:0x031e, B:126:0x031f, B:127:0x032d, B:128:0x032e, B:129:0x033c, B:130:0x033d, B:131:0x034b, B:8:0x0032, B:132:0x034c, B:133:0x035a, B:77:0x01c7, B:92:0x022e, B:56:0x014e, B:58:0x0154, B:59:0x0157, B:60:0x0165), top: B:149:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0271, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x02b1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01dd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x0240, please report this as an issue */
    public final synchronized void ᲈᛵᲇᛶ(Context context, String str, String str2) {
        ᛲᲇᛸᛱ r5;
        Uri uri;
        long j;
        Exception exc;
        Uri uri2;
        Uri uri3;
        Uri uriRenameDocument;
        Object objValueOf;
        Throwable th;
        Boolean bool;
        Object objRenameDocument;
        Throwable th2;
        Object obj;
        String str3;
        int length;
        int i;
        String str4;
        int length2;
        int i2;
        Object obj2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814669941444608L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814704301182976L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814781610594304L);
        String str5 = ᛷᲈᛸᲀ(str);
        String str6 = ᛷᲈᛸᲀ(str2);
        ᲁᲇᲈᲇ r4 = (ᲁᲇᲈᲇ) ᲈᛵᲇᛶ.get(str5);
        if (r4 != null) {
            r5 = r4.ᲈᛵᲇᛶ;
        } else {
            r5 = ᲀᛵᛵᲁ(str);
            if (r5 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814841740136448L));
            }
        }
        ᛲᲇᛸᛱ r6 = ᛸᛳᛱᛷ(r5.ᛶᛴᛵᲁ, str2, r5.ᲈᛵᲇᛶ);
        if (r6 == null) {
            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814897574711296L));
        }
        boolean zBooleanValue = true;
        int i3 = 0;
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(r5.ᲇᛲᛲᛳ, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj3)) {
                arrayList.add(obj3);
            }
        }
        List list2 = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(r6.ᲇᛲᛲᛳ, new char[]{'/'});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : list2) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj4)) {
                arrayList2.add(obj4);
            }
        }
        String str7 = (String) ᲈᛴᛱᛵ.ᛳᛵᲀᛶ(arrayList2);
        if (str7 == null) {
            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814953409286144L));
        }
        if (!r5.ᛶᛴᛵᲁ.equals(r6.ᛶᛴᛵᲁ) || !ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList).equals(ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList2))) {
            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814987769024512L));
        }
        if (ᲇᛸᛵᛶ(context, r6) != null) {
            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815056488501248L) + str7);
        }
        LruCache lruCache = ᲈᛵᲇᛶ;
        lruCache.remove(str5);
        ContentResolver contentResolver = context.getContentResolver();
        if (r4 != null) {
            uri = r4.ᛶᛴᛵᲁ;
        } else {
            uri = ᛴᛱᛲᛵ(context, r5);
            if (uri == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815125207977984L));
            }
        }
        lruCache.remove(str6);
        Uri uri4 = ᛴᛱᛲᛵ(context, r6);
        if (uri4 != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815159567716352L));
                j = -940804540993536L;
                try {
                    long jNanoTime = System.nanoTime();
                    ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(36);
                    String string = Long.toString(jNanoTime, 36);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815198222422016L);
                    sb.append(string);
                    uriRenameDocument = DocumentsContract.renameDocument(contentResolver, uri4, sb.toString());
                    if (uriRenameDocument == null) {
                        throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815258351964160L));
                    }
                } catch (Exception e) {
                    e = e;
                    exc = e;
                    uri2 = null;
                    uri3 = null;
                }
            } catch (Exception e2) {
                e = e2;
                j = -940804540993536L;
            }
        } else {
            j = -940804540993536L;
            uriRenameDocument = null;
        }
        try {
            Uri uriRenameDocument2 = DocumentsContract.renameDocument(contentResolver, uri, str7);
            if (uriRenameDocument2 == null) {
                throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815314186539008L));
            }
            try {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲈᲁᛶ(context, uriRenameDocument2), str7)) {
                    throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815352841244672L));
                }
                if (uriRenameDocument != null) {
                    try {
                        if (!DocumentsContract.deleteDocument(contentResolver, uriRenameDocument)) {
                            throw new IllegalStateException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815662078889984L));
                        }
                        obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        if (th3 != null) {
                            String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815709323530240L) + str2;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, th3);
                        }
                    } catch (Throwable th4) {
                        obj2 = new ᛴᲇᛴᛶ(th4);
                    }
                }
            } catch (Exception e3) {
                Uri uri5 = uriRenameDocument;
                exc = e3;
                uri2 = uriRenameDocument2;
                uri3 = uri5;
                if (uri2 != null) {
                    try {
                        objValueOf = Boolean.valueOf(DocumentsContract.deleteDocument(contentResolver, uri2));
                    } catch (Throwable th5) {
                        objValueOf = new ᛴᲇᛴᛶ(th5);
                    }
                    th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objValueOf);
                    if (th != null) {
                        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815443035557888L) + str2;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, th);
                    }
                    bool = Boolean.FALSE;
                    if (objValueOf instanceof ᛴᲇᛴᛶ) {
                        objValueOf = bool;
                    }
                    zBooleanValue = ((Boolean) objValueOf).booleanValue();
                } else {
                    ᲈᛵᲇᛶ.put(str5, new ᲁᲇᲈᲇ(uri, r5));
                }
                if (uri3 != null) {
                    throw exc;
                }
                if (zBooleanValue) {
                    str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815584769478656L) + str2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str4.length() != 0) {
                        throw exc;
                    }
                    length2 = str4.length();
                    while (i3 < length2) {
                        i2 = i3 + 2000;
                        if (i2 > length2) {
                            i2 = length2;
                        }
                        String strSubstring = str4.substring(i3, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i3 = i2;
                    }
                    throw exc;
                }
                try {
                    objRenameDocument = DocumentsContract.renameDocument(contentResolver, uri3, str7);
                } catch (Throwable th6) {
                    objRenameDocument = new ᛴᲇᛴᛶ(th6);
                }
                th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objRenameDocument);
                if (th2 != null) {
                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815498870132736L) + str2;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, th2);
                }
                if (objRenameDocument instanceof ᛴᲇᛴᛶ) {
                    obj = null;
                } else {
                    obj = objRenameDocument;
                }
                if (((Uri) obj) == null) {
                    throw exc;
                }
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815541819805696L) + str2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str3.length() != 0) {
                    throw exc;
                }
                length = str3.length();
                while (i3 < length) {
                    i = i3 + 2000;
                    if (i > length) {
                        i = length;
                    }
                    String strSubstring2 = str3.substring(i3, i);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                    i3 = i;
                }
                throw exc;
            }
            throw th;
        } catch (Exception e4) {
            uri3 = uriRenameDocument;
            exc = e4;
            uri2 = null;
        }
        if (uri2 != null) {
            objValueOf = Boolean.valueOf(DocumentsContract.deleteDocument(contentResolver, uri2));
            th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objValueOf);
            if (th != null) {
                String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815443035557888L) + str2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str11, th);
            }
            bool = Boolean.FALSE;
            if (objValueOf instanceof ᛴᲇᛴᛶ) {
                objValueOf = bool;
            }
            zBooleanValue = ((Boolean) objValueOf).booleanValue();
        } else {
            ᲈᛵᲇᛶ.put(str5, new ᲁᲇᲈᲇ(uri, r5));
        }
        if (uri3 != null) {
            throw exc;
        }
        if (zBooleanValue) {
            str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815584769478656L) + str2;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str4.length() != 0) {
                throw exc;
            }
            length2 = str4.length();
            while (i3 < length2) {
                i2 = i3 + 2000;
                if (i2 > length2) {
                    i2 = length2;
                }
                String strSubstring3 = str4.substring(i3, i2);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                i3 = i2;
            }
            throw exc;
        }
        objRenameDocument = DocumentsContract.renameDocument(contentResolver, uri3, str7);
        th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objRenameDocument);
        if (th2 != null) {
            String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815498870132736L) + str2;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str12, th2);
        }
        if (objRenameDocument instanceof ᛴᲇᛴᛶ) {
            obj = null;
        } else {
            obj = objRenameDocument;
        }
        if (((Uri) obj) == null) {
            throw exc;
        }
        str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-815541819805696L) + str2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str3.length() != 0) {
            throw exc;
        }
        length = str3.length();
        while (i3 < length) {
            i = i3 + 2000;
            if (i > length) {
                i = length;
            }
            String strSubstring4 = str3.substring(i3, i);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
            i3 = i;
        }
        throw exc;
    }
}
