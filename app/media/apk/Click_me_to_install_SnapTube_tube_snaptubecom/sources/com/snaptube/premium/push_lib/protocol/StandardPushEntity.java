package com.snaptube.premium.push_lib.protocol;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class StandardPushEntity implements Serializable {
    public static final String CHANNEL_UNKNOWN = "unknown";
    public static final int DEVICE_ANDROID = 2;
    public static final int DEVICE_PC = 1;
    public static final int DEVICE_WEB = 4;
    public static final int MSG_TYPE_COMMUNITY = 513;
    public static final int MSG_TYPE_MARIO = 256;
    public static final int MSG_TYPE_NORMAL = 0;
    public static final int MSG_TYPE_NORMAL_V2 = 1;
    public static final int MSG_TYPE_NORMAL_V3 = 2;
    protected Callback callback;
    protected long campaignId;
    protected String destDid;
    protected int destType;
    protected String destUid;
    protected int msgType;
    protected String srcChannel;
    protected String srcDid;
    protected int srcType;
    protected String srcUid;

    public Callback getCallback() {
        return this.callback;
    }

    public long getCampaignId() {
        return this.campaignId;
    }

    public String getDestDid() {
        return this.destDid;
    }

    public int getDestType() {
        return this.destType;
    }

    public String getDestUid() {
        return this.destUid;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public String getSrcChannel() {
        return this.srcChannel;
    }

    public String getSrcDid() {
        return this.srcDid;
    }

    public int getSrcType() {
        return this.srcType;
    }

    public String getSrcUid() {
        return this.srcUid;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    public void setCampaignId(long j) {
        this.campaignId = j;
    }

    public void setDestDid(String str) {
        this.destDid = str;
    }

    public void setDestType(int i) {
        this.destType = i;
    }

    public void setDestUid(String str) {
        this.destUid = str;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public void setSrcChannel(String str) {
        this.srcChannel = str;
    }

    public void setSrcDid(String str) {
        this.srcDid = str;
    }

    public void setSrcType(int i) {
        this.srcType = i;
    }

    public void setSrcUid(String str) {
        this.srcUid = str;
    }

    public String toString() {
        return "StandardPushEntity{srcType=" + this.srcType + ", campaignId='" + this.campaignId + "', srcDid='" + this.srcDid + "', srcUid='" + this.srcUid + "', srcChannel='" + this.srcChannel + "', destType=" + this.destType + ", destDid='" + this.destDid + "', destUid='" + this.destUid + "', msgType=" + this.msgType + ", callback=" + this.callback + '}';
    }

    /* loaded from: classes4.dex */
    public static class Callback implements Serializable {
        private List<Pair> headers;
        private List<Pair> parameters;
        private String url;

        public void addHeader(String str, String str2) {
            if (this.headers == null) {
                this.headers = new ArrayList();
            }
            this.headers.add(new Pair(str, str2));
        }

        public void addParameter(String str, String str2) {
            if (this.parameters == null) {
                this.parameters = new ArrayList();
            }
            this.parameters.add(new Pair(str, str2));
        }

        public List<Pair> getHeaders() {
            return this.headers;
        }

        public List<Pair> getParameters() {
            return this.parameters;
        }

        public String getUrl() {
            return this.url;
        }

        public void setHeaders(List<Pair> list) {
            this.headers = list;
        }

        public void setParameters(List<Pair> list) {
            this.parameters = list;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            return "[ url is " + this.url + ", headers is " + this.headers + ", parameters is " + this.parameters + "]";
        }

        /* loaded from: classes4.dex */
        public static class Pair implements Serializable {
            private String key;
            private String value;

            public Pair(String str, String str2) {
                this.key = str;
                this.value = str2;
            }

            public String getKey() {
                return this.key;
            }

            public String getValue() {
                return this.value;
            }

            public void setKey(String str) {
                this.key = str;
            }

            public void setValue(String str) {
                this.value = str;
            }

            public String toString() {
                return "[ " + this.key + " : " + this.value + " ]";
            }

            public Pair() {
                this.key = null;
                this.value = null;
            }
        }
    }
}
