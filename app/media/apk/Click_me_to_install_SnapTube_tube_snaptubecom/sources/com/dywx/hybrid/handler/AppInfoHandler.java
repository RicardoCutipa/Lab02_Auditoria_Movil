package com.dywx.hybrid.handler;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.uo;
/* loaded from: classes2.dex */
public class AppInfoHandler extends BaseUrlHandler {
    @HandlerMethod
    public String getPackageName() {
        return this.a.getPackageName();
    }

    @HandlerMethod
    public int getPackageVersionCode(@Parameter("packageName") String str) {
        return uo.b(this.a, str);
    }

    @HandlerMethod
    public String getPackageVersionName(@Parameter("packageName") String str) {
        return uo.c(this.a, str);
    }

    @HandlerMethod
    public String getVersion() {
        return uo.c(this.a, this.a.getPackageName());
    }

    @HandlerMethod
    public int getVersionCode() {
        return uo.b(this.a, this.a.getPackageName());
    }

    @HandlerMethod
    public boolean isPackageInstalled(@Parameter("packageName") String str) {
        if (uo.a(this.a, str) != null) {
            return true;
        }
        return false;
    }
}
