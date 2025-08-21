package n1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class hb extends b1.a {
    public static final Parcelable.Creator<hb> CREATOR = new gb();

    /* renamed from: a  reason: collision with root package name */
    public final long f2860a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2861b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2862c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2863d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2864f;

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f2865g;

    public hb(long j6, long j7, boolean z5, String str, String str2, String str3, Bundle bundle) {
        this.f2860a = j6;
        this.f2861b = j7;
        this.f2862c = z5;
        this.f2863d = str;
        this.e = str2;
        this.f2864f = str3;
        this.f2865g = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        long j6 = this.f2860a;
        u1.a.Q(parcel, 1, 8);
        parcel.writeLong(j6);
        long j7 = this.f2861b;
        u1.a.Q(parcel, 2, 8);
        parcel.writeLong(j7);
        boolean z5 = this.f2862c;
        u1.a.Q(parcel, 3, 4);
        parcel.writeInt(z5 ? 1 : 0);
        u1.a.B(parcel, 4, this.f2863d);
        u1.a.B(parcel, 5, this.e);
        u1.a.B(parcel, 6, this.f2864f);
        u1.a.y(parcel, 7, this.f2865g);
        u1.a.P(parcel, D);
    }
}
