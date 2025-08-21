package com.snaptube.premium.push.fcm.model;

import android.content.Intent;
import java.io.Serializable;
import javax.annotation.Nullable;
/* loaded from: classes4.dex */
public abstract class PayloadExtraDataBase implements Serializable {
    public String body() {
        return null;
    }

    @Nullable
    public Intent getIntent() {
        return getIntentInternal();
    }

    public Intent getIntentInternal() {
        return null;
    }

    public abstract PayloadDataType getType();

    public boolean isHavePicture() {
        return false;
    }

    public abstract boolean isValid();

    public String title() {
        return null;
    }
}
