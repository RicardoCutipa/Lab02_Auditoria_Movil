package com.google.firebase.crashlytics.internal.settings.network;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.google.firebase.crashlytics.internal.settings.model.SettingsRequest;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class DefaultSettingsSpiCall extends AbstractSpiCall implements SettingsSpiCall {
    public Logger e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultSettingsSpiCall(java.lang.String r3, java.lang.String r4, com.google.firebase.crashlytics.internal.network.HttpRequestFactory r5) {
        /*
            r2 = this;
            com.google.firebase.crashlytics.internal.network.HttpMethod r0 = com.google.firebase.crashlytics.internal.network.HttpMethod.GET
            com.google.firebase.crashlytics.internal.Logger r1 = com.google.firebase.crashlytics.internal.Logger.getLogger()
            r2.<init>(r3, r4, r5, r0)
            r2.e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.settings.network.DefaultSettingsSpiCall.<init>(java.lang.String, java.lang.String, com.google.firebase.crashlytics.internal.network.HttpRequestFactory):void");
    }

    public static void b(HttpRequest httpRequest, SettingsRequest settingsRequest) {
        c(httpRequest, AbstractSpiCall.HEADER_GOOGLE_APP_ID, settingsRequest.googleAppId);
        c(httpRequest, AbstractSpiCall.HEADER_CLIENT_TYPE, AbstractSpiCall.ANDROID_CLIENT_TYPE);
        c(httpRequest, AbstractSpiCall.HEADER_CLIENT_VERSION, CrashlyticsCore.getVersion());
        c(httpRequest, AbstractSpiCall.HEADER_ACCEPT, AbstractSpiCall.ACCEPT_JSON_VALUE);
        c(httpRequest, "X-CRASHLYTICS-DEVICE-MODEL", settingsRequest.deviceModel);
        c(httpRequest, "X-CRASHLYTICS-OS-BUILD-VERSION", settingsRequest.osBuildVersion);
        c(httpRequest, "X-CRASHLYTICS-OS-DISPLAY-VERSION", settingsRequest.osDisplayVersion);
        c(httpRequest, "X-CRASHLYTICS-INSTALLATION-ID", settingsRequest.installIdProvider.getCrashlyticsInstallId());
    }

    public static void c(HttpRequest httpRequest, String str, String str2) {
        if (str2 != null) {
            httpRequest.header(str, str2);
        }
    }

    public static HashMap d(SettingsRequest settingsRequest) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", settingsRequest.buildVersion);
        hashMap.put("display_version", settingsRequest.displayVersion);
        hashMap.put("source", Integer.toString(settingsRequest.source));
        String str = settingsRequest.instanceId;
        if (!CommonUtils.isNullOrEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject e(HttpResponse httpResponse) {
        boolean z5;
        int code = httpResponse.code();
        Logger logger = this.e;
        logger.d("Settings result was: " + code);
        if (code != 200 && code != 201 && code != 202 && code != 203) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            String body = httpResponse.body();
            try {
                return new JSONObject(body);
            } catch (Exception e) {
                Logger logger2 = this.e;
                StringBuilder c6 = b.c("Failed to parse settings JSON from ");
                c6.append(this.f491a);
                logger2.d(c6.toString(), e);
                Logger logger3 = this.e;
                logger3.d("Settings response " + body);
                return null;
            }
        }
        Logger logger4 = this.e;
        StringBuilder c7 = b.c("Failed to retrieve settings from ");
        c7.append(this.f491a);
        logger4.e(c7.toString());
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall
    public JSONObject invoke(SettingsRequest settingsRequest, boolean z5) {
        if (z5) {
            try {
                HashMap d2 = d(settingsRequest);
                HttpRequest a6 = a(d2);
                b(a6, settingsRequest);
                Logger logger = this.e;
                logger.d("Requesting settings from " + this.f491a);
                Logger logger2 = this.e;
                logger2.d("Settings query params were: " + d2);
                HttpResponse execute = a6.execute();
                Logger logger3 = this.e;
                logger3.d("Settings request ID: " + execute.header(AbstractSpiCall.HEADER_REQUEST_ID));
                return e(execute);
            } catch (IOException e) {
                this.e.e("Settings request failed.", e);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }
}
