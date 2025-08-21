package p1;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class y6 extends b1.a {
    public static final Parcelable.Creator<y6> CREATOR = new b7();

    /* renamed from: a  reason: collision with root package name */
    public final int f4070a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4071b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4072c;

    /* renamed from: d  reason: collision with root package name */
    public final Long f4073d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4074f;

    /* renamed from: g  reason: collision with root package name */
    public final Double f4075g;

    public y6(a7 a7Var) {
        this(a7Var.f3445c, a7Var.f3444b, a7Var.f3446d, a7Var.e);
    }

    public final Object h() {
        Long l6 = this.f4073d;
        if (l6 != null) {
            return l6;
        }
        Double d2 = this.f4075g;
        if (d2 != null) {
            return d2;
        }
        String str = this.e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        int i7 = this.f4070a;
        u1.a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        u1.a.B(parcel, 2, this.f4071b);
        long j6 = this.f4072c;
        u1.a.Q(parcel, 3, 8);
        parcel.writeLong(j6);
        Long l6 = this.f4073d;
        if (l6 != null) {
            u1.a.Q(parcel, 4, 8);
            parcel.writeLong(l6.longValue());
        }
        u1.a.B(parcel, 6, this.e);
        u1.a.B(parcel, 7, this.f4074f);
        Double d2 = this.f4075g;
        if (d2 != null) {
            u1.a.Q(parcel, 8, 8);
            parcel.writeDouble(d2.doubleValue());
        }
        u1.a.P(parcel, D);
    }

    public y6(String str, String str2, long j6, Object obj) {
        a1.n.d(str);
        this.f4070a = 2;
        this.f4071b = str;
        this.f4072c = j6;
        this.f4074f = str2;
        if (obj == null) {
            this.f4073d = null;
            this.f4075g = null;
            this.e = null;
        } else if (obj instanceof Long) {
            this.f4073d = (Long) obj;
            this.f4075g = null;
            this.e = null;
        } else if (obj instanceof String) {
            this.f4073d = null;
            this.f4075g = null;
            this.e = (String) obj;
        } else if (obj instanceof Double) {
            this.f4073d = null;
            this.f4075g = (Double) obj;
            this.e = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    public y6(int i6, String str, long j6, Long l6, Float f6, String str2, String str3, Double d2) {
        this.f4070a = i6;
        this.f4071b = str;
        this.f4072c = j6;
        this.f4073d = l6;
        if (i6 == 1) {
            this.f4075g = f6 != null ? Double.valueOf(f6.doubleValue()) : null;
        } else {
            this.f4075g = d2;
        }
        this.e = str2;
        this.f4074f = str3;
    }
}
