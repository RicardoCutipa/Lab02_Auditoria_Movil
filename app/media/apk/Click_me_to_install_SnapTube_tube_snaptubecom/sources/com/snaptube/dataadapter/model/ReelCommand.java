package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class ReelCommand {
    private ReelWatchEndpoint reelWatchEndpoint;
    private WebCommandMetadata webCommandMetadata;

    /* loaded from: classes3.dex */
    public static class ReelCommandBuilder {
        private ReelWatchEndpoint reelWatchEndpoint;
        private WebCommandMetadata webCommandMetadata;

        public ReelCommand build() {
            return new ReelCommand(this.reelWatchEndpoint, this.webCommandMetadata);
        }

        public ReelCommandBuilder reelWatchEndpoint(ReelWatchEndpoint reelWatchEndpoint) {
            this.reelWatchEndpoint = reelWatchEndpoint;
            return this;
        }

        public String toString() {
            ReelWatchEndpoint reelWatchEndpoint = this.reelWatchEndpoint;
            WebCommandMetadata webCommandMetadata = this.webCommandMetadata;
            return "ReelCommand.ReelCommandBuilder(reelWatchEndpoint=" + reelWatchEndpoint + ", webCommandMetadata=" + webCommandMetadata + ")";
        }

        public ReelCommandBuilder webCommandMetadata(WebCommandMetadata webCommandMetadata) {
            this.webCommandMetadata = webCommandMetadata;
            return this;
        }
    }

    public ReelCommand(ReelWatchEndpoint reelWatchEndpoint, WebCommandMetadata webCommandMetadata) {
        this.reelWatchEndpoint = reelWatchEndpoint;
        this.webCommandMetadata = webCommandMetadata;
    }

    public static ReelCommandBuilder builder() {
        return new ReelCommandBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ReelCommand;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReelCommand)) {
            return false;
        }
        ReelCommand reelCommand = (ReelCommand) obj;
        if (!reelCommand.canEqual(this)) {
            return false;
        }
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        ReelWatchEndpoint reelWatchEndpoint2 = reelCommand.getReelWatchEndpoint();
        if (reelWatchEndpoint != null ? !reelWatchEndpoint.equals(reelWatchEndpoint2) : reelWatchEndpoint2 != null) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        WebCommandMetadata webCommandMetadata2 = reelCommand.getWebCommandMetadata();
        if (webCommandMetadata != null ? webCommandMetadata.equals(webCommandMetadata2) : webCommandMetadata2 == null) {
            return true;
        }
        return false;
    }

    public ReelWatchEndpoint getReelWatchEndpoint() {
        return this.reelWatchEndpoint;
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return this.webCommandMetadata;
    }

    public int hashCode() {
        int hashCode;
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        int i = 43;
        if (reelWatchEndpoint == null) {
            hashCode = 43;
        } else {
            hashCode = reelWatchEndpoint.hashCode();
        }
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        int i2 = (hashCode + 59) * 59;
        if (webCommandMetadata != null) {
            i = webCommandMetadata.hashCode();
        }
        return i2 + i;
    }

    public void setReelWatchEndpoint(ReelWatchEndpoint reelWatchEndpoint) {
        this.reelWatchEndpoint = reelWatchEndpoint;
    }

    public void setWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public String toString() {
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        return "ReelCommand(reelWatchEndpoint=" + reelWatchEndpoint + ", webCommandMetadata=" + webCommandMetadata + ")";
    }
}
