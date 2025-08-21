package com.snaptube.premium.share.request;

import java.io.Serializable;
/* loaded from: classes4.dex */
public class GenerateRequest implements Serializable {
    public String channelId;
    public String duration;
    public String originUrl;
    public String title;
    public String type;
    public String userId;
    public String vid;

    /* loaded from: classes4.dex */
    public static final class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
    }

    public GenerateRequest() {
    }

    private GenerateRequest(a aVar) {
        this.type = aVar.a;
        this.title = aVar.b;
        this.duration = aVar.c;
        this.originUrl = aVar.d;
        this.channelId = aVar.e;
        this.userId = aVar.f;
        this.vid = aVar.g;
    }
}
