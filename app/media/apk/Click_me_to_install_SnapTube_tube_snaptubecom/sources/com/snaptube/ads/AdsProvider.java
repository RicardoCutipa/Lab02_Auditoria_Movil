package com.snaptube.ads;
/* loaded from: classes3.dex */
public enum AdsProvider {
    FACEBOOK("facebook"),
    PUBNATIVE("pubnative"),
    BAIDU("baidu");
    
    private final String name;

    AdsProvider(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
