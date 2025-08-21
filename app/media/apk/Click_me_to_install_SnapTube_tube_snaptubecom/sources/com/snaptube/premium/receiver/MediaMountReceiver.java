package com.snaptube.premium.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.util.ProductionEnv;
import o.ap7;
import o.bn5;
import o.di2;
import o.es1;
import o.vv7;
/* loaded from: classes4.dex */
public class MediaMountReceiver extends BroadcastReceiver {
    public final String a = "MediaMountReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (TextUtils.equals("android.intent.action.MEDIA_MOUNTED", action)) {
            ReceiverMonitor.d().g(ReceiverMonitor.MediaState.MOUNTED);
            vv7.j0();
            ap7.e();
            bn5.c().b();
            di2.f();
            ProductionEnv.d("MediaMountReceiver", " media mount receiver mounted");
        } else if (TextUtils.equals("android.intent.action.MEDIA_UNMOUNTED", action)) {
            ReceiverMonitor.MediaState mediaState = ReceiverMonitor.MediaState.UNMOUNTED;
            mediaState.setData(intent.getData());
            ReceiverMonitor.d().g(mediaState);
            es1.g();
            vv7.i0();
            ap7.e();
            bn5.c().b();
            di2.f();
            ProductionEnv.d("MediaMountReceiver", " media mount receiver un mounted");
        }
        PhoenixApplication.B().c();
    }
}
