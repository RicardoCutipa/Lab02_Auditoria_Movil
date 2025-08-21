package k5;

import g5.d0;
import g5.s;
import javax.annotation.Nullable;
import q5.r;
/* compiled from: RealResponseBody.java */
/* loaded from: classes.dex */
public final class g extends d0 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f2195a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2196b;

    /* renamed from: c  reason: collision with root package name */
    public final q5.f f2197c;

    public g(@Nullable String str, long j6, r rVar) {
        this.f2195a = str;
        this.f2196b = j6;
        this.f2197c = rVar;
    }

    @Override // g5.d0
    public final long a() {
        return this.f2196b;
    }

    @Override // g5.d0
    public final s m() {
        String str = this.f2195a;
        if (str == null) {
            return null;
        }
        try {
            return s.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // g5.d0
    public final q5.f u() {
        return this.f2197c;
    }
}
