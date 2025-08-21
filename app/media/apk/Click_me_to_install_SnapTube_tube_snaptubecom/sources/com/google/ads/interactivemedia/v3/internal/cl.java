package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
/* loaded from: classes2.dex */
public class cl {
    private final Context a;

    public cl(Context context) {
        this.a = context;
    }

    public ci[] a(Handler handler, vu vuVar, dl dlVar) {
        Context context = this.a;
        ji jiVar = ji.a;
        return new ci[]{new vo(context, jiVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, handler, vuVar, 50), new en(this.a, jiVar, handler, dlVar)};
    }
}
