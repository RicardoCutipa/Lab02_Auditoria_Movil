package com.google.android.exoplayer2;

import com.google.android.exoplayer2.i;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ar6;
import o.ih6;
import o.wk4;
/* loaded from: classes2.dex */
public interface Renderer extends i.b {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface State {
    }

    void c(ih6 ih6Var, Format[] formatArr, ar6 ar6Var, long j, boolean z, long j2);

    void d(float f);

    void disable();

    void e(Format[] formatArr, ar6 ar6Var, long j);

    long f();

    RendererCapabilities getCapabilities();

    wk4 getMediaClock();

    int getState();

    ar6 getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError();

    void render(long j, long j2);

    void reset();

    void resetPosition(long j);

    void setCurrentStreamFinal();

    void setIndex(int i);

    void start();

    void stop();
}
