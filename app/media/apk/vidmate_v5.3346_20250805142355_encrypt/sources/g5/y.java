package g5;

import javax.annotation.Nullable;
/* compiled from: RequestBody.java */
/* loaded from: classes.dex */
public final class y extends a0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f1767a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1768b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ byte[] f1769c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1770d = 0;

    public y(int i6, s sVar, byte[] bArr) {
        this.f1767a = sVar;
        this.f1768b = i6;
        this.f1769c = bArr;
    }

    @Override // g5.a0
    public final long a() {
        return this.f1768b;
    }

    @Override // g5.a0
    @Nullable
    public final s b() {
        return this.f1767a;
    }

    @Override // g5.a0
    public final void c(q5.e eVar) {
        eVar.write(this.f1769c, this.f1770d, this.f1768b);
    }
}
