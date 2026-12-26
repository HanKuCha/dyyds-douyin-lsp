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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᲁᲀ {
    public static final ᛸᛸᲁᲀ ᛶᛴᛵᲁ = new ᛸᛸᲁᲀ();
    public static final LruCache ᲈᛵᲇᛶ = new LruCache(128);

    public static Uri ᛲᛲᛸᲈ(Context context, ᛲᲇᛸᛱ r5, List list) throws IOException {
        Uri uri = r5.ᛶᛴᛵᲁ;
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ᛶᛴᛵᲁ.getClass();
            uriBuildDocumentUriUsingTree = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str, "vnd.android.document/directory");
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

    public static String ᛷᲈᛸᲀ(String str) {
        return ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().replace('\\', '/'), '/');
    }

    public static Uri ᛸᛲᛵᲁ(Context context, Uri uri, Uri uri2, String str, String str2) throws IOException {
        boolean z;
        Cursor cursorQuery = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri2)), new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            int columnIndex = cursorQuery.getColumnIndex(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-817865397112832L));
            int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
            int columnIndex3 = cursorQuery.getColumnIndex("mime_type");
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex2);
                String string2 = cursorQuery.getString(columnIndex3);
                if (str2 == null) {
                    z = !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, "vnd.android.document/directory");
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
            if (uri != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getScheme(), "content") && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getAuthority(), "com.android.externalstorage.documents")) {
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
        return ᛸᛲᛵᲁ(context, r5.ᛶᛴᛵᲁ, uri, str, "vnd.android.document/directory");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0221  */
    /* JADX WARN: Code duplicated, block: B:102:0x0223  */
    /* JADX WARN: Code duplicated, block: B:105:0x0228 A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0245 A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x024b A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x024f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0261 A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x027e A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0284 A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0288  */
    /* JADX WARN: Code duplicated, block: B:121:0x029a A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[Catch: all -> 0x02dc, SYNTHETIC, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:169:? A[Catch: all -> 0x02dc, SYNTHETIC, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:170:? A[Catch: all -> 0x02dc, SYNTHETIC, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a2 A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cf A[Catch: all -> 0x02dc, TRY_LEAVE, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fe A[Catch: all -> 0x02dc, TryCatch #7 {, blocks: (B:5:0x000a, B:7:0x001f, B:10:0x0028, B:12:0x0032, B:13:0x0049, B:15:0x004f, B:17:0x005c, B:18:0x0060, B:19:0x0073, B:21:0x0079, B:23:0x0086, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00aa, B:32:0x00b0, B:34:0x00bb, B:37:0x00c4, B:40:0x00d2, B:42:0x00e8, B:44:0x0102, B:45:0x0109, B:51:0x011d, B:53:0x0123, B:63:0x0147, B:65:0x014d, B:62:0x0141, B:68:0x016e, B:69:0x0175, B:72:0x017e, B:73:0x0185, B:81:0x019c, B:83:0x01a2, B:84:0x01c1, B:87:0x01c8, B:96:0x01f8, B:98:0x01fe, B:99:0x021d, B:103:0x0224, B:105:0x0228, B:107:0x0245, B:109:0x024b, B:112:0x0250, B:113:0x0261, B:115:0x027e, B:117:0x0284, B:120:0x0289, B:95:0x01f2, B:121:0x029a, B:88:0x01cf, B:80:0x0196, B:35:0x00be, B:122:0x029b, B:123:0x02a2, B:124:0x02a3, B:125:0x02b9, B:126:0x02ba, B:127:0x02c1, B:128:0x02c2, B:129:0x02c9, B:130:0x02ca, B:131:0x02d1, B:8:0x0022, B:132:0x02d2, B:133:0x02d9, B:56:0x012f, B:58:0x0135, B:59:0x0138, B:60:0x013f, B:92:0x01ec, B:77:0x018c), top: B:151:0x000a, inners: #0, #2, #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0228, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x0261, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x01fe, please report this as an issue */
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
        String str5 = ᛷᲈᛸᲀ(str);
        String str6 = ᛷᲈᛸᲀ(str2);
        ᲁᲇᲈᲇ r4 = (ᲁᲇᲈᲇ) ᲈᛵᲇᛶ.get(str5);
        if (r4 != null) {
            r5 = r4.ᲈᛵᲇᛶ;
        } else {
            r5 = ᲀᛵᛵᲁ(str);
            if (r5 == null) {
                throw new IllegalStateException("临时文件不在已授权目录中");
            }
        }
        ᛲᲇᛸᛱ r6 = ᛸᛳᛱᛷ(r5.ᛶᛴᛵᲁ, str2, r5.ᲈᛵᲇᛶ);
        if (r6 == null) {
            throw new IllegalStateException("目标文件不在已授权目录中");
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
            throw new IllegalStateException("目标文件名为空");
        }
        if (!r5.ᛶᛴᛵᲁ.equals(r6.ᛶᛴᛵᲁ) || !ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList).equals(ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList2))) {
            throw new IllegalStateException("临时文件与目标文件不在同一目录");
        }
        if (ᲇᛸᛵᛶ(context, r6) != null) {
            throw new IllegalStateException("存在同名目录，无法提交文件: " + str7);
        }
        LruCache lruCache = ᲈᛵᲇᛶ;
        lruCache.remove(str5);
        ContentResolver contentResolver = context.getContentResolver();
        if (r4 != null) {
            uri = r4.ᛶᛴᛵᲁ;
        } else {
            uri = ᛴᛱᛲᛵ(context, r5);
            if (uri == null) {
                throw new IllegalStateException("临时文件不存在");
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
                    sb.append(Long.toString(jNanoTime, 36));
                    uriRenameDocument = DocumentsContract.renameDocument(contentResolver, uri4, sb.toString());
                    if (uriRenameDocument == null) {
                        throw new IllegalStateException("无法备份已存在的目标文件");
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
                throw new IllegalStateException("无法提交下载文件");
            }
            try {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲈᲁᛶ(context, uriRenameDocument2), str7)) {
                    throw new IllegalStateException("文件提供方调整了目标文件名，无法安全提交");
                }
                if (uriRenameDocument != null) {
                    try {
                        if (!DocumentsContract.deleteDocument(contentResolver, uriRenameDocument)) {
                            throw new IllegalStateException("文件提供方未删除备份");
                        }
                        obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        if (th3 != null) {
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("删除下载备份文件失败: " + str2, th3);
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
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("删除提交失败文件失败: " + str2, th);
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
                    str4 = "新文件无法删除，保留原文件备份: " + str2;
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("恢复原文件失败: " + str2, th2);
                }
                if (objRenameDocument instanceof ᛴᲇᛴᛶ) {
                    obj = null;
                } else {
                    obj = objRenameDocument;
                }
                if (((Uri) obj) == null) {
                    throw exc;
                }
                str3 = "恢复原文件失败: " + str2;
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("删除提交失败文件失败: " + str2, th);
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
            str4 = "新文件无法删除，保留原文件备份: " + str2;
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
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("恢复原文件失败: " + str2, th2);
        }
        if (objRenameDocument instanceof ᛴᲇᛴᛶ) {
            obj = null;
        } else {
            obj = objRenameDocument;
        }
        if (((Uri) obj) == null) {
            throw exc;
        }
        str3 = "恢复原文件失败: " + str2;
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

    public static boolean ᛶᛴᛵᲁ(String str) {
        if (ᲀᛵᛵᲁ(str) != null) {
            return true;
        }
        return false;
    }

    public static String ᲁᛱᲇᛳ(Uri uri) {
        Object treeDocumentId;
        String strConcat;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                return ᛷᲈᛸᲀ(path);
            }
        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(uri.getAuthority(), "com.android.externalstorage.documents")) {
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
                if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "raw:", false)) {
                    return ᛷᲈᛸᲀ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(str, "raw:"));
                }
                List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(str, new String[]{":"}, 2);
                String str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) ᲈᛴᛱᛵ.ᛸᛲᛱᲀ(1, list);
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(str3, '/');
                if (str2.equalsIgnoreCase("primary")) {
                    strConcat = Environment.getExternalStorageDirectory().getAbsolutePath();
                } else if (str2.equalsIgnoreCase("home")) {
                    strConcat = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
                } else if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    strConcat = "/storage/".concat(str2);
                }
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                    strConcat = strConcat + '/' + str4;
                }
                return ᛷᲈᛸᲀ(strConcat);
            }
        }
        return null;
    }

    public static String ᲁᲈᲁᛶ(Context context, Uri uri) throws IOException {
        int columnIndex;
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0) {
                    String string = cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                    return string;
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
        return null;
    }

    public static void ᛶᛲᲁᲀ(String str, Uri uri) {
        ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        String string = uri.toString();
        r0.getClass();
        ᲈᲀᲈᲀ r1 = ᛷᛸᛵᛴ.ᲈᲀᛸᛲ;
        ᛳᛲᲇᲇ[] r2 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
        r1.ᲇᛲᛲᛳ(r2[112], string);
        ᛷᛸᛵᛴ.ᲇᛵᲀᛸ.ᲇᛲᛲᛳ(r2[113], ᛷᲈᛸᲀ(str));
    }

    public static OutputStream ᲁᲈᛳᛸ(Context context, String str) throws IOException {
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
        if (str2 != null) {
            List<String> list2 = ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(arrayList);
            Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
            for (String str3 : list2) {
                ᛶᛴᛵᲁ.getClass();
                Uri uri2 = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str3, "vnd.android.document/directory");
                if (uri2 != null) {
                    uriBuildDocumentUriUsingTree = uri2;
                } else if (ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str3, null) == null) {
                    uriBuildDocumentUriUsingTree = DocumentsContract.createDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree, "vnd.android.document/directory", str3);
                    if (uriBuildDocumentUriUsingTree != null) {
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲁᲈᲁᛶ(context, uriBuildDocumentUriUsingTree), str3)) {
                            try {
                                DocumentsContract.deleteDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree);
                            } catch (Throwable unused) {
                            }
                            ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, "文件提供方调整了目录名称，无法安全创建: ");
                            return null;
                        }
                    } else {
                        ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, "无法创建目录: ");
                        return null;
                    }
                } else {
                    ᛶᲀᲁᛲ.ᲈᛴᛱᲇ(str3, "存在同名文件，无法创建目录: ");
                    return null;
                }
            }
            Uri uriCreateDocument = ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str2, null);
            if (uriCreateDocument == null) {
                if (ᛸᛲᛵᲁ(context, uri, uriBuildDocumentUriUsingTree, str2, "vnd.android.document/directory") == null) {
                    String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str2);
                    if (strGuessContentTypeFromName == null) {
                        strGuessContentTypeFromName = "application/octet-stream";
                    }
                    uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uriBuildDocumentUriUsingTree, strGuessContentTypeFromName, str2);
                    if (uriCreateDocument == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("无法创建文件: ".concat(str2));
                        return null;
                    }
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("存在同名目录，无法创建文件: ".concat(str2));
                    return null;
                }
            }
            ᲈᛵᲇᛶ.put(ᛷᲈᛸᲀ(str), new ᲁᲇᲈᲇ(uriCreateDocument, r0));
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriCreateDocument, "rwt");
            if (outputStreamOpenOutputStream != null) {
                return outputStreamOpenOutputStream;
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("无法写入选择的文件夹");
            return null;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("文件名为空");
        return null;
    }

    public static void ᲇᛲᛲᛳ(Context context, String str) throws FileNotFoundException {
        Uri uri;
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
}
