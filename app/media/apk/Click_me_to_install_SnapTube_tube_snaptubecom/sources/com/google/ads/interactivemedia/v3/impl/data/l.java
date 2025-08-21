package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.internal.acj;
import com.google.ads.interactivemedia.v3.internal.acp;
import com.google.ads.interactivemedia.v3.internal.acq;
import com.google.ads.interactivemedia.v3.internal.aet;
import com.google.ads.interactivemedia.v3.internal.agb;
import com.google.ads.interactivemedia.v3.internal.age;
/* loaded from: classes2.dex */
final class l extends y {
    private final age<String, String> adTagParameters;
    private final String adTagUrl;
    private final String adsResponse;
    private final String apiKey;
    private final String assetKey;
    private final String authToken;
    private final age<String, String> companionSlots;
    private final Float contentDuration;
    private final agb<String> contentKeywords;
    private final String contentSourceId;
    private final String contentTitle;
    private final String env;
    private final age<String, String> extraParameters;
    private final String format;
    private final aet identifierInfo;
    private final Boolean isTv;
    private final Integer linearAdSlotHeight;
    private final Integer linearAdSlotWidth;
    private final Float liveStreamPrefetchSeconds;
    private final acj marketAppInfo;
    private final String msParameter;
    private final String network;
    private final ImaSdkSettings settings;
    private final String streamActivityMonitorId;
    private final Boolean useQAStreamBaseUrl;
    private final Float vastLoadTimeout;
    private final String videoId;
    private final acp videoPlayActivation;
    private final acq videoPlayMuted;

    private l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, age<String, String> ageVar, String str9, String str10, Float f, agb<String> agbVar, String str11, Float f2, Float f3, age<String, String> ageVar2, age<String, String> ageVar3, Boolean bool, String str12, Integer num, Integer num2, String str13, aet aetVar, Boolean bool2, acp acpVar, acq acqVar, ImaSdkSettings imaSdkSettings, acj acjVar) {
        this.adsResponse = str;
        this.adTagUrl = str2;
        this.assetKey = str3;
        this.authToken = str4;
        this.contentSourceId = str5;
        this.videoId = str6;
        this.apiKey = str7;
        this.format = str8;
        this.adTagParameters = ageVar;
        this.env = str9;
        this.network = str10;
        this.contentDuration = f;
        this.contentKeywords = agbVar;
        this.contentTitle = str11;
        this.vastLoadTimeout = f2;
        this.liveStreamPrefetchSeconds = f3;
        this.companionSlots = ageVar2;
        this.extraParameters = ageVar3;
        this.isTv = bool;
        this.msParameter = str12;
        this.linearAdSlotWidth = num;
        this.linearAdSlotHeight = num2;
        this.streamActivityMonitorId = str13;
        this.identifierInfo = aetVar;
        this.useQAStreamBaseUrl = bool2;
        this.videoPlayActivation = acpVar;
        this.videoPlayMuted = acqVar;
        this.settings = imaSdkSettings;
        this.marketAppInfo = acjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final age<String, String> adTagParameters() {
        return this.adTagParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String adTagUrl() {
        return this.adTagUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String adsResponse() {
        return this.adsResponse;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String apiKey() {
        return this.apiKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String assetKey() {
        return this.assetKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String authToken() {
        return this.authToken;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final age<String, String> companionSlots() {
        return this.companionSlots;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Float contentDuration() {
        return this.contentDuration;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final agb<String> contentKeywords() {
        return this.contentKeywords;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String contentSourceId() {
        return this.contentSourceId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String contentTitle() {
        return this.contentTitle;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String env() {
        return this.env;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            String str = this.adsResponse;
            if (str != null ? str.equals(yVar.adsResponse()) : yVar.adsResponse() == null) {
                String str2 = this.adTagUrl;
                if (str2 != null ? str2.equals(yVar.adTagUrl()) : yVar.adTagUrl() == null) {
                    String str3 = this.assetKey;
                    if (str3 != null ? str3.equals(yVar.assetKey()) : yVar.assetKey() == null) {
                        String str4 = this.authToken;
                        if (str4 != null ? str4.equals(yVar.authToken()) : yVar.authToken() == null) {
                            String str5 = this.contentSourceId;
                            if (str5 != null ? str5.equals(yVar.contentSourceId()) : yVar.contentSourceId() == null) {
                                String str6 = this.videoId;
                                if (str6 != null ? str6.equals(yVar.videoId()) : yVar.videoId() == null) {
                                    String str7 = this.apiKey;
                                    if (str7 != null ? str7.equals(yVar.apiKey()) : yVar.apiKey() == null) {
                                        String str8 = this.format;
                                        if (str8 != null ? str8.equals(yVar.format()) : yVar.format() == null) {
                                            age<String, String> ageVar = this.adTagParameters;
                                            if (ageVar != null ? ageVar.equals(yVar.adTagParameters()) : yVar.adTagParameters() == null) {
                                                String str9 = this.env;
                                                if (str9 != null ? str9.equals(yVar.env()) : yVar.env() == null) {
                                                    String str10 = this.network;
                                                    if (str10 != null ? str10.equals(yVar.network()) : yVar.network() == null) {
                                                        Float f = this.contentDuration;
                                                        if (f != null ? f.equals(yVar.contentDuration()) : yVar.contentDuration() == null) {
                                                            agb<String> agbVar = this.contentKeywords;
                                                            if (agbVar != null ? agbVar.equals(yVar.contentKeywords()) : yVar.contentKeywords() == null) {
                                                                String str11 = this.contentTitle;
                                                                if (str11 != null ? str11.equals(yVar.contentTitle()) : yVar.contentTitle() == null) {
                                                                    Float f2 = this.vastLoadTimeout;
                                                                    if (f2 != null ? f2.equals(yVar.vastLoadTimeout()) : yVar.vastLoadTimeout() == null) {
                                                                        Float f3 = this.liveStreamPrefetchSeconds;
                                                                        if (f3 != null ? f3.equals(yVar.liveStreamPrefetchSeconds()) : yVar.liveStreamPrefetchSeconds() == null) {
                                                                            age<String, String> ageVar2 = this.companionSlots;
                                                                            if (ageVar2 != null ? ageVar2.equals(yVar.companionSlots()) : yVar.companionSlots() == null) {
                                                                                age<String, String> ageVar3 = this.extraParameters;
                                                                                if (ageVar3 != null ? ageVar3.equals(yVar.extraParameters()) : yVar.extraParameters() == null) {
                                                                                    Boolean bool = this.isTv;
                                                                                    if (bool != null ? bool.equals(yVar.isTv()) : yVar.isTv() == null) {
                                                                                        String str12 = this.msParameter;
                                                                                        if (str12 != null ? str12.equals(yVar.msParameter()) : yVar.msParameter() == null) {
                                                                                            Integer num = this.linearAdSlotWidth;
                                                                                            if (num != null ? num.equals(yVar.linearAdSlotWidth()) : yVar.linearAdSlotWidth() == null) {
                                                                                                Integer num2 = this.linearAdSlotHeight;
                                                                                                if (num2 != null ? num2.equals(yVar.linearAdSlotHeight()) : yVar.linearAdSlotHeight() == null) {
                                                                                                    String str13 = this.streamActivityMonitorId;
                                                                                                    if (str13 != null ? str13.equals(yVar.streamActivityMonitorId()) : yVar.streamActivityMonitorId() == null) {
                                                                                                        aet aetVar = this.identifierInfo;
                                                                                                        if (aetVar != null ? aetVar.equals(yVar.identifierInfo()) : yVar.identifierInfo() == null) {
                                                                                                            Boolean bool2 = this.useQAStreamBaseUrl;
                                                                                                            if (bool2 != null ? bool2.equals(yVar.useQAStreamBaseUrl()) : yVar.useQAStreamBaseUrl() == null) {
                                                                                                                acp acpVar = this.videoPlayActivation;
                                                                                                                if (acpVar != null ? acpVar.equals(yVar.videoPlayActivation()) : yVar.videoPlayActivation() == null) {
                                                                                                                    acq acqVar = this.videoPlayMuted;
                                                                                                                    if (acqVar != null ? acqVar.equals(yVar.videoPlayMuted()) : yVar.videoPlayMuted() == null) {
                                                                                                                        ImaSdkSettings imaSdkSettings = this.settings;
                                                                                                                        if (imaSdkSettings != null ? imaSdkSettings.equals(yVar.settings()) : yVar.settings() == null) {
                                                                                                                            acj acjVar = this.marketAppInfo;
                                                                                                                            if (acjVar != null ? acjVar.equals(yVar.marketAppInfo()) : yVar.marketAppInfo() == null) {
                                                                                                                                return true;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final age<String, String> extraParameters() {
        return this.extraParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String format() {
        return this.format;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int hashCode21;
        int hashCode22;
        int hashCode23;
        int hashCode24;
        int hashCode25;
        int hashCode26;
        int hashCode27;
        int hashCode28;
        String str = this.adsResponse;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.adTagUrl;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str3 = this.assetKey;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        String str4 = this.authToken;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        String str5 = this.contentSourceId;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i6 = (i5 ^ hashCode5) * 1000003;
        String str6 = this.videoId;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i7 = (i6 ^ hashCode6) * 1000003;
        String str7 = this.apiKey;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i8 = (i7 ^ hashCode7) * 1000003;
        String str8 = this.format;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i9 = (i8 ^ hashCode8) * 1000003;
        age<String, String> ageVar = this.adTagParameters;
        if (ageVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = ageVar.hashCode();
        }
        int i10 = (i9 ^ hashCode9) * 1000003;
        String str9 = this.env;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int i11 = (i10 ^ hashCode10) * 1000003;
        String str10 = this.network;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i12 = (i11 ^ hashCode11) * 1000003;
        Float f = this.contentDuration;
        if (f == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = f.hashCode();
        }
        int i13 = (i12 ^ hashCode12) * 1000003;
        agb<String> agbVar = this.contentKeywords;
        if (agbVar == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = agbVar.hashCode();
        }
        int i14 = (i13 ^ hashCode13) * 1000003;
        String str11 = this.contentTitle;
        if (str11 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str11.hashCode();
        }
        int i15 = (i14 ^ hashCode14) * 1000003;
        Float f2 = this.vastLoadTimeout;
        if (f2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = f2.hashCode();
        }
        int i16 = (i15 ^ hashCode15) * 1000003;
        Float f3 = this.liveStreamPrefetchSeconds;
        if (f3 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = f3.hashCode();
        }
        int i17 = (i16 ^ hashCode16) * 1000003;
        age<String, String> ageVar2 = this.companionSlots;
        if (ageVar2 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = ageVar2.hashCode();
        }
        int i18 = (i17 ^ hashCode17) * 1000003;
        age<String, String> ageVar3 = this.extraParameters;
        if (ageVar3 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = ageVar3.hashCode();
        }
        int i19 = (i18 ^ hashCode18) * 1000003;
        Boolean bool = this.isTv;
        if (bool == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = bool.hashCode();
        }
        int i20 = (i19 ^ hashCode19) * 1000003;
        String str12 = this.msParameter;
        if (str12 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str12.hashCode();
        }
        int i21 = (i20 ^ hashCode20) * 1000003;
        Integer num = this.linearAdSlotWidth;
        if (num == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = num.hashCode();
        }
        int i22 = (i21 ^ hashCode21) * 1000003;
        Integer num2 = this.linearAdSlotHeight;
        if (num2 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = num2.hashCode();
        }
        int i23 = (i22 ^ hashCode22) * 1000003;
        String str13 = this.streamActivityMonitorId;
        if (str13 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str13.hashCode();
        }
        int i24 = (i23 ^ hashCode23) * 1000003;
        aet aetVar = this.identifierInfo;
        if (aetVar == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = aetVar.hashCode();
        }
        int i25 = (i24 ^ hashCode24) * 1000003;
        Boolean bool2 = this.useQAStreamBaseUrl;
        if (bool2 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = bool2.hashCode();
        }
        int i26 = (i25 ^ hashCode25) * 1000003;
        acp acpVar = this.videoPlayActivation;
        if (acpVar == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = acpVar.hashCode();
        }
        int i27 = (i26 ^ hashCode26) * 1000003;
        acq acqVar = this.videoPlayMuted;
        if (acqVar == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = acqVar.hashCode();
        }
        int i28 = (i27 ^ hashCode27) * 1000003;
        ImaSdkSettings imaSdkSettings = this.settings;
        if (imaSdkSettings == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = imaSdkSettings.hashCode();
        }
        int i29 = (i28 ^ hashCode28) * 1000003;
        acj acjVar = this.marketAppInfo;
        if (acjVar != null) {
            i = acjVar.hashCode();
        }
        return i29 ^ i;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final aet identifierInfo() {
        return this.identifierInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Boolean isTv() {
        return this.isTv;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Integer linearAdSlotHeight() {
        return this.linearAdSlotHeight;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Integer linearAdSlotWidth() {
        return this.linearAdSlotWidth;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Float liveStreamPrefetchSeconds() {
        return this.liveStreamPrefetchSeconds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final acj marketAppInfo() {
        return this.marketAppInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String msParameter() {
        return this.msParameter;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String network() {
        return this.network;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final ImaSdkSettings settings() {
        return this.settings;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String streamActivityMonitorId() {
        return this.streamActivityMonitorId;
    }

    public final String toString() {
        String str = this.adsResponse;
        String str2 = this.adTagUrl;
        String str3 = this.assetKey;
        String str4 = this.authToken;
        String str5 = this.contentSourceId;
        String str6 = this.videoId;
        String str7 = this.apiKey;
        String str8 = this.format;
        String valueOf = String.valueOf(this.adTagParameters);
        String str9 = this.env;
        String str10 = this.network;
        String valueOf2 = String.valueOf(this.contentDuration);
        String valueOf3 = String.valueOf(this.contentKeywords);
        String str11 = this.contentTitle;
        String valueOf4 = String.valueOf(this.vastLoadTimeout);
        String valueOf5 = String.valueOf(this.liveStreamPrefetchSeconds);
        String valueOf6 = String.valueOf(this.companionSlots);
        String valueOf7 = String.valueOf(this.extraParameters);
        String valueOf8 = String.valueOf(this.isTv);
        String str12 = this.msParameter;
        String valueOf9 = String.valueOf(this.linearAdSlotWidth);
        String valueOf10 = String.valueOf(this.linearAdSlotHeight);
        String str13 = this.streamActivityMonitorId;
        String valueOf11 = String.valueOf(this.identifierInfo);
        String valueOf12 = String.valueOf(this.useQAStreamBaseUrl);
        String valueOf13 = String.valueOf(this.videoPlayActivation);
        String valueOf14 = String.valueOf(this.videoPlayMuted);
        String valueOf15 = String.valueOf(this.settings);
        String valueOf16 = String.valueOf(this.marketAppInfo);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 466 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length() + String.valueOf(str8).length() + valueOf.length() + String.valueOf(str9).length() + String.valueOf(str10).length() + valueOf2.length() + valueOf3.length() + String.valueOf(str11).length() + valueOf4.length() + valueOf5.length() + valueOf6.length() + valueOf7.length() + valueOf8.length() + String.valueOf(str12).length() + valueOf9.length() + valueOf10.length() + String.valueOf(str13).length() + valueOf11.length() + valueOf12.length() + valueOf13.length() + valueOf14.length() + valueOf15.length() + valueOf16.length());
        sb.append("GsonAdsRequest{adsResponse=");
        sb.append(str);
        sb.append(", adTagUrl=");
        sb.append(str2);
        sb.append(", assetKey=");
        sb.append(str3);
        sb.append(", authToken=");
        sb.append(str4);
        sb.append(", contentSourceId=");
        sb.append(str5);
        sb.append(", videoId=");
        sb.append(str6);
        sb.append(", apiKey=");
        sb.append(str7);
        sb.append(", format=");
        sb.append(str8);
        sb.append(", adTagParameters=");
        sb.append(valueOf);
        sb.append(", env=");
        sb.append(str9);
        sb.append(", network=");
        sb.append(str10);
        sb.append(", contentDuration=");
        sb.append(valueOf2);
        sb.append(", contentKeywords=");
        sb.append(valueOf3);
        sb.append(", contentTitle=");
        sb.append(str11);
        sb.append(", vastLoadTimeout=");
        sb.append(valueOf4);
        sb.append(", liveStreamPrefetchSeconds=");
        sb.append(valueOf5);
        sb.append(", companionSlots=");
        sb.append(valueOf6);
        sb.append(", extraParameters=");
        sb.append(valueOf7);
        sb.append(", isTv=");
        sb.append(valueOf8);
        sb.append(", msParameter=");
        sb.append(str12);
        sb.append(", linearAdSlotWidth=");
        sb.append(valueOf9);
        sb.append(", linearAdSlotHeight=");
        sb.append(valueOf10);
        sb.append(", streamActivityMonitorId=");
        sb.append(str13);
        sb.append(", identifierInfo=");
        sb.append(valueOf11);
        sb.append(", useQAStreamBaseUrl=");
        sb.append(valueOf12);
        sb.append(", videoPlayActivation=");
        sb.append(valueOf13);
        sb.append(", videoPlayMuted=");
        sb.append(valueOf14);
        sb.append(", settings=");
        sb.append(valueOf15);
        sb.append(", marketAppInfo=");
        sb.append(valueOf16);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Boolean useQAStreamBaseUrl() {
        return this.useQAStreamBaseUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final Float vastLoadTimeout() {
        return this.vastLoadTimeout;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final String videoId() {
        return this.videoId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final acp videoPlayActivation() {
        return this.videoPlayActivation;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.y
    public final acq videoPlayMuted() {
        return this.videoPlayMuted;
    }

    public /* synthetic */ l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, age ageVar, String str9, String str10, Float f, agb agbVar, String str11, Float f2, Float f3, age ageVar2, age ageVar3, Boolean bool, String str12, Integer num, Integer num2, String str13, aet aetVar, Boolean bool2, acp acpVar, acq acqVar, ImaSdkSettings imaSdkSettings, acj acjVar, f fVar) {
        this(str, str2, str3, str4, str5, str6, str7, str8, ageVar, str9, str10, f, agbVar, str11, f2, f3, ageVar2, ageVar3, bool, str12, num, num2, str13, aetVar, bool2, acpVar, acqVar, imaSdkSettings, acjVar);
    }
}
