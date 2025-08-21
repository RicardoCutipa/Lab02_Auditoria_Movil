package com.snaptube.musicPlayer;

import android.content.Context;
import android.util.SparseArray;
import com.snaptube.premium.R;
/* loaded from: classes3.dex */
public enum PlayMode {
    RANDOM(1, R.string.play_mode_random),
    ALL_LOOP(2, R.string.play_mode_all_loop),
    SINGLE_LOOP(3, R.string.play_mode_single_loop);
    
    public static final PlayMode DEFAULT_PLAY_MODE;
    public static final PlayMode FIRST_PLAY_MODE;
    public static final PlayMode LAST_PLAY_MODE;
    private static final SparseArray<PlayMode> intToPlayMode = new SparseArray<>();
    private final int code;
    private final int descriptionResId;

    static {
        PlayMode playMode;
        PlayMode playMode2;
        PlayMode playMode3;
        PlayMode[] values;
        DEFAULT_PLAY_MODE = playMode2;
        FIRST_PLAY_MODE = playMode;
        LAST_PLAY_MODE = playMode3;
        for (PlayMode playMode4 : values()) {
            intToPlayMode.put(playMode4.code, playMode4);
        }
    }

    PlayMode(int i, int i2) {
        this.code = i;
        this.descriptionResId = i2;
    }

    public static PlayMode fromInt(int i) {
        PlayMode playMode = intToPlayMode.get(i);
        if (playMode == null) {
            return DEFAULT_PLAY_MODE;
        }
        return playMode;
    }

    public static PlayMode nextPlayMode(PlayMode playMode) {
        int i = playMode.code + 1;
        if (i > LAST_PLAY_MODE.getCode()) {
            return FIRST_PLAY_MODE;
        }
        return fromInt(i);
    }

    public int getCode() {
        return this.code;
    }

    public String getDescription(Context context) {
        return context.getString(this.descriptionResId);
    }
}
