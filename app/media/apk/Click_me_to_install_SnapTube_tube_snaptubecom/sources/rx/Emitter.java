package rx;

import o.qd5;
/* loaded from: classes5.dex */
public interface Emitter extends qd5 {

    /* loaded from: classes5.dex */
    public enum BackpressureMode {
        NONE,
        ERROR,
        BUFFER,
        DROP,
        LATEST
    }
}
