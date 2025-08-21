package com.phoenix.download;

import com.wandoujia.download.rpc.h;
/* loaded from: classes3.dex */
public interface DownloadInfo {

    /* loaded from: classes3.dex */
    public enum ContentType {
        APP,
        AUDIO,
        VIDEO,
        IMAGE,
        COMIC,
        PATCH,
        MISC,
        DATA_PACKET,
        VIDEO_YOUTUBE,
        UNKNOWN,
        CAPTION,
        BT_MOVIE,
        EXTENSION,
        LYRIC,
        SUBTITLE
    }

    /* loaded from: classes3.dex */
    public enum Status {
        SUCCESS(0),
        FAILED(1),
        DELETED(2),
        CANCELED(3),
        PENDING(4),
        PAUSED(5),
        CREATED(6),
        DOWNLOADING(7);
        
        private final int priority;

        Status(int i) {
            this.priority = i;
        }

        public int getPriority() {
            return this.priority;
        }
    }

    long c();

    h d();

    long e();

    String f(String str);

    String g();

    ContentType getContentType();

    String getFilePath();

    long getId();

    Status getStatus();

    String getTitle();

    String h();

    long i();

    boolean isVisible();

    long j();

    String k();
}
