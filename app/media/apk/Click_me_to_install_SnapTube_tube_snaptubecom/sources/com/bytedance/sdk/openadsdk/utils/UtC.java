package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.HashMap;
/* loaded from: classes2.dex */
public class UtC {
    public static void EW(com.bytedance.sdk.component.seu.Zd zd, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpHeader.KEY_REFERER, TTAdConstant.REQUEST_HEAD_REFERER);
        zd.EW(str, hashMap);
    }
}
