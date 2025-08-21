package com.sensorsdata.analytics.android.sdk;

import android.content.Context;
import android.view.OrientationEventListener;
import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes3.dex */
public class SensorsDataScreenOrientationDetector extends OrientationEventListener {
    private int mCurrentOrientation;

    public SensorsDataScreenOrientationDetector(Context context, int i) {
        super(context, i);
    }

    public String getOrientation() {
        int i = this.mCurrentOrientation;
        if (i != 0 && i != 180) {
            if (i != 90 && i != 270) {
                return null;
            }
            return SnapAdConstants.VALUE_ORI_LANDSCAPE;
        }
        return SnapAdConstants.VALUE_ORI_PORTRAIT;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i == -1) {
            return;
        }
        if (i >= 45 && i <= 315) {
            if (i > 45 && i < 135) {
                this.mCurrentOrientation = 90;
                return;
            } else if (i > 135 && i < 225) {
                this.mCurrentOrientation = org.mozilla.javascript.Context.VERSION_1_8;
                return;
            } else if (i > 225 && i < 315) {
                this.mCurrentOrientation = 270;
                return;
            } else {
                return;
            }
        }
        this.mCurrentOrientation = 0;
    }
}
