package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class Music implements JsonModel {
    private final Video video;

    public Music(Video video) {
        this.video = video;
    }

    public Video getAsVideo() {
        return this.video;
    }
}
