package com.beaglebuddy.id3.pojo.v24;
/* loaded from: classes.dex */
public class RelativeVolume {
    private Channel channel;
    private int peakVolume;
    private PeakVolumeSize peakVolumeSize;
    private short volume;

    /* loaded from: classes.dex */
    public enum Channel {
        OTHER,
        MASTER_VOLUME,
        FRONT_RIGHT,
        FRONT_LEFT,
        BACK_RIGHT,
        BACK_LEFT,
        FRONT_CENTER,
        BACK_CENTER,
        SUB_WOOFER;

        public static Channel getChannel(int i) {
            Channel[] values;
            for (Channel channel : values()) {
                if (i == channel.ordinal()) {
                    return channel;
                }
            }
            throw new IllegalArgumentException("Invalid speaker channel " + i + ".  It must be 0 <= channel <= " + SUB_WOOFER + ".");
        }

        @Override // java.lang.Enum
        public String toString() {
            return "" + ordinal() + " - " + super.toString().toLowerCase() + " channel";
        }
    }

    /* loaded from: classes.dex */
    public enum PeakVolumeSize {
        SIZE_NONE,
        SIZE_32_BITS;

        public static PeakVolumeSize getPeakVolumeSize(int i) {
            PeakVolumeSize[] values;
            for (PeakVolumeSize peakVolumeSize : values()) {
                if (i == peakVolumeSize.ordinal()) {
                    return peakVolumeSize;
                }
            }
            throw new IllegalArgumentException("Invalid peak volume size " + i + ".  It must be " + SIZE_NONE.ordinal() + " or " + SIZE_32_BITS.ordinal() + ".");
        }

        @Override // java.lang.Enum
        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(ordinal());
            sb.append(" - ");
            if (this == SIZE_NONE) {
                str = "none";
            } else {
                str = "32 bits";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    public RelativeVolume() {
        this(Channel.OTHER, 0.0d, PeakVolumeSize.SIZE_NONE, 0);
    }

    public Channel getChannel() {
        return this.channel;
    }

    public int getPeakVolume() {
        return this.peakVolume;
    }

    public PeakVolumeSize getPeakVolumeSize() {
        return this.peakVolumeSize;
    }

    public double getVolume() {
        return this.volume / 512;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public void setPeakVolume(int i) {
        this.peakVolume = i;
    }

    public void setPeakVolumeSize(PeakVolumeSize peakVolumeSize) {
        this.peakVolumeSize = peakVolumeSize;
    }

    public void setVolume(double d) {
        if (d >= -64.0d && d <= 64.0d) {
            this.volume = (short) Math.round(d * 512.0d);
            return;
        }
        throw new IllegalArgumentException("Invalid volume " + d + ".  It must be in the range of ?4 db.");
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.channel);
        sb.append(" ");
        sb.append(this.volume / 512.0d);
        sb.append(" db with ");
        if (this.peakVolumeSize == PeakVolumeSize.SIZE_NONE) {
            str = " no peak volume";
        } else {
            str = "32 bit peak volume of " + this.peakVolume;
        }
        sb.append(str);
        return sb.toString();
    }

    public RelativeVolume(Channel channel, double d, PeakVolumeSize peakVolumeSize, int i) {
        setChannel(channel);
        setVolume(d);
        setPeakVolumeSize(peakVolumeSize);
        setPeakVolume(i);
    }
}
