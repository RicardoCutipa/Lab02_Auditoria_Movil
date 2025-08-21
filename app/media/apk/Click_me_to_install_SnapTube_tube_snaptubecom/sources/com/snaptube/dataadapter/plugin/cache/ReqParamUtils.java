package com.snaptube.dataadapter.plugin.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Random;
import o.ld3;
import o.m73;
import o.nx5;
import o.wv7;
/* loaded from: classes3.dex */
public class ReqParamUtils {
    private static final String API_VERSION = "12";
    private static final String ASSETS_CHANNEL_FILE_NAME = "channel.mf";
    private static final String DEFAULT_CHANNEL = "debug-for-local";
    private static final String KEY_FIRST_CHANNEL = "first_channel";
    private static final String KEY_LOCATION_CODE = "KEY_LOCATION_CODE";
    private static final String KEY_RANDOM_ID = "key_random_id";
    private static final String PARAM_API_VERSION = "apiVersion";
    private static final String PARAM_CHANNEL = "ch";
    private static final String PARAM_LOCALE = "locale";
    private static final String PARAM_NETWORK_COUNTRY_ISO = "networkCountryIso";
    private static final String PARAM_OPERATION_SYSTEM = "os";
    private static final String PARAM_PACKAGE_NAME = "pn";
    private static final String PARAM_RANDOM_ID = "random_id";
    private static final String PARAM_REGION = "region";
    private static final String PARAM_VERSION_CODE = "vc";
    private static final String PARAM_VERSION_NAME = "v";
    private static final String PARAM_YOUTUBE = "ytb";
    private static final int RANGE_RANDOM_ID = 100;
    private static String channel = null;
    private static String sFirstChannel = null;
    private static volatile int sRandomId = -1;
    private static String versionCode;
    private static String versionName;

    public static m73 addCommonParam(m73 m73Var) {
        if (m73Var == null) {
            return null;
        }
        if (versionName == null || versionCode == null) {
            init(nx5.a());
        }
        return m73Var.k().N(PARAM_VERSION_NAME, versionName).N(PARAM_VERSION_CODE, versionCode).N(PARAM_CHANNEL, channel).N(PARAM_PACKAGE_NAME, nx5.a().getPackageName()).N("region", getContentRegion(nx5.a())).N(PARAM_NETWORK_COUNTRY_ISO, wv7.a(nx5.a())).N("locale", Locale.getDefault().toString()).N(PARAM_API_VERSION, API_VERSION).N(PARAM_RANDOM_ID, String.valueOf(getRandomId())).N(PARAM_YOUTUBE, String.valueOf(true)).N("os", String.valueOf(Build.VERSION.SDK_INT)).f();
    }

    public static String getContentLocation() {
        return getGenericSharedPrefs().getString(KEY_LOCATION_CODE, "");
    }

    public static String getContentRegion(Context context) {
        String contentLocation = getContentLocation();
        if (!TextUtils.isEmpty(contentLocation)) {
            return contentLocation;
        }
        return wv7.a(context);
    }

    private static synchronized String getFirstChannel() {
        String str;
        synchronized (ReqParamUtils.class) {
            try {
                if (TextUtils.isEmpty(sFirstChannel)) {
                    SharedPreferences genericSharedPrefs = getGenericSharedPrefs();
                    String string = genericSharedPrefs.getString(KEY_FIRST_CHANNEL, "");
                    sFirstChannel = string;
                    if (TextUtils.isEmpty(string)) {
                        sFirstChannel = loadChannelFromAssets(nx5.a());
                        genericSharedPrefs.edit().putString(KEY_FIRST_CHANNEL, sFirstChannel).apply();
                    }
                }
                str = sFirstChannel;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    private static SharedPreferences getGenericSharedPrefs() {
        return nx5.a().getSharedPreferences(nx5.a, 0);
    }

    public static int getRandomId() {
        if (sRandomId >= 0) {
            return sRandomId;
        }
        synchronized (ReqParamUtils.class) {
            try {
                if (sRandomId >= 0) {
                    return sRandomId;
                }
                SharedPreferences sharedPreferences = nx5.a().getSharedPreferences(nx5.a, 0);
                int i = sharedPreferences.getInt(KEY_RANDOM_ID, -1);
                if (i < 0 || i >= 100) {
                    i = new Random(SystemClock.uptimeMillis()).nextInt(100);
                    sharedPreferences.edit().putInt(KEY_RANDOM_ID, i).apply();
                }
                sRandomId = i;
                return sRandomId;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void init(Context context) {
        versionName = wv7.d(context);
        versionCode = String.valueOf(wv7.c(context));
        channel = getFirstChannel();
    }

    private static String loadChannelFromAssets(Context context) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(ASSETS_CHANNEL_FILE_NAME)));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                ld3.a(bufferedReader);
                return DEFAULT_CHANNEL;
            }
            ld3.a(bufferedReader);
            return readLine;
        } catch (Exception e2) {
            e = e2;
            bufferedReader2 = bufferedReader;
            e.printStackTrace();
            ld3.a(bufferedReader2);
            return DEFAULT_CHANNEL;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            ld3.a(bufferedReader2);
            throw th;
        }
    }
}
