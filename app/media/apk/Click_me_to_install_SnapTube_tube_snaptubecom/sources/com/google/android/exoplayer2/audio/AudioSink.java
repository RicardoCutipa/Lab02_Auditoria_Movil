package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import o.hz;
import o.it5;
import o.jv;
/* loaded from: classes2.dex */
public interface AudioSink {

    /* loaded from: classes2.dex */
    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable th) {
            super(th);
        }

        public ConfigurationException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        public InitializationException(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.audioTrackState = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i) {
            super("AudioTrack write failed: " + i);
            this.errorCode = i;
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void onAudioSessionId(int i);

        void onPositionDiscontinuity();

        void onUnderrun(int i, long j, long j2);
    }

    void b(it5 it5Var);

    void c(jv jvVar);

    void configure(int i, int i2, int i3, int i4, int[] iArr, int i5, int i6);

    void d(a aVar);

    void disableTunneling();

    void e(hz hzVar);

    void enableTunnelingV21(int i);

    boolean f(int i, int i2);

    void flush();

    long getCurrentPositionUs(boolean z);

    it5 getPlaybackParameters();

    boolean handleBuffer(ByteBuffer byteBuffer, long j);

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream();

    void reset();

    void setVolume(float f);
}
