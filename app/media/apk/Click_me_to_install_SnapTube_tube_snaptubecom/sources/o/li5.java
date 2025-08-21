package o;

import rx.Notification;
import rx.c;
/* loaded from: classes5.dex */
public final class li5 implements c.b {

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public boolean a;
        public final /* synthetic */ nr7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, nr7 nr7Var2) {
            super(nr7Var);
            this.b = nr7Var2;
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(Notification notification) {
            int i = b.a[notification.d().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        onError(new IllegalArgumentException("Unsupported notification type: " + notification));
                        return;
                    }
                    onCompleted();
                    return;
                }
                onError(notification.e());
            } else if (!this.a) {
                this.b.onNext(notification.f());
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.a) {
                this.a = true;
                this.b.onCompleted();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.a) {
                this.a = true;
                this.b.onError(th);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Notification.Kind.values().length];
            a = iArr;
            try {
                iArr[Notification.Kind.OnNext.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Notification.Kind.OnError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Notification.Kind.OnCompleted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c {
        public static final li5 a = new li5();
    }

    public static li5 b() {
        return c.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        return new a(nr7Var, nr7Var);
    }
}
