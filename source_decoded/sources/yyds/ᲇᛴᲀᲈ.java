package yyds;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᲀᲈ implements ᛷᛵᲇᛴ, ᛳᛲᛱᛷ {
    public final ViewGroup ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛶᛲᲁᲀ;
    public final Object ᛷᲈᛸᲀ;
    public final Object ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;
    public final View ᲁᲈᲁᛶ;

    public ᲇᛴᲀᲈ(ᲈᛲᛵᛷ r5, ᲈᛲᛵᛷ r6) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = r5;
        this.ᲁᲈᲁᛶ = r6;
        this.ᛸᛳᛱᛷ = new ᛴᛵᛳᛷ(2, 14, null);
        this.ᲀᛵᛵᲁ = new ᲁᛶᲇᛴ(this, r6);
        this.ᛷᲈᛸᲀ = new ᲈᛱᛷᛴ(this);
        this.ᛶᛲᲁᲀ = new ᛸᛱᛴᛸ(1);
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 2:
                break;
        }
        return (LinearLayout) this.ᛲᛲᛸᲈ;
    }

    public final boolean ᛲᛲᛸᲈ(int i) {
        if (!ᲈᛵᲇᛶ(i, false, false)) {
            return false;
        }
        Boolean bool = ᲇᛸᛵᛶ(i, null, new ᲇᛷᲁᛶ(i, (byte) 2));
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (!zBooleanValue) {
            ᲇᛲᛲᛳ();
        }
        return zBooleanValue;
    }

    public final ᛴᛵᛳᛷ ᛴᛱᛲᛵ() {
        ᛴᛵᛳᛷ r2 = (ᛴᛵᛳᛷ) this.ᲁᛱᲇᛳ;
        if (r2 == null || !r2.ᲁᛵᲀᛵ) {
            return null;
        }
        return r2;
    }

    public final boolean ᛶᛴᛵᲁ(boolean z) {
        ᛶᛸᲁᛳ r8;
        if (ᛴᛱᛲᛵ() != null) {
            ᛴᛵᛳᛷ r9 = ᛴᛱᛲᛵ();
            ᲁᲈᲁᛶ(null);
            if (r9 != null) {
                ᲇᛸᲇᲁ r10 = ᲇᛸᲇᲁ.ᛴᛱᛲᛵ;
                ᲇᛸᲇᲁ r2 = ᲇᛸᲇᲁ.ᲁᲈᲁᛶ;
                r9.ᛲᛸᛱᛷ(r10, r2);
                if (!r9.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                }
                ᲁᛱᛵᲁ r11 = r9.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                ᲀᛷᲈᲁ r12 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r9);
                while (r12 != null) {
                    if ((((ᲁᛱᛵᲁ) r12.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                        while (r11 != null) {
                            if ((r11.ᲁᲈᲁᛶ & 1024) != 0) {
                                ᲁᛱᛵᲁ r3 = r11;
                                ᛵᲈᛴᛳ r4 = null;
                                while (r3 != null) {
                                    if (r3 instanceof ᛴᛵᛳᛷ) {
                                        ((ᛴᛵᛳᛷ) r3).ᛲᛸᛱᛷ(ᲇᛸᲇᲁ.ᛲᛲᛸᲈ, r2);
                                    } else if ((r3.ᲁᲈᲁᛶ & 1024) != 0 && (r3 instanceof ᛵᛶᛴ)) {
                                        int i = 0;
                                        for (ᲁᛱᛵᲁ r5 = ((ᛵᛶᛴ) r3).ᛵᲇᛴᲇ; r5 != null; r5 = r5.ᛷᲈᛸᲀ) {
                                            if ((r5.ᲁᲈᲁᛶ & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    r3 = r5;
                                                } else {
                                                    if (r4 == null) {
                                                        r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                    }
                                                    if (r3 != null) {
                                                        r4.ᲈᛵᲇᛶ(r3);
                                                        r3 = null;
                                                    }
                                                    r4.ᲈᛵᲇᛶ(r5);
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    r3 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                                }
                            }
                            r11 = r11.ᲀᛵᛵᲁ;
                        }
                    }
                    r12 = r12.ᛸᛳᛶᲁ();
                    r11 = (r12 == null || (r8 = r12.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r8.ᲀᛵᛵᲁ;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x014e A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x015e A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x00d2 A[EDGE_INSN: B:291:0x00d2->B:68:0x00d2 BREAK  A[LOOP:11: B:31:0x0065->B:294:0x0065, LOOP_LABEL: LOOP:11: B:31:0x0065->B:294:0x0065], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x015a A[EDGE_INSN: B:311:0x015a->B:112:0x015a BREAK  A[LOOP:15: B:75:0x00ed->B:315:0x00ed, LOOP_LABEL: LOOP:15: B:75:0x00ed->B:315:0x00ed], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0157 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0140 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0067 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[ADDED_TO_REGION, LOOP:12: B:34:0x0073->B:60:0x00bd, LOOP_START, PHI: r6
  0x0073: PHI (r6v29 yyds.ᲁᛱᛵᲁ) = (r6v23 yyds.ᲁᛱᛵᲁ), (r6v30 yyds.ᲁᛱᛵᲁ) binds: [B:33:0x0071, B:60:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0075 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ef A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb A[ADDED_TO_REGION, LOOP:16: B:78:0x00fb->B:104:0x0145, LOOP_START, PHI: r12
  0x00fb: PHI (r12v14 yyds.ᲁᛱᛵᲁ) = (r12v8 yyds.ᲁᛱᛵᲁ), (r12v15 yyds.ᲁᛱᛵᲁ) binds: [B:77:0x00f9, B:104:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x010b A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0111 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:6:0x001b, B:8:0x0021, B:11:0x002d, B:13:0x0033, B:14:0x0038, B:17:0x0041, B:19:0x0045, B:21:0x004b, B:117:0x0166, B:119:0x016c, B:120:0x016f, B:122:0x017a, B:125:0x0188, B:129:0x0192, B:132:0x0198, B:133:0x019d, B:136:0x01a5, B:138:0x01ab, B:140:0x01af, B:142:0x01b7, B:144:0x01bd, B:148:0x01c5, B:150:0x01ce, B:151:0x01d2, B:152:0x01d5, B:154:0x01da, B:155:0x01df, B:156:0x01e2, B:158:0x01e8, B:160:0x01ec, B:163:0x01f5, B:165:0x01fd, B:168:0x020c, B:170:0x0211, B:172:0x0215, B:191:0x024d, B:173:0x0218, B:175:0x021e, B:177:0x0222, B:179:0x022a, B:181:0x0230, B:185:0x0238, B:187:0x0241, B:188:0x0245, B:189:0x0248, B:192:0x0252, B:194:0x025e, B:196:0x0263, B:198:0x0267, B:219:0x02a5, B:201:0x0270, B:203:0x0276, B:205:0x027a, B:207:0x0282, B:209:0x0288, B:213:0x0290, B:215:0x0299, B:216:0x029d, B:217:0x02a0, B:221:0x02ac, B:223:0x02b3, B:27:0x0056, B:29:0x005c, B:30:0x005f, B:32:0x0067, B:35:0x0075, B:39:0x007f, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x0095, B:49:0x009b, B:53:0x00a3, B:55:0x00ac, B:56:0x00b0, B:57:0x00b3, B:59:0x00b8, B:68:0x00d2, B:70:0x00d6, B:60:0x00bd, B:61:0x00c0, B:63:0x00c6, B:65:0x00ca, B:71:0x00dc, B:73:0x00e2, B:74:0x00e5, B:76:0x00ef, B:79:0x00fd, B:83:0x0107, B:85:0x010b, B:87:0x0111, B:89:0x0115, B:91:0x011d, B:93:0x0123, B:97:0x012b, B:99:0x0134, B:100:0x0138, B:101:0x013b, B:103:0x0140, B:112:0x015a, B:114:0x015e, B:104:0x0145, B:105:0x0148, B:107:0x014e, B:109:0x0152), top: B:233:0x0009 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r12v24, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v25, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v29, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v30, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r12v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v5, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final boolean ᛸᛲᛵᲁ(KeyEvent keyEvent, ᛷᛲᲁᛶ r14) {
        ᲁᛱᛵᲁ r12;
        ᲀᛷᲈᲁ r0;
        ?? r6;
        Object obj;
        ᲁᛱᛵᲁ r7;
        ᛶᛸᲁᛳ r13;
        ?? r8;
        ᲁᛱᛵᲁ r9;
        ᲀᛷᲈᲁ r15;
        ?? r10;
        Object obj2;
        ᛶᛸᲁᛳ r11;
        ?? r16;
        int size;
        ᛶᛸᲁᛳ r17;
        boolean z;
        ᛴᛵᛳᛷ r1 = (ᛴᛵᛳᛷ) this.ᛸᛳᛱᛷ;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (((ᲁᛶᲇᛴ) this.ᲀᛵᛵᲁ).ᲇᛸᛵᛶ) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            } else if (ᛸᛳᛱᛷ(keyEvent)) {
                ᛴᛵᛳᛷ r18 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r1);
                if (r18 != null) {
                    if (!r18.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitLocalDescendants called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r19 = r18.ᛴᛱᛲᛵ;
                    if ((r19.ᛸᛳᛱᛷ & 9216) != 0) {
                        r7 = null;
                        while (true) {
                            r19 = r19.ᛷᲈᛸᲀ;
                            if (r19 == null) {
                                break;
                            }
                            int i = r19.ᲁᲈᲁᛶ;
                            if ((i & 9216) != 0) {
                                if ((i & 1024) != 0) {
                                    break;
                                }
                                r7 = r19;
                            }
                        }
                    } else {
                        r7 = null;
                    }
                    if (r7 == null) {
                        if (r18 == null) {
                            if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                            }
                            r12 = r1.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                            r0 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1);
                            loop15: while (true) {
                                if (r0 != null) {
                                    r6 = 0;
                                    break;
                                }
                                if ((((ᲁᛱᛵᲁ) r0.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                                    while (r12 != null) {
                                        if ((r12.ᲁᲈᲁᛶ & 8192) != 0) {
                                            r6 = r12;
                                            r8 = 0;
                                            while (r6 != 0) {
                                                if (!(r6 instanceof ᲁᲈᛷᛴ)) {
                                                    break loop15;
                                                    break loop15;
                                                }
                                                if ((r6.ᲁᲈᲁᛶ & 8192) == 0) {
                                                }
                                                r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                                            }
                                        }
                                        r12 = r12.ᲀᛵᛵᲁ;
                                    }
                                }
                                r0 = r0.ᛸᛳᛶᲁ();
                                if (r0 != null) {
                                }
                            }
                            obj = (ᲁᲈᛷᛴ) r6;
                            if (obj != null) {
                                r7 = ((ᲁᛱᛵᲁ) obj).ᛴᛱᛲᛵ;
                            } else {
                                r7 = null;
                            }
                        } else {
                            if (!r18.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                            }
                            r9 = r18.ᛴᛱᛲᛵ;
                            r15 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r18);
                            loop11: while (true) {
                                if (r15 != null) {
                                    r10 = 0;
                                    break;
                                }
                                if ((((ᲁᛱᛵᲁ) r15.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                                    while (r9 != null) {
                                        if ((r9.ᲁᲈᲁᛶ & 8192) != 0) {
                                            r16 = 0;
                                            r10 = r9;
                                            while (r10 != 0) {
                                                if (!(r10 instanceof ᲁᲈᛷᛴ)) {
                                                    break loop11;
                                                    break loop11;
                                                }
                                                if ((r10.ᲁᲈᲁᛶ & 8192) == 0) {
                                                }
                                                r10 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r16);
                                            }
                                        }
                                        r9 = r9.ᲀᛵᛵᲁ;
                                    }
                                }
                                r15 = r15.ᛸᛳᛶᲁ();
                                if (r15 != null) {
                                }
                            }
                            obj2 = (ᲁᲈᛷᛴ) r10;
                            if (obj2 != null) {
                                r7 = ((ᲁᛱᛵᲁ) obj2).ᛴᛱᛲᛵ;
                            } else {
                                if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                                }
                                r12 = r1.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                                r0 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1);
                                loop15: while (true) {
                                    if (r0 != null) {
                                        r6 = 0;
                                        break;
                                    }
                                    if ((((ᲁᛱᛵᲁ) r0.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                                        while (r12 != null) {
                                            if ((r12.ᲁᲈᲁᛶ & 8192) != 0) {
                                                r6 = r12;
                                                r8 = 0;
                                                while (r6 != 0) {
                                                    if (!(r6 instanceof ᲁᲈᛷᛴ)) {
                                                        break loop15;
                                                        break loop15;
                                                    }
                                                    if ((r6.ᲁᲈᲁᛶ & 8192) == 0) {
                                                    }
                                                    r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                                                }
                                            }
                                            r12 = r12.ᲀᛵᛵᲁ;
                                        }
                                    }
                                    r0 = r0.ᛸᛳᛶᲁ();
                                    if (r0 != null) {
                                    }
                                }
                                obj = (ᲁᲈᛷᛴ) r6;
                                if (obj != null) {
                                    r7 = ((ᲁᛱᛵᲁ) obj).ᛴᛱᛲᛵ;
                                } else {
                                    r7 = null;
                                }
                            }
                        }
                    }
                } else if (r18 == null) {
                    if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    r12 = r1.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                    r0 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1);
                    loop15: while (true) {
                        if (r0 != null) {
                            r6 = 0;
                            break;
                        }
                        if ((((ᲁᛱᛵᲁ) r0.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                            while (r12 != null) {
                                if ((r12.ᲁᲈᲁᛶ & 8192) != 0) {
                                    r6 = r12;
                                    r8 = 0;
                                    while (r6 != 0) {
                                        if (!(r6 instanceof ᲁᲈᛷᛴ)) {
                                            break loop15;
                                        }
                                        if ((r6.ᲁᲈᲁᛶ & 8192) == 0 && (r6 instanceof ᛵᛶᛴ)) {
                                            ᲁᛱᛵᲁ r20 = ((ᛵᛶᛴ) r6).ᛵᲇᛴᲇ;
                                            int i2 = 0;
                                            r6 = r6;
                                            r8 = r8;
                                            while (r20 != null) {
                                                if ((r20.ᲁᲈᲁᛶ & 8192) != 0) {
                                                    i2++;
                                                    r8 = r8;
                                                    if (i2 == 1) {
                                                        r6 = r20;
                                                    } else {
                                                        if (r8 == 0) {
                                                            r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r6 != 0) {
                                                            r8.ᲈᛵᲇᛶ(r6);
                                                            r6 = 0;
                                                        }
                                                        r8.ᲈᛵᲇᛶ(r20);
                                                    }
                                                }
                                                r20 = r20.ᛷᲈᛸᲀ;
                                                r6 = r6;
                                                r8 = r8;
                                            }
                                            if (i2 != 1) {
                                            }
                                        }
                                        r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                                    }
                                }
                                r12 = r12.ᲀᛵᛵᲁ;
                            }
                        }
                        r0 = r0.ᛸᛳᛶᲁ();
                        r12 = (r0 != null || (r13 = r0.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r13.ᲀᛵᛵᲁ;
                    }
                    obj = (ᲁᲈᛷᛴ) r6;
                    if (obj != null) {
                        r7 = ((ᲁᛱᛵᲁ) obj).ᛴᛱᛲᛵ;
                    } else {
                        r7 = null;
                    }
                } else {
                    if (!r18.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    r9 = r18.ᛴᛱᛲᛵ;
                    r15 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r18);
                    loop11: while (true) {
                        if (r15 != null) {
                            r10 = 0;
                            break;
                        }
                        if ((((ᲁᛱᛵᲁ) r15.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                            while (r9 != null) {
                                if ((r9.ᲁᲈᲁᛶ & 8192) != 0) {
                                    r16 = 0;
                                    r10 = r9;
                                    while (r10 != 0) {
                                        if (!(r10 instanceof ᲁᲈᛷᛴ)) {
                                            break loop11;
                                        }
                                        if ((r10.ᲁᲈᲁᛶ & 8192) == 0 && (r10 instanceof ᛵᛶᛴ)) {
                                            ᲁᛱᛵᲁ r21 = ((ᛵᛶᛴ) r10).ᛵᲇᛴᲇ;
                                            int i3 = 0;
                                            r10 = r10;
                                            r16 = r16;
                                            while (r21 != null) {
                                                if ((r21.ᲁᲈᲁᛶ & 8192) != 0) {
                                                    i3++;
                                                    r16 = r16;
                                                    if (i3 == 1) {
                                                        r10 = r21;
                                                    } else {
                                                        if (r16 == 0) {
                                                            r16 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r10 != 0) {
                                                            r16.ᲈᛵᲇᛶ(r10);
                                                            r10 = 0;
                                                        }
                                                        r16.ᲈᛵᲇᛶ(r21);
                                                    }
                                                }
                                                r21 = r21.ᛷᲈᛸᲀ;
                                                r10 = r10;
                                                r16 = r16;
                                            }
                                            if (i3 != 1) {
                                            }
                                        }
                                        r10 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r16);
                                    }
                                }
                                r9 = r9.ᲀᛵᛵᲁ;
                            }
                        }
                        r15 = r15.ᛸᛳᛶᲁ();
                        r9 = (r15 != null || (r11 = r15.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r11.ᲀᛵᛵᲁ;
                    }
                    obj2 = (ᲁᲈᛷᛴ) r10;
                    if (obj2 != null) {
                        r7 = ((ᲁᛱᛵᲁ) obj2).ᛴᛱᛲᛵ;
                    } else {
                        if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                        }
                        r12 = r1.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                        r0 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1);
                        loop15: while (true) {
                            if (r0 != null) {
                                r6 = 0;
                                break;
                            }
                            if ((((ᲁᛱᛵᲁ) r0.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                                while (r12 != null) {
                                    if ((r12.ᲁᲈᲁᛶ & 8192) != 0) {
                                        r6 = r12;
                                        r8 = 0;
                                        while (r6 != 0) {
                                            if (!(r6 instanceof ᲁᲈᛷᛴ)) {
                                                break loop15;
                                                break loop15;
                                            }
                                            if ((r6.ᲁᲈᲁᛶ & 8192) == 0) {
                                            }
                                            r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                                        }
                                    }
                                    r12 = r12.ᲀᛵᛵᲁ;
                                }
                            }
                            r0 = r0.ᛸᛳᛶᲁ();
                            if (r0 != null) {
                            }
                        }
                        obj = (ᲁᲈᛷᛴ) r6;
                        if (obj != null) {
                            r7 = ((ᲁᛱᛵᲁ) obj).ᛴᛱᛲᛵ;
                        } else {
                            r7 = null;
                        }
                    }
                }
                if (r7 != null) {
                    if (!r7.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r110 = r7.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                    ᲀᛷᲈᲁ r2 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r7);
                    ArrayList arrayList = null;
                    while (r2 != null) {
                        if ((((ᲁᛱᛵᲁ) r2.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8192) != 0) {
                            while (r110 != null) {
                                if ((r110.ᲁᲈᲁᛶ & 8192) != 0) {
                                    ᲁᛱᛵᲁ r22 = r110;
                                    ᛵᲈᛴᛳ r23 = null;
                                    while (r22 != null) {
                                        if (r22 instanceof ᲁᲈᛷᛴ) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(r22);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (r22.ᲁᲈᲁᛶ & 8192) != 0 && (r22 instanceof ᛵᛶᛴ)) {
                                            int i4 = 0;
                                            for (ᲁᛱᛵᲁ r24 = ((ᛵᛶᛴ) r22).ᛵᲇᛴᲇ; r24 != null; r24 = r24.ᛷᲈᛸᲀ) {
                                                if ((r24.ᲁᲈᲁᛶ & 8192) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        r22 = r24;
                                                    } else {
                                                        if (r23 == null) {
                                                            r23 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r22 != null) {
                                                            r23.ᲈᛵᲇᛶ(r22);
                                                            r22 = null;
                                                        }
                                                        r23.ᲈᛵᲇᛶ(r24);
                                                    }
                                                }
                                            }
                                            if (i4 != 1) {
                                            }
                                        }
                                        r22 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r23);
                                    }
                                }
                                r110 = r110.ᲀᛵᛵᲁ;
                            }
                        }
                        r2 = r2.ᛸᛳᛶᲁ();
                        r110 = (r2 == null || (r17 = r2.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r17.ᲀᛵᛵᲁ;
                    }
                    if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                        while (true) {
                            int i5 = size - 1;
                            ((ᲁᲈᛷᛴ) arrayList.get(size)).getClass();
                            if (i5 < 0) {
                                break;
                            }
                            size = i5;
                        }
                    }
                    ?? r111 = r7.ᛴᛱᛲᛵ;
                    ?? r3 = 0;
                    while (r111 != 0) {
                        if (r111 instanceof ᲁᲈᛷᛴ) {
                        } else if ((r111.ᲁᲈᲁᛶ & 8192) != 0 && (r111 instanceof ᛵᛶᛴ)) {
                            ᲁᛱᛵᲁ r25 = ((ᛵᛶᛴ) r111).ᛵᲇᛴᲇ;
                            int i6 = 0;
                            r3 = r3;
                            r111 = r111;
                            while (r25 != null) {
                                if ((r25.ᲁᲈᲁᛶ & 8192) != 0) {
                                    i6++;
                                    r3 = r3;
                                    if (i6 == 1) {
                                        r111 = r25;
                                    } else {
                                        if (r3 == 0) {
                                            r3 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r111 != 0) {
                                            r3.ᲈᛵᲇᛶ(r111);
                                            r111 = 0;
                                        }
                                        r3.ᲈᛵᲇᛶ(r25);
                                    }
                                }
                                r25 = r25.ᛷᲈᛸᲀ;
                                r3 = r3;
                                r111 = r111;
                            }
                            if (i6 != 1) {
                            }
                        }
                        r111 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r3);
                    }
                    if (!((Boolean) r14.ᲈᛵᲇᛶ()).booleanValue()) {
                        ?? r112 = r7.ᛴᛱᛲᛵ;
                        ?? r113 = 0;
                        while (r112 != 0) {
                            if (r112 instanceof ᲁᲈᛷᛴ) {
                                if (((ᲁᲈᛷᛴ) r112).ᲁᛵᛵᛶ(keyEvent)) {
                                }
                            } else if ((r112.ᲁᲈᲁᛶ & 8192) != 0 && (r112 instanceof ᛵᛶᛴ)) {
                                ᲁᛱᛵᲁ r4 = ((ᛵᛶᛴ) r112).ᛵᲇᛴᲇ;
                                int i7 = 0;
                                r112 = r112;
                                r113 = r113;
                                while (r4 != null) {
                                    if ((r4.ᲁᲈᲁᛶ & 8192) != 0) {
                                        i7++;
                                        r113 = r113;
                                        if (i7 == 1) {
                                            r112 = r4;
                                        } else {
                                            if (r113 == 0) {
                                                r113 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r112 != 0) {
                                                r113.ᲈᛵᲇᛶ(r112);
                                                r112 = 0;
                                            }
                                            r113.ᲈᛵᲇᛶ(r4);
                                        }
                                    }
                                    r4 = r4.ᛷᲈᛸᲀ;
                                    r112 = r112;
                                    r113 = r113;
                                }
                                if (i7 != 1) {
                                }
                            }
                            r112 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r113);
                        }
                        if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                if (!((ᲁᲈᛷᛴ) arrayList.get(i8)).ᲁᛵᛵᛶ(keyEvent)) {
                                }
                            }
                        }
                    }
                    Trace.endSection();
                    return true;
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v3, types: [int] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r3v25, types: [int] */
    public final boolean ᛸᛳᛱᛷ(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        boolean z;
        long j;
        int iNumberOfTrailingZeros2;
        int i;
        long[] jArr;
        long j2 = ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(keyEvent.getKeyCode());
        int i2 = ᛱᲈᛳᛲ.ᛵᛷᛶ(keyEvent);
        int i3 = -862048943;
        long j3 = 0;
        int i4 = 8;
        int i5 = 0;
        boolean z2 = true;
        if (i2 != 2) {
            if (i2 != 1) {
                return true;
            }
            ᛳᲈᲈ r3 = (ᛳᲈᲈ) this.ᲁᲈᛳᛸ;
            if (r3 == null || !r3.ᛶᛴᛵᲁ(j2)) {
                return false;
            }
            ᛳᲈᲈ r0 = (ᛳᲈᲈ) this.ᲁᲈᛳᛸ;
            if (r0 != null) {
                int iHashCode = Long.hashCode(j2) * (-862048943);
                int i6 = iHashCode ^ (iHashCode << 16);
                int i7 = i6 & 127;
                int i8 = r0.ᲇᛲᛲᛳ;
                int i9 = i6 >>> 7;
                loop5: while (true) {
                    int i10 = i9 & i8;
                    long[] jArr2 = r0.ᛶᛴᛵᲁ;
                    int i11 = i10 >> 3;
                    int i12 = (i10 & 7) << 3;
                    long j4 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
                    long j5 = (((long) i7) * 72340172838076673L) ^ j4;
                    for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i10) & i8;
                        if (r0.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == j2) {
                            break loop5;
                        }
                    }
                    if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i5 += 8;
                    i9 = i10 + i5;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    r0.ᛸᛲᛵᲁ--;
                    long[] jArr3 = r0.ᛶᛴᛵᲁ;
                    int i13 = r0.ᲇᛲᛲᛳ;
                    int i14 = iNumberOfTrailingZeros >> 3;
                    int i15 = (iNumberOfTrailingZeros & 7) << 3;
                    long j7 = (jArr3[i14] & (~(255 << i15))) | (254 << i15);
                    jArr3[i14] = j7;
                    jArr3[(((iNumberOfTrailingZeros - 7) & i13) + (i13 & 7)) >> 3] = j7;
                    return true;
                }
            }
            return true;
        }
        ᛳᲈᲈ r4 = (ᛳᲈᲈ) this.ᲁᲈᛳᛸ;
        if (r4 == null) {
            r4 = new ᛳᲈᲈ(3);
            this.ᲁᲈᛳᛸ = r4;
        }
        ᛳᲈᲈ r1 = r4;
        int iHashCode2 = Long.hashCode(j2) * (-862048943);
        int i16 = iHashCode2 ^ (iHashCode2 << 16);
        int i17 = i16 >>> 7;
        int i18 = i16 & 127;
        int i19 = r1.ᲇᛲᛲᛳ;
        int i20 = i17 & i19;
        int i21 = 0;
        loop0: while (true) {
            long[] jArr4 = r1.ᛶᛴᛵᲁ;
            int i22 = i20 >> 3;
            int i23 = i3;
            int i24 = (i20 & 7) << 3;
            long j8 = (jArr4[i22] >>> i24) | ((jArr4[i22 + 1] << (64 - i24)) & ((-i24) >> 63));
            long j9 = i18;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            for (long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros2 = (i20 + (Long.numberOfTrailingZeros(j11) >> 3)) & i19;
                if (r1.ᲈᛵᲇᛶ[iNumberOfTrailingZeros2] == j2) {
                    z = true;
                    break loop0;
                }
            }
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                int i25 = r1.ᲈᛵᲇᛶ(i17);
                if (r1.ᲇᛸᛵᛶ != 0 || ((r1.ᛶᛴᛵᲁ[i25 >> 3] >> ((i25 & 7) << 3)) & 255) == 254) {
                    z = true;
                    j = 128;
                } else {
                    int i26 = r1.ᲇᛲᛲᛳ;
                    if (i26 > i4) {
                        j = 128;
                        if (Long.compareUnsigned(((long) r1.ᛸᛲᛵᲁ) << 5, ((long) i26) * 25) <= 0) {
                            long[] jArr5 = r1.ᛶᛴᛵᲁ;
                            int i27 = r1.ᲇᛲᛲᛳ;
                            long[] jArr6 = r1.ᲈᛵᲇᛶ;
                            int i28 = (i27 + 7) >> 3;
                            int i29 = 0;
                            while (i29 < i28) {
                                long j12 = j3;
                                long j13 = jArr5[i29] & (-9187201950435737472L);
                                jArr5[i29] = ((~j13) + (j13 >>> 7)) & (-72340172838076674L);
                                i29++;
                                i4 = i4;
                                j3 = j12;
                                i17 = i17;
                            }
                            int i30 = i4;
                            i = i17;
                            long j14 = j3;
                            int length = jArr5.length;
                            int i31 = length - 1;
                            int i32 = length - 2;
                            jArr5[i32] = (jArr5[i32] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[i31] = jArr5[0];
                            int i33 = 0;
                            while (i33 != i27) {
                                int i34 = i33 >> 3;
                                int i35 = (i33 & 7) << 3;
                                long j15 = (jArr5[i34] >> i35) & 255;
                                if (j15 == 128 || j15 != 254) {
                                    i33++;
                                } else {
                                    int iHashCode3 = Long.hashCode(jArr6[i33]) * i23;
                                    int i36 = iHashCode3 ^ (iHashCode3 << 16);
                                    int i37 = i36 >>> 7;
                                    int i38 = r1.ᲈᛵᲇᛶ(i37);
                                    int i39 = i37 & i27;
                                    int i40 = i30;
                                    if (((i38 - i39) & i27) / 8 == ((i33 - i39) & i27) / 8) {
                                        jArr5[i34] = (jArr5[i34] & (~(255 << i35))) | (((long) (i36 & 127)) << i35);
                                        jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    } else {
                                        int i41 = i38 >> 3;
                                        long j16 = jArr5[i41];
                                        int i42 = (i38 & 7) << 3;
                                        if (((j16 >> i42) & 255) == 128) {
                                            int i43 = i33;
                                            jArr5[i41] = (j16 & (~(255 << i42))) | (((long) (i36 & 127)) << i42);
                                            jArr5[i34] = (jArr5[i34] & (~(255 << i35))) | (128 << i35);
                                            jArr6[i38] = jArr6[i43];
                                            jArr6[i43] = j14;
                                            i33 = i43;
                                        } else {
                                            int i44 = i33;
                                            jArr5[i41] = (j16 & (~(255 << i42))) | (((long) (i36 & 127)) << i42);
                                            long j17 = jArr6[i38];
                                            jArr6[i38] = jArr6[i44];
                                            jArr6[i44] = j17;
                                            i33 = i44 - 1;
                                        }
                                        jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    }
                                    i33++;
                                    i27 = i27;
                                    i30 = i40;
                                    z2 = z2;
                                }
                            }
                            z = z2;
                            r1.ᲇᛸᛵᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(r1.ᲇᛲᛲᛳ) - r1.ᛸᛲᛵᲁ;
                        }
                        i25 = r1.ᲈᛵᲇᛶ(i);
                    } else {
                        j = 128;
                    }
                    i = i17;
                    z = true;
                    int i45 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(r1.ᲇᛲᛲᛳ);
                    long[] jArr7 = r1.ᛶᛴᛵᲁ;
                    long[] jArr8 = r1.ᲈᛵᲇᛶ;
                    int i46 = r1.ᲇᛲᛲᛳ;
                    r1.ᲇᛲᛲᛳ(i45);
                    long[] jArr9 = r1.ᛶᛴᛵᲁ;
                    long[] jArr10 = r1.ᲈᛵᲇᛶ;
                    int i47 = r1.ᲇᛲᛲᛳ;
                    int i48 = 0;
                    while (i48 < i46) {
                        if (((jArr7[i48 >> 3] >> ((i48 & 7) << 3)) & 255) < j) {
                            long j18 = jArr8[i48];
                            int iHashCode4 = Long.hashCode(j18) * i23;
                            int i49 = iHashCode4 ^ (iHashCode4 << 16);
                            int i50 = r1.ᲈᛵᲇᛶ(i49 >>> 7);
                            jArr = jArr9;
                            long j19 = i49 & 127;
                            int i51 = i50 >> 3;
                            int i52 = (i50 & 7) << 3;
                            long j20 = (jArr[i51] & (~(255 << i52))) | (j19 << i52);
                            jArr[i51] = j20;
                            jArr[(((i50 - 7) & i47) + (i47 & 7)) >> 3] = j20;
                            jArr10[i50] = j18;
                        } else {
                            jArr = jArr9;
                        }
                        i48++;
                        jArr7 = jArr7;
                        jArr9 = jArr;
                    }
                    i25 = r1.ᲈᛵᲇᛶ(i);
                }
                iNumberOfTrailingZeros2 = i25;
                r1.ᛸᛲᛵᲁ++;
                int i53 = r1.ᲇᛸᛵᛶ;
                long[] jArr11 = r1.ᛶᛴᛵᲁ;
                int i54 = iNumberOfTrailingZeros2 >> 3;
                long j21 = jArr11[i54];
                int i55 = (iNumberOfTrailingZeros2 & 7) << 3;
                r1.ᲇᛸᛵᛶ = i53 - (((j21 >> i55) & 255) == j ? z : 0);
                int i56 = r1.ᲇᛲᛲᛳ;
                long j22 = (j21 & (~(255 << i55))) | (j9 << i55);
                jArr11[i54] = j22;
                jArr11[(((iNumberOfTrailingZeros2 - 7) & i56) + (i56 & 7)) >> 3] = j22;
                break;
            }
            i21 += 8;
            i20 = (i20 + i21) & i19;
            i3 = i23;
            i4 = i4;
        }
        r1.ᲈᛵᲇᛶ[iNumberOfTrailingZeros2] = j2;
        return z;
    }

    public final void ᲁᲈᲁᛶ(ᛴᛵᛳᛷ r5) {
        ᛴᛵᛳᛷ r0 = (ᛴᛵᛳᛷ) this.ᲁᛱᲇᛳ;
        this.ᲁᛱᲇᛳ = r5;
        ᛸᛱᛴᛸ r4 = (ᛸᛱᛴᛸ) this.ᛶᛲᲁᲀ;
        Object[] objArr = r4.ᛶᛴᛵᲁ;
        int i = r4.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲈᛱᛱᛲ) objArr[i2]).ᛶᛴᛵᲁ(r0, r5);
        }
    }

    public final void ᲇᛲᛲᛳ() {
        ᲈᛲᛵᛷ r1 = (ᲈᛲᛵᛷ) this.ᛲᛲᛸᲈ;
        if (r1.isFocused() || r1.hasFocus()) {
            r1.clearFocus();
        } else if (r1.hasFocus()) {
            View viewFindFocus = r1.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            r1.clearFocus();
        }
    }

    public final Boolean ᲇᛸᛵᛶ(int i, ᲀᛸᛱᲇ r21, ᲀᛸᲁᛱ r22) {
        ᛴᛵᛳᛷ r15;
        ᛶᛸᲁᛳ r1;
        boolean z;
        ᲈᛲᛵᛷ r4 = (ᲈᛲᛵᛷ) this.ᲁᲈᲁᛶ;
        ᛴᛵᛳᛷ r5 = (ᛴᛵᛳᛷ) this.ᛸᛳᛱᛷ;
        ᛴᛵᛳᛷ r6 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r5);
        int i2 = 4;
        byte b = 3;
        boolean zBooleanValue = false;
        if (r6 != null) {
            ᲀᲈᲈᲁ layoutDirection = r4.getLayoutDirection();
            ᲁᛵᛲᲀ r14 = r6.ᛲᛶᲀᲀ();
            ᛳᛳᲁᛵ r7 = r14.ᲁᲈᲁᛶ;
            ᛳᛳᲁᛵ r13 = r14.ᛸᛳᛱᛷ;
            if (i == 1) {
                r7 = r14.ᲈᛵᲇᛶ;
            } else if (i == 2) {
                r7 = r14.ᲇᛲᛲᛳ;
            } else if (i == 5) {
                r7 = r14.ᛸᛲᛵᲁ;
            } else if (i == 6) {
                r7 = r14.ᲇᛸᛵᛶ;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    r7 = r13;
                }
                if (r7 == ᛳᛳᲁᛵ.ᲈᛵᲇᛶ) {
                    r7 = null;
                }
                if (r7 == null) {
                    r7 = r14.ᛴᛱᛲᛵ;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    r7 = r13;
                } else if (iOrdinal2 != 1) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return null;
                }
                if (r7 == ᛳᛳᲁᛵ.ᲈᛵᲇᛶ) {
                    r7 = null;
                }
                if (r7 == null) {
                    r7 = r14.ᛲᛲᛸᲈ;
                }
            } else {
                if (i != 7 && i != 8) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("invalid FocusDirection");
                    return null;
                }
                ᲇᛴᲀᲈ r10 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r6).getFocusOwner();
                ᛴᛵᛳᛷ r16 = r10.ᛴᛱᛲᛵ();
                if (i == 7) {
                    r14.ᲀᛵᛵᲁ.getClass();
                } else {
                    r14.ᛷᲈᛸᲀ.getClass();
                }
                r7 = r16 != r10.ᛴᛱᛲᛵ() ? ᛳᛳᲁᛵ.ᛸᛲᛵᲁ : ᛳᛳᲁᛵ.ᲈᛵᲇᛶ;
            }
            ᛳᛳᲁᛵ r11 = ᛳᛳᲁᛵ.ᲇᛲᛲᛳ;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, r11)) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, ᛳᛳᲁᛵ.ᛸᛲᛵᲁ)) {
                    ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r5);
                    if (r0 != null) {
                        return (Boolean) r22.ᲁᲈᲁᛶ(r0);
                    }
                } else {
                    ᛳᛳᲁᛵ r17 = ᛳᛳᲁᛵ.ᲈᛵᲇᛶ;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, r17)) {
                        if (r7 == r17) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (r7 == r11) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        ᛵᲈᛴᛳ r2 = r7.ᛶᛴᛵᲁ;
                        int i3 = r2.ᲁᲈᲁᛶ;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = r2.ᛴᛱᛲᛵ;
                            boolean z2 = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                ᲀᛶᛸᛶ r8 = (ᲀᛶᛸᛶ) objArr[i4];
                                if (!r8.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
                                }
                                ᛵᲈᛴᛳ r9 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                ᲁᛱᛵᲁ r12 = r8.ᛴᛱᛲᛵ;
                                ᲁᛱᛵᲁ r18 = r12.ᛷᲈᛸᲀ;
                                if (r18 == null) {
                                    ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r9, r12);
                                } else {
                                    r9.ᲈᛵᲇᛶ(r18);
                                }
                                while (true) {
                                    int i5 = r9.ᲁᲈᲁᛶ;
                                    if (i5 == 0) {
                                        break;
                                    }
                                    ᲁᛱᛵᲁ r19 = (ᲁᛱᛵᲁ) r9.ᛷᲈᛸᲀ(i5 - 1);
                                    if ((r19.ᛸᛳᛱᛷ & 1024) == 0) {
                                        ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r9, r19);
                                    } else {
                                        while (r19 != null) {
                                            if ((r19.ᲁᲈᲁᛶ & 1024) != 0) {
                                                ᛵᲈᛴᛳ r20 = null;
                                                while (r19 != null) {
                                                    if (r19 instanceof ᛴᛵᛳᛷ) {
                                                        if (((Boolean) r22.ᲁᲈᲁᛶ((ᛴᛵᛳᛷ) r19)).booleanValue()) {
                                                            z2 = true;
                                                            break;
                                                        }
                                                    } else if ((r19.ᲁᲈᲁᛶ & 1024) != 0 && (r19 instanceof ᛵᛶᛴ)) {
                                                        int i6 = 0;
                                                        for (ᲁᛱᛵᲁ r23 = ((ᛵᛶᛴ) r19).ᛵᲇᛴᲇ; r23 != null; r23 = r23.ᛷᲈᛸᲀ) {
                                                            if ((r23.ᲁᲈᲁᛶ & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    r19 = r23;
                                                                } else {
                                                                    if (r20 == null) {
                                                                        r20 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                                    }
                                                                    if (r19 != null) {
                                                                        r20.ᲈᛵᲇᛶ(r19);
                                                                        r19 = null;
                                                                    }
                                                                    r20.ᲈᛵᲇᛶ(r23);
                                                                }
                                                            }
                                                        }
                                                        if (i6 != 1) {
                                                        }
                                                    }
                                                    r19 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r20);
                                                }
                                                break;
                                            }
                                            r19 = r19.ᛷᲈᛸᲀ;
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z2;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        r6 = null;
        ᲀᲈᲈᲁ layoutDirection2 = r4.getLayoutDirection();
        ᲇᛷᛳᲀ r24 = new ᲇᛷᛳᲀ(r6, this, r22, b);
        if (i == 1) {
            z = ᲀᛷᛷᛱ.ᲈᛶᛱᛳ(r5, r24);
        } else {
            if (i != 2) {
                if (i == 3 || i == 4 || i == 5 || i == 6) {
                    return ᲈᛳᛷᛷ.ᛵᛸᛵᛴ(i, r24, r5, r21);
                }
                if (i == 7) {
                    int iOrdinal3 = layoutDirection2.ordinal();
                    if (iOrdinal3 != 0) {
                        if (iOrdinal3 != 1) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        i2 = 3;
                    }
                    ᛴᛵᛳᛷ r3 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r5);
                    if (r3 != null) {
                        return ᲈᛳᛷᛷ.ᛵᛸᛵᛴ(i2, r24, r3, r21);
                    }
                    return null;
                }
                if (i != 8) {
                    ᛶᲀᲁᛲ.ᛳᲈᲁᛲ(ᛸᛱᛲᲀ.ᛶᛴᛵᲁ(i), "Focus search invoked with invalid FocusDirection ");
                    return null;
                }
                ᛴᛵᛳᛷ r25 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r5);
                if (r25 == null) {
                    r15 = null;
                    break;
                }
                if (!r25.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                }
                ᲁᛱᛵᲁ r26 = r25.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                ᲀᛷᲈᲁ r27 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r25);
                loop5: while (true) {
                    if (r27 == null) {
                        r15 = null;
                        break;
                    }
                    if ((((ᲁᛱᛵᲁ) r27.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                        while (r26 != null) {
                            if ((r26.ᲁᲈᲁᛶ & 1024) != 0) {
                                ᲁᛱᛵᲁ r28 = r26;
                                ᛵᲈᛴᛳ r29 = null;
                                while (r28 != null) {
                                    if (r28 instanceof ᛴᛵᛳᛷ) {
                                        ᛴᛵᛳᛷ r30 = (ᛴᛵᛳᛷ) r28;
                                        if (r30.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                                            r15 = r30;
                                            break loop5;
                                        }
                                    } else if ((r28.ᲁᲈᲁᛶ & 1024) != 0 && (r28 instanceof ᛵᛶᛴ)) {
                                        int i7 = 0;
                                        for (ᲁᛱᛵᲁ r31 = ((ᛵᛶᛴ) r28).ᛵᲇᛴᲇ; r31 != null; r31 = r31.ᛷᲈᛸᲀ) {
                                            if ((r31.ᲁᲈᲁᛶ & 1024) != 0) {
                                                i7++;
                                                if (i7 == 1) {
                                                    r28 = r31;
                                                } else {
                                                    if (r29 == null) {
                                                        r29 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                    }
                                                    if (r28 != null) {
                                                        r29.ᲈᛵᲇᛶ(r28);
                                                        r28 = null;
                                                    }
                                                    r29.ᲈᛵᲇᛶ(r31);
                                                }
                                            }
                                        }
                                        if (i7 != 1) {
                                        }
                                    }
                                    r28 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r29);
                                }
                            }
                            r26 = r26.ᲀᛵᛵᲁ;
                        }
                    }
                    r27 = r27.ᛸᛳᛶᲁ();
                    r26 = (r27 == null || (r1 = r27.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r1.ᲀᛵᛵᲁ;
                }
                if (r15 != null && r15 != r5) {
                    zBooleanValue = ((Boolean) r24.ᲁᲈᲁᛶ(r15)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
            if (i != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 1-D focus search");
                return null;
            }
            z = ᲀᛷᛷᛱ.ᲀᛵᛵᲁ(r5, r24);
        }
        return Boolean.valueOf(z);
    }

    public final boolean ᲈᛵᲇᛶ(int i, boolean z, boolean z2) {
        int i2;
        boolean z3 = true;
        if (z || (i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(ᛸᲁᛴᛵ.ᲁᛵᛵᛶ((ᛴᛵᛳᛷ) this.ᛸᛳᛱᛷ))) == 0) {
            ᛶᛴᛵᲁ(z);
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            ᲇᛲᛲᛳ();
        }
        return z3;
    }

    public ᲇᛴᲀᲈ(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ImageView imageView, TextView textView2, LinearLayout linearLayout3, TextView textView3, TextView textView4) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = textView;
        this.ᲁᲈᛳᛸ = linearLayout2;
        this.ᛶᛲᲁᲀ = imageView;
        this.ᛸᛳᛱᛷ = textView2;
        this.ᲁᛱᲇᛳ = linearLayout3;
        this.ᲀᛵᛵᲁ = textView3;
        this.ᛷᲈᛸᲀ = textView4;
    }

    public ᲇᛴᲀᲈ(LinearLayout linearLayout, Switch r3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᛱᲇᛳ = r3;
        this.ᲁᲈᲁᛶ = textView;
        this.ᛸᛳᛱᛷ = textView2;
        this.ᲀᛵᛵᲁ = textView3;
        this.ᛷᲈᛸᲀ = textView4;
        this.ᲁᲈᛳᛸ = textView5;
        this.ᛶᛲᲁᲀ = textView6;
    }

    public ᲇᛴᲀᲈ(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, ProgressBar progressBar, ProgressParticleView progressParticleView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = textView;
        this.ᛸᛳᛱᛷ = textView2;
        this.ᲁᛱᲇᛳ = progressBar;
        this.ᲀᛵᛵᲁ = textView3;
        this.ᛷᲈᛸᲀ = textView5;
        this.ᲁᲈᛳᛸ = textView7;
        this.ᛶᛲᲁᲀ = textView8;
    }
}
