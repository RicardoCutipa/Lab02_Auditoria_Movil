package com.dywx.hybrid.handler;

import android.os.Build;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.ol1;
import o.v73;
/* loaded from: classes2.dex */
public class DeviceInfoHandler extends BaseUrlHandler {
    @HandlerMethod
    public int getAndroidSdkLevel() {
        return Build.VERSION.SDK_INT;
    }

    @HandlerMethod
    public String getAndroidVersion() {
        return Build.VERSION.RELEASE;
    }

    @HandlerMethod
    public String getCountry() {
        return v73.b;
    }

    @HandlerMethod
    public String getDisplay() {
        return Build.DISPLAY;
    }

    @HandlerMethod
    public String getLanguage() {
        return v73.a;
    }

    @HandlerMethod
    public String getModel() {
        return Build.MODEL;
    }

    @HandlerMethod
    public String getRegion() {
        return v73.c;
    }

    @HandlerMethod
    public String getSN() {
        return ol1.b(this.a);
    }

    @HandlerMethod
    public String getUDID() {
        return v73.e;
    }
}
