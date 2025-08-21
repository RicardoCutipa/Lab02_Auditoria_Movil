package j4;

import k3.e;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SubscriptionHelper.java */
/* loaded from: classes.dex */
public final class c implements t5.c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f2097a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ c[] f2098b;

    static {
        c cVar = new c();
        f2097a = cVar;
        f2098b = new c[]{cVar};
    }

    public static boolean f(long j6) {
        if (j6 <= 0) {
            m4.a.b(new IllegalArgumentException(e.d("n > 0 required but it was ", j6)));
            return false;
        }
        return true;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f2098b.clone();
    }

    @Override // t5.c
    public final void cancel() {
    }

    @Override // t5.c
    public final void g(long j6) {
    }
}
