package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.Display;
import android.view.RoundedCorner;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᲁᛲᲇᛳ {
    public static final ᛴᲈᲇᛴ ᛲᛲᛸᲈ;
    public static final double[] ᛴᛱᛲᛵ;
    public static final double[][] ᛸᛲᛵᲁ;
    public static final double[][] ᲇᛲᛲᛳ;
    public static final double[] ᲇᛸᛵᛶ;
    public static final ᲁᛷᛷᛴ ᛶᛴᛵᲁ = new ᲁᛷᛷᛴ(-1045937422, false, new ᛴᛶᲈᛱ((byte) 2));
    public static final ᲁᛷᛷᛴ ᲈᛵᲇᛶ = new ᲁᛷᛷᛴ(-766057365, false, new ᛷᛵᛱᛸ(0));

    static {
        new ᲁᛷᛷᛴ(-472176972, false, new ᛷᛵᛱᛸ((byte) 1));
        new ᲁᛷᛷᛴ(-2063050741, false, new ᛷᛵᛱᛸ((byte) 2));
        ᲇᛲᛲᛳ = new double[][]{new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
        ᛸᛲᛵᲁ = new double[][]{new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
        ᲇᛸᛵᛶ = new double[]{0.2126d, 0.7152d, 0.0722d};
        ᛴᛱᛲᛵ = new double[]{0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
        ᛲᛲᛸᲈ = new ᛴᲈᲇᛴ();
    }

    public static final ᛸᲈᛸᛷ ᛱᛸᛷᛸ(ᛸᲈᛸᛷ r5) {
        ᛳᛱᛶ r0 = r5.ᲈᛵᲇᛶ();
        ᛵᲀᛵᲈ r6 = r5.ᲁᲈᛳᛸ;
        r0.ᛲᛲᛸᲈ = new ᛲᲈᛶᛶ(r6.ᛸᛲᛵᲁ(), r6.ᲇᛲᛲᛳ());
        return r0.ᛶᛴᛵᲁ();
    }

    public static final long ᛲᛲᛸᲈ(long j, boolean z, int i, float f) {
        int i2 = ((z || i == 2 || i == 4 || i == 5) && ᛴᲁᛸᛵ.ᲇᛲᛲᛳ(j)) ? ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j) : Integer.MAX_VALUE;
        if (ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != i2) {
            i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(ᲁᛱᛶᛷ.ᲇᛸᛵᛶ(f), ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), i2);
        }
        return ᛱᛶᲀᲁ.ᛲᛴᲁᛷ(0, i2, 0, ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j));
    }

    public static ImageHeaderParser$ImageType ᛲᛴᲁᛷ(ArrayList arrayList, InputStream inputStream, ᛶᛸᲀᲀ r5) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new ᛸᛵᲀᛷ(inputStream, r5);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageType = ((ᲇᛷᲁᛴ) arrayList.get(i)).ᛴᛱᛲᛵ(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageType != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageType;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static int ᛲᲀᛳᛶ(RandomAccessFile randomAccessFile) {
        return (randomAccessFile.readByte() & 255) | ((randomAccessFile.readByte() & 255) << 8) | ((randomAccessFile.readByte() & 255) << 16);
    }

    public static int ᛳᲈᲁᛲ(RandomAccessFile randomAccessFile) {
        return (randomAccessFile.readByte() & 255) | ((randomAccessFile.readByte() & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] ᛴᛱᛲᛵ(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static double ᛵᛷᛶ(double[] dArr) {
        double[] dArr2 = ᛸᛴᛷᛷ.ᛲᛴᲁᛷ(dArr, ᲇᛲᛲᛳ);
        double d = ᲇᛸᛵᛶ(dArr2[0]);
        double d2 = ᲇᛸᛵᛶ(dArr2[1]);
        double d3 = ᲇᛸᛵᛶ(dArr2[2]);
        return Math.atan2(((d + d2) - (d3 * 2.0d)) / 9.0d, ((((-12.0d) * d2) + (d * 11.0d)) + d3) / 11.0d);
    }

    public static byte[] ᛵᛸᛵᛴ(byte[] bArr, ᛸᲇᛲᲇ r8) {
        if (bArr.length < 8) {
            return null;
        }
        String str = new String(bArr, 0, 4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
        if (!str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412181496696832L))) {
            if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412202971533312L))) {
                return ᲁᛱᲀᲈ(bArr);
            }
            return str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412224446369792L)) ? ᲁᛱᲀᲈ(bArr) : ᲁᛱᲀᲈ(bArr);
        }
        byte[] bArr2 = new byte[10];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        ByteBuffer byteBufferOrder = byteBufferWrap.order(byteOrder);
        byteBufferOrder.put((byte) 16);
        byteBufferOrder.put((byte) 0);
        byteBufferOrder.put((byte) 0);
        byteBufferOrder.put((byte) 0);
        ᲈᛴᛱᲇ(byteBufferOrder, r8.ᲇᛲᛲᛳ - 1);
        ᲈᛴᛱᲇ(byteBufferOrder, r8.ᛸᛲᛵᲁ - 1);
        if (bArr.length % 2 != 0) {
            bArr = ᲁᲇᲁᲈ.ᛸᲁᲈᲀ(bArr, new byte[]{0});
        }
        int length = bArr.length;
        int i = 22 + length;
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(length + 30).order(byteOrder);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412456374603776L);
        Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        byte[] bytes = str2.getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412477849440256L);
        byteBufferOrder2.put(bytes);
        byteBufferOrder2.putInt(i);
        byte[] bytes2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412537978982400L).getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412559453818880L);
        byteBufferOrder2.put(bytes2);
        byte[] bytes3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412619583361024L).getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412641058197504L);
        byteBufferOrder2.put(bytes3);
        byteBufferOrder2.putInt(10);
        byteBufferOrder2.put(bArr2);
        byteBufferOrder2.put(bArr);
        byte[] bArrArray = byteBufferOrder2.array();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412701187739648L);
        return bArrArray;
    }

    public static boolean ᛵᲇᛴᲇ(String[] strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(ᲁᛱᲇᛳ(str))) {
                return true;
            }
        }
        return false;
    }

    public static final Object ᛶᛱᛳᛸ(ᲁᲁᛶ r1, ᛵᛵᛶᲀ r2) {
        Object obj = r1.get(r2);
        if (obj == null) {
            obj = r2.ᲈᛵᲇᛶ();
        }
        return ((ᲁᛳᲇᛶ) obj).ᛶᛴᛵᲁ(r1);
    }

    public static String ᛶᛲᲁᲀ(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader2.readLine();
                if (line != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused) {
                    }
                    return line;
                }
                try {
                    bufferedReader2.close();
                } catch (IOException unused2) {
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static void ᛶᛴᛵᲁ(yyds.ᛱᛳᲁᲇ r40, yyds.ᛷᛱᛸᲁ r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instruction units count: 1702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲁᛲᲇᛳ.ᛶᛴᛵᲁ(yyds.ᛱᛳᲁᲇ, yyds.ᛷᛱᛸᲁ, java.util.ArrayList, int):void");
    }

    public static final ᲁᲁᛶ ᛶᲈᛸ(ᛱᛶᛷᛳ[] r6, ᲁᲁᛶ r7, ᲁᲁᛶ r8) {
        ᲇᲁᛲᛳ r1 = new ᲇᲁᛲᛳ(ᲁᲁᛶ.ᛸᛳᛱᛷ);
        for (ᛱᛶᛷᛳ r3 : r6) {
            ᛵᛵᛶᲀ r4 = (ᛵᛵᛶᲀ) r3.ᛴᛱᛲᛵ;
            if (r3.ᲇᛸᛵᛶ || !r7.containsKey(r4)) {
                r1.put(r4, r4.ᲇᛲᛲᛳ(r3, (ᲁᛳᲇᛶ) r8.get(r4)));
            }
        }
        return r1.ᛶᛴᛵᲁ();
    }

    public static int ᛷᲈᛸᲀ(ArrayList arrayList, InputStream inputStream, ᛶᛸᲀᲀ r6) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new ᛸᛵᲀᛷ(inputStream, r6);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    int i2 = ((ᲇᛷᲁᛴ) arrayList.get(i)).ᲇᛸᛵᛶ(inputStream, r6);
                    inputStream.reset();
                    if (i2 != -1) {
                        return i2;
                    }
                } catch (Throwable th) {
                    inputStream.reset();
                    throw th;
                }
            }
        }
        return -1;
    }

    public static final void ᛸᛲᛵᲁ(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static Intent ᛸᛳᛱᛷ(Activity activity, ᲁᛱᛴᛵ... r6) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        if (r6 != null && r6.length > 0 && ᲇᛸᛴᲈ.ᛸᛳᛱᛷ == -1680767897) {
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            for (ᲁᛱᛴᛵ r0 : r6) {
                arrayList.add(r0.ᲀᛵᛵᲁ());
            }
            bundle.putStringArrayList("permissionList", arrayList);
            intent.putExtras(bundle);
            intent.putExtra("isGetPermission", true);
        }
        return intent;
    }

    public static double ᛸᛳᛶᲁ(double d) {
        int i;
        double dAbs = Math.abs(d);
        double dMax = Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs));
        if (d < 0.0d) {
            i = -1;
        } else {
            i = d == 0.0d ? 0 : 1;
        }
        return Math.pow(dMax, 2.380952380952381d) * ((double) i);
    }

    public static void ᛸᛴᲈᛳ(Context context, String str) {
        if (str.equals("")) {
            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        Log.d("AppLocalesStorageHelper", "Storing App Locales : app-locales: " + str + " persisted successfully.");
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales: ".concat(str), e);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (FileNotFoundException unused3) {
            Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
        }
    }

    public static ArrayList ᲀᛵᛵᲁ(Activity activity) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(ᛸᛳᛱᛷ(activity, null));
        arrayList.add(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        arrayList.add(new Intent("android.settings.APPLICATION_SETTINGS"));
        arrayList.add(new Intent("android.settings.SETTINGS"));
        return arrayList;
    }

    public static double ᲀᲈᛳᲁ(double d) {
        double d2 = d / 100.0d;
        return (d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static byte[] ᲁᛱᲀᲈ(byte[] bArr) {
        if (bArr.length % 2 != 0) {
            bArr = ᲁᲇᲁᲈ.ᛸᲁᲈᲀ(bArr, new byte[]{0});
        }
        int length = bArr.length;
        int i = length + 4;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 12).order(ByteOrder.LITTLE_ENDIAN);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412245921206272L);
        Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        byte[] bytes = str.getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412267396042752L);
        byteBufferOrder.put(bytes);
        byteBufferOrder.putInt(i);
        byte[] bytes2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412327525584896L).getBytes(charset);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412349000421376L);
        byteBufferOrder.put(bytes2);
        byteBufferOrder.put(bArr);
        byte[] bArrArray = byteBufferOrder.array();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1412409129963520L);
        return bArrArray;
    }

    public static String ᲁᛱᲇᛳ(String str) throws Throwable {
        String property;
        if (str != null && !str.isEmpty()) {
            FileInputStream fileInputStream = null;
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                property = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
            } catch (Exception unused) {
                property = null;
            }
            if (property != null && !property.isEmpty()) {
                return property;
            }
            try {
                property = ᛶᛲᲁᲀ(str);
            } catch (IOException unused2) {
            }
            if (property != null && !property.isEmpty()) {
                return property;
            }
            try {
                try {
                    Properties properties = new Properties();
                    FileInputStream fileInputStream2 = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
                    try {
                        properties.load(fileInputStream2);
                        property = properties.getProperty(str, "");
                        fileInputStream2.close();
                        if (property != null && !property.isEmpty()) {
                            return property;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused4) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return "";
    }

    public static long ᲁᛵᛵᛶ(RandomAccessFile randomAccessFile) {
        return ((long) ((randomAccessFile.readByte() & 255) | ((randomAccessFile.readByte() & 255) << 8) | ((randomAccessFile.readByte() & 255) << 16) | ((randomAccessFile.readByte() & 255) << 24))) & 4294967295L;
    }

    public static boolean ᲁᛵᲀᛵ(double d) {
        return 0.0d <= d && d <= 100.0d;
    }

    public static ᲀᛶᲈᛴ ᲁᲈᛳᛸ(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new ᲀᛶᲈᛴ(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static final String ᲁᲈᲁᛶ(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static String ᲇᛲᛲᛳ(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length << 1);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static final String ᲇᛵᲀᛷ(int i) {
        if (i == 0) {
            return "0";
        }
        char[] cArr = ᲀᛵᛴᛶ.ᛸᛲᛵᲁ;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("startIndex: ", i2, ", endIndex: 8, size: 8"));
        }
        if (i2 <= 8) {
            return new String(cArr2, i2, 8 - i2);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("startIndex: ", i2, " > endIndex: 8"));
        return null;
    }

    public static double ᲇᛸᛵᛶ(double d) {
        int i;
        double dPow = Math.pow(Math.abs(d), 0.42d);
        if (d < 0.0d) {
            i = -1;
        } else {
            i = d == 0.0d ? 0 : 1;
        }
        return ((((double) i) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static final LinearLayout ᲇᲀᛴᛸ(Context context, String str, boolean z, ᲀᛸᲁᛱ r9) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(20), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(12), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(20), ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(12));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        Switch r7 = new Switch(context);
        r7.setChecked(z);
        r7.setOnCheckedChangeListener(new ᛲᲀᛴᛷ(r9, (byte) 5));
        linearLayout.addView(textView);
        linearLayout.addView(r7);
        linearLayout.setOnClickListener(new ᛳᛳᲁᲇ(r7, (byte) 6));
        return linearLayout;
    }

    public static ImageHeaderParser$ImageType ᲇᲈᛱᛵ(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageType = ((ᲇᛷᲁᛴ) arrayList.get(i)).ᛶᛴᛵᲁ(byteBuffer);
                AtomicReference atomicReference = ᛲᛱᛱᲀ.ᛶᛴᛵᲁ;
                if (imageHeaderParser$ImageType != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageType;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = ᛲᛱᛱᲀ.ᛶᛴᛵᲁ;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0049 A[EXC_TOP_SPLITTER, PHI: r2
  0x0049: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:20:0x0047, B:17:0x003f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String ᲇᲈᛷᲈ(Context context) {
        String attributeValue = "";
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    int depth = xmlPullParserNewPullParser.getDepth();
                    while (true) {
                        int next = xmlPullParserNewPullParser.next();
                        if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                            if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | XmlPullParserException unused2) {
                    Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                }
                if (attributeValue.isEmpty()) {
                    context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                } else {
                    Log.d("AppLocalesStorageHelper", "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(attributeValue));
                }
                return attributeValue;
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused4) {
            Log.w("AppLocalesStorageHelper", "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return "";
        }
    }

    public static void ᲈᛴᛱᲇ(ByteBuffer byteBuffer, int i) {
        byteBuffer.put((byte) (i & 255));
        byteBuffer.put((byte) ((i >> 8) & 255));
        byteBuffer.put((byte) ((i >> 16) & 255));
    }

    public static boolean ᲈᛵᲇᛶ(double d, double d2, double d3) {
        return ((d2 - d) + 25.132741228718345d) % 6.283185307179586d < ((d3 - d) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static boolean ᲈᛶᛱᛳ(Context context, List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((ᲁᛱᛴᛵ) it.next()).ᲁᲈᛳᛸ(context, true)) {
                return false;
            }
        }
        return true;
    }
}
