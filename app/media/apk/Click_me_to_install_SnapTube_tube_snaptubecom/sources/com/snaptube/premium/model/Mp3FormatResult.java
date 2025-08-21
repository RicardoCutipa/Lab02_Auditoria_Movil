package com.snaptube.premium.model;

import java.io.Serializable;
import java.util.List;
/* loaded from: classes4.dex */
public class Mp3FormatResult implements Serializable {
    private List<MediaInfo> mediaInfoList;
    private Status status;

    /* loaded from: classes4.dex */
    public class MediaInfo implements Serializable {
        private String formatAlias;
        private String formatExt;
        private long size;
        private String tag;

        public MediaInfo() {
        }

        public String getFormatAlias() {
            return this.formatAlias;
        }

        public String getFormatExt() {
            return this.formatExt;
        }

        public long getSize() {
            return this.size;
        }

        public String getTag() {
            return this.tag;
        }
    }

    /* loaded from: classes4.dex */
    public class Status implements Serializable {
        private int statusCode;
        private String statusDescription;

        public Status() {
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public String getStatusDescription() {
            return this.statusDescription;
        }
    }

    public List<MediaInfo> getMediaInfoList() {
        return this.mediaInfoList;
    }

    public Status getStatus() {
        return this.status;
    }
}
