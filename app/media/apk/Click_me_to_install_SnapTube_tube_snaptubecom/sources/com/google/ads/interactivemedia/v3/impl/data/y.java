package com.google.ads.interactivemedia.v3.impl.data;

import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.internal.acb;
import com.google.ads.interactivemedia.v3.internal.acj;
import com.google.ads.interactivemedia.v3.internal.aco;
import com.google.ads.interactivemedia.v3.internal.acp;
import com.google.ads.interactivemedia.v3.internal.acq;
import com.google.ads.interactivemedia.v3.internal.act;
import com.google.ads.interactivemedia.v3.internal.aek;
import com.google.ads.interactivemedia.v3.internal.aet;
import com.google.ads.interactivemedia.v3.internal.agb;
import com.google.ads.interactivemedia.v3.internal.age;
import com.google.ads.interactivemedia.v3.internal.agj;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class y {
    public static z builder() {
        return new m();
    }

    public static y create(AdsRequest adsRequest, String str, String str2, ImaSdkSettings imaSdkSettings, acj acjVar, boolean z, aet aetVar, AdDisplayContainer adDisplayContainer) {
        String adTagUrl = adsRequest.getAdTagUrl();
        String adsResponse = adsRequest.getAdsResponse();
        Map<String, String> extraParameters = adsRequest.getExtraParameters();
        aco acoVar = (aco) adsRequest;
        acp a = acoVar.a();
        acq b = acoVar.b();
        Float c = acoVar.c();
        List<String> d = acoVar.d();
        String e = acoVar.e();
        Float f = acoVar.f();
        Float g = acoVar.g();
        Map<String, String> companionSlots = getCompanionSlots((acb) adDisplayContainer);
        ViewGroup adContainer = adDisplayContainer.getAdContainer();
        return builder().adTagUrl(adTagUrl).adsResponse(adsResponse).env(str).network(str2).extraParameters(extraParameters).settings(imaSdkSettings).videoPlayActivation(a).videoPlayMuted(b).contentDuration(c).contentKeywords(d).contentTitle(e).vastLoadTimeout(f).liveStreamPrefetchSeconds(g).companionSlots(companionSlots).marketAppInfo(acjVar).isTv(Boolean.valueOf(z)).identifierInfo(aetVar).linearAdSlotWidth(Integer.valueOf(adContainer.getWidth())).linearAdSlotHeight(Integer.valueOf(adContainer.getHeight())).build();
    }

    public static y createFromStreamRequest(StreamRequest streamRequest, String str, String str2, ImaSdkSettings imaSdkSettings, acj acjVar, boolean z, String str3, aet aetVar, StreamDisplayContainer streamDisplayContainer) {
        String str4;
        Map<String, String> companionSlots = getCompanionSlots((aek) streamDisplayContainer);
        ViewGroup adContainer = streamDisplayContainer.getAdContainer();
        if (streamRequest.getFormat() == StreamRequest.StreamFormat.DASH) {
            str4 = DownloadRequest.TYPE_DASH;
        } else {
            str4 = DownloadRequest.TYPE_HLS;
        }
        return builder().assetKey(streamRequest.getAssetKey()).authToken(streamRequest.getAuthToken()).contentSourceId(streamRequest.getContentSourceId()).videoId(streamRequest.getVideoId()).apiKey(streamRequest.getApiKey()).adTagParameters(streamRequest.getAdTagParameters()).env(str).network(str2).settings(imaSdkSettings).companionSlots(companionSlots).marketAppInfo(acjVar).isTv(Boolean.valueOf(z)).msParameter(str3).linearAdSlotWidth(Integer.valueOf(adContainer.getWidth())).linearAdSlotHeight(Integer.valueOf(adContainer.getHeight())).streamActivityMonitorId(streamRequest.getStreamActivityMonitorId()).format(str4).identifierInfo(aetVar).useQAStreamBaseUrl(streamRequest.getUseQAStreamBaseUrl()).build();
    }

    private static Map<String, String> getCompanionSlots(act actVar) {
        Map<String, CompanionAdSlot> a = actVar.a();
        if (a != null && !a.isEmpty()) {
            agj agjVar = new agj();
            for (String str : a.keySet()) {
                CompanionAdSlot companionAdSlot = a.get(str);
                int width = companionAdSlot.getWidth();
                int height = companionAdSlot.getHeight();
                StringBuilder sb = new StringBuilder(23);
                sb.append(width);
                sb.append(SnapAdConstants.KEY_X);
                sb.append(height);
                agjVar.b(str, sb.toString());
            }
            return agjVar.a();
        }
        return null;
    }

    public abstract age<String, String> adTagParameters();

    public abstract String adTagUrl();

    public abstract String adsResponse();

    public abstract String apiKey();

    public abstract String assetKey();

    public abstract String authToken();

    public abstract age<String, String> companionSlots();

    public abstract Float contentDuration();

    public abstract agb<String> contentKeywords();

    public abstract String contentSourceId();

    public abstract String contentTitle();

    public abstract String env();

    public abstract age<String, String> extraParameters();

    public abstract String format();

    public abstract aet identifierInfo();

    public abstract Boolean isTv();

    public abstract Integer linearAdSlotHeight();

    public abstract Integer linearAdSlotWidth();

    public abstract Float liveStreamPrefetchSeconds();

    public abstract acj marketAppInfo();

    public abstract String msParameter();

    public abstract String network();

    public abstract ImaSdkSettings settings();

    public abstract String streamActivityMonitorId();

    public abstract Boolean useQAStreamBaseUrl();

    public abstract Float vastLoadTimeout();

    public abstract String videoId();

    public abstract acp videoPlayActivation();

    public abstract acq videoPlayMuted();
}
