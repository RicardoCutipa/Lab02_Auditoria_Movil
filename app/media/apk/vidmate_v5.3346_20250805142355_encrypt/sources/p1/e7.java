package p1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class e7 extends b1.a {
    public static final Parcelable.Creator<e7> CREATOR = new d7();

    /* renamed from: a  reason: collision with root package name */
    public final String f3518a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3519b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3520c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3521d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3522f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3523g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3524h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f3525i;

    /* renamed from: j  reason: collision with root package name */
    public final long f3526j;

    /* renamed from: k  reason: collision with root package name */
    public final String f3527k;

    /* renamed from: l  reason: collision with root package name */
    public final long f3528l;

    /* renamed from: m  reason: collision with root package name */
    public final long f3529m;

    /* renamed from: n  reason: collision with root package name */
    public final int f3530n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f3531o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f3532p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f3533q;

    /* renamed from: r  reason: collision with root package name */
    public final String f3534r;

    /* renamed from: s  reason: collision with root package name */
    public final Boolean f3535s;

    /* renamed from: t  reason: collision with root package name */
    public final long f3536t;

    /* renamed from: u  reason: collision with root package name */
    public final List<String> f3537u;

    /* renamed from: v  reason: collision with root package name */
    public final String f3538v;

    public e7(String str, String str2, String str3, long j6, String str4, long j7, long j8, String str5, boolean z5, boolean z6, String str6, long j9, long j10, int i6, boolean z7, boolean z8, boolean z9, String str7, Boolean bool, long j11, List<String> list, String str8) {
        a1.n.d(str);
        this.f3518a = str;
        this.f3519b = TextUtils.isEmpty(str2) ? null : str2;
        this.f3520c = str3;
        this.f3526j = j6;
        this.f3521d = str4;
        this.e = j7;
        this.f3522f = j8;
        this.f3523g = str5;
        this.f3524h = z5;
        this.f3525i = z6;
        this.f3527k = str6;
        this.f3528l = j9;
        this.f3529m = j10;
        this.f3530n = i6;
        this.f3531o = z7;
        this.f3532p = z8;
        this.f3533q = z9;
        this.f3534r = str7;
        this.f3535s = bool;
        this.f3536t = j11;
        this.f3537u = list;
        this.f3538v = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.B(parcel, 2, this.f3518a);
        u1.a.B(parcel, 3, this.f3519b);
        u1.a.B(parcel, 4, this.f3520c);
        u1.a.B(parcel, 5, this.f3521d);
        long j6 = this.e;
        u1.a.Q(parcel, 6, 8);
        parcel.writeLong(j6);
        long j7 = this.f3522f;
        u1.a.Q(parcel, 7, 8);
        parcel.writeLong(j7);
        u1.a.B(parcel, 8, this.f3523g);
        boolean z5 = this.f3524h;
        u1.a.Q(parcel, 9, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f3525i;
        u1.a.Q(parcel, 10, 4);
        parcel.writeInt(z6 ? 1 : 0);
        long j8 = this.f3526j;
        u1.a.Q(parcel, 11, 8);
        parcel.writeLong(j8);
        u1.a.B(parcel, 12, this.f3527k);
        long j9 = this.f3528l;
        u1.a.Q(parcel, 13, 8);
        parcel.writeLong(j9);
        long j10 = this.f3529m;
        u1.a.Q(parcel, 14, 8);
        parcel.writeLong(j10);
        int i7 = this.f3530n;
        u1.a.Q(parcel, 15, 4);
        parcel.writeInt(i7);
        boolean z7 = this.f3531o;
        u1.a.Q(parcel, 16, 4);
        parcel.writeInt(z7 ? 1 : 0);
        boolean z8 = this.f3532p;
        u1.a.Q(parcel, 17, 4);
        parcel.writeInt(z8 ? 1 : 0);
        boolean z9 = this.f3533q;
        u1.a.Q(parcel, 18, 4);
        parcel.writeInt(z9 ? 1 : 0);
        u1.a.B(parcel, 19, this.f3534r);
        Boolean bool = this.f3535s;
        if (bool != null) {
            u1.a.Q(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        long j11 = this.f3536t;
        u1.a.Q(parcel, 22, 8);
        parcel.writeLong(j11);
        List<String> list = this.f3537u;
        if (list != null) {
            int D2 = u1.a.D(parcel, 23);
            parcel.writeStringList(list);
            u1.a.P(parcel, D2);
        }
        u1.a.B(parcel, 24, this.f3538v);
        u1.a.P(parcel, D);
    }

    public e7(String str, String str2, String str3, String str4, long j6, long j7, String str5, boolean z5, boolean z6, long j8, String str6, long j9, long j10, int i6, boolean z7, boolean z8, boolean z9, String str7, Boolean bool, long j11, ArrayList arrayList, String str8) {
        this.f3518a = str;
        this.f3519b = str2;
        this.f3520c = str3;
        this.f3526j = j8;
        this.f3521d = str4;
        this.e = j6;
        this.f3522f = j7;
        this.f3523g = str5;
        this.f3524h = z5;
        this.f3525i = z6;
        this.f3527k = str6;
        this.f3528l = j9;
        this.f3529m = j10;
        this.f3530n = i6;
        this.f3531o = z7;
        this.f3532p = z8;
        this.f3533q = z9;
        this.f3534r = str7;
        this.f3535s = bool;
        this.f3536t = j11;
        this.f3537u = arrayList;
        this.f3538v = str8;
    }
}
