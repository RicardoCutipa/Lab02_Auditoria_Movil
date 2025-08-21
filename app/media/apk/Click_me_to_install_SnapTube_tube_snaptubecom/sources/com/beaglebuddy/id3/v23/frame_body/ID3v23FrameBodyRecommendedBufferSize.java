package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyRecommendedBufferSize extends ID3v23FrameBody {
    private int bufferSize;
    private boolean embeddedInfoFlag;
    private int offsetToNextTag;

    public ID3v23FrameBodyRecommendedBufferSize() {
        this(0, false, 0);
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public int getOffsetToNextTag() {
        return this.offsetToNextTag;
    }

    public boolean isEmbeddedInfoFlag() {
        return this.embeddedInfoFlag;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        int i;
        byte[] bArr = this.buffer;
        boolean z = true;
        this.bufferSize = ((bArr[0] & 255) << 16) + ((bArr[1] & 255) << 8) + (bArr[2] & 255);
        if ((bArr[3] & 1) != 1) {
            z = false;
        }
        this.embeddedInfoFlag = z;
        if (bArr.length == 8) {
            i = ((bArr[4] & 255) << 24) + ((bArr[5] & 255) << 16) + ((bArr[6] & 255) << 8) + (bArr[7] & 255);
        } else {
            i = 0;
        }
        this.offsetToNextTag = i;
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        int i;
        if (isDirty()) {
            if (this.offsetToNextTag == 0) {
                i = 0;
            } else {
                i = 4;
            }
            this.buffer = new byte[i + 5];
            System.arraycopy(Utility.intToBytes(this.bufferSize), 0, this.buffer, 0, 4);
            this.buffer[4] = this.embeddedInfoFlag ? (byte) 1 : (byte) 0;
            int i2 = this.offsetToNextTag;
            if (i2 != 0) {
                System.arraycopy(Utility.intToBytes(i2), 0, this.buffer, 5, 4);
            }
            this.dirty = false;
        }
    }

    public void setBufferSize(int i) {
        if (i >= 0) {
            this.bufferSize = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The buffer size field in the " + this.frameType.getId() + " frame contains an onvalid value, " + i + ".  It must be >= 0.");
    }

    public void setEmbeddedInfoFlag(boolean z) {
        this.embeddedInfoFlag = z;
        this.dirty = true;
    }

    public void setOffsetToNextTag(int i) {
        this.offsetToNextTag = i;
        this.dirty = true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: recommended buffer size\n");
        stringBuffer.append("   bytes.............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                       " + Utility.hex(this.buffer, 24) + "\n");
        stringBuffer.append("   buffer size.......: " + this.bufferSize + "\n");
        stringBuffer.append("   embedded info flag: " + this.embeddedInfoFlag + "\n");
        stringBuffer.append("   offset to next tag: " + this.offsetToNextTag + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyRecommendedBufferSize(int i, boolean z, int i2) {
        super(FrameType.RECOMMENDED_BUFFER_SIZE);
        setBufferSize(i);
        setEmbeddedInfoFlag(z);
        setOffsetToNextTag(i2);
        this.dirty = true;
    }

    public ID3v23FrameBodyRecommendedBufferSize(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.RECOMMENDED_BUFFER_SIZE, i);
    }
}
