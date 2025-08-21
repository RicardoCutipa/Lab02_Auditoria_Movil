package com.bumptech.glide.request;

import o.ei6;
/* loaded from: classes.dex */
public interface RequestCoordinator {

    /* loaded from: classes.dex */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    void b(ei6 ei6Var);

    void c(ei6 ei6Var);

    boolean e(ei6 ei6Var);

    boolean g(ei6 ei6Var);

    RequestCoordinator getRoot();

    boolean i(ei6 ei6Var);
}
