package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public final class Tracking {
    private final String cpn;
    private final long elapsedMediaTimeSeconds;
    private final String name;
    private final String url;
    private final int ver;

    /* loaded from: classes3.dex */
    public static class TrackingBuilder {
        private String cpn;
        private long elapsedMediaTimeSeconds;
        private String name;
        private String url;
        private int ver;

        public Tracking build() {
            return new Tracking(this.url, this.name, this.cpn, this.ver, this.elapsedMediaTimeSeconds);
        }

        public TrackingBuilder cpn(String str) {
            this.cpn = str;
            return this;
        }

        public TrackingBuilder elapsedMediaTimeSeconds(long j) {
            this.elapsedMediaTimeSeconds = j;
            return this;
        }

        public TrackingBuilder name(String str) {
            this.name = str;
            return this;
        }

        public String toString() {
            String str = this.url;
            String str2 = this.name;
            String str3 = this.cpn;
            int i = this.ver;
            long j = this.elapsedMediaTimeSeconds;
            return "Tracking.TrackingBuilder(url=" + str + ", name=" + str2 + ", cpn=" + str3 + ", ver=" + i + ", elapsedMediaTimeSeconds=" + j + ")";
        }

        public TrackingBuilder url(String str) {
            this.url = str;
            return this;
        }

        public TrackingBuilder ver(int i) {
            this.ver = i;
            return this;
        }
    }

    public Tracking(String str, String str2, String str3, int i, long j) {
        this.url = str;
        this.name = str2;
        this.cpn = str3;
        this.ver = i;
        this.elapsedMediaTimeSeconds = j;
    }

    public static TrackingBuilder builder() {
        return new TrackingBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tracking)) {
            return false;
        }
        Tracking tracking = (Tracking) obj;
        if (getVer() != tracking.getVer() || getElapsedMediaTimeSeconds() != tracking.getElapsedMediaTimeSeconds()) {
            return false;
        }
        String url = getUrl();
        String url2 = tracking.getUrl();
        if (url != null ? !url.equals(url2) : url2 != null) {
            return false;
        }
        String name = getName();
        String name2 = tracking.getName();
        if (name != null ? !name.equals(name2) : name2 != null) {
            return false;
        }
        String cpn = getCpn();
        String cpn2 = tracking.getCpn();
        if (cpn != null ? cpn.equals(cpn2) : cpn2 == null) {
            return true;
        }
        return false;
    }

    public String getCpn() {
        return this.cpn;
    }

    public long getElapsedMediaTimeSeconds() {
        return this.elapsedMediaTimeSeconds;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVer() {
        return this.ver;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        long elapsedMediaTimeSeconds = getElapsedMediaTimeSeconds();
        String url = getUrl();
        int ver = (((getVer() + 59) * 59) + ((int) (elapsedMediaTimeSeconds ^ (elapsedMediaTimeSeconds >>> 32)))) * 59;
        int i = 43;
        if (url == null) {
            hashCode = 43;
        } else {
            hashCode = url.hashCode();
        }
        int i2 = ver + hashCode;
        String name = getName();
        int i3 = i2 * 59;
        if (name == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = name.hashCode();
        }
        int i4 = i3 + hashCode2;
        String cpn = getCpn();
        int i5 = i4 * 59;
        if (cpn != null) {
            i = cpn.hashCode();
        }
        return i5 + i;
    }

    public String toString() {
        String url = getUrl();
        String name = getName();
        String cpn = getCpn();
        int ver = getVer();
        long elapsedMediaTimeSeconds = getElapsedMediaTimeSeconds();
        return "Tracking(url=" + url + ", name=" + name + ", cpn=" + cpn + ", ver=" + ver + ", elapsedMediaTimeSeconds=" + elapsedMediaTimeSeconds + ")";
    }

    public Tracking withCpn(String str) {
        if (this.cpn == str) {
            return this;
        }
        return new Tracking(this.url, this.name, str, this.ver, this.elapsedMediaTimeSeconds);
    }

    public Tracking withElapsedMediaTimeSeconds(long j) {
        if (this.elapsedMediaTimeSeconds == j) {
            return this;
        }
        return new Tracking(this.url, this.name, this.cpn, this.ver, j);
    }

    public Tracking withName(String str) {
        if (this.name == str) {
            return this;
        }
        return new Tracking(this.url, str, this.cpn, this.ver, this.elapsedMediaTimeSeconds);
    }

    public Tracking withUrl(String str) {
        if (this.url == str) {
            return this;
        }
        return new Tracking(str, this.name, this.cpn, this.ver, this.elapsedMediaTimeSeconds);
    }

    public Tracking withVer(int i) {
        if (this.ver == i) {
            return this;
        }
        return new Tracking(this.url, this.name, this.cpn, i, this.elapsedMediaTimeSeconds);
    }
}
