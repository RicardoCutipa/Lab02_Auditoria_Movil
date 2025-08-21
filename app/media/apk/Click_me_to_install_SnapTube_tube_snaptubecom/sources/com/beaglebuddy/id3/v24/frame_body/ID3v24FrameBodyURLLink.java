package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.v24.Encoding;
import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v24FrameBodyURLLink extends ID3v24FrameBody {
    private String url;

    public ID3v24FrameBodyURLLink(FrameType frameType) {
        this(frameType, " ");
    }

    public String getURL() {
        return this.url;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        byte[] bArr = this.buffer;
        this.url = new String(bArr, 0, bArr.length, Encoding.ISO_8859_1.getCharacterSet()).trim();
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v24FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.url);
            byte[] bArr = new byte[stringToBytes.length];
            this.buffer = bArr;
            System.arraycopy(stringToBytes, 0, bArr, 0, stringToBytes.length);
            this.dirty = false;
        }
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
        stringBuffer.append("frame body: URL link\n");
        stringBuffer.append("   bytes: " + this.buffer.length + " bytes\n");
        stringBuffer.append("          " + Utility.hex(this.buffer, 10) + "\n");
        stringBuffer.append("   url..: " + this.url + "\n");
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyURLLink(FrameType frameType, String str) {
        super(frameType);
        setURL(str);
        this.dirty = true;
    }

    public ID3v24FrameBodyURLLink(InputStream inputStream, FrameType frameType, int i) throws IOException {
        super(inputStream, frameType, i);
    }
}
