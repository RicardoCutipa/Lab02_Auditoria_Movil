package com.mbridge.msdk.foundation.same.b;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class a {
    private List<a> a;
    private String b;
    private a c;
    private c d;

    public final void a(c cVar, String str) {
        a aVar = new a();
        aVar.d = cVar;
        aVar.b = str;
        a(aVar);
    }

    public final String b() {
        return this.b;
    }

    public final a c() {
        return this.c;
    }

    public final c d() {
        return this.d;
    }

    private void a(a aVar) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        aVar.c = this;
        this.a.add(aVar);
    }

    public final void a(List<a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (a aVar : list) {
            a(aVar);
        }
    }

    public final List<a> a() {
        return this.a;
    }

    public final void a(String str) {
        this.b = str;
    }

    public final void a(c cVar) {
        this.d = cVar;
    }
}
