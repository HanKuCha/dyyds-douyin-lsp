package yyds;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛳ {
    public static final byte[] ᛱᛸᛷᛸ;
    public static final byte[] ᛲᛴᲁᛷ;
    public static final byte[] ᛲᲀᛳᛶ;
    public static final byte[] ᛳᲈᲁᛲ;
    public static final HashMap ᛵᛱᛲᛴ;
    public static final byte[] ᛵᛷᛶ;
    public static final HashMap[] ᛵᛸᛵᛴ;
    public static final byte[] ᛵᲇᛴᲇ;
    public static final byte[] ᛶᛱᛳᛸ;
    public static final int[] ᛶᛲᲁᲀ;
    public static final Charset ᛶᛲᲈᲈ;
    public static final ᛶᲀᛷᲈ[] ᛶᲈᛸ;
    public static final HashSet ᛷᲀᛴᛱ;
    public static final byte[] ᛸᛳᛶᲁ;
    public static final byte[] ᛸᛴᲈᛳ;
    public static final ᛶᲀᛷᲈ[][] ᲀᲈᛳᲁ;
    public static final HashMap[] ᲁᛱᲀᲈ;
    public static final int[] ᲁᛱᲇᛳ;
    public static final byte[] ᲁᛳᛵᲀ;
    public static final String[] ᲁᛵᛵᛶ;
    public static final byte[] ᲁᛵᲀᛵ;
    public static final boolean ᲁᲈᛳᛸ = Log.isLoggable("ExifInterface", 3);
    public static final byte[] ᲇᛱᲈᛵ;
    public static final ᛶᲀᛷᲈ ᲇᛵᲀᛷ;
    public static final int[] ᲇᲀᛴᛸ;
    public static final byte[] ᲇᲈᛱᛵ;
    public static final byte[] ᲇᲈᛷᲈ;
    public static final byte[] ᲈᛴᛱᲇ;
    public static final byte[] ᲈᛶᛱᛳ;
    public boolean ᛲᛲᛸᲈ;
    public ByteOrder ᛴᛱᛲᛵ;
    public final FileDescriptor ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public final HashMap[] ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public final HashSet ᲇᛸᛵᛶ;
    public final AssetManager.AssetInputStream ᲈᛵᲇᛶ;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        ᛶᛲᲁᲀ = new int[]{8, 8, 8};
        ᲁᛱᲇᛳ = new int[]{8};
        ᛲᛴᲁᛷ = new byte[]{-1, -40, -1};
        ᲇᲈᛱᛵ = new byte[]{102, 116, 121, 112};
        ᛵᛷᛶ = new byte[]{109, 105, 102, 49};
        ᛸᛳᛶᲁ = new byte[]{104, 101, 105, 99};
        ᲁᛵᲀᛵ = new byte[]{79, 76, 89, 77, 80, 0};
        ᲈᛶᛱᛳ = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        ᛵᲇᛴᲇ = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        ᛸᛴᲈᛳ = new byte[]{101, 88, 73, 102};
        ᲈᛴᛱᲇ = new byte[]{73, 72, 68, 82};
        ᛶᛱᛳᛸ = new byte[]{73, 69, 78, 68};
        ᲇᲈᛷᲈ = new byte[]{82, 73, 70, 70};
        ᛳᲈᲁᛲ = new byte[]{87, 69, 66, 80};
        ᛲᲀᛳᛶ = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        ᲁᛵᛵᛶ = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        ᲇᲀᛴᛸ = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        ᛱᛸᛷᛸ = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ᛶᲀᛷᲈ[] r69 = {new ᛶᲀᛷᲈ("NewSubfileType", 254, 4), new ᛶᲀᛷᲈ("SubfileType", 255, 4), new ᛶᲀᛷᲈ(256, 3, 4, "ImageWidth"), new ᛶᲀᛷᲈ(257, 3, 4, "ImageLength"), new ᛶᲀᛷᲈ("BitsPerSample", 258, 3), new ᛶᲀᛷᲈ("Compression", 259, 3), new ᛶᲀᛷᲈ("PhotometricInterpretation", 262, 3), new ᛶᲀᛷᲈ("ImageDescription", 270, 2), new ᛶᲀᛷᲈ("Make", 271, 2), new ᛶᲀᛷᲈ("Model", 272, 2), new ᛶᲀᛷᲈ(273, 3, 4, "StripOffsets"), new ᛶᲀᛷᲈ("Orientation", 274, 3), new ᛶᲀᛷᲈ("SamplesPerPixel", 277, 3), new ᛶᲀᛷᲈ(278, 3, 4, "RowsPerStrip"), new ᛶᲀᛷᲈ(279, 3, 4, "StripByteCounts"), new ᛶᲀᛷᲈ("XResolution", 282, 5), new ᛶᲀᛷᲈ("YResolution", 283, 5), new ᛶᲀᛷᲈ("PlanarConfiguration", 284, 3), new ᛶᲀᛷᲈ("ResolutionUnit", 296, 3), new ᛶᲀᛷᲈ("TransferFunction", 301, 3), new ᛶᲀᛷᲈ("Software", 305, 2), new ᛶᲀᛷᲈ("DateTime", 306, 2), new ᛶᲀᛷᲈ("Artist", 315, 2), new ᛶᲀᛷᲈ("WhitePoint", 318, 5), new ᛶᲀᛷᲈ("PrimaryChromaticities", 319, 5), new ᛶᲀᛷᲈ("SubIFDPointer", 330, 4), new ᛶᲀᛷᲈ("JPEGInterchangeFormat", 513, 4), new ᛶᲀᛷᲈ("JPEGInterchangeFormatLength", 514, 4), new ᛶᲀᛷᲈ("YCbCrCoefficients", 529, 5), new ᛶᲀᛷᲈ("YCbCrSubSampling", 530, 3), new ᛶᲀᛷᲈ("YCbCrPositioning", 531, 3), new ᛶᲀᛷᲈ("ReferenceBlackWhite", 532, 5), new ᛶᲀᛷᲈ("Copyright", 33432, 2), new ᛶᲀᛷᲈ("ExifIFDPointer", 34665, 4), new ᛶᲀᛷᲈ("GPSInfoIFDPointer", 34853, 4), new ᛶᲀᛷᲈ("SensorTopBorder", 4, 4), new ᛶᲀᛷᲈ("SensorLeftBorder", 5, 4), new ᛶᲀᛷᲈ("SensorBottomBorder", 6, 4), new ᛶᲀᛷᲈ("SensorRightBorder", 7, 4), new ᛶᲀᛷᲈ("ISO", 23, 3), new ᛶᲀᛷᲈ("JpgFromRaw", 46, 7), new ᛶᲀᛷᲈ("Xmp", 700, 1)};
        ᛶᲀᛷᲈ[] r70 = {new ᛶᲀᛷᲈ("ExposureTime", 33434, 5), new ᛶᲀᛷᲈ("FNumber", 33437, 5), new ᛶᲀᛷᲈ("ExposureProgram", 34850, 3), new ᛶᲀᛷᲈ("SpectralSensitivity", 34852, 2), new ᛶᲀᛷᲈ("PhotographicSensitivity", 34855, 3), new ᛶᲀᛷᲈ("OECF", 34856, 7), new ᛶᲀᛷᲈ("SensitivityType", 34864, 3), new ᛶᲀᛷᲈ("StandardOutputSensitivity", 34865, 4), new ᛶᲀᛷᲈ("RecommendedExposureIndex", 34866, 4), new ᛶᲀᛷᲈ("ISOSpeed", 34867, 4), new ᛶᲀᛷᲈ("ISOSpeedLatitudeyyy", 34868, 4), new ᛶᲀᛷᲈ("ISOSpeedLatitudezzz", 34869, 4), new ᛶᲀᛷᲈ("ExifVersion", 36864, 2), new ᛶᲀᛷᲈ("DateTimeOriginal", 36867, 2), new ᛶᲀᛷᲈ("DateTimeDigitized", 36868, 2), new ᛶᲀᛷᲈ("OffsetTime", 36880, 2), new ᛶᲀᛷᲈ("OffsetTimeOriginal", 36881, 2), new ᛶᲀᛷᲈ("OffsetTimeDigitized", 36882, 2), new ᛶᲀᛷᲈ("ComponentsConfiguration", 37121, 7), new ᛶᲀᛷᲈ("CompressedBitsPerPixel", 37122, 5), new ᛶᲀᛷᲈ("ShutterSpeedValue", 37377, 10), new ᛶᲀᛷᲈ("ApertureValue", 37378, 5), new ᛶᲀᛷᲈ("BrightnessValue", 37379, 10), new ᛶᲀᛷᲈ("ExposureBiasValue", 37380, 10), new ᛶᲀᛷᲈ("MaxApertureValue", 37381, 5), new ᛶᲀᛷᲈ("SubjectDistance", 37382, 5), new ᛶᲀᛷᲈ("MeteringMode", 37383, 3), new ᛶᲀᛷᲈ("LightSource", 37384, 3), new ᛶᲀᛷᲈ("Flash", 37385, 3), new ᛶᲀᛷᲈ("FocalLength", 37386, 5), new ᛶᲀᛷᲈ("SubjectArea", 37396, 3), new ᛶᲀᛷᲈ("MakerNote", 37500, 7), new ᛶᲀᛷᲈ("UserComment", 37510, 7), new ᛶᲀᛷᲈ("SubSecTime", 37520, 2), new ᛶᲀᛷᲈ("SubSecTimeOriginal", 37521, 2), new ᛶᲀᛷᲈ("SubSecTimeDigitized", 37522, 2), new ᛶᲀᛷᲈ("FlashpixVersion", 40960, 7), new ᛶᲀᛷᲈ("ColorSpace", 40961, 3), new ᛶᲀᛷᲈ(40962, 3, 4, "PixelXDimension"), new ᛶᲀᛷᲈ(40963, 3, 4, "PixelYDimension"), new ᛶᲀᛷᲈ("RelatedSoundFile", 40964, 2), new ᛶᲀᛷᲈ("InteroperabilityIFDPointer", 40965, 4), new ᛶᲀᛷᲈ("FlashEnergy", 41483, 5), new ᛶᲀᛷᲈ("SpatialFrequencyResponse", 41484, 7), new ᛶᲀᛷᲈ("FocalPlaneXResolution", 41486, 5), new ᛶᲀᛷᲈ("FocalPlaneYResolution", 41487, 5), new ᛶᲀᛷᲈ("FocalPlaneResolutionUnit", 41488, 3), new ᛶᲀᛷᲈ("SubjectLocation", 41492, 3), new ᛶᲀᛷᲈ("ExposureIndex", 41493, 5), new ᛶᲀᛷᲈ("SensingMethod", 41495, 3), new ᛶᲀᛷᲈ("FileSource", 41728, 7), new ᛶᲀᛷᲈ("SceneType", 41729, 7), new ᛶᲀᛷᲈ("CFAPattern", 41730, 7), new ᛶᲀᛷᲈ("CustomRendered", 41985, 3), new ᛶᲀᛷᲈ("ExposureMode", 41986, 3), new ᛶᲀᛷᲈ("WhiteBalance", 41987, 3), new ᛶᲀᛷᲈ("DigitalZoomRatio", 41988, 5), new ᛶᲀᛷᲈ("FocalLengthIn35mmFilm", 41989, 3), new ᛶᲀᛷᲈ("SceneCaptureType", 41990, 3), new ᛶᲀᛷᲈ("GainControl", 41991, 3), new ᛶᲀᛷᲈ("Contrast", 41992, 3), new ᛶᲀᛷᲈ("Saturation", 41993, 3), new ᛶᲀᛷᲈ("Sharpness", 41994, 3), new ᛶᲀᛷᲈ("DeviceSettingDescription", 41995, 7), new ᛶᲀᛷᲈ("SubjectDistanceRange", 41996, 3), new ᛶᲀᛷᲈ("ImageUniqueID", 42016, 2), new ᛶᲀᛷᲈ("CameraOwnerName", 42032, 2), new ᛶᲀᛷᲈ("BodySerialNumber", 42033, 2), new ᛶᲀᛷᲈ("LensSpecification", 42034, 5), new ᛶᲀᛷᲈ("LensMake", 42035, 2), new ᛶᲀᛷᲈ("LensModel", 42036, 2), new ᛶᲀᛷᲈ("Gamma", 42240, 5), new ᛶᲀᛷᲈ("DNGVersion", 50706, 1), new ᛶᲀᛷᲈ(50720, 3, 4, "DefaultCropSize")};
        ᛶᲀᛷᲈ[] r71 = {new ᛶᲀᛷᲈ("GPSVersionID", 0, 1), new ᛶᲀᛷᲈ("GPSLatitudeRef", 1, 2), new ᛶᲀᛷᲈ(2, 5, 10, "GPSLatitude"), new ᛶᲀᛷᲈ("GPSLongitudeRef", 3, 2), new ᛶᲀᛷᲈ(4, 5, 10, "GPSLongitude"), new ᛶᲀᛷᲈ("GPSAltitudeRef", 5, 1), new ᛶᲀᛷᲈ("GPSAltitude", 6, 5), new ᛶᲀᛷᲈ("GPSTimeStamp", 7, 5), new ᛶᲀᛷᲈ("GPSSatellites", 8, 2), new ᛶᲀᛷᲈ("GPSStatus", 9, 2), new ᛶᲀᛷᲈ("GPSMeasureMode", 10, 2), new ᛶᲀᛷᲈ("GPSDOP", 11, 5), new ᛶᲀᛷᲈ("GPSSpeedRef", 12, 2), new ᛶᲀᛷᲈ("GPSSpeed", 13, 5), new ᛶᲀᛷᲈ("GPSTrackRef", 14, 2), new ᛶᲀᛷᲈ("GPSTrack", 15, 5), new ᛶᲀᛷᲈ("GPSImgDirectionRef", 16, 2), new ᛶᲀᛷᲈ("GPSImgDirection", 17, 5), new ᛶᲀᛷᲈ("GPSMapDatum", 18, 2), new ᛶᲀᛷᲈ("GPSDestLatitudeRef", 19, 2), new ᛶᲀᛷᲈ("GPSDestLatitude", 20, 5), new ᛶᲀᛷᲈ("GPSDestLongitudeRef", 21, 2), new ᛶᲀᛷᲈ("GPSDestLongitude", 22, 5), new ᛶᲀᛷᲈ("GPSDestBearingRef", 23, 2), new ᛶᲀᛷᲈ("GPSDestBearing", 24, 5), new ᛶᲀᛷᲈ("GPSDestDistanceRef", 25, 2), new ᛶᲀᛷᲈ("GPSDestDistance", 26, 5), new ᛶᲀᛷᲈ("GPSProcessingMethod", 27, 7), new ᛶᲀᛷᲈ("GPSAreaInformation", 28, 7), new ᛶᲀᛷᲈ("GPSDateStamp", 29, 2), new ᛶᲀᛷᲈ("GPSDifferential", 30, 3), new ᛶᲀᛷᲈ("GPSHPositioningError", 31, 5)};
        ᛶᲀᛷᲈ[] r72 = {new ᛶᲀᛷᲈ("InteroperabilityIndex", 1, 2)};
        ᛶᲀᛷᲈ[] r73 = {new ᛶᲀᛷᲈ("NewSubfileType", 254, 4), new ᛶᲀᛷᲈ("SubfileType", 255, 4), new ᛶᲀᛷᲈ(256, 3, 4, "ThumbnailImageWidth"), new ᛶᲀᛷᲈ(257, 3, 4, "ThumbnailImageLength"), new ᛶᲀᛷᲈ("BitsPerSample", 258, 3), new ᛶᲀᛷᲈ("Compression", 259, 3), new ᛶᲀᛷᲈ("PhotometricInterpretation", 262, 3), new ᛶᲀᛷᲈ("ImageDescription", 270, 2), new ᛶᲀᛷᲈ("Make", 271, 2), new ᛶᲀᛷᲈ("Model", 272, 2), new ᛶᲀᛷᲈ(273, 3, 4, "StripOffsets"), new ᛶᲀᛷᲈ("ThumbnailOrientation", 274, 3), new ᛶᲀᛷᲈ("SamplesPerPixel", 277, 3), new ᛶᲀᛷᲈ(278, 3, 4, "RowsPerStrip"), new ᛶᲀᛷᲈ(279, 3, 4, "StripByteCounts"), new ᛶᲀᛷᲈ("XResolution", 282, 5), new ᛶᲀᛷᲈ("YResolution", 283, 5), new ᛶᲀᛷᲈ("PlanarConfiguration", 284, 3), new ᛶᲀᛷᲈ("ResolutionUnit", 296, 3), new ᛶᲀᛷᲈ("TransferFunction", 301, 3), new ᛶᲀᛷᲈ("Software", 305, 2), new ᛶᲀᛷᲈ("DateTime", 306, 2), new ᛶᲀᛷᲈ("Artist", 315, 2), new ᛶᲀᛷᲈ("WhitePoint", 318, 5), new ᛶᲀᛷᲈ("PrimaryChromaticities", 319, 5), new ᛶᲀᛷᲈ("SubIFDPointer", 330, 4), new ᛶᲀᛷᲈ("JPEGInterchangeFormat", 513, 4), new ᛶᲀᛷᲈ("JPEGInterchangeFormatLength", 514, 4), new ᛶᲀᛷᲈ("YCbCrCoefficients", 529, 5), new ᛶᲀᛷᲈ("YCbCrSubSampling", 530, 3), new ᛶᲀᛷᲈ("YCbCrPositioning", 531, 3), new ᛶᲀᛷᲈ("ReferenceBlackWhite", 532, 5), new ᛶᲀᛷᲈ("Copyright", 33432, 2), new ᛶᲀᛷᲈ("ExifIFDPointer", 34665, 4), new ᛶᲀᛷᲈ("GPSInfoIFDPointer", 34853, 4), new ᛶᲀᛷᲈ("DNGVersion", 50706, 1), new ᛶᲀᛷᲈ(50720, 3, 4, "DefaultCropSize")};
        ᲇᛵᲀᛷ = new ᛶᲀᛷᲈ("StripOffsets", 273, 3);
        ᲀᲈᛳᲁ = new ᛶᲀᛷᲈ[][]{r69, r70, r71, r72, r73, r69, new ᛶᲀᛷᲈ[]{new ᛶᲀᛷᲈ("ThumbnailImage", 256, 7), new ᛶᲀᛷᲈ("CameraSettingsIFDPointer", 8224, 4), new ᛶᲀᛷᲈ("ImageProcessingIFDPointer", 8256, 4)}, new ᛶᲀᛷᲈ[]{new ᛶᲀᛷᲈ("PreviewImageStart", 257, 4), new ᛶᲀᛷᲈ("PreviewImageLength", 258, 4)}, new ᛶᲀᛷᲈ[]{new ᛶᲀᛷᲈ("AspectFrame", 4371, 3)}, new ᛶᲀᛷᲈ[]{new ᛶᲀᛷᲈ("ColorSpace", 55, 3)}};
        ᛶᲈᛸ = new ᛶᲀᛷᲈ[]{new ᛶᲀᛷᲈ("SubIFDPointer", 330, 4), new ᛶᲀᛷᲈ("ExifIFDPointer", 34665, 4), new ᛶᲀᛷᲈ("GPSInfoIFDPointer", 34853, 4), new ᛶᲀᛷᲈ("InteroperabilityIFDPointer", 40965, 4), new ᛶᲀᛷᲈ("CameraSettingsIFDPointer", 8224, 1), new ᛶᲀᛷᲈ("ImageProcessingIFDPointer", 8256, 1)};
        ᛵᛸᛵᛴ = new HashMap[10];
        ᲁᛱᲀᲈ = new HashMap[10];
        ᛷᲀᛴᛱ = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        ᛵᛱᛲᛴ = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        ᛶᛲᲈᲈ = charsetForName;
        ᲇᛱᲈᛵ = "Exif\u0000\u0000".getBytes(charsetForName);
        ᲁᛳᛵᲀ = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ᛶᲀᛷᲈ[][] r1 = ᲀᲈᛳᲁ;
            if (i >= r1.length) {
                HashMap map = ᛵᛱᛲᛴ;
                ᛶᲀᛷᲈ[] r2 = ᛶᲈᛸ;
                map.put(Integer.valueOf(r2[0].ᛶᛴᛵᲁ), 5);
                map.put(Integer.valueOf(r2[1].ᛶᛴᛵᲁ), 1);
                map.put(Integer.valueOf(r2[2].ᛶᛴᛵᲁ), 2);
                map.put(Integer.valueOf(r2[3].ᛶᛴᛵᲁ), 3);
                map.put(Integer.valueOf(r2[4].ᛶᛴᛵᲁ), 7);
                map.put(Integer.valueOf(r2[5].ᛶᛴᛵᲁ), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            ᛵᛸᛵᛴ[i] = new HashMap();
            ᲁᛱᲀᲈ[i] = new HashMap();
            for (ᛶᲀᛷᲈ r4 : r1[i]) {
                ᛵᛸᛵᛴ[i].put(Integer.valueOf(r4.ᛶᛴᛵᲁ), r4);
                ᲁᛱᲀᲈ[i].put(r4.ᲈᛵᲇᛶ, r4);
            }
            i++;
        }
    }

    public ᲈᛱᛳ(InputStream inputStream) throws IOException {
        ᛶᲀᛷᲈ[][] r0 = ᲀᲈᛳᲁ;
        this.ᛸᛲᛵᲁ = new HashMap[r0.length];
        this.ᲇᛸᛵᛶ = new HashSet(r0.length);
        this.ᛴᛱᛲᛵ = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("inputStream cannot be null");
            throw null;
        }
        boolean z = inputStream instanceof AssetManager.AssetInputStream;
        boolean z2 = ᲁᲈᛳᛸ;
        if (z) {
            this.ᲈᛵᲇᛶ = (AssetManager.AssetInputStream) inputStream;
            this.ᛶᛴᛵᲁ = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                ᲀᲀᛱᛴ.ᲇᛲᛲᛳ(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.ᲈᛵᲇᛶ = null;
                this.ᛶᛴᛵᲁ = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z2) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.ᲈᛵᲇᛶ = null;
                this.ᛶᛴᛵᲁ = null;
            }
        } else {
            this.ᲈᛵᲇᛶ = null;
            this.ᛶᛴᛵᲁ = null;
        }
        for (int i = 0; i < r0.length; i++) {
            try {
                try {
                    this.ᛸᛲᛵᲁ[i] = new HashMap();
                } catch (Throwable th) {
                    ᛶᛴᛵᲁ();
                    if (z2) {
                        ᲇᲈᛱᛵ();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                ᛶᛴᛵᲁ();
                if (!z2) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int i2 = ᛴᛱᛲᛵ(bufferedInputStream);
        this.ᲇᛲᛲᛳ = i2;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            ᲈᛶᛱᛶ r10 = new ᲈᛶᛱᛶ(bufferedInputStream);
            int i3 = this.ᲇᛲᛲᛳ;
            if (i3 == 4) {
                ᲇᛸᛵᛶ(r10, 0, 0);
            } else if (i3 == 13) {
                ᲁᲈᲁᛶ(r10);
            } else if (i3 == 9) {
                ᛸᛳᛱᛷ(r10);
            } else if (i3 == 14) {
                ᲁᲈᛳᛸ(r10);
            }
        } else {
            ᛳᛸᛱᛲ r11 = new ᛳᛸᛱᛲ(bufferedInputStream);
            int i4 = this.ᲇᛲᛲᛳ;
            if (i4 == 12) {
                ᛸᛲᛵᲁ(r11);
            } else if (i4 == 7) {
                ᛲᛲᛸᲈ(r11);
            } else if (i4 == 10) {
                ᛷᲈᛸᲀ(r11);
            } else {
                ᲀᛵᛵᲁ(r11);
            }
            r11.ᲇᛲᛲᛳ(this.ᲁᲈᲁᛶ);
            ᛵᲇᛴᲇ(r11);
        }
        ᛶᛴᛵᲁ();
        if (!z2) {
            return;
        }
        ᲇᲈᛱᛵ();
    }

    public static ByteOrder ᛵᛷᛶ(ᲈᛶᛱᛶ r3) throws IOException {
        short s = r3.readShort();
        boolean z = ᲁᲈᛳᛸ;
        if (s == 18761) {
            if (z) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            ᛶᲀᲁᛲ.ᛵᛷᛶ(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void ᛲᛲᛸᲈ(ᛳᛸᛱᛲ r7) throws Throwable {
        int i;
        int i2;
        ᲀᛵᛵᲁ(r7);
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        ᛵᛷᲁᛶ r1 = (ᛵᛷᲁᛶ) mapArr[1].get("MakerNote");
        if (r1 != null) {
            ᛳᛸᛱᛲ r2 = new ᛳᛸᛱᛲ(r1.ᛸᛲᛵᲁ);
            r2.ᛲᛲᛸᲈ = this.ᛴᛱᛲᛵ;
            byte[] bArr = ᲁᛵᲀᛵ;
            byte[] bArr2 = new byte[bArr.length];
            r2.readFully(bArr2);
            r2.ᲇᛲᛲᛳ(0L);
            byte[] bArr3 = ᲈᛶᛱᛳ;
            byte[] bArr4 = new byte[bArr3.length];
            r2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                r2.ᲇᛲᛲᛳ(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                r2.ᲇᛲᛲᛳ(12L);
            }
            ᲁᛵᲀᛵ(r2, 6);
            ᛵᛷᲁᛶ r3 = (ᛵᛷᲁᛶ) mapArr[7].get("PreviewImageStart");
            ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) mapArr[7].get("PreviewImageLength");
            if (r3 != null && r4 != null) {
                mapArr[5].put("JPEGInterchangeFormat", r3);
                mapArr[5].put("JPEGInterchangeFormatLength", r4);
            }
            ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) mapArr[8].get("AspectFrame");
            if (r5 != null) {
                int[] iArr = (int[]) r5.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ᛵᛷᲁᛶ r0 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(i5, this.ᛴᛱᛲᛵ);
                ᛵᛷᲁᛶ r6 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(i6, this.ᛴᛱᛲᛵ);
                mapArr[0].put("ImageWidth", r0);
                mapArr[0].put("ImageLength", r6);
            }
        }
    }

    public final void ᛲᛴᲁᛷ(ᛳᛸᛱᛲ r3) throws IOException {
        ByteOrder byteOrder = ᛵᛷᛶ(r3);
        this.ᛴᛱᛲᛵ = byteOrder;
        r3.ᛲᛲᛸᲈ = byteOrder;
        int unsignedShort = r3.readUnsignedShort();
        int i = this.ᲇᛲᛲᛳ;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            ᛶᲀᲁᛲ.ᛵᛷᛶ(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = r3.readInt();
        if (i2 < 8) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            r3.ᲈᛵᲇᛶ(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0150 A[LOOP:4: B:111:0x0145->B:115:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x015a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0164 A[LOOP:5: B:117:0x0155->B:122:0x0164, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x016a A[LOOP:3: B:106:0x0138->B:125:0x016a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0174  */
    /* JADX WARN: Code duplicated, block: B:145:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0163 A[EDGE_INSN: B:168:0x0163->B:121:0x0163 BREAK  A[LOOP:4: B:111:0x0145->B:115:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0163 A[EDGE_INSN: B:170:0x0163->B:121:0x0163 BREAK  A[LOOP:4: B:111:0x0145->B:115:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    public final int ᛴᛱᛲᛵ(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        ᲈᛶᛱᛶ r7;
        ᲈᛶᛱᛶ r3;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        byte[] bArr2;
        int i6;
        byte[] bArr3;
        ᲈᛶᛱᛶ r4;
        short s;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i7 = 0;
        while (true) {
            byte[] bArr5 = ᛲᛴᲁᛷ;
            if (i7 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i7] != bArr5[i7]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i8 = 0; i8 < bytes.length; i8++) {
                    if (bArr4[i8] != bytes[i8]) {
                        ᲈᛶᛱᛶ r5 = null;
                        try {
                            try {
                                try {
                                    r7 = new ᲈᛶᛱᛶ(bArr4);
                                    try {
                                        try {
                                            long j2 = r7.readInt();
                                            byte[] bArr6 = new byte[4];
                                            r7.read(bArr6);
                                            if (Arrays.equals(bArr6, ᲇᲈᛱᛵ)) {
                                                if (j2 == 1) {
                                                    j2 = r7.readLong();
                                                    j = 16;
                                                    if (j2 >= 16) {
                                                    }
                                                } else {
                                                    j = 8;
                                                }
                                                if (j2 > 5000) {
                                                    j2 = 5000;
                                                }
                                                long j3 = j2 - j;
                                                if (j3 >= 8) {
                                                    byte[] bArr7 = new byte[4];
                                                    long j4 = 0;
                                                    boolean z = false;
                                                    boolean z2 = false;
                                                    while (true) {
                                                        if (j4 >= j3 / 4) {
                                                            i = 0;
                                                            break;
                                                        }
                                                        i = 0;
                                                        try {
                                                            if (r7.read(bArr7) != 4) {
                                                                break;
                                                            }
                                                            if (j4 != 1) {
                                                                if (Arrays.equals(bArr7, ᛵᛷᛶ)) {
                                                                    z = true;
                                                                } else if (Arrays.equals(bArr7, ᛸᛳᛶᲁ)) {
                                                                    z2 = true;
                                                                }
                                                                if (z && z2) {
                                                                    r7.close();
                                                                    return 12;
                                                                }
                                                            }
                                                            j4++;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (ᲁᲈᛳᛸ) {
                                                                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                            }
                                                            if (r7 != null) {
                                                                break;
                                                            }
                                                            r3 = new ᲈᛶᛱᛶ(bArr4);
                                                            ByteOrder byteOrder = ᛵᛷᛶ(r3);
                                                            this.ᛴᛱᛲᛵ = byteOrder;
                                                            r3.ᛲᛲᛸᲈ = byteOrder;
                                                            s = r3.readShort();
                                                            if (s != 20306) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = 1;
                                                            }
                                                            r3.close();
                                                            if (i2 != 0) {
                                                                return 7;
                                                            }
                                                            try {
                                                                r4 = new ᲈᛶᛱᛶ(bArr4);
                                                                try {
                                                                    ByteOrder byteOrder2 = ᛵᛷᛶ(r4);
                                                                    this.ᛴᛱᛲᛵ = byteOrder2;
                                                                    r4.ᛲᛲᛸᲈ = byteOrder2;
                                                                    i3 = r4.readShort() != 85 ? i : 1;
                                                                    r4.close();
                                                                } catch (Exception unused) {
                                                                    r5 = r4;
                                                                    if (r5 != null) {
                                                                        r5.close();
                                                                    }
                                                                    i3 = i;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    r5 = r4;
                                                                    if (r5 != null) {
                                                                        r5.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Exception unused2) {
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                            if (i3 != 0) {
                                                                return 10;
                                                            }
                                                            i4 = i;
                                                            while (true) {
                                                                bArr = ᛵᲇᛴᲇ;
                                                                if (i4 >= bArr.length) {
                                                                    return 13;
                                                                }
                                                                if (bArr4[i4] != bArr[i4]) {
                                                                    i5 = i;
                                                                    while (true) {
                                                                        bArr2 = ᲇᲈᛷᲈ;
                                                                        if (i5 >= bArr2.length) {
                                                                            i6 = i;
                                                                            while (true) {
                                                                                bArr3 = ᛳᲈᲁᛲ;
                                                                                if (i6 >= bArr3.length) {
                                                                                    return 14;
                                                                                }
                                                                                if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                                    break;
                                                                                }
                                                                                i6++;
                                                                            }
                                                                        } else {
                                                                            if (bArr4[i5] != bArr2[i5]) {
                                                                                break;
                                                                            }
                                                                            i5++;
                                                                        }
                                                                    }
                                                                    return i;
                                                                }
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                    r7.close();
                                                }
                                                r3 = new ᲈᛶᛱᛶ(bArr4);
                                                ByteOrder byteOrder3 = ᛵᛷᛶ(r3);
                                                this.ᛴᛱᛲᛵ = byteOrder3;
                                                r3.ᛲᛲᛸᲈ = byteOrder3;
                                                s = r3.readShort();
                                                if (s != 20306 || s == 21330) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = i;
                                                }
                                                r3.close();
                                                if (i2 != 0) {
                                                    return 7;
                                                }
                                                r4 = new ᲈᛶᛱᛶ(bArr4);
                                                ByteOrder byteOrder4 = ᛵᛷᛶ(r4);
                                                this.ᛴᛱᛲᛵ = byteOrder4;
                                                r4.ᛲᛲᛸᲈ = byteOrder4;
                                                if (r4.readShort() != 85) {
                                                }
                                                r4.close();
                                                if (i3 != 0) {
                                                    return 10;
                                                }
                                                i4 = i;
                                                while (true) {
                                                    bArr = ᛵᲇᛴᲇ;
                                                    if (i4 >= bArr.length) {
                                                        return 13;
                                                    }
                                                    if (bArr4[i4] != bArr[i4]) {
                                                        i5 = i;
                                                        while (true) {
                                                            bArr2 = ᲇᲈᛷᲈ;
                                                            if (i5 >= bArr2.length) {
                                                                i6 = i;
                                                                while (true) {
                                                                    bArr3 = ᛳᲈᲁᛲ;
                                                                    if (i6 >= bArr3.length) {
                                                                        return 14;
                                                                    }
                                                                    if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i6++;
                                                                }
                                                            } else {
                                                                if (bArr4[i5] != bArr2[i5]) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i5++;
                                                            }
                                                        }
                                                        return i;
                                                    }
                                                    i4++;
                                                }
                                            }
                                            r7.close();
                                            i = 0;
                                        } catch (Exception e2) {
                                            e = e2;
                                            i = 0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r5 = r7;
                                        if (r5 != null) {
                                            r5.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    i = 0;
                                    r7 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (r5 != null) {
                                        r5.close();
                                    }
                                    throw th;
                                }
                                ByteOrder byteOrder5 = ᛵᛷᛶ(r3);
                                this.ᛴᛱᛲᛵ = byteOrder5;
                                r3.ᛲᛲᛸᲈ = byteOrder5;
                                s = r3.readShort();
                                if (s != 20306) {
                                    i2 = 1;
                                } else {
                                    i2 = 1;
                                }
                                r3.close();
                            } catch (Exception unused3) {
                                if (r3 != null) {
                                    r3.close();
                                }
                                i2 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                r5 = r3;
                                if (r5 != null) {
                                    r5.close();
                                }
                                throw th;
                            }
                            r3 = new ᲈᛶᛱᛶ(bArr4);
                        } catch (Exception unused4) {
                            r3 = null;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i2 != 0) {
                            return 7;
                        }
                        r4 = new ᲈᛶᛱᛶ(bArr4);
                        ByteOrder byteOrder6 = ᛵᛷᛶ(r4);
                        this.ᛴᛱᛲᛵ = byteOrder6;
                        r4.ᛲᛲᛸᲈ = byteOrder6;
                        if (r4.readShort() != 85) {
                        }
                        r4.close();
                        if (i3 != 0) {
                            return 10;
                        }
                        i4 = i;
                        while (true) {
                            bArr = ᛵᲇᛴᲇ;
                            if (i4 >= bArr.length) {
                                return 13;
                            }
                            if (bArr4[i4] != bArr[i4]) {
                                i5 = i;
                                while (true) {
                                    bArr2 = ᲇᲈᛷᲈ;
                                    if (i5 >= bArr2.length) {
                                        i6 = i;
                                        while (true) {
                                            bArr3 = ᛳᲈᲁᛲ;
                                            if (i6 >= bArr3.length) {
                                                return 14;
                                            }
                                            if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                break;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } else {
                                        if (bArr4[i5] != bArr2[i5]) {
                                            break;
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                                return i;
                            }
                            i4++;
                        }
                    }
                }
                return 9;
            }
            i7++;
        }
    }

    public final void ᛵᲇᛴᲇ(ᲈᛶᛱᛶ r18) throws Throwable {
        ᛵᛷᲁᛶ r8;
        int i;
        HashMap map = this.ᛸᛲᛵᲁ[4];
        ᛵᛷᲁᛶ r3 = (ᛵᛷᲁᛶ) map.get("Compression");
        if (r3 == null) {
            ᛶᛲᲁᲀ(r18, map);
            return;
        }
        int i2 = r3.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        if (i2 != 1) {
            if (i2 == 6) {
                ᛶᛲᲁᲀ(r18, map);
                return;
            } else if (i2 != 7) {
                return;
            }
        }
        ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) map.get("BitsPerSample");
        if (r4 != null) {
            int[] iArr = (int[]) r4.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ);
            int[] iArr2 = ᛶᛲᲁᲀ;
            if (Arrays.equals(iArr2, iArr) || (this.ᲇᛲᛲᛳ == 3 && (r8 = (ᛵᛷᲁᛶ) map.get("PhotometricInterpretation")) != null && (((i = r8.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ)) == 1 && Arrays.equals(iArr, ᲁᛱᲇᛳ)) || (i == 6 && Arrays.equals(iArr, iArr2))))) {
                ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) map.get("StripOffsets");
                ᛵᛷᲁᛶ r2 = (ᛵᛷᲁᛶ) map.get("StripByteCounts");
                if (r5 == null || r2 == null) {
                    return;
                }
                long[] jArr = ᲁᛲᲇᛳ.ᛴᛱᛲᛵ(r5.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ));
                long[] jArr2 = ᲁᛲᲇᛳ.ᛴᛱᛲᛵ(r2.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ));
                if (jArr == null || jArr.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArr2 == null || jArr2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArr.length != jArr2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArr2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.ᛲᛲᛸᲈ = true;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < jArr.length; i5++) {
                    int i6 = (int) jArr[i5];
                    int i7 = (int) jArr2[i5];
                    if (i5 < jArr.length - 1 && i6 + i7 != jArr[i5 + 1]) {
                        this.ᛲᛲᛸᲈ = false;
                    }
                    int i8 = i6 - i3;
                    if (i8 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    long j3 = i8;
                    if (r18.skip(j3) != j3) {
                        Log.d("ExifInterface", "Failed to skip " + i8 + " bytes.");
                        return;
                    }
                    int i9 = i3 + i8;
                    byte[] bArr2 = new byte[i7];
                    if (r18.read(bArr2) != i7) {
                        Log.d("ExifInterface", "Failed to read " + i7 + " bytes.");
                        return;
                    }
                    i3 = i9 + i7;
                    System.arraycopy(bArr2, 0, bArr, i4, i7);
                    i4 += i7;
                }
                if (this.ᛲᛲᛸᲈ) {
                    long j4 = jArr[0];
                    return;
                }
                return;
            }
        }
        if (ᲁᲈᛳᛸ) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void ᛶᛱᛳᛸ() throws Throwable {
        ᛸᛴᲈᛳ(0, 5);
        ᛸᛴᲈᛳ(0, 4);
        ᛸᛴᲈᛳ(5, 4);
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) mapArr[1].get("PixelXDimension");
        ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) mapArr[1].get("PixelYDimension");
        if (r5 != null && r4 != null) {
            mapArr[0].put("ImageWidth", r5);
            mapArr[0].put("ImageLength", r4);
        }
        if (mapArr[4].isEmpty() && ᲁᛱᲇᛳ(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!ᲁᛱᲇᛳ(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        ᲈᛶᛱᛳ("ThumbnailOrientation", 0, "Orientation");
        ᲈᛶᛱᛳ("ThumbnailImageLength", 0, "ImageLength");
        ᲈᛶᛱᛳ("ThumbnailImageWidth", 0, "ImageWidth");
        ᲈᛶᛱᛳ("ThumbnailOrientation", 5, "Orientation");
        ᲈᛶᛱᛳ("ThumbnailImageLength", 5, "ImageLength");
        ᲈᛶᛱᛳ("ThumbnailImageWidth", 5, "ImageWidth");
        ᲈᛶᛱᛳ("Orientation", 4, "ThumbnailOrientation");
        ᲈᛶᛱᛳ("ImageLength", 4, "ThumbnailImageLength");
        ᲈᛶᛱᛳ("ImageWidth", 4, "ThumbnailImageWidth");
    }

    public final void ᛶᛲᲁᲀ(ᲈᛶᛱᛶ r4, HashMap map) throws Throwable {
        ᛵᛷᲁᛶ r0 = (ᛵᛷᲁᛶ) map.get("JPEGInterchangeFormat");
        ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) map.get("JPEGInterchangeFormatLength");
        if (r0 == null || r5 == null) {
            return;
        }
        int i = r0.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        int i2 = r5.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        if (this.ᲇᛲᛲᛳ == 7) {
            i += this.ᛸᛳᛱᛷ;
        }
        if (i > 0 && i2 > 0 && this.ᲈᛵᲇᛶ == null && this.ᛶᛴᛵᲁ == null) {
            r4.skip(i);
            r4.read(new byte[i2]);
        }
        if (ᲁᲈᛳᛸ) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i + ", length: " + i2);
        }
    }

    public final void ᛶᛴᛵᲁ() {
        String str = ᲈᛵᲇᛶ("DateTimeOriginal");
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        if (str != null && ᲈᛵᲇᛶ("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = str.concat("\u0000").getBytes(ᛶᛲᲈᲈ);
            map.put("DateTime", new ᛵᛷᲁᛶ(bytes, 2, bytes.length));
        }
        if (ᲈᛵᲇᛶ("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(0L, this.ᛴᛱᛲᛵ));
        }
        if (ᲈᛵᲇᛶ("ImageLength") == null) {
            mapArr[0].put("ImageLength", ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(0L, this.ᛴᛱᛲᛵ));
        }
        if (ᲈᛵᲇᛶ("Orientation") == null) {
            mapArr[0].put("Orientation", ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(0L, this.ᛴᛱᛲᛵ));
        }
        if (ᲈᛵᲇᛶ("LightSource") == null) {
            mapArr[1].put("LightSource", ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(0L, this.ᛴᛱᛲᛵ));
        }
    }

    public final void ᛷᲈᛸᲀ(ᛳᛸᛱᛲ r6) throws Throwable {
        if (ᲁᲈᛳᛸ) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + r6);
        }
        ᲀᛵᛵᲁ(r6);
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        ᛵᛷᲁᛶ r1 = (ᛵᛷᲁᛶ) mapArr[0].get("JpgFromRaw");
        if (r1 != null) {
            ᲇᛸᛵᛶ(new ᲈᛶᛱᛶ(r1.ᛸᛲᛵᲁ), (int) r1.ᲇᛲᛲᛳ, 5);
        }
        ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) mapArr[0].get("ISO");
        ᛵᛷᲁᛶ r2 = (ᛵᛷᲁᛶ) mapArr[1].get("PhotographicSensitivity");
        if (r5 == null || r2 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", r5);
    }

    public final void ᛸᛲᛵᲁ(ᛳᛸᛱᛲ r14) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ᲀᛷᲈᲇ.ᛶᛴᛵᲁ(mediaMetadataRetriever, new ᛱᛷᛱᛶ(r14));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.ᛸᛲᛵᲁ;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(Integer.parseInt(strExtractMetadata), this.ᛴᛱᛲᛵ));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(Integer.parseInt(strExtractMetadata2), this.ᛴᛱᛲᛵ));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(i, this.ᛴᛱᛲᛵ));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    r14.ᲇᛲᛲᛳ(i3);
                    byte[] bArr = new byte[6];
                    if (r14.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, ᲇᛱᲈᛵ)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (r14.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.ᲁᲈᲁᛶ = i5;
                    ᛸᛳᛶᲁ(0, bArr2);
                }
                if (ᲁᲈᛳᛸ) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    public final void ᛸᛳᛱᛷ(ᲈᛶᛱᛶ r9) throws Throwable {
        boolean z = ᲁᲈᛳᛸ;
        if (z) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + r9);
        }
        r9.ᲈᛵᲇᛶ(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        r9.read(bArr);
        r9.read(bArr2);
        r9.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        r9.ᲈᛵᲇᛶ(i - r9.ᲁᲈᲁᛶ);
        r9.read(bArr4);
        ᲇᛸᛵᛶ(new ᲈᛶᛱᛶ(bArr4), i, 5);
        r9.ᲈᛵᲇᛶ(i3 - r9.ᲁᲈᲁᛶ);
        r9.ᛲᛲᛸᲈ = ByteOrder.BIG_ENDIAN;
        int i4 = r9.readInt();
        if (z) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = r9.readUnsignedShort();
            int unsignedShort2 = r9.readUnsignedShort();
            if (unsignedShort == ᲇᛵᲀᛷ.ᛶᛴᛵᲁ) {
                short s = r9.readShort();
                short s2 = r9.readShort();
                ᛵᛷᲁᛶ r4 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(s, this.ᛴᛱᛲᛵ);
                ᛵᛷᲁᛶ r5 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(s2, this.ᛴᛱᛲᛵ);
                HashMap[] mapArr = this.ᛸᛲᛵᲁ;
                mapArr[0].put("ImageLength", r4);
                mapArr[0].put("ImageWidth", r5);
                if (z) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            r9.ᲈᛵᲇᛶ(unsignedShort2);
        }
    }

    public final void ᛸᛳᛶᲁ(int i, byte[] bArr) throws IOException {
        ᛳᛸᛱᛲ r0 = new ᛳᛸᛱᛲ(bArr);
        ᛲᛴᲁᛷ(r0);
        ᲁᛵᲀᛵ(r0, i);
    }

    public final void ᛸᛴᲈᛳ(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z = ᲁᲈᛳᛸ;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ᛵᛷᲁᛶ r1 = (ᛵᛷᲁᛶ) mapArr[i].get("ImageLength");
        ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) mapArr[i].get("ImageWidth");
        ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) mapArr[i2].get("ImageLength");
        ᛵᛷᲁᛶ r6 = (ᛵᛷᲁᛶ) mapArr[i2].get("ImageWidth");
        if (r1 == null || r5 == null) {
            if (z) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (r4 == null || r6 == null) {
            if (z) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i3 = r1.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        int i4 = r5.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        int i5 = r4.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        int i6 = r6.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
        if (i3 >= i5 || i4 >= i6) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void ᲀᛵᛵᲁ(ᛳᛸᛱᛲ r4) throws Throwable {
        ᛲᛴᲁᛷ(r4);
        ᲁᛵᲀᛵ(r4, 0);
        ᲈᛴᛱᲇ(r4, 0);
        ᲈᛴᛱᲇ(r4, 5);
        ᲈᛴᛱᲇ(r4, 4);
        ᛶᛱᛳᛸ();
        if (this.ᲇᛲᛲᛳ == 8) {
            HashMap[] mapArr = this.ᛸᛲᛵᲁ;
            ᛵᛷᲁᛶ r1 = (ᛵᛷᲁᛶ) mapArr[1].get("MakerNote");
            if (r1 != null) {
                ᛳᛸᛱᛲ r2 = new ᛳᛸᛱᛲ(r1.ᛸᛲᛵᲁ);
                r2.ᛲᛲᛸᲈ = this.ᛴᛱᛲᛵ;
                r2.ᲈᛵᲇᛶ(6);
                ᲁᛵᲀᛵ(r2, 9);
                ᛵᛷᲁᛶ r3 = (ᛵᛷᲁᛶ) mapArr[9].get("ColorSpace");
                if (r3 != null) {
                    mapArr[1].put("ColorSpace", r3);
                }
            }
        }
    }

    public final boolean ᲁᛱᲇᛳ(HashMap map) {
        ᛵᛷᲁᛶ r0 = (ᛵᛷᲁᛶ) map.get("ImageLength");
        ᛵᛷᲁᛶ r3 = (ᛵᛷᲁᛶ) map.get("ImageWidth");
        if (r0 == null || r3 == null) {
            return false;
        }
        return r0.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ) <= 512 && r3.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ) <= 512;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0212  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:105:0x0223  */
    /* JADX WARN: Code duplicated, block: B:107:0x022a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0241  */
    /* JADX WARN: Code duplicated, block: B:112:0x024c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x025b  */
    /* JADX WARN: Code duplicated, block: B:116:0x027a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x027c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0292  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0152  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:77:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x017e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01da  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0201  */
    /* JADX WARN: Code duplicated, block: B:98:0x0205  */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x025b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x027c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0152, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01da, please report this as an issue */
    public final void ᲁᛵᲀᛵ(ᛳᛸᛱᛲ r29, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z;
        int i2;
        long j3;
        Integer num;
        int i3;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        int i4;
        Integer numValueOf = Integer.valueOf(r29.ᲁᲈᲁᛶ);
        HashSet hashSet = this.ᲇᛸᛵᛶ;
        hashSet.add(numValueOf);
        short s = r29.readShort();
        boolean z2 = ᲁᲈᛳᛸ;
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s > 0) {
            short s2 = 0;
            while (true) {
                mapArr = this.ᛸᛲᛵᲁ;
                if (s2 >= s) {
                    break;
                }
                int unsignedShort2 = r29.readUnsignedShort();
                int unsignedShort3 = r29.readUnsignedShort();
                int i5 = r29.readInt();
                long j6 = ((long) r29.ᲁᲈᲁᛶ) + 4;
                ᛶᲀᛷᲈ r7 = (ᛶᲀᛷᲈ) ᛵᛸᛵᛴ[i].get(Integer.valueOf(unsignedShort2));
                if (z2) {
                    Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), r7 != null ? r7.ᲈᛵᲇᛶ : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i5)));
                }
                if (r7 != null) {
                    if (unsignedShort3 > 0) {
                        int[] iArr = ᲇᲀᛴᛸ;
                        if (unsignedShort3 < iArr.length) {
                            byte b = r7.ᲇᛲᛲᛳ;
                            if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = r7.ᛸᛲᛵᲁ) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                                if (unsignedShort3 == 7) {
                                    unsignedShort3 = b;
                                }
                                j = j6;
                                j2 = ((long) i5) * ((long) iArr[unsignedShort3]);
                                if (j2 < 0 || j2 > 2147483647L) {
                                    if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i5);
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else if (z2 != 0) {
                                Log.d("ExifInterface", "Skip the tag entry since data format (" + ᲁᛵᛵᛶ[unsignedShort3] + ") is unexpected for tag: " + r7.ᲈᛵᲇᛶ);
                            }
                        }
                        j3 = j;
                        if (z) {
                            if (j2 > 4) {
                                i4 = r29.readInt();
                                if (z2 != 0) {
                                    Log.d("ExifInterface", "seek to data offset: " + i4);
                                }
                                if (this.ᲇᛲᛲᛳ == 7) {
                                    if ("MakerNote".equals(r7.ᲈᛵᲇᛶ)) {
                                        this.ᛸᛳᛱᛷ = i4;
                                    } else if (i != 6 && "ThumbnailImage".equals(r7.ᲈᛵᲇᛶ)) {
                                        this.ᲀᛵᛵᲁ = i4;
                                        this.ᛷᲈᛸᲀ = i5;
                                        ᛵᛷᲁᛶ r6 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(6, this.ᛴᛱᛲᛵ);
                                        ᛵᛷᲁᛶ r9 = ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, this.ᛴᛱᛲᛵ);
                                        ᛵᛷᲁᛶ r10 = ᛵᛷᲁᛶ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, this.ᛴᛱᛲᛵ);
                                        mapArr[4].put("Compression", r6);
                                        mapArr[4].put("JPEGInterchangeFormat", r9);
                                        mapArr[4].put("JPEGInterchangeFormatLength", r10);
                                    }
                                }
                                r29.ᲇᛲᛲᛳ(i4);
                            } else {
                                j3 = j3;
                                unsignedShort2 = unsignedShort2;
                                unsignedShort3 = unsignedShort3;
                            }
                            num = (Integer) ᛵᛱᛲᛴ.get(Integer.valueOf(unsignedShort2));
                            if (z2 != 0) {
                                Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                            }
                            i3 = unsignedShort3;
                            if (num != null) {
                                if (i3 != 3) {
                                    if (i3 == 4) {
                                        j5 = ((long) r29.readInt()) & 4294967295L;
                                    } else if (i3 == 8) {
                                        unsignedShort = r29.readShort();
                                    } else if (i3 != 9 || i3 == 13) {
                                        unsignedShort = r29.readInt();
                                    } else {
                                        j5 = -1;
                                    }
                                    if (z2 != 0) {
                                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                                    }
                                    if (j5 > 0) {
                                        if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                            r29.ᲇᛲᛲᛳ(j5);
                                            ᲁᛵᲀᛵ(r29, num.intValue());
                                        } else if (z2 != 0) {
                                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                        }
                                    } else if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                                    }
                                    r29.ᲇᛲᛲᛳ(j3);
                                } else {
                                    unsignedShort = r29.readUnsignedShort();
                                }
                                j5 = unsignedShort;
                                if (z2 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                                }
                                if (j5 > 0) {
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        r29.ᲇᛲᛲᛳ(j5);
                                        ᲁᛵᲀᛵ(r29, num.intValue());
                                    } else if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                } else if (z2 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                                }
                                r29.ᲇᛲᛲᛳ(j3);
                            } else {
                                j4 = j3;
                                int i6 = r29.ᲁᲈᲁᛶ + this.ᲁᲈᲁᛶ;
                                byte[] bArr = new byte[(int) j2];
                                r29.readFully(bArr);
                                ᛵᛷᲁᛶ r15 = new ᛵᛷᲁᛶ(i6, bArr, i3, i5);
                                HashMap map = mapArr[i];
                                str = r7.ᲈᛵᲇᛶ;
                                map.put(str, r15);
                                if ("DNGVersion".equals(str)) {
                                    this.ᲇᛲᛲᛳ = 3;
                                }
                                if (((!"Make".equals(str) || "Model".equals(str)) && r15.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ).contains("PENTAX")) || ("Compression".equals(str) && r15.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ) == 65535)) {
                                    this.ᲇᛲᛲᛳ = 8;
                                }
                                if (r29.ᲁᲈᲁᛶ != j4) {
                                    r29.ᲇᛲᛲᛳ(j4);
                                }
                            }
                        } else {
                            r29.ᲇᛲᛲᛳ(j3);
                        }
                        s2 = (short) (s2 + 1);
                        s = s;
                        z2 = z2;
                    }
                    j = j6;
                    if (z2 != 0) {
                        Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                    j2 = 0;
                    z = false;
                    j3 = j;
                    if (z) {
                        r29.ᲇᛲᛲᛳ(j3);
                    } else {
                        if (j2 > 4) {
                            i4 = r29.readInt();
                            if (z2 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i4);
                            }
                            if (this.ᲇᛲᛲᛳ == 7) {
                                if ("MakerNote".equals(r7.ᲈᛵᲇᛶ)) {
                                    this.ᛸᛳᛱᛷ = i4;
                                } else if (i != 6) {
                                }
                            }
                            r29.ᲇᛲᛲᛳ(i4);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            unsignedShort3 = unsignedShort3;
                        }
                        num = (Integer) ᛵᛱᛲᛴ.get(Integer.valueOf(unsignedShort2));
                        if (z2 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        i3 = unsignedShort3;
                        if (num != null) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    j5 = ((long) r29.readInt()) & 4294967295L;
                                } else if (i3 == 8) {
                                    if (i3 != 9) {
                                    }
                                    unsignedShort = r29.readInt();
                                } else {
                                    unsignedShort = r29.readShort();
                                }
                                if (z2 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                                }
                                if (j5 > 0) {
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        r29.ᲇᛲᛲᛳ(j5);
                                        ᲁᛵᲀᛵ(r29, num.intValue());
                                    } else if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                } else if (z2 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                                }
                                r29.ᲇᛲᛲᛳ(j3);
                            } else {
                                unsignedShort = r29.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                            }
                            if (j5 > 0) {
                                if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                    r29.ᲇᛲᛲᛳ(j5);
                                    ᲁᛵᲀᛵ(r29, num.intValue());
                                } else if (z2 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                }
                            } else if (z2 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                            }
                            r29.ᲇᛲᛲᛳ(j3);
                        } else {
                            j4 = j3;
                            int i7 = r29.ᲁᲈᲁᛶ + this.ᲁᲈᲁᛶ;
                            byte[] bArr2 = new byte[(int) j2];
                            r29.readFully(bArr2);
                            ᛵᛷᲁᛶ r16 = new ᛵᛷᲁᛶ(i7, bArr2, i3, i5);
                            HashMap map2 = mapArr[i];
                            str = r7.ᲈᛵᲇᛶ;
                            map2.put(str, r16);
                            if ("DNGVersion".equals(str)) {
                                this.ᲇᛲᛲᛳ = 3;
                            }
                            if (!"Make".equals(str)) {
                            }
                            this.ᲇᛲᛲᛳ = 8;
                            if (r29.ᲁᲈᲁᛶ != j4) {
                                r29.ᲇᛲᛲᛳ(j4);
                            }
                        }
                    }
                    s2 = (short) (s2 + 1);
                    s = s;
                    z2 = z2;
                } else if (z2) {
                    Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
                }
                j = j6;
                j2 = 0;
                z = false;
                j3 = j;
                if (z) {
                    r29.ᲇᛲᛲᛳ(j3);
                } else {
                    if (j2 > 4) {
                        i4 = r29.readInt();
                        if (z2 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i4);
                        }
                        if (this.ᲇᛲᛲᛳ == 7) {
                            if ("MakerNote".equals(r7.ᲈᛵᲇᛶ)) {
                                this.ᛸᛳᛱᛷ = i4;
                            } else if (i != 6) {
                            }
                        }
                        r29.ᲇᛲᛲᛳ(i4);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        unsignedShort3 = unsignedShort3;
                    }
                    num = (Integer) ᛵᛱᛲᛴ.get(Integer.valueOf(unsignedShort2));
                    if (z2 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    i3 = unsignedShort3;
                    if (num != null) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                j5 = ((long) r29.readInt()) & 4294967295L;
                            } else if (i3 == 8) {
                                if (i3 != 9) {
                                }
                                unsignedShort = r29.readInt();
                            } else {
                                unsignedShort = r29.readShort();
                            }
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                            }
                            if (j5 > 0) {
                                if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                    r29.ᲇᛲᛲᛳ(j5);
                                    ᲁᛵᲀᛵ(r29, num.intValue());
                                } else if (z2 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                }
                            } else if (z2 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                            }
                            r29.ᲇᛲᛲᛳ(j3);
                        } else {
                            unsignedShort = r29.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z2 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), r7.ᲈᛵᲇᛶ));
                        }
                        if (j5 > 0) {
                            if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                r29.ᲇᛲᛲᛳ(j5);
                                ᲁᛵᲀᛵ(r29, num.intValue());
                            } else if (z2 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                            }
                        } else if (z2 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j5);
                        }
                        r29.ᲇᛲᛲᛳ(j3);
                    } else {
                        j4 = j3;
                        int i8 = r29.ᲁᲈᲁᛶ + this.ᲁᲈᲁᛶ;
                        byte[] bArr3 = new byte[(int) j2];
                        r29.readFully(bArr3);
                        ᛵᛷᲁᛶ r17 = new ᛵᛷᲁᛶ(i8, bArr3, i3, i5);
                        HashMap map3 = mapArr[i];
                        str = r7.ᲈᛵᲇᛶ;
                        map3.put(str, r17);
                        if ("DNGVersion".equals(str)) {
                            this.ᲇᛲᛲᛳ = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.ᲇᛲᛲᛳ = 8;
                        if (r29.ᲁᲈᲁᛶ != j4) {
                            r29.ᲇᛲᛲᛳ(j4);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                s = s;
                z2 = z2;
            }
            boolean z3 = z2;
            int i9 = r29.readInt();
            if (z3) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i9)));
            }
            long j7 = i9;
            if (j7 <= 0) {
                if (z3) {
                    Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i9);
                    return;
                }
                return;
            }
            if (hashSet.contains(Integer.valueOf(i9))) {
                if (z3) {
                    Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i9);
                    return;
                }
                return;
            }
            r29.ᲇᛲᛲᛳ(j7);
            if (mapArr[4].isEmpty()) {
                ᲁᛵᲀᛵ(r29, 4);
            } else if (mapArr[5].isEmpty()) {
                ᲁᛵᲀᛵ(r29, 5);
            }
        }
    }

    public final void ᲁᲈᛳᛸ(ᲈᛶᛱᛶ r6) throws Throwable {
        if (ᲁᲈᛳᛸ) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + r6);
        }
        r6.ᛲᛲᛸᲈ = ByteOrder.LITTLE_ENDIAN;
        r6.ᲈᛵᲇᛶ(ᲇᲈᛷᲈ.length);
        int i = r6.readInt() + 8;
        byte[] bArr = ᛳᲈᲁᛲ;
        r6.ᲈᛵᲇᛶ(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (r6.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = r6.readInt();
                int i3 = length + 8;
                if (Arrays.equals(ᛲᲀᛳᛶ, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (r6.read(bArr3) == i2) {
                        this.ᲁᲈᲁᛶ = i3;
                        ᛸᛳᛶᲁ(0, bArr3);
                        ᛵᲇᛴᲇ(new ᲈᛶᛱᛶ(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ᲁᛲᲇᛳ.ᲇᛲᛲᛳ(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                r6.ᲈᛵᲇᛶ(i2);
            } catch (EOFException unused) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void ᲁᲈᲁᛶ(ᲈᛶᛱᛶ r6) throws Throwable {
        if (ᲁᲈᛳᛸ) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + r6);
        }
        r6.ᛲᛲᛸᲈ = ByteOrder.BIG_ENDIAN;
        byte[] bArr = ᛵᲇᛴᲇ;
        r6.ᲈᛵᲇᛶ(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = r6.readInt();
                byte[] bArr2 = new byte[4];
                if (r6.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, ᲈᛴᛱᲇ)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, ᛶᛱᛳᛸ)) {
                    return;
                }
                if (Arrays.equals(bArr2, ᛸᛴᲈᛳ)) {
                    byte[] bArr3 = new byte[i];
                    if (r6.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ᲁᛲᲇᛳ.ᲇᛲᛲᛳ(bArr2));
                    }
                    int i3 = r6.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.ᲁᲈᲁᛶ = i2;
                        ᛸᛳᛶᲁ(0, bArr3);
                        ᛶᛱᛳᛸ();
                        ᛵᲇᛴᲇ(new ᲈᛶᛱᛶ(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                r6.ᲈᛵᲇᛶ(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final ᛵᛷᲁᛶ ᲇᛲᛲᛳ(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (ᲁᲈᛳᛸ) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < ᲀᲈᛳᲁ.length; i++) {
            ᛵᛷᲁᛶ r1 = (ᛵᛷᲁᛶ) this.ᛸᛲᛵᲁ[i].get(str);
            if (r1 != null) {
                return r1;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d A[LOOP:2: B:64:0x0134->B:68:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0180 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void ᲇᛸᛵᛶ(yyds.ᲈᛶᛱᛶ r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲈᛱᛳ.ᲇᛸᛵᛶ(yyds.ᲈᛶᛱᛶ, int, int):void");
    }

    public final void ᲇᲈᛱᛵ() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.ᛸᛲᛵᲁ;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("The size of tag group[", i, "]: ");
            sb.append(mapArr[i].size());
            Log.d("ExifInterface", sb.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + r4.toString() + ", tagValue: '" + r4.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ) + "'");
            }
            i++;
        }
    }

    public final void ᲈᛴᛱᲇ(ᛳᛸᛱᛲ r12, int i) throws Throwable {
        ᛵᛷᲁᛶ r1;
        ᛵᛷᲁᛶ r11;
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        ᛵᛷᲁᛶ r2 = (ᛵᛷᲁᛶ) mapArr[i].get("DefaultCropSize");
        ᛵᛷᲁᛶ r3 = (ᛵᛷᲁᛶ) mapArr[i].get("SensorTopBorder");
        ᛵᛷᲁᛶ r4 = (ᛵᛷᲁᛶ) mapArr[i].get("SensorLeftBorder");
        ᛵᛷᲁᛶ r5 = (ᛵᛷᲁᛶ) mapArr[i].get("SensorBottomBorder");
        ᛵᛷᲁᛶ r6 = (ᛵᛷᲁᛶ) mapArr[i].get("SensorRightBorder");
        if (r2 != null) {
            int i2 = r2.ᛶᛴᛵᲁ;
            ByteOrder byteOrder = this.ᛴᛱᛲᛵ;
            if (i2 == 5) {
                ᲈᛴᛲᛱ[] r13 = (ᲈᛴᛲᛱ[]) r2.ᛲᛲᛸᲈ(byteOrder);
                if (r13 == null || r13.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(r13));
                    return;
                }
                r1 = ᛵᛷᲁᛶ.ᲈᛵᲇᛶ(r13[0], this.ᛴᛱᛲᛵ);
                r11 = ᛵᛷᲁᛶ.ᲈᛵᲇᛶ(r13[1], this.ᛴᛱᛲᛵ);
            } else {
                int[] iArr = (int[]) r2.ᛲᛲᛸᲈ(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                r1 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(iArr[0], this.ᛴᛱᛲᛵ);
                r11 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(iArr[1], this.ᛴᛱᛲᛵ);
            }
            mapArr[i].put("ImageWidth", r1);
            mapArr[i].put("ImageLength", r11);
            return;
        }
        if (r3 != null && r4 != null && r5 != null && r6 != null) {
            int i3 = r3.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            int i4 = r5.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            int i5 = r6.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            int i6 = r4.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            if (i4 <= i3 || i5 <= i6) {
                return;
            }
            ᛵᛷᲁᛶ r14 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(i4 - i3, this.ᛴᛱᛲᛵ);
            ᛵᛷᲁᛶ r15 = ᛵᛷᲁᛶ.ᲇᛲᛲᛳ(i5 - i6, this.ᛴᛱᛲᛵ);
            mapArr[i].put("ImageLength", r14);
            mapArr[i].put("ImageWidth", r15);
            return;
        }
        ᛵᛷᲁᛶ r7 = (ᛵᛷᲁᛶ) mapArr[i].get("ImageLength");
        ᛵᛷᲁᛶ r8 = (ᛵᛷᲁᛶ) mapArr[i].get("ImageWidth");
        if (r7 == null || r8 == null) {
            ᛵᛷᲁᛶ r9 = (ᛵᛷᲁᛶ) mapArr[i].get("JPEGInterchangeFormat");
            ᛵᛷᲁᛶ r0 = (ᛵᛷᲁᛶ) mapArr[i].get("JPEGInterchangeFormatLength");
            if (r9 == null || r0 == null) {
                return;
            }
            int i7 = r9.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            int i8 = r9.ᲇᛸᛵᛶ(this.ᛴᛱᛲᛵ);
            r12.ᲇᛲᛲᛳ(i7);
            byte[] bArr = new byte[i8];
            r12.read(bArr);
            ᲇᛸᛵᛶ(new ᲈᛶᛱᛶ(bArr), i7, i);
        }
    }

    public final String ᲈᛵᲇᛶ(String str) {
        ᛵᛷᲁᛶ r0 = ᲇᛲᛲᛳ(str);
        if (r0 != null) {
            int i = r0.ᛶᛴᛵᲁ;
            if (!ᛷᲀᛴᛱ.contains(str)) {
                return r0.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                ᲈᛴᛲᛱ[] r4 = (ᲈᛴᛲᛱ[]) r0.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ);
                if (r4 == null || r4.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(r4));
                    return null;
                }
                ᲈᛴᛲᛱ r5 = r4[0];
                Integer numValueOf = Integer.valueOf((int) (r5.ᛶᛴᛵᲁ / r5.ᲈᛵᲇᛶ));
                ᲈᛴᛲᛱ r1 = r4[1];
                Integer numValueOf2 = Integer.valueOf((int) (r1.ᛶᛴᛵᲁ / r1.ᲈᛵᲇᛶ));
                ᲈᛴᛲᛱ r6 = r4[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (r6.ᛶᛴᛵᲁ / r6.ᲈᛵᲇᛶ)));
            }
            try {
                return Double.toString(r0.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final void ᲈᛶᛱᛳ(String str, int i, String str2) {
        HashMap[] mapArr = this.ᛸᛲᛵᲁ;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }
}
