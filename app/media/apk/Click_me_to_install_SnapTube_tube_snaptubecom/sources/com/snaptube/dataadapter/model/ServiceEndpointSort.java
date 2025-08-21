package com.snaptube.dataadapter.model;

import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class ServiceEndpointSort {
    private String clickTrackingParams;
    private CommandMetadata commandMetadata;
    private ContinuationCommand continuationCommand;

    /* loaded from: classes3.dex */
    public static class ServiceEndpointSortBuilder {
        private String clickTrackingParams;
        private CommandMetadata commandMetadata;
        private ContinuationCommand continuationCommand;

        public ServiceEndpointSort build() {
            return new ServiceEndpointSort(this.clickTrackingParams, this.commandMetadata, this.continuationCommand);
        }

        public ServiceEndpointSortBuilder clickTrackingParams(String str) {
            this.clickTrackingParams = str;
            return this;
        }

        public ServiceEndpointSortBuilder commandMetadata(CommandMetadata commandMetadata) {
            this.commandMetadata = commandMetadata;
            return this;
        }

        public ServiceEndpointSortBuilder continuationCommand(ContinuationCommand continuationCommand) {
            this.continuationCommand = continuationCommand;
            return this;
        }

        public String toString() {
            String str = this.clickTrackingParams;
            CommandMetadata commandMetadata = this.commandMetadata;
            ContinuationCommand continuationCommand = this.continuationCommand;
            return "ServiceEndpointSort.ServiceEndpointSortBuilder(clickTrackingParams=" + str + ", commandMetadata=" + commandMetadata + ", continuationCommand=" + continuationCommand + ")";
        }
    }

    public ServiceEndpointSort(String str, CommandMetadata commandMetadata, ContinuationCommand continuationCommand) {
        this.clickTrackingParams = str;
        this.commandMetadata = commandMetadata;
        this.continuationCommand = continuationCommand;
    }

    public static ServiceEndpointSortBuilder builder() {
        return new ServiceEndpointSortBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ServiceEndpointSort;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceEndpointSort)) {
            return false;
        }
        ServiceEndpointSort serviceEndpointSort = (ServiceEndpointSort) obj;
        if (!serviceEndpointSort.canEqual(this)) {
            return false;
        }
        String clickTrackingParams = getClickTrackingParams();
        String clickTrackingParams2 = serviceEndpointSort.getClickTrackingParams();
        if (clickTrackingParams != null ? !clickTrackingParams.equals(clickTrackingParams2) : clickTrackingParams2 != null) {
            return false;
        }
        CommandMetadata commandMetadata = getCommandMetadata();
        CommandMetadata commandMetadata2 = serviceEndpointSort.getCommandMetadata();
        if (commandMetadata != null ? !commandMetadata.equals(commandMetadata2) : commandMetadata2 != null) {
            return false;
        }
        ContinuationCommand continuationCommand = getContinuationCommand();
        ContinuationCommand continuationCommand2 = serviceEndpointSort.getContinuationCommand();
        if (continuationCommand != null ? continuationCommand.equals(continuationCommand2) : continuationCommand2 == null) {
            return true;
        }
        return false;
    }

    public String getClickTrackingParams() {
        return this.clickTrackingParams;
    }

    public CommandMetadata getCommandMetadata() {
        return this.commandMetadata;
    }

    public ContinuationCommand getContinuationCommand() {
        return this.continuationCommand;
    }

    @Nullable
    public String getToken() {
        ContinuationCommand continuationCommand = this.continuationCommand;
        if (continuationCommand == null) {
            return null;
        }
        return continuationCommand.getToken();
    }

    public WebCommandMetadata getWebCommandMetadata() {
        CommandMetadata commandMetadata = this.commandMetadata;
        if (commandMetadata == null) {
            return null;
        }
        return commandMetadata.getWebCommandMetadata();
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String clickTrackingParams = getClickTrackingParams();
        int i = 43;
        if (clickTrackingParams == null) {
            hashCode = 43;
        } else {
            hashCode = clickTrackingParams.hashCode();
        }
        CommandMetadata commandMetadata = getCommandMetadata();
        int i2 = (hashCode + 59) * 59;
        if (commandMetadata == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = commandMetadata.hashCode();
        }
        int i3 = i2 + hashCode2;
        ContinuationCommand continuationCommand = getContinuationCommand();
        int i4 = i3 * 59;
        if (continuationCommand != null) {
            i = continuationCommand.hashCode();
        }
        return i4 + i;
    }

    public void setClickTrackingParams(String str) {
        this.clickTrackingParams = str;
    }

    public void setCommandMetadata(CommandMetadata commandMetadata) {
        this.commandMetadata = commandMetadata;
    }

    public void setContinuationCommand(ContinuationCommand continuationCommand) {
        this.continuationCommand = continuationCommand;
    }

    public String toString() {
        String clickTrackingParams = getClickTrackingParams();
        CommandMetadata commandMetadata = getCommandMetadata();
        ContinuationCommand continuationCommand = getContinuationCommand();
        return "ServiceEndpointSort(clickTrackingParams=" + clickTrackingParams + ", commandMetadata=" + commandMetadata + ", continuationCommand=" + continuationCommand + ")";
    }
}
