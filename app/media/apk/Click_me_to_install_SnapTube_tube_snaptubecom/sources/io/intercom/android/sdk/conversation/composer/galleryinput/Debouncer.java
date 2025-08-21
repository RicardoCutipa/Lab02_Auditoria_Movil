package io.intercom.android.sdk.conversation.composer.galleryinput;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes5.dex */
class Debouncer {
    private final Handler handler = new Handler(Looper.getMainLooper());

    public void call(Runnable runnable, long j) {
        this.handler.removeCallbacksAndMessages(null);
        this.handler.postDelayed(runnable, j);
    }
}
