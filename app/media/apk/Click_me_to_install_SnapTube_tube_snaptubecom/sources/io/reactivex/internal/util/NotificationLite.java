package io.reactivex.internal.util;

import java.io.Serializable;
import o.co1;
import o.mr7;
import o.pd5;
import o.rr7;
import o.sc5;
/* loaded from: classes5.dex */
public enum NotificationLite {
    COMPLETE;

    /* loaded from: classes5.dex */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final co1 upstream;

        public DisposableNotification(co1 co1Var) {
            this.upstream = co1Var;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    /* loaded from: classes5.dex */
    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public ErrorNotification(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return sc5.c(this.e, ((ErrorNotification) obj).e);
            }
            return false;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    /* loaded from: classes5.dex */
    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final rr7 upstream;

        public SubscriptionNotification(rr7 rr7Var) {
            this.upstream = rr7Var;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static <T> boolean accept(Object obj, mr7 mr7Var) {
        if (obj == COMPLETE) {
            mr7Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            mr7Var.onError(((ErrorNotification) obj).e);
            return true;
        } else {
            mr7Var.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, mr7 mr7Var) {
        if (obj == COMPLETE) {
            mr7Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            mr7Var.onError(((ErrorNotification) obj).e);
            return true;
        } else if (obj instanceof SubscriptionNotification) {
            mr7Var.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        } else {
            mr7Var.onNext(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(co1 co1Var) {
        return new DisposableNotification(co1Var);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static co1 getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).e;
    }

    public static rr7 getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        if (obj == COMPLETE) {
            return true;
        }
        return false;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(rr7 rr7Var) {
        return new SubscriptionNotification(rr7Var);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, pd5 pd5Var) {
        if (obj == COMPLETE) {
            pd5Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            pd5Var.onError(((ErrorNotification) obj).e);
            return true;
        } else {
            pd5Var.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, pd5 pd5Var) {
        if (obj == COMPLETE) {
            pd5Var.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            pd5Var.onError(((ErrorNotification) obj).e);
            return true;
        } else if (obj instanceof DisposableNotification) {
            pd5Var.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        } else {
            pd5Var.onNext(obj);
            return false;
        }
    }
}
