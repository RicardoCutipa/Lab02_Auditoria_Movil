package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.Encoding;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyAudioEncryption extends ID3v23FrameBody {
    private byte[] encrcrytpionInfo;
    private String ownerId;
    private int previewLength;
    private int previewStart;

    public ID3v23FrameBodyAudioEncryption() {
        this("", 0, 0, new byte[0]);
    }

    public byte[] getEncrcrytpionInfo() {
        return this.encrcrytpionInfo;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public int getPreviewLength() {
        return this.previewLength;
    }

    public int getPreviewStart() {
        return this.previewStart;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(0, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        this.ownerId = new String(this.buffer, 0, nextNullTerminator, encoding.getCharacterSet()).trim();
        byte[] bArr = this.buffer;
        int i = this.nullTerminatorIndex;
        this.previewStart = ((bArr[i + 1] & 255) << 8) + (bArr[i + 2] & 255);
        this.previewLength = ((bArr[i + 3] & 255) << 8) + (bArr[i + 4] & 255);
        int i2 = i + 5;
        this.nullTerminatorIndex = i2;
        byte[] bArr2 = new byte[bArr.length - i2];
        this.encrcrytpionInfo = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, bArr2.length);
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v23FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.ownerId);
            byte[] bArr = new byte[stringToBytes.length + 4 + this.encrcrytpionInfo.length];
            this.buffer = bArr;
            System.arraycopy(stringToBytes, 0, bArr, 0, stringToBytes.length);
            int length = stringToBytes.length;
            System.arraycopy(Utility.shortToBytes(this.previewStart), 0, this.buffer, length, 2);
            System.arraycopy(Utility.shortToBytes(this.previewLength), 0, this.buffer, length + 2, 2);
            byte[] bArr2 = this.encrcrytpionInfo;
            System.arraycopy(bArr2, 0, this.buffer, length + 4, bArr2.length);
            this.dirty = false;
        }
    }

    public void setEncrcrytpionInfo(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        this.encrcrytpionInfo = bArr;
        this.dirty = true;
    }

    public void setOwnerId(String str) {
        if (str != null && str.length() != 0) {
            this.dirty = true;
            this.ownerId = str;
            return;
        }
        throw new IllegalArgumentException("The owner id field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public void setPreviewLength(int i) {
        if (i >= 0) {
            this.previewLength = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The preview length field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be >= 0.");
    }

    public void setPreviewStart(int i) {
        if (i >= 0) {
            this.previewStart = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The preview start field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be >= 0.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: audio encryption\n");
        stringBuffer.append("   bytes............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                      " + Utility.hex(this.buffer, 23) + "\n");
        stringBuffer.append("   owner id.........: " + this.ownerId + "\n");
        stringBuffer.append("   preview start....: " + this.previewStart + "\n");
        stringBuffer.append("   preview length...: " + this.previewLength + "\n");
        stringBuffer.append("   encrcrytpion info: " + this.encrcrytpionInfo + "bytes\n");
        stringBuffer.append("                      " + Utility.hex(this.encrcrytpionInfo, 23) + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyAudioEncryption(String str, int i, int i2, byte[] bArr) {
        super(FrameType.AUDIO_ENCRYPTION);
        setOwnerId(str);
        setPreviewStart(i);
        setPreviewLength(i2);
        setEncrcrytpionInfo(bArr);
        this.dirty = true;
    }

    public ID3v23FrameBodyAudioEncryption(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.AUDIO_ENCRYPTION, i);
    }
}
