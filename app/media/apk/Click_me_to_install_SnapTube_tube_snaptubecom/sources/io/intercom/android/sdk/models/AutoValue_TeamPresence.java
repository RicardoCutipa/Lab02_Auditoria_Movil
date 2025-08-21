package io.intercom.android.sdk.models;

import java.util.List;
/* loaded from: classes5.dex */
final class AutoValue_TeamPresence extends TeamPresence {
    private final List<Participant> activeAdmins;
    private final String expectedResponseDelay;
    private final String expectedResponseDelayDetails;
    private final String expectedResponseDelayHeader;
    private final String officeHours;

    public AutoValue_TeamPresence(List<Participant> list, String str, String str2, String str3, String str4) {
        if (list != null) {
            this.activeAdmins = list;
            if (str != null) {
                this.expectedResponseDelay = str;
                if (str2 != null) {
                    this.officeHours = str2;
                    if (str3 != null) {
                        this.expectedResponseDelayHeader = str3;
                        if (str4 != null) {
                            this.expectedResponseDelayDetails = str4;
                            return;
                        }
                        throw new NullPointerException("Null expectedResponseDelayDetails");
                    }
                    throw new NullPointerException("Null expectedResponseDelayHeader");
                }
                throw new NullPointerException("Null officeHours");
            }
            throw new NullPointerException("Null expectedResponseDelay");
        }
        throw new NullPointerException("Null activeAdmins");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeamPresence)) {
            return false;
        }
        TeamPresence teamPresence = (TeamPresence) obj;
        if (this.activeAdmins.equals(teamPresence.getActiveAdmins()) && this.expectedResponseDelay.equals(teamPresence.getExpectedResponseDelay()) && this.officeHours.equals(teamPresence.getOfficeHours()) && this.expectedResponseDelayHeader.equals(teamPresence.getExpectedResponseDelayHeader()) && this.expectedResponseDelayDetails.equals(teamPresence.getExpectedResponseDelayDetails())) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.TeamPresence
    public List<Participant> getActiveAdmins() {
        return this.activeAdmins;
    }

    @Override // io.intercom.android.sdk.models.TeamPresence
    public String getExpectedResponseDelay() {
        return this.expectedResponseDelay;
    }

    @Override // io.intercom.android.sdk.models.TeamPresence
    public String getExpectedResponseDelayDetails() {
        return this.expectedResponseDelayDetails;
    }

    @Override // io.intercom.android.sdk.models.TeamPresence
    public String getExpectedResponseDelayHeader() {
        return this.expectedResponseDelayHeader;
    }

    @Override // io.intercom.android.sdk.models.TeamPresence
    public String getOfficeHours() {
        return this.officeHours;
    }

    public int hashCode() {
        return ((((((((this.activeAdmins.hashCode() ^ 1000003) * 1000003) ^ this.expectedResponseDelay.hashCode()) * 1000003) ^ this.officeHours.hashCode()) * 1000003) ^ this.expectedResponseDelayHeader.hashCode()) * 1000003) ^ this.expectedResponseDelayDetails.hashCode();
    }

    public String toString() {
        return "TeamPresence{activeAdmins=" + this.activeAdmins + ", expectedResponseDelay=" + this.expectedResponseDelay + ", officeHours=" + this.officeHours + ", expectedResponseDelayHeader=" + this.expectedResponseDelayHeader + ", expectedResponseDelayDetails=" + this.expectedResponseDelayDetails + "}";
    }
}
