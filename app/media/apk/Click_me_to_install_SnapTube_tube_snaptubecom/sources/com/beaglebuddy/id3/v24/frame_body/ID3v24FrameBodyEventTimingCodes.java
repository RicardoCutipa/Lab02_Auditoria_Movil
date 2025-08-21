package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.EventType;
import com.beaglebuddy.id3.enums.TimeStampFormat;
import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.id3.pojo.EventCode;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v24FrameBodyEventTimingCodes extends ID3v24FrameBody {
    private List<EventCode> eventCodes;
    private TimeStampFormat timeStampFormat;

    public ID3v24FrameBodyEventTimingCodes() {
        this(TimeStampFormat.MS, new Vector());
    }

    public List<EventCode> getEventCodes() {
        return this.eventCodes;
    }

    public TimeStampFormat getTimeStampFormat() {
        return this.timeStampFormat;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        try {
            setTimeStampFormat(TimeStampFormat.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setTimeStampFormat(TimeStampFormat.MS);
        }
        this.eventCodes = new Vector();
        int i = 1;
        while (true) {
            byte[] bArr = this.buffer;
            if (i < bArr.length) {
                EventType valueOf = EventType.valueOf(bArr[i]);
                byte[] bArr2 = this.buffer;
                int i2 = ((bArr2[i + 1] & 255) << 24) + ((bArr2[i + 2] & 255) << 16) + ((bArr2[i + 3] & 255) << 8) + (bArr2[i + 4] & 255);
                i += 5;
                this.eventCodes.add(new EventCode(valueOf, i2));
            } else {
                this.dirty = false;
                return;
            }
        }
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            int i = 1;
            byte[] bArr = new byte[(this.eventCodes.size() * 5) + 1];
            this.buffer = bArr;
            bArr[0] = (byte) this.timeStampFormat.getValue();
            for (EventCode eventCode : this.eventCodes) {
                this.buffer[i] = (byte) eventCode.getEventType().ordinal();
                System.arraycopy(Utility.intToBytes(eventCode.getTimeStamp()), 0, this.buffer, i + 1, 4);
                i += 5;
            }
            this.dirty = false;
        }
    }

    public void setEventCodes(List<EventCode> list) {
        if (list == null) {
            list = new Vector<>();
        }
        this.eventCodes = list;
        this.dirty = true;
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
        stringBuffer.append("frame body: event timing codes\n");
        stringBuffer.append("   bytes............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                      " + Utility.hex(this.buffer, 22) + "\n");
        stringBuffer.append("   time stamp format: " + this.timeStampFormat + "\n");
        stringBuffer.append("   event codes......: " + this.eventCodes.size() + "\n");
        Iterator<EventCode> it2 = this.eventCodes.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(Utility.pad(24) + it2.next() + "\n");
        }
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyEventTimingCodes(TimeStampFormat timeStampFormat, List<EventCode> list) {
        super(FrameType.EVENT_TIMING_CODES);
        setTimeStampFormat(timeStampFormat);
        setEventCodes(list);
    }

    public ID3v24FrameBodyEventTimingCodes(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.EVENT_TIMING_CODES, i);
    }
}
