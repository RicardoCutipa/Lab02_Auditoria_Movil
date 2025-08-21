package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.v24.Encoding;
import com.beaglebuddy.id3.enums.v24.FrameType;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v24FrameBodyUserDefinedURLLink extends ID3v24FrameBody {
    private String description;
    private Encoding encoding;
    private String url;

    public ID3v24FrameBodyUserDefinedURLLink() {
        this(Encoding.ISO_8859_1, "", " ");
    }

    public String getDescription() {
        return this.description;
    }

    public Encoding getEncoding() {
        return this.encoding;
    }

    public String getURL() {
        return this.url;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        try {
            setEncoding(Encoding.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setEncoding(Encoding.ISO_8859_1);
        }
        int nextNullTerminator = getNextNullTerminator(1, this.encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        this.description = new String(this.buffer, 1, nextNullTerminator - 1, this.encoding.getCharacterSet()).trim();
        int numBytesInNullTerminator = this.nullTerminatorIndex + this.encoding.getNumBytesInNullTerminator();
        this.nullTerminatorIndex = numBytesInNullTerminator;
        byte[] bArr = this.buffer;
        this.url = new String(bArr, numBytesInNullTerminator, bArr.length - numBytesInNullTerminator, Encoding.ISO_8859_1.getCharacterSet()).trim();
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v24FrameBodyUtility.stringToBytes(this.encoding, this.description);
            byte[] stringToBytes2 = ID3v24FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.url);
            byte[] bArr = new byte[stringToBytes.length + 1 + stringToBytes2.length];
            this.buffer = bArr;
            bArr[0] = (byte) this.encoding.ordinal();
            System.arraycopy(stringToBytes, 0, this.buffer, 1, stringToBytes.length);
            System.arraycopy(stringToBytes2, 0, this.buffer, stringToBytes.length + 1, stringToBytes2.length);
            this.dirty = false;
        }
    }

    public void setDescription(String str) {
        this.dirty = true;
        this.description = (str == null || str.trim().length() == 0) ? "" : "";
    }

    public void setEncoding(Encoding encoding) {
        if (encoding != null) {
            this.encoding = encoding;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The encoding field in the " + this.frameType.getId() + " frame may not be null.");
    }

    public void setURL(String str) {
        if (str != null && str.length() != 0) {
            this.url = str;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The url field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: user defined url link\n");
        stringBuffer.append("   encoding...: " + this.encoding + "\n");
        stringBuffer.append("   description: " + this.description + "\n");
        stringBuffer.append("   url........: " + this.url + "\n");
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyUserDefinedURLLink(Encoding encoding, String str, String str2) {
        super(FrameType.USER_DEFINED_URL_LINK_FRAME);
        setEncoding(encoding);
        setDescription(str);
        setURL(str2);
        this.dirty = true;
    }

    public ID3v24FrameBodyUserDefinedURLLink(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.USER_DEFINED_URL_LINK_FRAME, i);
    }
}
