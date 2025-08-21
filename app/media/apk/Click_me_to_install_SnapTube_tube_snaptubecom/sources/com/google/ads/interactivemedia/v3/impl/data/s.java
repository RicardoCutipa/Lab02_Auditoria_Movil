package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
final class s implements TestingConfiguration.Builder {
    private Boolean disableExperiments;
    private Boolean disableOnScreenDetection;
    private Boolean enableMonitorAppLifecycle;
    private Map<String, Object> extraParams;
    private List<Long> forceExperimentIds;
    private Boolean forceTvMode;
    private Boolean ignoreStrictModeFalsePositives;
    private Boolean useTestStreamManager;
    private Boolean useVideoElementMock;
    private Float videoElementMockDuration;

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration build() {
        String str;
        String str2 = "";
        if (this.disableExperiments == null) {
            str2 = "".concat(" disableExperiments");
        }
        if (this.disableOnScreenDetection == null) {
            str2 = String.valueOf(str2).concat(" disableOnScreenDetection");
        }
        if (this.useVideoElementMock == null) {
            str2 = String.valueOf(str2).concat(" useVideoElementMock");
        }
        if (this.videoElementMockDuration == null) {
            str2 = String.valueOf(str2).concat(" videoElementMockDuration");
        }
        if (this.useTestStreamManager == null) {
            str2 = String.valueOf(str2).concat(" useTestStreamManager");
        }
        if (this.enableMonitorAppLifecycle == null) {
            str2 = String.valueOf(str2).concat(" enableMonitorAppLifecycle");
        }
        if (this.forceTvMode == null) {
            str2 = String.valueOf(str2).concat(" forceTvMode");
        }
        if (this.ignoreStrictModeFalsePositives == null) {
            str2 = String.valueOf(str2).concat(" ignoreStrictModeFalsePositives");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new r(this.disableExperiments.booleanValue(), this.disableOnScreenDetection.booleanValue(), this.useVideoElementMock.booleanValue(), this.videoElementMockDuration.floatValue(), this.useTestStreamManager.booleanValue(), this.enableMonitorAppLifecycle.booleanValue(), this.forceExperimentIds, this.forceTvMode.booleanValue(), this.ignoreStrictModeFalsePositives.booleanValue(), this.extraParams, null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder disableExperiments(boolean z) {
        this.disableExperiments = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder disableOnScreenDetection(boolean z) {
        this.disableOnScreenDetection = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder enableMonitorAppLifecycle(boolean z) {
        this.enableMonitorAppLifecycle = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder extraParams(Map<String, Object> map) {
        this.extraParams = map;
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder forceExperimentIds(List<Long> list) {
        this.forceExperimentIds = list;
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder forceTvMode(boolean z) {
        this.forceTvMode = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder ignoreStrictModeFalsePositives(boolean z) {
        this.ignoreStrictModeFalsePositives = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder useTestStreamManager(boolean z) {
        this.useTestStreamManager = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder useVideoElementMock(boolean z) {
        this.useVideoElementMock = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration.Builder
    public final TestingConfiguration.Builder videoElementMockDuration(float f) {
        this.videoElementMockDuration = Float.valueOf(f);
        return this;
    }
}
