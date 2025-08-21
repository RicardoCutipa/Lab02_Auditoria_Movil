package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class Thumbnail {
    private int height;
    private String url;
    private int width;

    /* loaded from: classes3.dex */
    public static class ThumbnailBuilder {
        private int height;
        private String url;
        private int width;

        public Thumbnail build() {
            return new Thumbnail(this.url, this.width, this.height);
        }

        public ThumbnailBuilder height(int i) {
            this.height = i;
            return this;
        }

        public String toString() {
            String str = this.url;
            int i = this.width;
            int i2 = this.height;
            return "Thumbnail.ThumbnailBuilder(url=" + str + ", width=" + i + ", height=" + i2 + ")";
        }

        public ThumbnailBuilder url(String str) {
            this.url = str;
            return this;
        }

        public ThumbnailBuilder width(int i) {
            this.width = i;
            return this;
        }
    }

    public Thumbnail(String str, int i, int i2) {
        this.url = str;
        this.width = i;
        this.height = i2;
    }

    public static ThumbnailBuilder builder() {
        return new ThumbnailBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Thumbnail;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Thumbnail)) {
            return false;
        }
        Thumbnail thumbnail = (Thumbnail) obj;
        if (!thumbnail.canEqual(this) || getWidth() != thumbnail.getWidth() || getHeight() != thumbnail.getHeight()) {
            return false;
        }
        String url = getUrl();
        String url2 = thumbnail.getUrl();
        if (url != null ? url.equals(url2) : url2 == null) {
            return true;
        }
        return false;
    }

    public int getHeight() {
        return this.height;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode;
        int width = ((getWidth() + 59) * 59) + getHeight();
        String url = getUrl();
        int i = width * 59;
        if (url == null) {
            hashCode = 43;
        } else {
            hashCode = url.hashCode();
        }
        return i + hashCode;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        String url = getUrl();
        int width = getWidth();
        int height = getHeight();
        return "Thumbnail(url=" + url + ", width=" + width + ", height=" + height + ")";
    }
}
