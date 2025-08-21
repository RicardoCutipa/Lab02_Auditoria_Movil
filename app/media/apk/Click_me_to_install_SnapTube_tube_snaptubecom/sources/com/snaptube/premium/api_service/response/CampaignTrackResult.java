package com.snaptube.premium.api_service.response;

import java.io.Serializable;
/* loaded from: classes3.dex */
public class CampaignTrackResult implements Serializable {
    private String message;
    private int statusCode;

    public String getMessage() {
        return this.message;
    }

    public boolean isSuccess() {
        int i = this.statusCode;
        if (200 <= i && i < 300) {
            return true;
        }
        return false;
    }
}
