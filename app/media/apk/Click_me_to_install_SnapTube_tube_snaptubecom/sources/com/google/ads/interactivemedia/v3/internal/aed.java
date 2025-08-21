package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
/* loaded from: classes2.dex */
public final class aed implements aep {
    private final VideoAdPlayer a;
    private final acg b;
    private final acl c;
    private final aeq d;
    private final ace e;
    private boolean f;
    private boolean g;
    private boolean h;

    public aed(String str, aec aecVar, aeb aebVar, acl aclVar, AdDisplayContainer adDisplayContainer, Context context) throws AdError {
        this(str, aecVar, aebVar, aclVar, adDisplayContainer, null, null, context);
    }

    private final boolean f() {
        if (!this.f) {
            return true;
        }
        return false;
    }

    public final void a(boolean z) {
        this.b.a(this.e);
        this.g = z;
    }

    public final void b() {
        this.a.stopAd();
    }

    public final void c() {
        Log.d("SDK_DEBUG", "Destroying NativeVideoDisplay");
        this.b.b(this.e);
        if (aes.a) {
            this.d.d();
        } else {
            this.d.b();
        }
        a();
        if (f()) {
            VideoAdPlayer videoAdPlayer = this.a;
            if (videoAdPlayer instanceof aej) {
                ((aej) videoAdPlayer).c();
            }
        }
    }

    public final boolean d() {
        return this.f;
    }

    public final void e() {
        if (aes.a) {
            this.d.d();
        } else {
            this.d.a();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        return this.a.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public final void onAdError(AdErrorEvent adErrorEvent) {
        e();
    }

    private aed(String str, aec aecVar, aeb aebVar, acl aclVar, AdDisplayContainer adDisplayContainer, acg acgVar, aeq aeqVar, Context context) throws AdError {
        this.g = false;
        this.h = false;
        if (adDisplayContainer.getPlayer() != null) {
            this.a = adDisplayContainer.getPlayer();
            this.f = true;
        } else {
            this.a = new ade(context, adDisplayContainer.getAdContainer());
            this.f = false;
        }
        acg acgVar2 = new acg(this.a, aecVar.a());
        this.b = acgVar2;
        this.c = aclVar;
        this.d = new aeq(aebVar.b(), adDisplayContainer.getAdContainer());
        this.e = new ace(aebVar, str, acgVar2, this.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aep
    public final void a(adr adrVar, com.google.ads.interactivemedia.v3.impl.data.aa aaVar) {
        int ordinal = adrVar.ordinal();
        if (ordinal == 33) {
            if (aaVar != null && aaVar.videoUrl != null) {
                if (!this.h) {
                    this.a.addCallback(this.e);
                    this.b.b();
                    this.h = true;
                }
                this.a.loadAd(aaVar.videoUrl);
                return;
            }
            this.c.a(new acc(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Load message must contain video url.")));
        } else if (ordinal == 45) {
            this.a.resumeAd();
        } else if (ordinal == 61) {
            if (f()) {
                ((aej) this.a).b();
            }
        } else if (ordinal == 41) {
            this.a.pauseAd();
        } else if (ordinal != 42) {
        } else {
            if (f()) {
                ((aej) this.a).a();
            }
            this.a.playAd();
        }
    }

    public final void a() {
        this.b.c();
        this.a.removeCallback(this.e);
        this.h = false;
    }

    public final void a(com.google.ads.interactivemedia.v3.impl.data.c cVar) {
        if (this.g && cVar.canDisableUi()) {
            cVar.setUiDisabled(true);
            return;
        }
        cVar.setUiDisabled(false);
        if (aes.a && cVar.isLinear()) {
            this.d.c();
        } else {
            this.d.a(cVar);
        }
    }
}
