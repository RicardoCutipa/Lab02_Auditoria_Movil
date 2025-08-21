package com.snaptube.dataadapter.model;

import java.util.Map;
/* loaded from: classes3.dex */
public class AdapterResult<T> {
    private T data;
    private Map<String, Object> sessionMeta;
    private Map<String, Object> traceData;

    /* loaded from: classes3.dex */
    public static class AdapterResultBuilder<T> {
        private T data;
        private Map<String, Object> sessionMeta;
        private Map<String, Object> traceData;

        public AdapterResult<T> build() {
            return new AdapterResult<>(this.data, this.sessionMeta, this.traceData);
        }

        public AdapterResultBuilder<T> data(T t) {
            this.data = t;
            return this;
        }

        public AdapterResultBuilder<T> sessionMeta(Map<String, Object> map) {
            this.sessionMeta = map;
            return this;
        }

        public String toString() {
            T t = this.data;
            Map<String, Object> map = this.sessionMeta;
            Map<String, Object> map2 = this.traceData;
            return "AdapterResult.AdapterResultBuilder(data=" + t + ", sessionMeta=" + map + ", traceData=" + map2 + ")";
        }

        public AdapterResultBuilder<T> traceData(Map<String, Object> map) {
            this.traceData = map;
            return this;
        }
    }

    public AdapterResult(T t, Map<String, Object> map, Map<String, Object> map2) {
        this.data = t;
        this.sessionMeta = map;
        this.traceData = map2;
    }

    public static <T> AdapterResultBuilder<T> builder() {
        return new AdapterResultBuilder<>();
    }

    public static <T> AdapterResult<T> create(T t) {
        return builder().data(t).build();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AdapterResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdapterResult)) {
            return false;
        }
        AdapterResult adapterResult = (AdapterResult) obj;
        if (!adapterResult.canEqual(this)) {
            return false;
        }
        T data = getData();
        Object data2 = adapterResult.getData();
        if (data != null ? !data.equals(data2) : data2 != null) {
            return false;
        }
        Map<String, Object> sessionMeta = getSessionMeta();
        Map<String, Object> sessionMeta2 = adapterResult.getSessionMeta();
        if (sessionMeta != null ? !sessionMeta.equals(sessionMeta2) : sessionMeta2 != null) {
            return false;
        }
        Map<String, Object> traceData = getTraceData();
        Map<String, Object> traceData2 = adapterResult.getTraceData();
        if (traceData != null ? traceData.equals(traceData2) : traceData2 == null) {
            return true;
        }
        return false;
    }

    public T getData() {
        return this.data;
    }

    public Map<String, Object> getSessionMeta() {
        return this.sessionMeta;
    }

    public Map<String, Object> getTraceData() {
        return this.traceData;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        T data = getData();
        int i = 43;
        if (data == null) {
            hashCode = 43;
        } else {
            hashCode = data.hashCode();
        }
        Map<String, Object> sessionMeta = getSessionMeta();
        int i2 = (hashCode + 59) * 59;
        if (sessionMeta == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = sessionMeta.hashCode();
        }
        int i3 = i2 + hashCode2;
        Map<String, Object> traceData = getTraceData();
        int i4 = i3 * 59;
        if (traceData != null) {
            i = traceData.hashCode();
        }
        return i4 + i;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setSessionMeta(Map<String, Object> map) {
        this.sessionMeta = map;
    }

    public void setTraceData(Map<String, Object> map) {
        this.traceData = map;
    }

    public String toString() {
        T data = getData();
        Map<String, Object> sessionMeta = getSessionMeta();
        Map<String, Object> traceData = getTraceData();
        return "AdapterResult(data=" + data + ", sessionMeta=" + sessionMeta + ", traceData=" + traceData + ")";
    }
}
