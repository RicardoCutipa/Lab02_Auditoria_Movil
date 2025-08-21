package n1;

import android.database.ContentObserver;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class c1 extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2764a = 1;

    public c1() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        switch (this.f2764a) {
            case 0:
                a1.e.set(true);
                return;
            default:
                n1.f2960i.incrementAndGet();
                return;
        }
    }

    public c1(int i6) {
        super(null);
    }
}
