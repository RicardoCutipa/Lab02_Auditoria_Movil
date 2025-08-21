package com.dywx.hybrid.handler;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
/* loaded from: classes2.dex */
public class SdkInfoHandler extends BaseUrlHandler {
    @HandlerMethod
    public int getSdkVersionCode() {
        return 1;
    }

    @HandlerMethod
    public String getSdkVersionName() {
        return "1.0";
    }
}
