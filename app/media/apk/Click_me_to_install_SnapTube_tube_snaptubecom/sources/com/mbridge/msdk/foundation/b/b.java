package com.mbridge.msdk.foundation.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.x;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes3.dex */
public final class b {
    private CopyOnWriteArrayList<CampaignEx> a;
    private double b;
    private String c;
    private String d;
    private int e;
    private long f;
    private int g;
    private long h;
    private String i;
    private long j;

    public final long a() {
        return this.j;
    }

    public final CopyOnWriteArrayList<CampaignEx> b() {
        return this.a;
    }

    public final double c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.d;
    }

    public final int f() {
        return this.e;
    }

    public final int g() {
        return this.g;
    }

    public final long h() {
        return this.h;
    }

    public final void a(long j) {
        this.j = j;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c(String str) {
        this.d = str;
    }

    public final void d(String str) {
        this.i = str;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.a = copyOnWriteArrayList;
    }

    public final void b(int i) {
        this.g = i;
    }

    public final void c(long j) {
        this.f = j;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String a = x.a(str);
        if (TextUtils.isEmpty(a)) {
            return;
        }
        try {
            double parseDouble = Double.parseDouble(a);
            if (parseDouble <= 0.0d) {
                return;
            }
            this.b = parseDouble;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b(long j) {
        this.h = j;
    }

    public final void a(int i) {
        this.e = i;
    }
}
