package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import java.util.Map;
/* loaded from: classes2.dex */
public interface adw {
    void a(AdError.AdErrorType adErrorType, int i, String str);

    void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str);

    void a(adv advVar);

    void a(Map<String, CompanionData> map);
}
