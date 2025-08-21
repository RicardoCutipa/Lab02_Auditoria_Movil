package com.mbridge.msdk.dycreator.bus;
/* loaded from: classes2.dex */
final class PendingPostQueue {
    private PendingPost a;
    private PendingPost b;

    public final synchronized void a(PendingPost pendingPost) {
        try {
            if (pendingPost != null) {
                PendingPost pendingPost2 = this.b;
                if (pendingPost2 != null) {
                    pendingPost2.c = pendingPost;
                    this.b = pendingPost;
                } else if (this.a == null) {
                    this.b = pendingPost;
                    this.a = pendingPost;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } else {
                throw new NullPointerException("null cannot be enqueued");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized PendingPost a() {
        PendingPost pendingPost;
        pendingPost = this.a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.c;
            this.a = pendingPost2;
            if (pendingPost2 == null) {
                this.b = null;
            }
        }
        return pendingPost;
    }

    public final synchronized PendingPost a(int i) throws InterruptedException {
        try {
            if (this.a == null) {
                wait(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a();
    }
}
