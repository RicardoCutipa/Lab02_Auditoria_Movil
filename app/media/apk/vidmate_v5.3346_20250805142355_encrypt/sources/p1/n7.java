package p1;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n7 extends b1.a {
    public static final Parcelable.Creator<n7> CREATOR = new p7();

    /* renamed from: a  reason: collision with root package name */
    public String f3829a;

    /* renamed from: b  reason: collision with root package name */
    public String f3830b;

    /* renamed from: c  reason: collision with root package name */
    public y6 f3831c;

    /* renamed from: d  reason: collision with root package name */
    public long f3832d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public String f3833f;

    /* renamed from: g  reason: collision with root package name */
    public k f3834g;

    /* renamed from: h  reason: collision with root package name */
    public long f3835h;

    /* renamed from: i  reason: collision with root package name */
    public k f3836i;

    /* renamed from: j  reason: collision with root package name */
    public long f3837j;

    /* renamed from: k  reason: collision with root package name */
    public k f3838k;

    public n7(n7 n7Var) {
        a1.n.g(n7Var);
        this.f3829a = n7Var.f3829a;
        this.f3830b = n7Var.f3830b;
        this.f3831c = n7Var.f3831c;
        this.f3832d = n7Var.f3832d;
        this.e = n7Var.e;
        this.f3833f = n7Var.f3833f;
        this.f3834g = n7Var.f3834g;
        this.f3835h = n7Var.f3835h;
        this.f3836i = n7Var.f3836i;
        this.f3837j = n7Var.f3837j;
        this.f3838k = n7Var.f3838k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.B(parcel, 2, this.f3829a);
        u1.a.B(parcel, 3, this.f3830b);
        u1.a.A(parcel, 4, this.f3831c, i6);
        long j6 = this.f3832d;
        u1.a.Q(parcel, 5, 8);
        parcel.writeLong(j6);
        boolean z5 = this.e;
        u1.a.Q(parcel, 6, 4);
        parcel.writeInt(z5 ? 1 : 0);
        u1.a.B(parcel, 7, this.f3833f);
        u1.a.A(parcel, 8, this.f3834g, i6);
        long j7 = this.f3835h;
        u1.a.Q(parcel, 9, 8);
        parcel.writeLong(j7);
        u1.a.A(parcel, 10, this.f3836i, i6);
        long j8 = this.f3837j;
        u1.a.Q(parcel, 11, 8);
        parcel.writeLong(j8);
        u1.a.A(parcel, 12, this.f3838k, i6);
        u1.a.P(parcel, D);
    }

    public n7(String str, String str2, y6 y6Var, long j6, boolean z5, String str3, k kVar, long j7, k kVar2, long j8, k kVar3) {
        this.f3829a = str;
        this.f3830b = str2;
        this.f3831c = y6Var;
        this.f3832d = j6;
        this.e = z5;
        this.f3833f = str3;
        this.f3834g = kVar;
        this.f3835h = j7;
        this.f3836i = kVar2;
        this.f3837j = j8;
        this.f3838k = kVar3;
    }
}
