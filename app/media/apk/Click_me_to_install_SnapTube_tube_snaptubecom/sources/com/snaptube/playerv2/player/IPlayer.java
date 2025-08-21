package com.snaptube.playerv2.player;

import android.view.ViewGroup;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import o.ke3;
import o.qh3;
/* loaded from: classes3.dex */
public interface IPlayer extends qh3 {

    @Target({ElementType.METHOD, ElementType.PARAMETER})
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/snaptube/playerv2/player/IPlayer$State;", "", "exoplayer-v2_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FUNCTION})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    /* loaded from: classes3.dex */
    public @interface State {
    }

    boolean g();

    String getName();

    boolean getPlayWhenReady();

    Exception getPlaybackError();

    int getPlaybackState();

    void j(ke3 ke3Var);

    void l(VideoPlayInfo videoPlayInfo);

    void q(VideoPlayInfo videoPlayInfo, long j);

    void release();

    void s(ke3 ke3Var);

    void setPlayWhenReady(boolean z);

    void setVolume(float f);

    void stop();

    void t();

    void u(ViewGroup viewGroup);
}
