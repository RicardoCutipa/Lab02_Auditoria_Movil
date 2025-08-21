package com.bytedance.sdk.openadsdk.Mw;

import android.content.Context;
import android.os.Handler;
import java.util.List;
/* loaded from: classes.dex */
public interface NP {
    Context getContext();

    Handler getHandler();

    int getOnceLogCount();

    int getOnceLogInterval();

    int getUploadIntervalTime();

    boolean isMonitorOpen();

    void onMonitorUpload(List<com.bytedance.sdk.openadsdk.Mw.NP.EW> list);
}
