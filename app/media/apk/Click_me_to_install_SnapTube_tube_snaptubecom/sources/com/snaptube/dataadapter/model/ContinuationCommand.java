package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class ContinuationCommand {
    private String request;
    private String token;

    /* loaded from: classes3.dex */
    public static class ContinuationCommandBuilder {
        private String request;
        private String token;

        public ContinuationCommand build() {
            return new ContinuationCommand(this.token, this.request);
        }

        public ContinuationCommandBuilder request(String str) {
            this.request = str;
            return this;
        }

        public String toString() {
            String str = this.token;
            String str2 = this.request;
            return "ContinuationCommand.ContinuationCommandBuilder(token=" + str + ", request=" + str2 + ")";
        }

        public ContinuationCommandBuilder token(String str) {
            this.token = str;
            return this;
        }
    }

    public ContinuationCommand(String str, String str2) {
        this.token = str;
        this.request = str2;
    }

    public static ContinuationCommandBuilder builder() {
        return new ContinuationCommandBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ContinuationCommand;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContinuationCommand)) {
            return false;
        }
        ContinuationCommand continuationCommand = (ContinuationCommand) obj;
        if (!continuationCommand.canEqual(this)) {
            return false;
        }
        String token = getToken();
        String token2 = continuationCommand.getToken();
        if (token != null ? !token.equals(token2) : token2 != null) {
            return false;
        }
        String request = getRequest();
        String request2 = continuationCommand.getRequest();
        if (request != null ? request.equals(request2) : request2 == null) {
            return true;
        }
        return false;
    }

    public String getRequest() {
        return this.request;
    }

    public String getToken() {
        return this.token;
    }

    public int hashCode() {
        int hashCode;
        String token = getToken();
        int i = 43;
        if (token == null) {
            hashCode = 43;
        } else {
            hashCode = token.hashCode();
        }
        String request = getRequest();
        int i2 = (hashCode + 59) * 59;
        if (request != null) {
            i = request.hashCode();
        }
        return i2 + i;
    }

    public void setRequest(String str) {
        this.request = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        String token = getToken();
        String request = getRequest();
        return "ContinuationCommand(token=" + token + ", request=" + request + ")";
    }
}
