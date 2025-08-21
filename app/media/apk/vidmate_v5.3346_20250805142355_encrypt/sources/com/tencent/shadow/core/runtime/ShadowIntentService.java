package com.tencent.shadow.core.runtime;

import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import c.b;
import k3.e;
/* loaded from: classes.dex */
public abstract class ShadowIntentService extends ShadowService {
    private String mName;
    private boolean mRedelivery;
    private volatile ServiceHandler mServiceHandler;
    private volatile Looper mServiceLooper;

    /* loaded from: classes.dex */
    public final class ServiceHandler extends Handler {
        public ServiceHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ShadowIntentService.this.onHandleIntent((Intent) message.obj);
            ShadowIntentService.this.stopSelf(message.arg1);
        }
    }

    public ShadowIntentService(String str) {
        this.mName = str;
    }

    @Override // com.tencent.shadow.core.runtime.ShadowService
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.tencent.shadow.core.runtime.ShadowService
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(e.f(b.c("IntentService["), this.mName, "]"));
        handlerThread.start();
        this.mServiceLooper = handlerThread.getLooper();
        this.mServiceHandler = new ServiceHandler(this.mServiceLooper);
    }

    @Override // com.tencent.shadow.core.runtime.ShadowService
    public void onDestroy() {
        this.mServiceLooper.quit();
    }

    public abstract void onHandleIntent(Intent intent);

    @Override // com.tencent.shadow.core.runtime.ShadowService
    public void onStart(Intent intent, int i6) {
        Message obtainMessage = this.mServiceHandler.obtainMessage();
        obtainMessage.arg1 = i6;
        obtainMessage.obj = intent;
        this.mServiceHandler.sendMessage(obtainMessage);
    }

    @Override // com.tencent.shadow.core.runtime.ShadowService
    public int onStartCommand(Intent intent, int i6, int i7) {
        onStart(intent, i7);
        if (this.mRedelivery) {
            return 3;
        }
        return 2;
    }

    public void setIntentRedelivery(boolean z5) {
        this.mRedelivery = z5;
    }
}
