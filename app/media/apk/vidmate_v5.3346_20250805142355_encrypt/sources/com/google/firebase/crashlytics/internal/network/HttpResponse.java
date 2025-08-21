package com.google.firebase.crashlytics.internal.network;

import g5.p;
/* loaded from: classes.dex */
public class HttpResponse {

    /* renamed from: a  reason: collision with root package name */
    public int f897a;

    /* renamed from: b  reason: collision with root package name */
    public String f898b;

    /* renamed from: c  reason: collision with root package name */
    public p f899c;

    public HttpResponse(int i6, String str, p pVar) {
        this.f897a = i6;
        this.f898b = str;
        this.f899c = pVar;
    }

    public String body() {
        return this.f898b;
    }

    public int code() {
        return this.f897a;
    }

    public String header(String str) {
        return this.f899c.c(str);
    }
}
