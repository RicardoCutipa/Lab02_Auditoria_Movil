package com.mopub.common;

import android.os.SystemClock;
import o.zu4;
/* loaded from: classes3.dex */
public class DoubleTimeTracker {
    public volatile State a;
    public long b;
    public long c;
    public final a d;

    /* loaded from: classes3.dex */
    public enum State {
        STARTED,
        PAUSED
    }

    /* loaded from: classes3.dex */
    public interface a {
        long a();
    }

    /* loaded from: classes3.dex */
    public static class b implements a {
        public b() {
        }

        @Override // com.mopub.common.DoubleTimeTracker.a
        public long a() {
            return SystemClock.elapsedRealtime();
        }
    }

    public DoubleTimeTracker() {
        this(new b());
    }

    public final synchronized long a() {
        if (this.a == State.PAUSED) {
            return 0L;
        }
        return this.d.a() - this.b;
    }

    public synchronized void b() {
        State state = this.a;
        State state2 = State.PAUSED;
        if (state == state2) {
            zu4.d("DoubleTimeTracker already paused.");
            return;
        }
        this.c += a();
        this.b = 0L;
        this.a = state2;
    }

    public synchronized void c() {
        State state = this.a;
        State state2 = State.STARTED;
        if (state == state2) {
            zu4.d("DoubleTimeTracker already started.");
            return;
        }
        this.a = state2;
        this.b = this.d.a();
    }

    public DoubleTimeTracker(a aVar) {
        this.d = aVar;
        this.a = State.PAUSED;
    }
}
