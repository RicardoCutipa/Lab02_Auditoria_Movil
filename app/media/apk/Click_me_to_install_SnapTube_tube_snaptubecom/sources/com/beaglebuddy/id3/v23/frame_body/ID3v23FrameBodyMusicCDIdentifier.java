package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyMusicCDIdentifier extends ID3v23FrameBody {
    private byte[] cdTOC;

    public ID3v23FrameBodyMusicCDIdentifier() {
        this(new byte[1]);
    }

    public byte[] getCdTOC() {
        return this.cdTOC;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        byte[] bArr = this.buffer;
        byte[] bArr2 = new byte[bArr.length];
        this.cdTOC = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] bArr = this.cdTOC;
            byte[] bArr2 = new byte[bArr.length];
            this.buffer = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.dirty = false;
        }
    }

    public void setCdTOC(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            this.cdTOC = bArr;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The cd Table of contents (cdTOC) field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: music cd identifier\n");
        stringBuffer.append("   cd table of contents: " + this.cdTOC.length + " bytes\n");
        stringBuffer.append("                         " + Utility.hex(this.cdTOC, 25) + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyMusicCDIdentifier(byte[] bArr) {
        super(FrameType.MUSIC_CD_IDENTIFIER);
        setCdTOC(bArr);
        this.dirty = true;
    }

    public ID3v23FrameBodyMusicCDIdentifier(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.MUSIC_CD_IDENTIFIER, i);
    }
}
