package com.google.ads.interactivemedia.v3.impl.data;

import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
final class r extends TestingConfiguration {
    private final boolean disableExperiments;
    private final boolean disableOnScreenDetection;
    private final boolean enableMonitorAppLifecycle;
    private final Map<String, Object> extraParams;
    private final List<Long> forceExperimentIds;
    private final boolean forceTvMode;
    private final boolean ignoreStrictModeFalsePositives;
    private final boolean useTestStreamManager;
    private final boolean useVideoElementMock;
    private final float videoElementMockDuration;

    private r(boolean z, boolean z2, boolean z3, float f, boolean z4, boolean z5, List<Long> list, boolean z6, boolean z7, Map<String, Object> map) {
        this.disableExperiments = z;
        this.disableOnScreenDetection = z2;
        this.useVideoElementMock = z3;
        this.videoElementMockDuration = f;
        this.useTestStreamManager = z4;
        this.enableMonitorAppLifecycle = z5;
        this.forceExperimentIds = list;
        this.forceTvMode = z6;
        this.ignoreStrictModeFalsePositives = z7;
        this.extraParams = map;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean disableExperiments() {
        return this.disableExperiments;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean disableOnScreenDetection() {
        return this.disableOnScreenDetection;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean enableMonitorAppLifecycle() {
        return this.enableMonitorAppLifecycle;
    }

    public final boolean equals(Object obj) {
        List<Long> list;
        Map<String, Object> map;
        if (obj == this) {
            return true;
        }
        if (obj instanceof TestingConfiguration) {
            TestingConfiguration testingConfiguration = (TestingConfiguration) obj;
            if (this.disableExperiments == testingConfiguration.disableExperiments() && this.disableOnScreenDetection == testingConfiguration.disableOnScreenDetection() && this.useVideoElementMock == testingConfiguration.useVideoElementMock() && Float.floatToIntBits(this.videoElementMockDuration) == Float.floatToIntBits(testingConfiguration.videoElementMockDuration()) && this.useTestStreamManager == testingConfiguration.useTestStreamManager() && this.enableMonitorAppLifecycle == testingConfiguration.enableMonitorAppLifecycle() && ((list = this.forceExperimentIds) != null ? list.equals(testingConfiguration.forceExperimentIds()) : testingConfiguration.forceExperimentIds() == null) && this.forceTvMode == testingConfiguration.forceTvMode() && this.ignoreStrictModeFalsePositives == testingConfiguration.ignoreStrictModeFalsePositives() && ((map = this.extraParams) != null ? map.equals(testingConfiguration.extraParams()) : testingConfiguration.extraParams() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final Map<String, Object> extraParams() {
        return this.extraParams;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final List<Long> forceExperimentIds() {
        return this.forceExperimentIds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean forceTvMode() {
        return this.forceTvMode;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int hashCode;
        int i6;
        int i7 = 1237;
        if (this.disableExperiments) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i8 = (i ^ 1000003) * 1000003;
        if (this.disableOnScreenDetection) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i9 = (i8 ^ i2) * 1000003;
        if (this.useVideoElementMock) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int floatToIntBits = (((i9 ^ i3) * 1000003) ^ Float.floatToIntBits(this.videoElementMockDuration)) * 1000003;
        if (this.useTestStreamManager) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i10 = (floatToIntBits ^ i4) * 1000003;
        if (this.enableMonitorAppLifecycle) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i11 = (i10 ^ i5) * 1000003;
        List<Long> list = this.forceExperimentIds;
        int i12 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i13 = (i11 ^ hashCode) * 1000003;
        if (this.forceTvMode) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i14 = (i13 ^ i6) * 1000003;
        if (this.ignoreStrictModeFalsePositives) {
            i7 = 1231;
        }
        int i15 = (i14 ^ i7) * 1000003;
        Map<String, Object> map = this.extraParams;
        if (map != null) {
            i12 = map.hashCode();
        }
        return i15 ^ i12;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean ignoreStrictModeFalsePositives() {
        return this.ignoreStrictModeFalsePositives;
    }

    public final String toString() {
        boolean z = this.disableExperiments;
        boolean z2 = this.disableOnScreenDetection;
        boolean z3 = this.useVideoElementMock;
        float f = this.videoElementMockDuration;
        boolean z4 = this.useTestStreamManager;
        boolean z5 = this.enableMonitorAppLifecycle;
        String valueOf = String.valueOf(this.forceExperimentIds);
        boolean z6 = this.forceTvMode;
        boolean z7 = this.ignoreStrictModeFalsePositives;
        String valueOf2 = String.valueOf(this.extraParams);
        StringBuilder sb = new StringBuilder(valueOf.length() + 300 + valueOf2.length());
        sb.append("TestingConfiguration{disableExperiments=");
        sb.append(z);
        sb.append(", disableOnScreenDetection=");
        sb.append(z2);
        sb.append(", useVideoElementMock=");
        sb.append(z3);
        sb.append(", videoElementMockDuration=");
        sb.append(f);
        sb.append(", useTestStreamManager=");
        sb.append(z4);
        sb.append(", enableMonitorAppLifecycle=");
        sb.append(z5);
        sb.append(", forceExperimentIds=");
        sb.append(valueOf);
        sb.append(", forceTvMode=");
        sb.append(z6);
        sb.append(", ignoreStrictModeFalsePositives=");
        sb.append(z7);
        sb.append(", extraParams=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean useTestStreamManager() {
        return this.useTestStreamManager;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final boolean useVideoElementMock() {
        return this.useVideoElementMock;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration
    public final float videoElementMockDuration() {
        return this.videoElementMockDuration;
    }

    public /* synthetic */ r(boolean z, boolean z2, boolean z3, float f, boolean z4, boolean z5, List list, boolean z6, boolean z7, Map map, f fVar) {
        this(z, z2, z3, f, z4, z5, list, z6, z7, map);
    }
}
