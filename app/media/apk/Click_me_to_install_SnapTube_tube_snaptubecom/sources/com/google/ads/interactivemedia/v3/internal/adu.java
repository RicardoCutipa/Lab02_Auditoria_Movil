package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import java.util.List;
import java.util.SortedSet;
/* loaded from: classes2.dex */
public class adu {
    final /* synthetic */ ach a;

    public adu(ach achVar) {
        this.a = achVar;
    }

    public void a(String str, aec aecVar, List<Float> list, SortedSet<Float> sortedSet, boolean z) {
        AdsRequest adsRequest = (AdsRequest) ach.a(this.a).get(str);
        try {
            ach achVar = this.a;
            achVar.a(new acm(new acl(str, ach.b(achVar), aecVar, ach.a(this.a, adsRequest), adsRequest.getContentProgressProvider(), list, sortedSet, ach.c(this.a), ach.d(this.a), z), adsRequest.getUserRequestContext()));
        } catch (AdError e) {
            ach.e(this.a).a(new acc(e, adsRequest.getUserRequestContext()));
        }
    }

    public void a(String str, aec aecVar, String str2, boolean z) {
        StreamRequest streamRequest = (StreamRequest) ach.f(this.a).get(str);
        ach.c(this.a).a(true);
        try {
            ach achVar = this.a;
            achVar.a(new acm(new ael(str, ach.b(achVar), aecVar, streamRequest.getManifestSuffix(), ach.c(this.a), ach.d(this.a), str2, z, ach.a(this.a, streamRequest)), streamRequest.getUserRequestContext()));
        } catch (AdError e) {
            ach.e(this.a).a(new acc(e, streamRequest.getUserRequestContext()));
        }
    }

    public void a(String str, AdError.AdErrorType adErrorType, int i, String str2) {
        Object userRequestContext;
        if (ach.a(this.a).get(str) != null) {
            userRequestContext = ((AdsRequest) ach.a(this.a).get(str)).getUserRequestContext();
        } else {
            userRequestContext = ((StreamRequest) ach.f(this.a).get(str)).getUserRequestContext();
        }
        ach.e(this.a).a(new acc(new AdError(adErrorType, i, str2), userRequestContext));
    }

    public void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2) {
        Object userRequestContext;
        if (ach.a(this.a).get(str) != null) {
            userRequestContext = ((AdsRequest) ach.a(this.a).get(str)).getUserRequestContext();
        } else {
            userRequestContext = ((StreamRequest) ach.f(this.a).get(str)).getUserRequestContext();
        }
        ach.e(this.a).a(new acc(new AdError(adErrorType, adErrorCode, str2), userRequestContext));
    }
}
