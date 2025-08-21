package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import d1.d;
import java.util.List;
import u1.a;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new d();

    /* renamed from: a  reason: collision with root package name */
    public final int f415a;

    /* renamed from: b  reason: collision with root package name */
    public final long f416b;

    /* renamed from: c  reason: collision with root package name */
    public int f417c;

    /* renamed from: d  reason: collision with root package name */
    public final String f418d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f419f;

    /* renamed from: g  reason: collision with root package name */
    public final int f420g;

    /* renamed from: h  reason: collision with root package name */
    public final List<String> f421h;

    /* renamed from: i  reason: collision with root package name */
    public final String f422i;

    /* renamed from: j  reason: collision with root package name */
    public final long f423j;

    /* renamed from: k  reason: collision with root package name */
    public int f424k;

    /* renamed from: l  reason: collision with root package name */
    public final String f425l;

    /* renamed from: m  reason: collision with root package name */
    public final float f426m;

    /* renamed from: n  reason: collision with root package name */
    public final long f427n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f428o;

    /* renamed from: p  reason: collision with root package name */
    public long f429p = -1;

    public WakeLockEvent(int i6, long j6, int i7, String str, int i8, List<String> list, String str2, long j7, int i9, String str3, String str4, float f6, long j8, String str5, boolean z5) {
        this.f415a = i6;
        this.f416b = j6;
        this.f417c = i7;
        this.f418d = str;
        this.e = str3;
        this.f419f = str5;
        this.f420g = i8;
        this.f421h = list;
        this.f422i = str2;
        this.f423j = j7;
        this.f424k = i9;
        this.f425l = str4;
        this.f426m = f6;
        this.f427n = j8;
        this.f428o = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = a.D(parcel, 20293);
        int i7 = this.f415a;
        a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        long j6 = this.f416b;
        a.Q(parcel, 2, 8);
        parcel.writeLong(j6);
        a.B(parcel, 4, this.f418d);
        int i8 = this.f420g;
        a.Q(parcel, 5, 4);
        parcel.writeInt(i8);
        List<String> list = this.f421h;
        if (list != null) {
            int D2 = a.D(parcel, 6);
            parcel.writeStringList(list);
            a.P(parcel, D2);
        }
        long j7 = this.f423j;
        a.Q(parcel, 8, 8);
        parcel.writeLong(j7);
        a.B(parcel, 10, this.e);
        int i9 = this.f417c;
        a.Q(parcel, 11, 4);
        parcel.writeInt(i9);
        a.B(parcel, 12, this.f422i);
        a.B(parcel, 13, this.f425l);
        int i10 = this.f424k;
        a.Q(parcel, 14, 4);
        parcel.writeInt(i10);
        float f6 = this.f426m;
        a.Q(parcel, 15, 4);
        parcel.writeFloat(f6);
        long j8 = this.f427n;
        a.Q(parcel, 16, 8);
        parcel.writeLong(j8);
        a.B(parcel, 17, this.f419f);
        boolean z5 = this.f428o;
        a.Q(parcel, 18, 4);
        parcel.writeInt(z5 ? 1 : 0);
        a.P(parcel, D);
    }
}
