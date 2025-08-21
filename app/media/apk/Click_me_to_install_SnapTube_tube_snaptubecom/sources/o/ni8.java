package o;

import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Parcel;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.recyclerview.widget.k;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public abstract class ni8 {
    public static final int a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final byte[] f;
    public static final Pattern g;
    public static final Pattern h;
    public static final Pattern i;
    public static final Pattern j;
    public static HashMap k;
    public static final String[] l;
    public static final String[] m;
    public static final int[] n;

    /* renamed from: o  reason: collision with root package name */
    public static final int[] f610o;

    /* loaded from: classes2.dex */
    public class a implements nq8 {
        @Override // o.nq8
        public /* synthetic */ void i(Format format) {
            fq8.f(this, format);
        }

        @Override // o.nq8
        public /* synthetic */ void l(ne1 ne1Var) {
            fq8.e(this, ne1Var);
        }

        @Override // o.nq8
        public /* synthetic */ void onDroppedFrames(int i, long j) {
            fq8.a(this, i, j);
        }

        @Override // o.nq8
        public /* synthetic */ void onRenderedFirstFrame(Surface surface) {
            fq8.b(this, surface);
        }

        @Override // o.nq8
        public /* synthetic */ void onVideoDecoderInitialized(String str, long j, long j2) {
            fq8.c(this, str, j, j2);
        }

        @Override // o.nq8
        public /* synthetic */ void onVideoSizeChanged(int i, int i2, int i3, float f) {
            fq8.g(this, i, i2, i3, f);
        }

        @Override // o.nq8
        public /* synthetic */ void u(ne1 ne1Var) {
            fq8.d(this, ne1Var);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements com.google.android.exoplayer2.audio.a {
        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void b(ne1 ne1Var) {
            uw.c(this, ne1Var);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void k(ne1 ne1Var) {
            uw.b(this, ne1Var);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void onAudioDecoderInitialized(String str, long j, long j2) {
            uw.a(this, str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void onAudioSessionId(int i) {
            uw.e(this, i);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void onAudioSinkUnderrun(int i, long j, long j2) {
            uw.f(this, i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public /* synthetic */ void x(Format format) {
            uw.d(this, format);
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i2;
        f = new byte[0];
        g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        i = Pattern.compile("%([A-Fa-f0-9]{2})");
        j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f610o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 196, 195, Sdk.SDKError.Reason.AD_CONSUMED_VALUE, Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE, Token.DOTDOT, Token.TO_DOUBLE, Token.ARRAYCOMP, Token.SET, 140, Token.USE_STACK, 130, 133, 168, 175, Token.YIELD_STAR, Token.DEBUGGER, Context.VERSION_1_8, 179, 186, PsExtractor.PRIVATE_STREAM_1, ExtractException.ERR_LOGIN_REQUIRED_UPPER, PsExtractor.AUDIO_STREAM, 201, Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, Token.ARROW, Token.COMMENT, Token.SET_REF_OP, 136, 129, 134, Token.DOTQUERY, Token.XMLATTR, Token.SETCONSTVAR, Token.LET, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, Token.LOCAL_BLOCK, 135, 128, Token.XMLEND, Token.XML, Token.CONST, Token.SETCONST, 177, 182, 191, 184, 173, Context.VERSION_1_7, Token.GENEXPR, Token.METHOD, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE, 200, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 211, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, Token.LAST_TOKEN, 178, 181, 188, 187, 150, Token.COLONCOLON, Token.GET, Token.LETEXPR, 138, Token.SETELEM_OP, 132, 131, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 194, 197, Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, Sdk.SDKError.Reason.AD_IS_LOADING_VALUE, 230, 225, 232, 239, k.e.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    public static String A(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static long A0(String str) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        Matcher matcher = h.matcher(str);
        if (matcher.matches()) {
            boolean isEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
            String group = matcher.group(3);
            double d7 = 0.0d;
            if (group != null) {
                d2 = Double.parseDouble(group) * 3.1556908E7d;
            } else {
                d2 = 0.0d;
            }
            String group2 = matcher.group(5);
            if (group2 != null) {
                d3 = Double.parseDouble(group2) * 2629739.0d;
            } else {
                d3 = 0.0d;
            }
            double d8 = d2 + d3;
            String group3 = matcher.group(7);
            if (group3 != null) {
                d4 = Double.parseDouble(group3) * 86400.0d;
            } else {
                d4 = 0.0d;
            }
            double d9 = d8 + d4;
            String group4 = matcher.group(10);
            if (group4 != null) {
                d5 = Double.parseDouble(group4) * 3600.0d;
            } else {
                d5 = 0.0d;
            }
            double d10 = d9 + d5;
            String group5 = matcher.group(12);
            if (group5 != null) {
                d6 = Double.parseDouble(group5) * 60.0d;
            } else {
                d6 = 0.0d;
            }
            double d11 = d10 + d6;
            String group6 = matcher.group(14);
            if (group6 != null) {
                d7 = Double.parseDouble(group6);
            }
            long j2 = (long) ((d11 + d7) * 1000.0d);
            if (isEmpty) {
                return -j2;
            }
            return j2;
        }
        return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
    }

    public static String B(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    public static boolean B0(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static String C(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, Charset.forName("UTF-8"));
    }

    public static void C0(List list, int i2, int i3) {
        if (i2 >= 0 && i3 <= list.size() && i2 <= i3) {
            if (i2 != i3) {
                list.subList(i2, i3).clear();
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public static int D(int i2) {
        switch (i2) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE;
            case 5:
                return Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i3 = a;
                if (i3 < 23 && i3 < 21) {
                    return 0;
                }
                return 6396;
            default:
                return 0;
        }
    }

    public static long D0(long j2, i17 i17Var, long j3, long j4) {
        boolean z;
        if (i17.c.equals(i17Var)) {
            return j2;
        }
        long N0 = N0(j2, i17Var.a, Long.MIN_VALUE);
        long d2 = d(j2, i17Var.b, Long.MAX_VALUE);
        boolean z2 = false;
        if (N0 <= j3 && j3 <= d2) {
            z = true;
        } else {
            z = false;
        }
        if (N0 <= j4 && j4 <= d2) {
            z2 = true;
        }
        if (z && z2) {
            if (Math.abs(j3 - j2) <= Math.abs(j4 - j2)) {
                return j3;
            }
            return j4;
        } else if (z) {
            return j3;
        } else {
            if (z2) {
                return j4;
            }
            return N0;
        }
    }

    public static byte[] E(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) ((Character.digit(str.charAt(i3), 16) << 4) + Character.digit(str.charAt(i3 + 1), 16));
        }
        return bArr;
    }

    public static long E0(long j2, long j3, long j4) {
        int i2 = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
        if (i2 >= 0 && j4 % j3 == 0) {
            return j2 / (j4 / j3);
        }
        if (i2 < 0 && j3 % j4 == 0) {
            return j2 * (j3 / j4);
        }
        return (long) (j2 * (j3 / j4));
    }

    public static String F(String str, int i2) {
        String[] L0 = L0(str);
        if (L0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : L0) {
            if (i2 == ys4.j(str2)) {
                if (sb.length() > 0) {
                    sb.append(RequestTimeModel.DELIMITER);
                }
                sb.append(str2);
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.toString();
    }

    public static long[] F0(List list, long j2, long j3) {
        int size = list.size();
        long[] jArr = new long[size];
        int i2 = 0;
        int i3 = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
        if (i3 >= 0 && j3 % j2 == 0) {
            long j4 = j3 / j2;
            while (i2 < size) {
                jArr[i2] = ((Long) list.get(i2)).longValue() / j4;
                i2++;
            }
        } else if (i3 < 0 && j2 % j3 == 0) {
            long j5 = j2 / j3;
            while (i2 < size) {
                jArr[i2] = ((Long) list.get(i2)).longValue() * j5;
                i2++;
            }
        } else {
            double d2 = j2 / j3;
            while (i2 < size) {
                jArr[i2] = (long) (((Long) list.get(i2)).longValue() * d2);
                i2++;
            }
        }
        return jArr;
    }

    public static String G(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < objArr.length; i2++) {
            sb.append(objArr[i2].getClass().getSimpleName());
            if (i2 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public static void G0(long[] jArr, long j2, long j3) {
        int i2 = 0;
        int i3 = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
        if (i3 >= 0 && j3 % j2 == 0) {
            long j4 = j3 / j2;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] / j4;
                i2++;
            }
        } else if (i3 < 0 && j2 % j3 == 0) {
            long j5 = j2 / j3;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] * j5;
                i2++;
            }
        } else {
            double d2 = j2 / j3;
            while (i2 < jArr.length) {
                jArr[i2] = (long) (jArr[i2] * d2);
                i2++;
            }
        }
    }

    public static String H(android.content.Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE)) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return S0(networkCountryIso);
            }
        }
        return S0(Locale.getDefault().getCountry());
    }

    public static void H0(Throwable th) {
        I0(th);
    }

    public static Point I(android.content.Context context) {
        return J(context, ((WindowManager) context.getSystemService("window")).getDefaultDisplay());
    }

    public static Point J(android.content.Context context, Display display) {
        String c0;
        int i2 = a;
        if (i2 <= 29 && display.getDisplayId() == 0 && o0(context)) {
            if ("Sony".equals(c) && d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
            if (i2 < 28) {
                c0 = c0("sys.display-size");
            } else {
                c0 = c0("vendor.display-size");
            }
            if (!TextUtils.isEmpty(c0)) {
                try {
                    String[] J0 = J0(c0.trim(), SnapAdConstants.KEY_X);
                    if (J0.length == 2) {
                        int parseInt = Integer.parseInt(J0[0]);
                        int parseInt2 = Integer.parseInt(J0[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                ga4.c("Util", "Invalid display size: " + c0);
            }
        }
        Point point = new Point();
        int i3 = a;
        if (i3 >= 23) {
            M(display, point);
        } else if (i3 >= 17) {
            L(display, point);
        } else {
            K(display, point);
        }
        return point;
    }

    public static String[] J0(String str, String str2) {
        return str.split(str2, -1);
    }

    public static void K(Display display, Point point) {
        display.getSize(point);
    }

    public static String[] K0(String str, String str2) {
        return str.split(str2, 2);
    }

    public static void L(Display display, Point point) {
        display.getRealSize(point);
    }

    public static String[] L0(String str) {
        if (TextUtils.isEmpty(str)) {
            return new String[0];
        }
        return J0(str.trim(), "(\\s*,\\s*)");
    }

    public static void M(Display display, Point point) {
        Display.Mode mode;
        int physicalWidth;
        int physicalHeight;
        mode = display.getMode();
        physicalWidth = mode.getPhysicalWidth();
        point.x = physicalWidth;
        physicalHeight = mode.getPhysicalHeight();
        point.y = physicalHeight;
    }

    public static ComponentName M0(android.content.Context context, Intent intent) {
        ComponentName startForegroundService;
        if (a >= 26) {
            startForegroundService = context.startForegroundService(intent);
            return startForegroundService;
        }
        return context.startService(intent);
    }

    public static String N(Locale locale) {
        if (a >= 21) {
            return O(locale);
        }
        return locale.toString();
    }

    public static long N0(long j2, long j3, long j4) {
        long j5 = j2 - j3;
        if (((j2 ^ j5) & (j3 ^ j2)) < 0) {
            return j4;
        }
        return j5;
    }

    public static String O(Locale locale) {
        return locale.toLanguageTag();
    }

    public static int[] O0(List list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) list.get(i2)).intValue();
        }
        return iArr;
    }

    public static Looper P() {
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            return Looper.getMainLooper();
        }
        return myLooper;
    }

    public static long P0(int i2, int i3) {
        return R0(i3) | (R0(i2) << 32);
    }

    public static long Q(long j2, float f2) {
        if (f2 == 1.0f) {
            return j2;
        }
        return Math.round(j2 * f2);
    }

    public static String Q0(String str) {
        if (str != null) {
            return str.toLowerCase(Locale.US);
        }
        return str;
    }

    public static int R(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return 9;
        }
    }

    public static long R0(int i2) {
        return i2 & 4294967295L;
    }

    public static int S(android.content.Context context) {
        ConnectivityManager connectivityManager;
        int i2 = 0;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i2 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type != 1) {
                        if (type != 4 && type != 5) {
                            if (type == 6) {
                                return 5;
                            }
                            if (type != 9) {
                                return 8;
                            }
                            return 7;
                        }
                    } else {
                        return 2;
                    }
                }
                return R(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i2;
    }

    public static String S0(String str) {
        if (str != null) {
            return str.toUpperCase(Locale.US);
        }
        return str;
    }

    public static int T(int i2) {
        if (i2 != 8) {
            if (i2 != 16) {
                if (i2 != 24) {
                    if (i2 != 32) {
                        return 0;
                    }
                    return 805306368;
                }
                return 536870912;
            }
            return 2;
        }
        return 3;
    }

    public static String T0(String str) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (str.charAt(i4) == '%') {
                i3++;
            }
        }
        if (i3 == 0) {
            return str;
        }
        int i5 = length - (i3 * 2);
        StringBuilder sb = new StringBuilder(i5);
        Matcher matcher = i.matcher(str);
        while (i3 > 0 && matcher.find()) {
            sb.append((CharSequence) str, i2, matcher.start());
            sb.append((char) Integer.parseInt(matcher.group(1), 16));
            i2 = matcher.end();
            i3--;
        }
        if (i2 < length) {
            sb.append((CharSequence) str, i2, length);
        }
        if (sb.length() != i5) {
            return null;
        }
        return sb.toString();
    }

    public static int U(int i2, int i3) {
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 268435456) {
                        if (i2 != 536870912) {
                            if (i2 != 805306368) {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            return i3 * 3;
                        }
                    }
                }
                return i3 * 4;
            }
            return i3;
        }
        return i3 * 2;
    }

    public static void U0(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    public static long V(long j2, float f2) {
        if (f2 == 1.0f) {
            return j2;
        }
        return Math.round(j2 / f2);
    }

    public static RendererCapabilities[] W(jh6 jh6Var) {
        Renderer[] a2 = jh6Var.a(new Handler(), new a(), new b(), new zz7() { // from class: o.ji8
            @Override // o.zz7
            public final void onCues(List list) {
                ni8.p0(list);
            }
        }, new ms4() { // from class: o.ki8
            @Override // o.ms4
            public final void c(Metadata metadata) {
                ni8.q0(metadata);
            }
        }, null);
        RendererCapabilities[] rendererCapabilitiesArr = new RendererCapabilities[a2.length];
        for (int i2 = 0; i2 < a2.length; i2++) {
            rendererCapabilitiesArr[i2] = a2[i2].getCapabilities();
        }
        return rendererCapabilitiesArr;
    }

    public static int X(int i2) {
        if (i2 != 13) {
            switch (i2) {
                case 2:
                    return 0;
                case 3:
                    return 8;
                case 4:
                    return 4;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    return 5;
                case 6:
                    return 2;
                default:
                    return 3;
            }
        }
        return 1;
    }

    public static String Y(StringBuilder sb, Formatter formatter, long j2) {
        if (j2 == C.TIME_UNSET) {
            j2 = 0;
        }
        long j3 = (j2 + 500) / 1000;
        long j4 = j3 % 60;
        long j5 = (j3 / 60) % 60;
        long j6 = j3 / 3600;
        sb.setLength(0);
        if (j6 > 0) {
            return formatter.format("%d:%02d:%02d", Long.valueOf(j6), Long.valueOf(j5), Long.valueOf(j4)).toString();
        }
        return formatter.format("%02d:%02d", Long.valueOf(j5), Long.valueOf(j4)).toString();
    }

    public static String[] Z() {
        String[] a0 = a0();
        for (int i2 = 0; i2 < a0.length; i2++) {
            a0[i2] = u0(a0[i2]);
        }
        return a0;
    }

    public static String[] a0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return a >= 24 ? b0(configuration) : new String[]{N(configuration.locale)};
    }

    public static String[] b0(Configuration configuration) {
        LocaleList locales;
        String languageTags;
        locales = configuration.getLocales();
        languageTags = locales.toLanguageTags();
        return J0(languageTags, RequestTimeModel.DELIMITER);
    }

    public static String c0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(cls, str);
        } catch (Exception e2) {
            ga4.d("Util", "Failed to read system property " + str, e2);
            return null;
        }
    }

    public static long d(long j2, long j3, long j4) {
        long j5 = j2 + j3;
        if (((j2 ^ j5) & (j3 ^ j5)) < 0) {
            return j4;
        }
        return j5;
    }

    public static String d0(int i2) {
        switch (i2) {
            case 0:
                return "default";
            case 1:
                return MimeTypes.BASE_TYPE_AUDIO;
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return TtmlNode.TAG_METADATA;
            case 5:
                return "camera motion";
            case 6:
                return "none";
            default:
                if (i2 >= 10000) {
                    return "custom (" + i2 + ")";
                }
                return "?";
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    public static String e0(android.content.Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + "/" + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.11.8";
    }

    public static int f(List list, Comparable comparable, boolean z, boolean z2) {
        int i2;
        int i3;
        int binarySearch = Collections.binarySearch(list, comparable);
        if (binarySearch < 0) {
            i3 = ~binarySearch;
        } else {
            int size = list.size();
            while (true) {
                i2 = binarySearch + 1;
                if (i2 >= size || ((Comparable) list.get(i2)).compareTo(comparable) != 0) {
                    break;
                }
                binarySearch = i2;
            }
            if (z) {
                i3 = binarySearch;
            } else {
                i3 = i2;
            }
        }
        if (z2) {
            return Math.min(list.size() - 1, i3);
        }
        return i3;
    }

    public static byte[] f0(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    public static int g(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            i3 = ~binarySearch;
        } else {
            while (true) {
                i2 = binarySearch + 1;
                if (i2 >= jArr.length || jArr[i2] != j2) {
                    break;
                }
                binarySearch = i2;
            }
            if (z) {
                i3 = binarySearch;
            } else {
                i3 = i2;
            }
        }
        if (z2) {
            return Math.min(jArr.length - 1, i3);
        }
        return i3;
    }

    public static int g0(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return 3;
        }
        return i0(path);
    }

    public static int h(List list, Comparable comparable, boolean z, boolean z2) {
        int i2;
        int i3;
        int binarySearch = Collections.binarySearch(list, comparable);
        if (binarySearch < 0) {
            i3 = -(binarySearch + 2);
        } else {
            while (true) {
                i2 = binarySearch - 1;
                if (i2 < 0 || ((Comparable) list.get(i2)).compareTo(comparable) != 0) {
                    break;
                }
                binarySearch = i2;
            }
            if (z) {
                i3 = binarySearch;
            } else {
                i3 = i2;
            }
        }
        if (z2) {
            return Math.max(0, i3);
        }
        return i3;
    }

    public static int h0(Uri uri, String str) {
        if (TextUtils.isEmpty(str)) {
            return g0(uri);
        }
        return i0("." + str);
    }

    public static int i(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int binarySearch = Arrays.binarySearch(jArr, j2);
        if (binarySearch < 0) {
            i3 = -(binarySearch + 2);
        } else {
            while (true) {
                i2 = binarySearch - 1;
                if (i2 < 0 || jArr[i2] != j2) {
                    break;
                }
                binarySearch = i2;
            }
            if (z) {
                i3 = binarySearch;
            } else {
                i3 = i2;
            }
        }
        if (z2) {
            return Math.max(0, i3);
        }
        return i3;
    }

    public static int i0(String str) {
        String Q0 = Q0(str);
        if (Q0.endsWith(".mpd")) {
            return 0;
        }
        if (Q0.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = j.matcher(Q0);
        if (matcher.matches()) {
            String group = matcher.group(2);
            if (group != null) {
                if (group.contains("format=mpd-time-csf")) {
                    return 0;
                }
                if (group.contains("format=m3u8-aapl")) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        return 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j0(o.em5 r4, o.em5 r5, java.util.zip.Inflater r6) {
        /*
            int r0 = r4.a()
            r1 = 0
            if (r0 > 0) goto L8
            return r1
        L8:
            byte[] r0 = r5.a
            int r2 = r0.length
            int r3 = r4.a()
            if (r2 >= r3) goto L19
            int r0 = r4.a()
            int r0 = r0 * 2
            byte[] r0 = new byte[r0]
        L19:
            if (r6 != 0) goto L20
            java.util.zip.Inflater r6 = new java.util.zip.Inflater
            r6.<init>()
        L20:
            byte[] r2 = r4.a
            int r3 = r4.c()
            int r4 = r4.a()
            r6.setInput(r2, r3, r4)
            r4 = 0
        L2e:
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r2 = r2 - r4
            int r2 = r6.inflate(r0, r4, r2)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r4 = r4 + r2
            boolean r2 = r6.finished()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 == 0) goto L45
            r5.K(r0, r4)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            r6.reset()
            r4 = 1
            return r4
        L43:
            r4 = move-exception
            goto L61
        L45:
            boolean r2 = r6.needsDictionary()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 != 0) goto L5d
            boolean r2 = r6.needsInput()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 == 0) goto L52
            goto L5d
        L52:
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r4 != r2) goto L2e
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r2 = r2 * 2
            byte[] r0 = java.util.Arrays.copyOf(r0, r2)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            goto L2e
        L5d:
            r6.reset()
            return r1
        L61:
            r6.reset()
            throw r4
        L65:
            r6.reset()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ni8.j0(o.em5, o.em5, java.util.zip.Inflater):boolean");
    }

    public static boolean k0(int i2) {
        if (i2 != 536870912 && i2 != 805306368 && i2 != 4) {
            return false;
        }
        return true;
    }

    public static int l(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    public static boolean l0(int i2) {
        if (i2 != 3 && i2 != 2 && i2 != 268435456 && i2 != 536870912 && i2 != 805306368 && i2 != 4) {
            return false;
        }
        return true;
    }

    public static long m(long j2, long j3) {
        return ((j2 + j3) - 1) / j3;
    }

    public static boolean m0(int i2) {
        if (i2 != 10 && i2 != 13) {
            return false;
        }
        return true;
    }

    public static void n(com.google.android.exoplayer2.upstream.a aVar) {
        if (aVar != null) {
            try {
                aVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean n0(Uri uri) {
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
            return false;
        }
        return true;
    }

    public static void o(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean o0(android.content.Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return true;
        }
        return false;
    }

    public static int p(long j2, long j3) {
        int i2 = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
        if (i2 < 0) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        return 1;
    }

    public static float q(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    public static int r(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    public static /* synthetic */ Thread r0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static long s(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    public static String s0(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = m;
            if (i2 < strArr.length) {
                if (str.startsWith(strArr[i2])) {
                    return strArr[i2 + 1] + str.substring(strArr[i2].length());
                }
                i2 += 2;
            } else {
                return str;
            }
        }
    }

    public static boolean t(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (e(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static ExecutorService t0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: o.li8
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread r0;
                r0 = ni8.r0(str, runnable);
                return r0;
            }
        });
    }

    public static int u(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = n[((i4 >>> 24) ^ (bArr[i2] & 255)) & 255] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    public static String u0(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !C.LANGUAGE_UNDETERMINED.equals(replace)) {
            str = replace;
        }
        String Q0 = Q0(str);
        String str2 = K0(Q0, "-")[0];
        if (k == null) {
            k = y();
        }
        String str3 = (String) k.get(str2);
        if (str3 != null) {
            Q0 = str3 + Q0.substring(str2.length());
            str2 = str3;
        }
        if ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) {
            return s0(Q0);
        }
        return Q0;
    }

    public static int v(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = f610o[i4 ^ (bArr[i2] & 255)];
            i2++;
        }
        return i4;
    }

    public static Object[] v0(Object[] objArr, Object obj) {
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
        copyOf[objArr.length] = obj;
        return k(copyOf);
    }

    public static Handler w(Handler.Callback callback) {
        return x(P(), callback);
    }

    public static Object[] w0(Object[] objArr, Object[] objArr2) {
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, copyOf, objArr.length, objArr2.length);
        return copyOf;
    }

    public static Handler x(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static Object[] x0(Object[] objArr, int i2) {
        boolean z;
        if (i2 <= objArr.length) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        return Arrays.copyOf(objArr, i2);
    }

    public static HashMap y() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap hashMap = new HashMap(iSOLanguages.length + l.length);
        int i2 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    hashMap.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = l;
            if (i2 < strArr.length) {
                hashMap.put(strArr[i2], strArr[i2 + 1]);
                i2 += 2;
            } else {
                return hashMap;
            }
        }
    }

    public static Object[] y0(Object[] objArr, int i2, int i3) {
        boolean z;
        boolean z2 = false;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (i3 <= objArr.length) {
            z2 = true;
        }
        ju.a(z2);
        return Arrays.copyOfRange(objArr, i2, i3);
    }

    public static Uri z(Uri uri) {
        String Q0 = Q0(uri.getPath());
        if (Q0 == null) {
            return uri;
        }
        Matcher matcher = j.matcher(Q0);
        if (matcher.matches() && matcher.group(1) == null) {
            return Uri.withAppendedPath(uri, "Manifest");
        }
        return uri;
    }

    public static long z0(String str) {
        Matcher matcher = g.matcher(str);
        if (matcher.matches()) {
            int i2 = 0;
            if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
                i2 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
                if ("-".equals(matcher.group(11))) {
                    i2 *= -1;
                }
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
            gregorianCalendar.clear();
            gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
            if (!TextUtils.isEmpty(matcher.group(8))) {
                gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
            }
            long timeInMillis = gregorianCalendar.getTimeInMillis();
            if (i2 != 0) {
                return timeInMillis - (i2 * MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
            }
            return timeInMillis;
        }
        throw new ParserException("Invalid date/time format: " + str);
    }

    public static void I0(Throwable th) {
        throw th;
    }

    public static Object j(Object obj) {
        return obj;
    }

    public static Object[] k(Object[] objArr) {
        return objArr;
    }

    public static /* synthetic */ void p0(List list) {
    }

    public static /* synthetic */ void q0(Metadata metadata) {
    }
}
