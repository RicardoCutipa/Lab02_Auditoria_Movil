package io.intercom.android.sdk.models;

import androidx.annotation.Nullable;
/* loaded from: classes5.dex */
final class AutoValue_Location extends Location {
    private final String cityName;
    private final String countryName;
    private final Integer timezoneOffset;

    public AutoValue_Location(String str, String str2, @Nullable Integer num) {
        if (str != null) {
            this.cityName = str;
            if (str2 != null) {
                this.countryName = str2;
                this.timezoneOffset = num;
                return;
            }
            throw new NullPointerException("Null countryName");
        }
        throw new NullPointerException("Null cityName");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        Location location = (Location) obj;
        if (this.cityName.equals(location.getCityName()) && this.countryName.equals(location.getCountryName())) {
            Integer num = this.timezoneOffset;
            if (num == null) {
                if (location.getTimezoneOffset() == null) {
                    return true;
                }
            } else if (num.equals(location.getTimezoneOffset())) {
                return true;
            }
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.Location
    public String getCityName() {
        return this.cityName;
    }

    @Override // io.intercom.android.sdk.models.Location
    public String getCountryName() {
        return this.countryName;
    }

    @Override // io.intercom.android.sdk.models.Location
    @Nullable
    public Integer getTimezoneOffset() {
        return this.timezoneOffset;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((this.cityName.hashCode() ^ 1000003) * 1000003) ^ this.countryName.hashCode()) * 1000003;
        Integer num = this.timezoneOffset;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "Location{cityName=" + this.cityName + ", countryName=" + this.countryName + ", timezoneOffset=" + this.timezoneOffset + "}";
    }
}
