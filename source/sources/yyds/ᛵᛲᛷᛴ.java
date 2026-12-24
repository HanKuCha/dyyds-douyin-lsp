package yyds;

import android.text.Editable;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛲᛷᛴ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ ᲁᛸᛲᛶ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᛱᲇᛳ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛲᛷᛴ(long j, File file, ᲁᛸᛲᛶ r5, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 3;
        this.ᛶᛲᲁᲀ = r5;
        this.ᛲᛴᲁᛷ = file;
        this.ᲁᛱᲇᛳ = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i;
        int i2;
        String string;
        Editable text;
        String string2;
        byte b = this.ᲀᛵᛵᲁ;
        ᲁᛸᛲᛶ r5 = this.ᛶᛲᲁᲀ;
        long j = this.ᲁᛱᲇᛳ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj8 = this.ᛲᛴᲁᛷ;
        byte b2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                File file = (File) obj8;
                ᛷᲈᛱᲈ r1 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r3 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᛲᲇᛸᛵ r4 = new ᛲᲇᛸᛵ(r5, file, objArr == true ? 1 : 0, (byte) 0);
                    this.ᲁᲈᛳᛸ = r1;
                    this.ᛷᲈᛸᲀ = true;
                    obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r3, r4, this);
                    if (obj2 == r8) {
                        return r8;
                    }
                } else {
                    if (!z) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400682338750464L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj2 = obj;
                }
                long jLongValue = ((Number) obj2).longValue();
                if (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r1) && !r5.ᲇᛱᲈᛵ && j == r5.ᛶᛲᲈᲈ) {
                    if (jLongValue <= 0) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400617914241024L));
                    } else if (!r5.ᛴᛱᛲᛵ(jLongValue)) {
                        r5.ᛶᛲᲁᲀ(file, jLongValue);
                    } else if (r5.ᲇᲀᛴᛸ == null) {
                        r5.ᲈᛵᲇᛶ(file);
                    } else {
                        r5.ᛵᛷᛶ(file, jLongValue);
                    }
                }
                return r9;
            case 1:
                File file2 = (File) obj8;
                ᛷᲈᛱᲈ r6 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛶᲈᲇ r7 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r10 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᛲᲇᛸᛵ r11 = new ᛲᲇᛸᛵ(r5, file2, objArr2 == true ? 1 : 0, b2);
                    this.ᲁᲈᛳᛸ = r6;
                    this.ᛷᲈᛸᲀ = true;
                    obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r10, r11, this);
                    if (obj3 == r8) {
                        return r8;
                    }
                } else {
                    if (!z2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318137362288640L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj3 = obj;
                }
                long jLongValue2 = ((Number) obj3).longValue();
                if (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r6) && !r5.ᲇᛱᲈᛵ && j == r5.ᛶᛲᲈᲈ) {
                    if (!r5.ᛴᛱᛲᛵ(jLongValue2)) {
                        ᲈᛱᲇᛲ r0 = r5.ᛶᲈᛸ;
                        if (r0 != null) {
                            r0.ᲀᛵᛵᲁ(-1);
                        }
                        r5.ᛸᛳᛶᲁ();
                        r5.ᛶᛲᲁᲀ(file2, jLongValue2);
                    } else if (r5.ᲇᲀᛴᛸ == null) {
                        r5.ᲈᛵᲇᛶ(file2);
                    } else {
                        r5.ᛵᛷᛶ(file2, jLongValue2);
                    }
                }
                return r9;
            case 2:
                File file3 = (File) obj8;
                ᛷᲈᛱᲈ r12 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (!z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r14 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᛲᲇᛸᛵ r15 = new ᛲᲇᛸᛵ(r5, file3, objArr3 == true ? 1 : 0, (byte) 2);
                    this.ᲁᲈᛳᛸ = r12;
                    this.ᛷᲈᛸᲀ = true;
                    obj4 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r14, r15, this);
                    if (obj4 == r8) {
                        return r8;
                    }
                } else {
                    if (!z3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359854379634688L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj4 = obj;
                }
                long jLongValue3 = ((Number) obj4).longValue();
                if (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r12) && !r5.ᲇᛱᲈᛵ && j == r5.ᛶᛲᲈᲈ) {
                    if (r5.ᛴᛱᛲᛵ(jLongValue3)) {
                        ᲈᛱᲇᛲ r16 = r5.ᛶᲈᛸ;
                        int i3 = r16 != null ? r16.ᲁᲈᲁᛶ(file3) : -1;
                        if (i3 >= 0) {
                            ᲈᛱᲇᛲ r17 = r5.ᛶᲈᛸ;
                            if (r17 != null) {
                                r17.ᲀᛵᛵᲁ(i3);
                            }
                            r5.ᛸᛳᛶᲁ();
                        }
                    } else {
                        r5.ᛶᛲᲁᲀ(file3, jLongValue3);
                    }
                }
                return r9;
            case 3:
                ᛷᲈᛱᲈ r18 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z4 = this.ᛷᲈᛸᲀ;
                try {
                    if (!z4) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        File file4 = (File) obj8;
                        ᲁᛸᛲᛶ r19 = this.ᛶᛲᲁᲀ;
                        long j2 = this.ᲁᛱᲇᛳ;
                        ᛳᛶᲈᲇ r20 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛷᲀᛸᛱ r21 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                        ᲇᛸᛲᛳ r110 = new ᲇᛸᛲᛳ(j2, file4, r19, null);
                        this.ᲁᲈᛳᛸ = r18;
                        this.ᛷᲈᛸᲀ = true;
                        obj6 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r21, r110, this);
                        if (obj6 == r8) {
                            return r8;
                        }
                    } else {
                        if (!z4) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122922508750848L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj6 = obj;
                    }
                    obj5 = (ᛳᛴᛵᛴ) obj6;
                    break;
                } catch (Throwable th) {
                    obj5 = new ᛴᲇᛴᛶ(th);
                }
                if (!ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r18) || r5.ᲇᛱᲈᛵ) {
                    ᛳᛴᛵᛴ r111 = (ᛳᛴᛵᛴ) (obj5 instanceof ᛴᲇᛴᛶ ? null : obj5);
                    if (r111 != null) {
                        r111.ᛶᛴᛵᲁ.delete();
                    }
                } else {
                    if (!(obj5 instanceof ᛴᲇᛴᛶ)) {
                        r5.ᲈᛵᲇᛶ(((ᛳᛴᛵᛴ) obj5).ᛶᛴᛵᲁ);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj5);
                    if (th2 != null) {
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122810839601152L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122862379208704L));
                        r5.ᲀᛵᛵᲁ(false);
                    }
                }
                return r9;
            default:
                String str2 = (String) obj8;
                ᲁᛸᛲᛶ r112 = this.ᛶᛲᲁᲀ;
                TextView textView = r112.ᛴᛱᛲᛵ;
                LinearLayout linearLayout = r112.ᛸᛲᛵᲁ;
                ᛶᲇᛸᛵ r113 = r112.ᲇᛲᛲᛳ;
                ᛷᲈᛱᲈ r114 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
                boolean z5 = this.ᛷᲈᛸᲀ;
                if (!z5) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛳᛶᲈᲇ r22 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r23 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    ᲈᛲᛴᛷ r24 = new ᲈᛲᛴᛷ(str2, r112, (ᛲᛲᛷ) null);
                    this.ᲁᲈᛳᛸ = r114;
                    this.ᛷᲈᛸᲀ = true;
                    obj7 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r23, r24, this);
                    if (obj7 == r8) {
                        return r8;
                    }
                } else {
                    if (!z5) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312236077223936L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj7 = obj;
                }
                List<ᛵᛶᛷᲁ> list = (List) obj7;
                if (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r114) && !r112.ᲇᛱᲈᛵ && j == r112.ᛵᛱᛲᛴ) {
                    r112.ᲁᛳᛵᲀ = list;
                    LinearLayout linearLayout2 = r112.ᲀᛵᛵᲁ;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    File file5 = new File(str2);
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!((ᛵᛶᛷᲁ) it.next()).ᲈᛵᲇᛶ && (i = i + 1) < 0) {
                                ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (list == null || !list.isEmpty()) {
                        i2 = 0;
                        for (ᛵᛶᛷᲁ r25 : list) {
                            if (r25.ᲈᛵᲇᛶ) {
                                String absolutePath = r25.ᛶᛴᛵᲁ.getAbsolutePath();
                                File parentFile = file5.getParentFile();
                                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(absolutePath, parentFile != null ? parentFile.getAbsolutePath() : null) && (i2 = i2 + 1) < 0) {
                                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                                    throw null;
                                }
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    if (list.isEmpty()) {
                        r113.setVisibility(8);
                        linearLayout.setVisibility(0);
                        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312132998008832L));
                        ᲈᛱᲇᛲ r26 = r112.ᛶᲈᛸ;
                        if (r26 != null) {
                            ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(r26.ᲁᲈᛳᛸ, null);
                        }
                        r112.ᛶᲈᛸ = null;
                    } else {
                        r113.setVisibility(0);
                        linearLayout.setVisibility(8);
                        StringBuilder sb = new StringBuilder();
                        if (i2 > 0) {
                            sb.append(i2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312154472845312L));
                        }
                        if (i > 0) {
                            if (i2 > 0) {
                                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312175947681792L));
                            }
                            sb.append(i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312193127550976L));
                        }
                        if (i2 == 0 && i == 0) {
                            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312210307420160L));
                        }
                        textView.setText(sb.toString());
                        ᲈᛱᲇᛲ r27 = r112.ᛶᲈᛸ;
                        if (r27 != null) {
                            ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(r27.ᲁᲈᛳᛸ, null);
                        }
                        ᲈᛱᲇᛲ r28 = new ᲈᛱᲇᛲ(new ArrayList(list), (String) obj8, r112.ᛳᲁᲇ, r112.ᲇᲀᛴᛸ, new ᛶᛲᲈᲈ(1, r112, ᲁᛸᛲᛶ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74488162553856L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-74578356867072L), 0, (byte) 10), new ᛳᛳᲁᛸ(r112, b2), new ᛳᛳᲁᛸ(r112, (byte) 2));
                        r112.ᛶᲈᛸ = r28;
                        r113.setAdapter(r28);
                        r113.getContext();
                        r113.setLayoutManager(new LinearLayoutManager(1));
                    }
                    EditText editText = r112.ᛷᲈᛸᲀ;
                    if (editText == null || (text = editText.getText()) == null || (string2 = text.toString()) == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string2).toString()) == null) {
                        string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312231782256640L);
                    }
                    r112.ᲇᛲᛲᛳ(string);
                    r112.ᛸᛳᛶᲁ();
                }
                return r9;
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((ᛵᛲᛷᛴ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛲᛴᲁᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛲᛷᛴ r3 = new ᛵᛲᛷᛴ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (File) obj2, r12, (byte) 0);
                r3.ᲁᲈᛳᛸ = obj;
                return r3;
            case 1:
                ᛵᛲᛷᛴ r4 = new ᛵᛲᛷᛴ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (File) obj2, r12, (byte) 1);
                r4.ᲁᲈᛳᛸ = obj;
                return r4;
            case 2:
                ᛵᛲᛷᛴ r5 = new ᛵᛲᛷᛴ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (File) obj2, r12, (byte) 2);
                r5.ᲁᲈᛳᛸ = obj;
                return r5;
            case 3:
                ᛵᛲᛷᛴ r6 = new ᛵᛲᛷᛴ(this.ᲁᛱᲇᛳ, (File) obj2, this.ᛶᛲᲁᲀ, r12);
                r6.ᲁᲈᛳᛸ = obj;
                return r6;
            default:
                ᛵᛲᛷᛴ r2 = new ᛵᛲᛷᛴ(this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, (String) obj2, r12, (byte) 4);
                r2.ᲁᲈᛳᛸ = obj;
                return r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛲᛷᛴ(ᲁᛸᛲᛶ r1, long j, Object obj, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = r1;
        this.ᲁᛱᲇᛳ = j;
        this.ᛲᛴᲁᛷ = obj;
    }
}
