package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.SessionVerbosity;
import com.google.firebase.perf.v1.h;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import o.h11;
import o.wt0;
/* loaded from: classes2.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new a();
    public final String a;
    public final Timer b;
    public boolean c;

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PerfSession[] newArray(int i) {
            return new PerfSession[i];
        }
    }

    public /* synthetic */ PerfSession(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static h[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        h[] hVarArr = new h[list.size()];
        h a2 = ((PerfSession) list.get(0)).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            h a3 = ((PerfSession) list.get(i)).a();
            if (!z && ((PerfSession) list.get(i)).h()) {
                hVarArr[0] = a3;
                hVarArr[i] = a2;
                z = true;
            } else {
                hVarArr[i] = a3;
            }
        }
        if (!z) {
            hVarArr[0] = a2;
        }
        return hVarArr;
    }

    public static PerfSession c() {
        PerfSession perfSession = new PerfSession(UUID.randomUUID().toString().replace("-", ""), new wt0());
        perfSession.j(n());
        return perfSession;
    }

    public static boolean n() {
        h11 g = h11.g();
        if (g.K() && Math.random() < g.D()) {
            return true;
        }
        return false;
    }

    public h a() {
        h.c i = h.n().i(this.a);
        if (this.c) {
            i.h(SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS);
        }
        return (h) i.build();
    }

    public Timer d() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        if (TimeUnit.MICROSECONDS.toMinutes(this.b.c()) > h11.g().A()) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.c;
    }

    public boolean h() {
        return this.c;
    }

    public String i() {
        return this.a;
    }

    public void j(boolean z) {
        this.c = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.b, 0);
    }

    public PerfSession(String str, wt0 wt0Var) {
        this.c = false;
        this.a = str;
        this.b = wt0Var.a();
    }

    public PerfSession(Parcel parcel) {
        this.c = false;
        this.a = parcel.readString();
        this.c = parcel.readByte() != 0;
        this.b = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }
}
