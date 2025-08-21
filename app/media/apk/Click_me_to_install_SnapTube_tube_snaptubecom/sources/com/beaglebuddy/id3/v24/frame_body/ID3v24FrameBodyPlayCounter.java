package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v24FrameBodyPlayCounter extends ID3v24FrameBody {
    private int counter;

    public ID3v24FrameBodyPlayCounter() {
        this(0);
    }

    public int getCounter() {
        return this.counter;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        byte[] bArr = this.buffer;
        if (bArr.length == 4) {
            this.counter = ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16) + ((bArr[1] & 255) << 8) + (bArr[0] & 255);
            this.dirty = false;
            return;
        }
        throw new IllegalArgumentException("The size of the counter field in the " + this.frameType.getId() + " can not be " + this.buffer.length + " bytes.  It must be 4 bytes.");
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            this.buffer = new byte[4];
            System.arraycopy(Utility.intToBytes(this.counter), 0, this.buffer, 0, 4);
            this.dirty = false;
        }
    }

    public void setCounter(int i) {
        if (i >= 0) {
            this.counter = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The counter field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be >= 0.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: play counter\n");
        stringBuffer.append("   bytes...........: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                     " + Utility.hex(this.buffer, 21) + "\n");
        stringBuffer.append("   num times played: " + this.counter + "\n");
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyPlayCounter(int i) {
        super(FrameType.PLAY_COUNTER);
        setCounter(i);
        this.dirty = true;
    }

    public ID3v24FrameBodyPlayCounter(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.PLAY_COUNTER, i);
    }
}
