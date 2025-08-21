package com.bytedance.sdk.openadsdk.api.open;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
/* loaded from: classes.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int EW;

    public PAGAppOpenRequest() {
    }

    public int getTimeout() {
        return this.EW;
    }

    public void setTimeout(int i) {
        this.EW = i;
    }

    public PAGAppOpenRequest(Context context) {
        super(context);
    }
}
