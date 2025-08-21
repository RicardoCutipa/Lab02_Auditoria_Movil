package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.b98;
import o.bo5;
import o.h11;
import o.l68;
import o.oh;
import o.p47;
import o.ur;
import o.wr;
import o.wt0;
/* loaded from: classes2.dex */
public class Trace extends wr implements Parcelable, p47 {
    public final WeakReference a;
    public final Trace b;
    public final GaugeManager c;
    public final String d;
    public final Map e;
    public final Map f;
    public final List g;
    public final List h;
    public final b98 i;
    public final wt0 j;
    public Timer k;
    public Timer l;
    public static final oh m = oh.e();
    public static final Map n = new ConcurrentHashMap();
    @Keep
    public static final Parcelable.Creator<Trace> CREATOR = new a();

    /* renamed from: o  reason: collision with root package name */
    public static final Parcelable.Creator f266o = new b();

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    public /* synthetic */ Trace(Parcel parcel, boolean z, a aVar) {
        this(parcel, z);
    }

    @Override // o.p47
    public void a(PerfSession perfSession) {
        if (perfSession == null) {
            m.j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else if (j() && !p()) {
            this.g.add(perfSession);
        }
    }

    public final void b(String str, String str2) {
        if (!p()) {
            if (!this.f.containsKey(str) && this.f.size() >= 5) {
                throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
            }
            bo5.d(str, str2);
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.d));
    }

    public Map c() {
        return this.e;
    }

    public Timer d() {
        return this.l;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.d;
    }

    public List f() {
        List unmodifiableList;
        synchronized (this.g) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.g) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return unmodifiableList;
    }

    public void finalize() {
        try {
            if (n()) {
                m.k("Trace '%s' is started but not stopped when it is destructed!", this.d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    @Nullable
    @Keep
    public String getAttribute(@NonNull String str) {
        return (String) this.f.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        Counter counter;
        if (str != null) {
            counter = (Counter) this.e.get(str.trim());
        } else {
            counter = null;
        }
        if (counter == null) {
            return 0L;
        }
        return counter.a();
    }

    public Timer h() {
        return this.k;
    }

    public List i() {
        return this.h;
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j) {
        String e = bo5.e(str);
        if (e != null) {
            m.d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, e);
        } else if (!j()) {
            m.k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.d);
        } else if (p()) {
            m.k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.d);
        } else {
            Counter q = q(str.trim());
            q.c(j);
            m.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(q.a()), this.d);
        }
    }

    public boolean j() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (j() && !p()) {
            return true;
        }
        return false;
    }

    public boolean p() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        boolean z = true;
        try {
            str = str.trim();
            str2 = str2.trim();
            b(str, str2);
            m.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.d);
        } catch (Exception e) {
            m.d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e.getMessage());
            z = false;
        }
        if (z) {
            this.f.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j) {
        String e = bo5.e(str);
        if (e != null) {
            m.d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, e);
        } else if (!j()) {
            m.k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.d);
        } else if (p()) {
            m.k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.d);
        } else {
            q(str.trim()).d(j);
            m.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), this.d);
        }
    }

    public final Counter q(String str) {
        Counter counter = (Counter) this.e.get(str);
        if (counter == null) {
            Counter counter2 = new Counter(str);
            this.e.put(str, counter2);
            return counter2;
        }
        return counter;
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (p()) {
            m.c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f.remove(str);
        }
    }

    public final void s(Timer timer) {
        if (this.h.isEmpty()) {
            return;
        }
        Trace trace = (Trace) this.h.get(this.h.size() - 1);
        if (trace.l == null) {
            trace.l = timer;
        }
    }

    @Keep
    public void start() {
        if (!h11.g().K()) {
            m.a("Trace feature is disabled.");
            return;
        }
        String f = bo5.f(this.d);
        if (f != null) {
            m.d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.d, f);
        } else if (this.k != null) {
            m.d("Trace '%s' has already started, should not start again!", this.d);
        } else {
            this.k = this.j.a();
            registerForAppState();
            PerfSession perfSession = SessionManager.getInstance().perfSession();
            SessionManager.getInstance().registerForSessionUpdates(this.a);
            a(perfSession);
            if (perfSession.f()) {
                this.c.collectGaugeMetricOnce(perfSession.d());
            }
        }
    }

    @Keep
    public void stop() {
        if (!j()) {
            m.d("Trace '%s' has not been started so unable to stop!", this.d);
        } else if (p()) {
            m.d("Trace '%s' has already stopped, should not stop again!", this.d);
        } else {
            SessionManager.getInstance().unregisterForSessionUpdates(this.a);
            unregisterForAppState();
            Timer a2 = this.j.a();
            this.l = a2;
            if (this.b == null) {
                s(a2);
                if (!this.d.isEmpty()) {
                    this.i.C(new l68(this).a(), getAppState());
                    if (SessionManager.getInstance().perfSession().f()) {
                        this.c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
                        return;
                    }
                    return;
                }
                m.c("Trace name is empty, no log is sent to server");
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeParcelable(this.b, 0);
        parcel.writeString(this.d);
        parcel.writeList(this.h);
        parcel.writeMap(this.e);
        parcel.writeParcelable(this.k, 0);
        parcel.writeParcelable(this.l, 0);
        synchronized (this.g) {
            parcel.writeList(this.g);
        }
    }

    public Trace(String str, b98 b98Var, wt0 wt0Var, ur urVar) {
        this(str, b98Var, wt0Var, urVar, GaugeManager.getInstance());
    }

    public Trace(String str, b98 b98Var, wt0 wt0Var, ur urVar, GaugeManager gaugeManager) {
        super(urVar);
        this.a = new WeakReference(this);
        this.b = null;
        this.d = str.trim();
        this.h = new ArrayList();
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.j = wt0Var;
        this.i = b98Var;
        this.g = Collections.synchronizedList(new ArrayList());
        this.c = gaugeManager;
    }

    public Trace(Parcel parcel, boolean z) {
        super(z ? null : ur.b());
        this.a = new WeakReference(this);
        this.b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.e = concurrentHashMap;
        this.f = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.k = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.l = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        this.g = synchronizedList;
        parcel.readList(synchronizedList, PerfSession.class.getClassLoader());
        if (z) {
            this.i = null;
            this.j = null;
            this.c = null;
            return;
        }
        this.i = b98.k();
        this.j = new wt0();
        this.c = GaugeManager.getInstance();
    }
}
