package com.tencent.shadow.core.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import java.io.UnsupportedEncodingException;
import java.util.UUID;
/* loaded from: classes.dex */
public class DeviceUuidFactory {
    public static final String PREFS_DEVICE_ID = "shadow_did";
    public static final String PREFS_FILE = "dev_id.xml";
    public static String uuid;
    public static DeviceUuidFactory uuidFactory;

    public DeviceUuidFactory(Context context) {
        if (uuid == null) {
            synchronized (DeviceUuidFactory.class) {
                if (uuid == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILE, 0);
                    String string = sharedPreferences.getString(PREFS_DEVICE_ID, null);
                    if (string != null) {
                        uuid = string;
                    } else {
                        String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        try {
                            if (!"9774d56d682e549c".equals(string2)) {
                                uuid = UUID.nameUUIDFromBytes(string2.getBytes("utf8")).toString();
                            } else {
                                uuid = UUID.randomUUID().toString();
                            }
                        } catch (UnsupportedEncodingException unused) {
                            uuid = UUID.randomUUID().toString();
                        }
                        sharedPreferences.edit().putString(PREFS_DEVICE_ID, uuid).commit();
                    }
                }
            }
        }
    }

    public static String getUuid(Context context) {
        if (uuidFactory == null) {
            uuidFactory = new DeviceUuidFactory(context);
        }
        return uuidFactory.uuid();
    }

    public String uuid() {
        return uuid;
    }
}
