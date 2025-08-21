package com.dywx.hybrid.event;

import androidx.annotation.Keep;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.feature.SdkNetworkManager;
/* loaded from: classes2.dex */
public class NetworkEvent extends EventBase implements SdkNetworkManager.a {

    @Keep
    /* loaded from: classes2.dex */
    public static class NetworkBean {
        private String networkMode;
        private String networkName;
        private int networkType;

        public NetworkBean(int i, String str, String str2) {
            this.networkType = i;
            this.networkName = str;
            this.networkMode = str2;
        }

        public String getNetworkMode() {
            return this.networkMode;
        }

        public String getNetworkName() {
            return this.networkName;
        }

        public int getNetworkType() {
            return this.networkType;
        }

        public void setNetworkMode(String str) {
            this.networkMode = str;
        }

        public void setNetworkName(String str) {
            this.networkName = str;
        }

        public void setNetworkType(int i) {
            this.networkType = i;
        }
    }

    @HandlerMethod
    public String getNetworkMode() {
        return SdkNetworkManager.c(this.a).d();
    }

    @HandlerMethod
    public String getNetworkName() {
        return SdkNetworkManager.c(this.a).e();
    }

    @HandlerMethod
    public int getNetworkType() {
        return SdkNetworkManager.c(this.a).f();
    }

    @HandlerMethod
    public String getShortNetworkMode() {
        return SdkNetworkManager.c(this.a).g();
    }

    @HandlerMethod
    public boolean isMobileNetwork() {
        return SdkNetworkManager.c(this.a).l();
    }

    @HandlerMethod
    public boolean isNetworkAvailable() {
        return SdkNetworkManager.c(this.a).m();
    }

    @HandlerMethod
    public boolean isWlanNetwork() {
        return SdkNetworkManager.c(this.a).o();
    }

    @Override // com.dywx.hybrid.feature.SdkNetworkManager.a
    public void onChange(int i, String str, String str2) {
        onEvent(new NetworkBean(i, str, str2));
    }

    @Override // com.dywx.hybrid.event.EventBase
    public void onListen() {
        SdkNetworkManager c = SdkNetworkManager.c(this.a);
        onEvent(new NetworkBean(c.f(), c.e(), c.d()));
        c.a(this);
    }

    @Override // com.dywx.hybrid.event.EventBase
    public void onRemoveListen() {
        SdkNetworkManager.c(this.a).p(this);
    }
}
