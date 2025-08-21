package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public final class wx extends wz implements Iterable<wz> {
    private final List<wz> a = new ArrayList();

    public final void a(wz wzVar) {
        if (wzVar == null) {
            wzVar = xb.a;
        }
        this.a.add(wzVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final String b() {
        if (this.a.size() == 1) {
            return this.a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final double c() {
        if (this.a.size() == 1) {
            return this.a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final long d() {
        if (this.a.size() == 1) {
            return this.a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final int e() {
        if (this.a.size() == 1) {
            return this.a.get(0).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof wx) || !((wx) obj).a.equals(this.a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final boolean f() {
        if (this.a.size() == 1) {
            return this.a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<wz> iterator() {
        return this.a.iterator();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final Number a() {
        if (this.a.size() == 1) {
            return this.a.get(0).a();
        }
        throw new IllegalStateException();
    }
}
