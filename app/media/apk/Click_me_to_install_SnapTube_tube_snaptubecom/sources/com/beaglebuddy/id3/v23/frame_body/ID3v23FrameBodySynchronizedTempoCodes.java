package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.TimeStampFormat;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v23FrameBodySynchronizedTempoCodes extends ID3v23FrameBody {
    private List<TempoChange> tempoChanges;
    private TimeStampFormat timeStampFormat;

    /* loaded from: classes.dex */
    public class TempoChange {
        private int beatsPerMinute;
        private int timeStamp;

        public TempoChange(int i, int i2) {
            if (i >= 0 && i <= 510) {
                if (i2 >= 0) {
                    this.beatsPerMinute = i;
                    this.timeStamp = i2;
                    return;
                }
                throw new IllegalArgumentException("The time stamp field in the " + FrameType.SYNCHRONIZED_TEMPO_CODES.getId() + " contains an invalid value, " + i2 + ".  It must be >= 0.");
            }
            throw new IllegalArgumentException("The beats per minute field in the " + FrameType.SYNCHRONIZED_TEMPO_CODES.getId() + " contains an invalid value, " + i + ". It must be 0 <= beats per minute <= 510.");
        }

        public int getBeatsPerMinute() {
            return this.beatsPerMinute;
        }

        public int getTimeStamp() {
            return this.timeStamp;
        }

        public String toString() {
            return "time stamp: " + this.timeStamp + " - " + this.beatsPerMinute + " bpm";
        }
    }

    public ID3v23FrameBodySynchronizedTempoCodes() {
        this(TimeStampFormat.MS, new Vector());
    }

    public List<TempoChange> getTempoChanges() {
        return this.tempoChanges;
    }

    public TimeStampFormat getTimeStampFormat() {
        return this.timeStampFormat;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        int i;
        int i2;
        try {
            setTimeStampFormat(TimeStampFormat.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setTimeStampFormat(TimeStampFormat.MS);
        }
        this.tempoChanges = new Vector();
        int i3 = 1;
        while (true) {
            int i4 = i3 + 5;
            byte[] bArr = this.buffer;
            if (i4 < bArr.length) {
                byte b = bArr[i3];
                if ((b == 0 && b == 1) || b != -1) {
                    i = b;
                } else {
                    i = bArr[i3 + 1] + 255;
                }
                if (b == -1) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                int i5 = i3 + i2;
                this.tempoChanges.add(new TempoChange(i, ((bArr[i5] & 255) << 24) + ((bArr[i5 + 1] & 255) << 16) + ((bArr[i5 + 2] & 255) << 8) + (bArr[i5 + 3] & 255)));
                i3 = i5 + 4;
            } else {
                this.dirty = false;
                return;
            }
        }
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        int i;
        if (isDirty()) {
            Iterator<TempoChange> it2 = this.tempoChanges.iterator();
            int i2 = 0;
            while (true) {
                i = 1;
                if (!it2.hasNext()) {
                    break;
                }
                if (it2.next().getBeatsPerMinute() >= 256) {
                    i = 2;
                }
                i2 += i + 4;
            }
            byte[] bArr = new byte[i2 + 1];
            this.buffer = bArr;
            bArr[0] = (byte) this.timeStampFormat.getValue();
            for (TempoChange tempoChange : this.tempoChanges) {
                int beatsPerMinute = tempoChange.getBeatsPerMinute();
                if (beatsPerMinute != 255) {
                    this.buffer[i] = (byte) beatsPerMinute;
                    i++;
                } else {
                    byte[] bArr2 = this.buffer;
                    bArr2[i] = -1;
                    bArr2[i + 1] = (byte) (beatsPerMinute - 255);
                    i += 2;
                }
                System.arraycopy(Utility.intToBytes(tempoChange.getTimeStamp()), 0, this.buffer, i, 4);
            }
            this.dirty = false;
        }
    }

    public void setTempoChanges(List<TempoChange> list) {
        if (list != null) {
            this.tempoChanges = list;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The tempo changes field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public void setTimeStampFormat(TimeStampFormat timeStampFormat) {
        if (timeStampFormat != null) {
            this.dirty = true;
            this.timeStampFormat = timeStampFormat;
            return;
        }
        throw new IllegalArgumentException("The time stamp format field in the " + this.frameType.getId() + " frame may not be null.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: synchronized tempo codes\n");
        stringBuffer.append("   bytes............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                      " + Utility.hex(this.buffer, 22) + "\n");
        stringBuffer.append("   time stamp format: " + this.timeStampFormat + "\n");
        stringBuffer.append("   tempo changes....: " + this.tempoChanges.size() + "\n");
        Iterator<TempoChange> it2 = this.tempoChanges.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(Utility.pad(24) + it2.next() + "\n");
        }
        return stringBuffer.toString();
    }

    public ID3v23FrameBodySynchronizedTempoCodes(TimeStampFormat timeStampFormat, List<TempoChange> list) {
        super(FrameType.SYNCHRONIZED_TEMPO_CODES);
        setTimeStampFormat(timeStampFormat);
        setTempoChanges(list);
        this.dirty = true;
    }

    public ID3v23FrameBodySynchronizedTempoCodes(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.SYNCHRONIZED_TEMPO_CODES, i);
    }
}
