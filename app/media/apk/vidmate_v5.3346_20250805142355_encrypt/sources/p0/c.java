package p0;

import android.content.Context;
/* compiled from: AutoValue_CreationContext.java */
/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3406a;

    /* renamed from: b  reason: collision with root package name */
    public final u0.a f3407b;

    /* renamed from: c  reason: collision with root package name */
    public final u0.a f3408c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3409d;

    public c(Context context, u0.a aVar, u0.a aVar2, String str) {
        if (context != null) {
            this.f3406a = context;
            if (aVar != null) {
                this.f3407b = aVar;
                if (aVar2 != null) {
                    this.f3408c = aVar2;
                    if (str != null) {
                        this.f3409d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // p0.h
    public final Context a() {
        return this.f3406a;
    }

    @Override // p0.h
    public final String b() {
        return this.f3409d;
    }

    @Override // p0.h
    public final u0.a c() {
        return this.f3408c;
    }

    @Override // p0.h
    public final u0.a d() {
        return this.f3407b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f3406a.equals(hVar.a()) && this.f3407b.equals(hVar.d()) && this.f3408c.equals(hVar.c()) && this.f3409d.equals(hVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f3406a.hashCode() ^ 1000003) * 1000003) ^ this.f3407b.hashCode()) * 1000003) ^ this.f3408c.hashCode()) * 1000003) ^ this.f3409d.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("CreationContext{applicationContext=");
        c6.append(this.f3406a);
        c6.append(", wallClock=");
        c6.append(this.f3407b);
        c6.append(", monotonicClock=");
        c6.append(this.f3408c);
        c6.append(", backendName=");
        return k3.e.f(c6, this.f3409d, "}");
    }
}
