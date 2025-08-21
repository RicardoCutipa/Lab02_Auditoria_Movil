package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
/* loaded from: classes2.dex */
public final class a {
    public final Context a;
    public final RunnableC0207a b;
    public boolean c;

    /* renamed from: com.google.android.exoplayer2.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class RunnableC0207a extends BroadcastReceiver implements Runnable {
        public final b a;
        public final Handler b;

        public RunnableC0207a(Handler handler, b bVar) {
            this.b = handler;
            this.a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c) {
                this.a.d();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void d();
    }

    public a(Context context, Handler handler, b bVar) {
        this.a = context.getApplicationContext();
        this.b = new RunnableC0207a(handler, bVar);
    }

    public void b(boolean z) {
        if (z && !this.c) {
            this.a.registerReceiver(this.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.c = true;
        } else if (!z && this.c) {
            this.a.unregisterReceiver(this.b);
            this.c = false;
        }
    }
}
