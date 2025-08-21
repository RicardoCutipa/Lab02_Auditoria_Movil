package p1;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k extends b1.a {
    public static final Parcelable.Creator<k> CREATOR = new n();

    /* renamed from: a  reason: collision with root package name */
    public final String f3670a;

    /* renamed from: b  reason: collision with root package name */
    public final j f3671b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3672c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3673d;

    public k(String str, j jVar, String str2, long j6) {
        this.f3670a = str;
        this.f3671b = jVar;
        this.f3672c = str2;
        this.f3673d = j6;
    }

    public final String toString() {
        String str = this.f3672c;
        String str2 = this.f3670a;
        String valueOf = String.valueOf(this.f3671b);
        StringBuilder sb = new StringBuilder(valueOf.length() + k3.e.c(str2, k3.e.c(str, 21)));
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return k3.e.f(sb, ",params=", valueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.B(parcel, 2, this.f3670a);
        u1.a.A(parcel, 3, this.f3671b, i6);
        u1.a.B(parcel, 4, this.f3672c);
        long j6 = this.f3673d;
        u1.a.Q(parcel, 5, 8);
        parcel.writeLong(j6);
        u1.a.P(parcel, D);
    }

    public k(k kVar, long j6) {
        a1.n.g(kVar);
        this.f3670a = kVar.f3670a;
        this.f3671b = kVar.f3671b;
        this.f3672c = kVar.f3672c;
        this.f3673d = j6;
    }
}
