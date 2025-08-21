package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.Encoding;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyUniqueFileIdentifier extends ID3v23FrameBody {
    private static int MAX_DATA_LENGTH = 64;
    private byte[] data;
    private String ownerId;

    public ID3v23FrameBodyUniqueFileIdentifier() {
        this(" ", new byte[0]);
    }

    public byte[] getData() {
        return this.data;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        String trim;
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(0, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        this.ownerId = new String(this.buffer, 0, nextNullTerminator, encoding.getCharacterSet()).trim();
        this.nullTerminatorIndex++;
        byte[] bArr = new byte[(this.buffer.length - trim.length()) - 1];
        this.data = bArr;
        System.arraycopy(this.buffer, this.nullTerminatorIndex, bArr, 0, bArr.length);
        this.dirty = false;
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

    public void setData(byte[] bArr) throws IllegalArgumentException {
        if (bArr != null && bArr.length != 0) {
            if (bArr.length <= MAX_DATA_LENGTH) {
                this.data = bArr;
                this.dirty = true;
                return;
            }
            throw new IllegalArgumentException("The data field in the " + this.frameType.getId() + " frame contains an invalid value.  It must be < " + MAX_DATA_LENGTH + " bytes long.");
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
        stringBuffer.append("frame body: unique file identifier\n");
        stringBuffer.append("   bytes...: " + this.buffer.length + " bytes\n");
        stringBuffer.append("             " + Utility.hex(this.buffer, 13) + "\n");
        stringBuffer.append("   owner id: " + this.ownerId + "\n");
        stringBuffer.append("   data....: " + this.data.length + " bytes\n");
        stringBuffer.append("             " + Utility.hex(this.data, 13) + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyUniqueFileIdentifier(String str, byte[] bArr) {
        super(FrameType.UNIQUE_FILE_IDENTIFIER);
        setOwnerId(str);
        setData(bArr);
        this.dirty = true;
    }

    public ID3v23FrameBodyUniqueFileIdentifier(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.UNIQUE_FILE_IDENTIFIER, i);
    }
}
