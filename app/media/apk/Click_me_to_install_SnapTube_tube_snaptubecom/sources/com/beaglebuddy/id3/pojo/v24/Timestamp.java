package com.beaglebuddy.id3.pojo.v24;

import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes.dex */
public class Timestamp {
    private String timestamp;

    public Timestamp(int i) throws IllegalArgumentException {
        setYear(i);
    }

    private void setDay(int i) throws IllegalArgumentException {
        if (i >= 1 && i <= 31) {
            if (i < 10) {
                this.timestamp += MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp day, " + i + ".  It must be in the range 1 - 31.");
    }

    private void setHour(int i) throws IllegalArgumentException {
        if (i >= 1 && i <= 24) {
            if (i < 10) {
                this.timestamp += MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp hour, " + i + ".  It must be in the range 1 - 24.");
    }

    private void setMinute(int i) throws IllegalArgumentException {
        if (i >= 1 && i <= 59) {
            if (i < 10) {
                this.timestamp += MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp minute, " + i + ".  It must be in the range 1 - 59.");
    }

    private void setMonth(int i) throws IllegalArgumentException {
        if (i >= 1 && i <= 12) {
            if (i < 10) {
                this.timestamp += MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp month, " + i + ".  It must be in the range 1 - 12.");
    }

    private void setSecond(int i) throws IllegalArgumentException {
        if (i >= 1 && i <= 59) {
            if (i < 10) {
                this.timestamp += MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp second, " + i + ".  It must be in the range 1 - 59.");
    }

    private void setYear(int i) throws IllegalArgumentException {
        if (i > 0) {
            if (i < 10) {
                this.timestamp = "000";
            } else if (i < 100) {
                this.timestamp = "00";
            } else if (i < 1000) {
                this.timestamp = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            this.timestamp += Integer.toString(i);
            return;
        }
        throw new IllegalArgumentException("Invalid timestamp year, " + i + ".  It must be greater than 0.");
    }

    public String toString() {
        return this.timestamp;
    }

    public Timestamp(int i, int i2) throws IllegalArgumentException {
        this(i);
        this.timestamp += "-";
        setMonth(i2);
    }

    public Timestamp(int i, int i2, int i3) throws IllegalArgumentException {
        this(i, i2);
        this.timestamp += "-";
        setDay(i3);
    }

    public Timestamp(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this(i, i2, i3);
        this.timestamp += "T";
        setHour(i4);
    }

    public Timestamp(int i, int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        this(i, i2, i3, i4);
        this.timestamp += ":";
        setMinute(i5);
    }

    public Timestamp(int i, int i2, int i3, int i4, int i5, int i6) throws IllegalArgumentException {
        this(i, i2, i3, i4, i5);
        this.timestamp += ":";
        setSecond(i6);
    }
}
