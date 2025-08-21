package com.beaglebuddy.id3.pojo;

import com.beaglebuddy.id3.enums.v23.FrameType;
/* loaded from: classes.dex */
public class SynchronizedLyric {
    private String text;
    private int timeStamp;

    public SynchronizedLyric(String str, int i) {
        if (i >= 0) {
            this.text = str == null ? "" : str;
            this.timeStamp = i;
            return;
        }
        throw new IllegalArgumentException("The time stamp field in a synchronized lyric, " + str + ", in the " + FrameType.SYNCHRONIZED_LYRIC_TEXT.getId() + " frame contains an invalid value, " + i + ".  It must be >= 0.");
    }

    public String getText() {
        return this.text;
    }

    public int getTimeStamp() {
        return this.timeStamp;
    }

    public String toString() {
        return "" + this.timeStamp + ": " + this.text;
    }
}
