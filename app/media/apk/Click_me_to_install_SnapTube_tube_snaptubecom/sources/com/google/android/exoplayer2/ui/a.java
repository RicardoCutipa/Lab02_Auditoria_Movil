package com.google.android.exoplayer2.ui;
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: com.google.android.exoplayer2.ui.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0225a {
        void b(a aVar, long j);

        void c(a aVar, long j, boolean z);

        void d(a aVar, long j);
    }

    void a(InterfaceC0225a interfaceC0225a);

    long getPreferredUpdateDelay();

    void setAdGroupTimesMs(long[] jArr, boolean[] zArr, int i);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
