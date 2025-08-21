package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.mraid.SnapAdConstants;
import io.reactivex.annotations.SchedulerSupport;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu {
    private static String EW = null;
    private static long NP = -1;
    private static int lc = 1;

    public static String EW() {
        int i;
        if (NP == -1) {
            EW = EW(true);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Get IP, realize");
            return EW;
        } else if (SystemClock.elapsedRealtime() - NP > 1800000) {
            EW = EW(true);
            lc = 0;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Get IP, greater than 30min, realize");
            return EW;
        } else if (TextUtils.isEmpty(EW) && (i = lc) < 9) {
            lc = i + 1;
            EW = EW(true);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Get IP, within 30 minutes, IP is empty, try" + lc + "times, real acquisition");
            return EW;
        } else {
            return EW;
        }
    }

    public static boolean NP(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Exception unused) {
            return false;
        }
    }

    @JProtect
    public static JSONObject Zd(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uuid", Mw.lc(context));
            jSONObject.put("ssid", Mw.oA(context));
            jSONObject.put(GuardianManager.IMSI, Mw.Zd(context));
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb.toString());
            jSONObject.put("rom_version", du.EW());
            jSONObject.put("sys_compiling_time", Mw.NP(context));
            jSONObject.put("type", lc(context));
            jSONObject.put("os", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("conn_type", UtC.NP(context));
            jSONObject.put("screen_width", com.bytedance.sdk.openadsdk.mediation.NP.oIF.NP(context));
            jSONObject.put("screen_height", com.bytedance.sdk.openadsdk.mediation.NP.oIF.lc(context));
            jSONObject.put("gaid", lc.EW().NP());
            jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static JSONObject bTk() {
        String uuid;
        JSONObject jSONObject = new JSONObject();
        Context EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        try {
            jSONObject.put("device_id", Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()));
            if (Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()) != null) {
                uuid = Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
            } else {
                uuid = UUID.randomUUID().toString();
            }
            jSONObject.put("user_unique_id", uuid);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("resolution", com.bytedance.sdk.openadsdk.mediation.NP.oIF.lc(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()) + SnapAdConstants.KEY_X + com.bytedance.sdk.openadsdk.mediation.NP.oIF.NP(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()));
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("timezone", dZO());
            jSONObject.put("access", com.bytedance.sdk.openadsdk.mediation.dZO.Zd.lc(EW2));
            jSONObject.put("aid", "428708");
            jSONObject.put("display_name", Zd.NP());
            jSONObject.put("app_version", Zd.EW());
            jSONObject.put("package", MsH.EW());
            jSONObject.put("region", Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", seu());
            String str = Build.MANUFACTURER;
            jSONObject.put("device_manufacturer", str);
            ArrayList<String> EW3 = oA.EW(EW2, SameMD5.TAG);
            if (EW3 != null && !EW3.isEmpty()) {
                jSONObject.put("sig_hash", str);
            }
            jSONObject.put("display_density", EW(com.bytedance.sdk.openadsdk.mediation.NP.oIF.Zd(EW2)));
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", com.bytedance.sdk.openadsdk.mediation.NP.oIF.Zd(EW2));
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("version_code", MsH.NP());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gaid", lc.EW().NP());
            jSONObject2.put("applog_did", Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()));
            jSONObject2.put("publisher_did", com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().oIF());
            jSONObject.put(SchedulerSupport.CUSTOM, jSONObject2);
            String EW4 = EW();
            if (TextUtils.isEmpty(EW4)) {
                EW4 = "127.0.0.1";
            } else if (EW4.contains(RequestTimeModel.DELIMITER)) {
                EW4 = EW(EW4);
            }
            jSONObject.put("ip", EW4);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.dZO.lc.NP.EW("getUploadEventV3Header", "exception: " + e.toString());
        }
        return jSONObject;
    }

    private static int dZO() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static int lc(Context context) {
        if (NP(context)) {
            return 3;
        }
        return EW(context) ? 2 : 1;
    }

    public static long oA() {
        if (lc()) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        }
        return -1L;
    }

    public static String oIF() {
        String languageTag = Locale.getDefault().toLanguageTag();
        if (!TextUtils.isEmpty(languageTag)) {
            return languageTag;
        }
        return "";
    }

    private static String seu() {
        StringBuilder sb = new StringBuilder();
        try {
            if (du.oA()) {
                sb.append("MIUI-");
            } else if (du.NP()) {
                sb.append("FLYME-");
            } else {
                String Wd = du.Wd();
                if (du.EW(Wd)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(Wd)) {
                    sb.append(Wd);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @JProtect
    public static String NP() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception unused) {
            str = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(";");
        if (lastIndexOf != -1 && str.length() > lastIndexOf) {
            int i = lastIndexOf + 1;
            String substring = str.substring(0, i);
            String substring2 = str.substring(i);
            str = substring.concat(" " + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(substring2);
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static boolean lc() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static String EW(boolean z) {
        NP = SystemClock.elapsedRealtime();
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        boolean z2 = inetAddress instanceof Inet4Address;
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int indexOf = upperCase.indexOf(37);
                            return indexOf < 0 ? upperCase : upperCase.substring(0, indexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static long Zd() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), FragmentTransaction.TRANSIT_EXIT_MASK);
            long parseLong = Long.parseLong(bufferedReader.readLine().split("\\s+")[1]);
            bufferedReader.close();
            return parseLong * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        } catch (IOException unused) {
            return -1L;
        }
    }

    public static boolean EW(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String EW(String str) {
        String[] split = str.split(RequestTimeModel.DELIMITER);
        if (split != null && split.length > 0 && !TextUtils.isEmpty(split[0])) {
            return split[0].trim();
        }
        return "127.0.0.1";
    }

    private static String EW(int i) {
        if (i != 120) {
            if (i != 160) {
                if (i != 240) {
                    if (i != 320) {
                        if (i != 480) {
                            if (i != 640) {
                                return "mdpi";
                            }
                            return "xxxhdpi";
                        }
                        return "xxhdpi";
                    }
                    return "xhdpi";
                }
                return "hdpi";
            }
            return "mdpi";
        }
        return "ldpi";
    }
}
