package com.beaglebuddy.mpeg.pojo;

import com.beaglebuddy.mpeg.enums.GainOriginator;
import com.beaglebuddy.mpeg.enums.GainType;
import com.beaglebuddy.util.Utility;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
/* loaded from: classes.dex */
public class ReplayGain {
    private int gain;
    private GainOriginator originator;
    private boolean sign;
    private GainType type;

    public ReplayGain(GainType gainType, GainOriginator gainOriginator, boolean z, int i) {
        this.type = gainType;
        this.originator = gainOriginator;
        this.sign = z;
        this.gain = i;
    }

    public int getGain() {
        return this.gain;
    }

    public GainOriginator getOriginator() {
        return this.originator;
    }

    public GainType getType() {
        return this.type;
    }

    public boolean isDecrease() {
        return !this.sign;
    }

    public boolean isIncrease() {
        return this.sign;
    }

    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("type......: " + this.type + "\n");
        stringBuffer.append(Utility.pad(35) + "originator: " + this.originator + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append(Utility.pad(35));
        sb.append("direction.: ");
        if (this.sign) {
            str = "in";
        } else {
            str = DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
        }
        sb.append(str);
        sb.append("crease\n");
        stringBuffer.append(sb.toString());
        stringBuffer.append(Utility.pad(35) + "gain......: " + this.gain);
        return stringBuffer.toString();
    }
}
