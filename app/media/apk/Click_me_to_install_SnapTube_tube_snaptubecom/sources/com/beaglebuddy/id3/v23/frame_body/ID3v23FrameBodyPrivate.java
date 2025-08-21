package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.Encoding;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyPrivate extends ID3v23FrameBody {
    private byte[] data;
    private String ownerId;

    public ID3v23FrameBodyPrivate() {
        this(" ", new byte[1]);
    }

    public byte[] getData() {
        return this.data;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(0, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        setOwnerId(new String(this.buffer, 0, nextNullTerminator, encoding.getCharacterSet()).trim());
        int i = this.nullTerminatorIndex + 1;
        this.nullTerminatorIndex = i;
        byte[] bArr = this.buffer;
        if (i < bArr.length) {
            byte[] bArr2 = new byte[bArr.length - i];
            this.data = bArr2;
            System.arraycopy(bArr, i, bArr2, 0, bArr2.length);
            this.dirty = false;
            return;
        }
        throw new IllegalArgumentException("The data field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v23FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.ownerId);
            byte[] bArr = new byte[stringToBytes.length + this.data.length];
            this.buffer = bArr;
            System.arraycopy(stringToBytes, 0, bArr, 0, stringToBytes.length);
            byte[] bArr2 = this.data;
            System.arraycopy(bArr2, 0, this.buffer, stringToBytes.length, bArr2.length);
            this.dirty = false;
        }
    }

    public void setData(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            this.data = bArr;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The data field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public void setOwnerId(String str) {
        if (str != null && str.length() != 0) {
            this.dirty = true;
            this.ownerId = str;
            return;
        }
        throw new IllegalArgumentException("The owner id field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: private\n");
        stringBuffer.append("   bytes...: " + this.buffer.length + " bytes\n");
        stringBuffer.append("             " + Utility.hex(this.buffer, 13) + "\n");
        stringBuffer.append("   owner id: " + this.ownerId + "\n");
        stringBuffer.append("   data....: " + this.data.length + " bytes\n");
        stringBuffer.append("             " + Utility.hex(this.data, 13) + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyPrivate(String str, byte[] bArr) {
        super(FrameType.PRIVATE);
        setOwnerId(str);
        setData(bArr);
        this.dirty = true;
    }

    public ID3v23FrameBodyPrivate(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.PRIVATE, i);
    }
}
