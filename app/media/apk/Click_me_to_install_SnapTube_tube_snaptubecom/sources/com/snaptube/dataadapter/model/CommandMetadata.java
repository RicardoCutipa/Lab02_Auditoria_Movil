package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class CommandMetadata {
    private WebCommandMetadata webCommandMetadata;

    /* loaded from: classes3.dex */
    public static class CommandMetadataBuilder {
        private WebCommandMetadata webCommandMetadata;

        public CommandMetadata build() {
            return new CommandMetadata(this.webCommandMetadata);
        }

        public String toString() {
            WebCommandMetadata webCommandMetadata = this.webCommandMetadata;
            return "CommandMetadata.CommandMetadataBuilder(webCommandMetadata=" + webCommandMetadata + ")";
        }

        public CommandMetadataBuilder webCommandMetadata(WebCommandMetadata webCommandMetadata) {
            this.webCommandMetadata = webCommandMetadata;
            return this;
        }
    }

    public CommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public static CommandMetadataBuilder builder() {
        return new CommandMetadataBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CommandMetadata;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommandMetadata)) {
            return false;
        }
        CommandMetadata commandMetadata = (CommandMetadata) obj;
        if (!commandMetadata.canEqual(this)) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        WebCommandMetadata webCommandMetadata2 = commandMetadata.getWebCommandMetadata();
        if (webCommandMetadata != null ? webCommandMetadata.equals(webCommandMetadata2) : webCommandMetadata2 == null) {
            return true;
        }
        return false;
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return this.webCommandMetadata;
    }

    public int hashCode() {
        int hashCode;
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        if (webCommandMetadata == null) {
            hashCode = 43;
        } else {
            hashCode = webCommandMetadata.hashCode();
        }
        return 59 + hashCode;
    }

    public void setWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public String toString() {
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        return "CommandMetadata(webCommandMetadata=" + webCommandMetadata + ")";
    }
}
