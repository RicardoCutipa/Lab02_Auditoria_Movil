package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
/* loaded from: classes2.dex */
public final class acl extends acv implements AdsManager {
    private List<CompanionData> g;
    private List<Float> h;
    private aed i;

    public acl(String str, aeb aebVar, aec aecVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, aee aeeVar, Context context, boolean z) throws AdError {
        this(str, aebVar, aecVar, baseDisplayContainer, contentProgressProvider, list, sortedSet, null, null, null, aeeVar, context, z);
    }

    private final void b(Map<String, CompanionData> map) {
        if (map != null) {
            this.g = agb.a((Collection) map.values());
        } else {
            this.g = null;
        }
    }

    private final List<CompanionData> getCurrentCompanions() {
        return this.g;
    }

    private final void onCompanionRendered(String str) {
        this.a.a(str, this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final void a(adv advVar) {
        AdEvent.AdEventType adEventType = advVar.a;
        int ordinal = adEventType.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal == 5) {
                    this.i.a();
                } else if (ordinal != 13) {
                    if (ordinal == 14) {
                        this.i.a(advVar.b);
                    }
                }
            }
            this.i.e();
            this.i.b();
        } else {
            a();
            if (!this.f) {
                a(adr.destroy);
            }
        }
        if (adEventType == AdEvent.AdEventType.COMPLETED || adEventType == AdEvent.AdEventType.SKIPPED) {
            b((Map<String, CompanionData>) null);
        }
        super.a(advVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        super.addAdErrorListener(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        super.addAdEventListener(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void clicked() {
        this.a.b(new ado(adq.adsManager, adr.click, this.b));
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void destroy() {
        adb adbVar = this.e;
        if (adbVar != null) {
            adbVar.c();
        }
        a(adr.destroy);
        this.f = true;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void discardAdBreak() {
        a(adr.discardAdBreak);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void focusSkipButton() {
        if (getCurrentAd() != null && getCurrentAd().isSkippable()) {
            a(this.b);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final List<Float> getAdCuePoints() {
        return this.h;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        if (this.f) {
            return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        }
        return this.i.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ AdProgressInfo getAdProgressInfo() {
        return super.getAdProgressInfo();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ Ad getCurrentAd() {
        return super.getCurrentAd();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init(AdsRenderingSettings adsRenderingSettings) {
        super.init(adsRenderingSettings);
        this.i.a(this.c.getDisableUi());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final boolean isCustomPlaybackUsed() {
        return this.i.d();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void pause() {
        a(adr.pause);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        super.removeAdErrorListener(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        super.removeAdEventListener(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void requestNextAdBreak() {
        if (this.e != null) {
            this.a.b(new ado(adq.contentTimeUpdate, adr.contentTimeUpdate, this.b, this.e.a()));
            a(adr.requestNextAdBreak);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void resume() {
        a(adr.resume);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void skip() {
        a(adr.skip);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public final void start() {
        a(adr.start);
    }

    private acl(String str, aeb aebVar, aec aecVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, aed aedVar, adb adbVar, adt adtVar, aee aeeVar, Context context, boolean z) throws AdError {
        super(str, aebVar, baseDisplayContainer, null, aeeVar, context, z);
        this.h = list;
        if (sortedSet != null && !sortedSet.isEmpty()) {
            if (contentProgressProvider != null) {
                this.e = new adb(contentProgressProvider, aecVar.a());
                ada adaVar = new ada(aebVar, sortedSet, str);
                this.d = adaVar;
                this.e.a(adaVar);
                this.e.b();
            } else {
                throw new AdError(AdError.AdErrorType.PLAY, AdError.AdErrorCode.PLAYLIST_NO_CONTENT_TRACKING, "Unable to handle cue points, no content progress provider configured.");
            }
        }
        aed aedVar2 = new aed(str, aecVar, aebVar, this, (AdDisplayContainer) baseDisplayContainer, context);
        this.i = aedVar2;
        addAdErrorListener(aedVar2);
        aebVar.a(this.i, str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void init() {
        super.init();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final void a(Map<String, CompanionData> map) {
        b(map);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv
    public final void a() {
        this.g = null;
        this.i.c();
        super.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final /* bridge */ /* synthetic */ void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str) {
        super.a(adErrorType, adErrorCode, str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final /* bridge */ /* synthetic */ void a(AdError.AdErrorType adErrorType, int i, String str) {
        super.a(adErrorType, i, str);
    }
}
