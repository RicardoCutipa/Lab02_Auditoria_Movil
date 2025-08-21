package com.snaptube.musicPlayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.tu2;
import o.vc0;
/* loaded from: classes3.dex */
public final class AudioNoisyHelper {
    public static final a f = new a(null);
    public final Context a;
    public final tu2 b;
    public boolean c;
    public final AudioNoisyReceiver d;
    public final IntentFilter e;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snaptube/musicPlayer/AudioNoisyHelper$AudioNoisyReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/snaptube/musicPlayer/AudioNoisyHelper;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public final class AudioNoisyReceiver extends BroadcastReceiver {
        public AudioNoisyReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            cr3.c(intent);
            if (cr3.a("android.media.AUDIO_BECOMING_NOISY", intent.getAction())) {
                ProductionEnv.d("AudioNoisyHelper", "Headphones disconnected.");
                AudioNoisyHelper.this.b.invoke();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public AudioNoisyHelper(Context context, tu2 tu2Var) {
        cr3.f(context, "context");
        cr3.f(tu2Var, "noisyCallback");
        this.a = context;
        this.b = tu2Var;
        this.d = new AudioNoisyReceiver();
        this.e = new IntentFilter("android.media.AUDIO_BECOMING_NOISY");
    }

    public final void b() {
        f();
    }

    public final void c() {
        e();
    }

    public final void d() {
        f();
    }

    public final void e() {
        if (!this.c) {
            this.c = true;
            vc0.a(this.a, this.d, this.e, 2);
        }
    }

    public final void f() {
        if (this.c) {
            this.c = false;
            try {
                this.a.unregisterReceiver(this.d);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }
}
