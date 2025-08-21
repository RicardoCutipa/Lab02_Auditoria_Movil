package com.snaptube.exoplayer.log;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/snaptube/exoplayer/log/PlayLogAction;", "", "(Ljava/lang/String;I)V", "getActionString", "", "isAudio", "", "PLAY", "FINISH_EXTRACT", "START", "STOP", "ERROR", "exoplayer_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public enum PlayLogAction {
    PLAY,
    FINISH_EXTRACT,
    START,
    STOP,
    ERROR;

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlayLogAction.values().length];
            try {
                iArr[PlayLogAction.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayLogAction.FINISH_EXTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayLogAction.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayLogAction.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlayLogAction.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    @NotNull
    public final String getActionString(boolean z) {
        int i = a.a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (z) {
                                return "online_playback.audio_error";
                            }
                            return "online_playback.error";
                        }
                        throw new NoWhenBranchMatchedException();
                    } else if (z) {
                        return "online_playback.audio_stop";
                    } else {
                        return "online_playback.play_stop";
                    }
                } else if (z) {
                    return "online_playback.audio_start";
                } else {
                    return "online_playback.video_start";
                }
            } else if (z) {
                return "online_playback.audio_finish_extract";
            } else {
                return "online_playback.finish_extract";
            }
        } else if (z) {
            return "online_playback.play_audio";
        } else {
            return "online_playback.play_video";
        }
    }
}
