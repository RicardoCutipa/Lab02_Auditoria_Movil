package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamManager;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class ael extends acv implements StreamManager {
    private final String g;
    private List<CuePoint> h;
    private aen i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ael(String str, aeb aebVar, aec aecVar, String str2, aee aeeVar, Context context, String str3, boolean z, StreamDisplayContainer streamDisplayContainer) throws AdError {
        this(str, aebVar, aecVar, streamDisplayContainer, str2, null, null, aeeVar, context, str3, z);
        streamDisplayContainer.getVideoStreamPlayer();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final void a(adv advVar) {
        int ordinal = advVar.a.ordinal();
        if (ordinal == 2) {
            this.i.h();
        } else if (ordinal == 3) {
            this.h = advVar.d;
        } else if (ordinal == 13) {
            double d = advVar.g;
            StringBuilder sb = new StringBuilder(54);
            sb.append("Seek time when ad is skipped: ");
            sb.append(d);
            Log.i("IMASDK", sb.toString());
            this.i.a(Math.round(advVar.g * 1000.0d));
        } else if (ordinal != 14) {
            switch (ordinal) {
                case 21:
                    this.i.c();
                    break;
                case 22:
                    this.i.d();
                    break;
                case 23:
                    this.i.e();
                    break;
                case 24:
                    this.i.f();
                    break;
            }
        } else {
            this.i.a(advVar.b);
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

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void destroy() {
        a(adr.contentComplete);
        this.f = true;
        this.i.b();
        a();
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

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final double getContentTimeForStreamTime(double d) {
        double d2 = d;
        for (CuePoint cuePoint : this.h) {
            if (cuePoint.getStartTime() > cuePoint.getEndTime()) {
                return 0.0d;
            }
            if (d >= cuePoint.getEndTime()) {
                d2 -= cuePoint.getEndTime() - cuePoint.getStartTime();
            } else if (d < cuePoint.getEndTime() && d > cuePoint.getStartTime()) {
                d2 -= d - cuePoint.getStartTime();
            }
        }
        return d2;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final List<CuePoint> getCuePoints() {
        return Collections.unmodifiableList(this.h);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ Ad getCurrentAd() {
        return super.getCurrentAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final CuePoint getPreviousCuePointForStreamTime(double d) {
        CuePoint cuePoint = null;
        for (CuePoint cuePoint2 : this.h) {
            if (cuePoint2.getStartTime() < d) {
                cuePoint = cuePoint2;
            }
        }
        return cuePoint;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final String getStreamId() {
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public final double getStreamTimeForContentTime(double d) {
        double d2 = d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        for (CuePoint cuePoint : this.h) {
            if (cuePoint.getStartTime() > cuePoint.getEndTime()) {
                return 0.0d;
            }
            d3 += cuePoint.getStartTime() - d4;
            if (d3 > d) {
                return d2;
            }
            d2 += cuePoint.getEndTime() - cuePoint.getStartTime();
            d4 = cuePoint.getEndTime();
        }
        return d2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init(AdsRenderingSettings adsRenderingSettings) {
        super.init(adsRenderingSettings);
        aen aenVar = this.i;
        this.c.getDisableUi();
        aenVar.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final boolean isCustomPlaybackUsed() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        super.removeAdErrorListener(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        super.removeAdEventListener(adEventListener);
    }

    private ael(String str, aeb aebVar, aec aecVar, StreamDisplayContainer streamDisplayContainer, String str2, aen aenVar, adt adtVar, aee aeeVar, Context context, String str3, boolean z) throws AdError {
        super(str, aebVar, streamDisplayContainer, null, aeeVar, context, z);
        this.h = new ArrayList();
        this.g = str3;
        aen aenVar2 = new aen(str, aecVar, aebVar, this, streamDisplayContainer, str2, context);
        this.i = aenVar2;
        aenVar2.g();
        addAdErrorListener(this.i);
        aebVar.a(this.i, str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.api.BaseManager
    public final /* bridge */ /* synthetic */ void init() {
        super.init();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acv, com.google.ads.interactivemedia.v3.internal.adw
    public final /* bridge */ /* synthetic */ void a(Map map) {
        super.a(map);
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
