package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.Language;
import com.beaglebuddy.id3.enums.v23.Encoding;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyUnsynchronizedLyrics extends ID3v23FrameBody {
    private String description;
    private Encoding encoding;
    private Language language;
    private String text;

    public ID3v23FrameBodyUnsynchronizedLyrics() {
        this(Encoding.UTF_16, Language.ENG, "", " ");
    }

    public String getDescription() {
        return this.description;
    }

    public Encoding getEncoding() {
        return this.encoding;
    }

    public Language getLanguage() {
        return this.language;
    }

    public String getText() {
        return this.text;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        String trim;
        try {
            setEncoding(Encoding.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setEncoding(Encoding.ISO_8859_1);
        }
        try {
            setLanguage(Language.getLanguage(new String(this.buffer, 1, 3, Encoding.ISO_8859_1.getCharacterSet())));
        } catch (IllegalArgumentException unused2) {
            setLanguage(Language.ENG);
        }
        int nextNullTerminator = getNextNullTerminator(4, this.encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        this.description = new String(this.buffer, 4, nextNullTerminator - 4, this.encoding.getCharacterSet()).trim();
        int numBytesInNullTerminator = this.nullTerminatorIndex + this.encoding.getNumBytesInNullTerminator();
        this.nullTerminatorIndex = numBytesInNullTerminator;
        byte[] bArr = this.buffer;
        if (numBytesInNullTerminator == bArr.length) {
            trim = "";
        } else {
            trim = new String(bArr, numBytesInNullTerminator, bArr.length - numBytesInNullTerminator, this.encoding.getCharacterSet()).trim();
        }
        this.text = trim;
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] codeBytes = this.language.getCodeBytes();
            byte[] stringToBytes = ID3v23FrameBodyUtility.stringToBytes(this.encoding, this.description);
            byte[] stringToBytes2 = ID3v23FrameBodyUtility.stringToBytes(this.encoding, this.text);
            byte[] bArr = new byte[codeBytes.length + 1 + stringToBytes.length + stringToBytes2.length];
            this.buffer = bArr;
            bArr[0] = (byte) this.encoding.ordinal();
            System.arraycopy(codeBytes, 0, this.buffer, 1, codeBytes.length);
            int length = codeBytes.length + 1;
            System.arraycopy(stringToBytes, 0, this.buffer, length, stringToBytes.length);
            System.arraycopy(stringToBytes2, 0, this.buffer, length + stringToBytes.length, stringToBytes2.length);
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

    public void setLanguage(Language language) {
        if (language != null) {
            this.dirty = true;
            this.language = language;
            return;
        }
        throw new IllegalArgumentException("The language field in the " + this.frameType.getId() + " frame may not be null.");
    }

    public void setText(String str) {
        if (str != null && str.length() != 0) {
            this.text = str;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The text field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: unsychronized lyrics/text transcription\n");
        stringBuffer.append("   bytes.....: " + this.buffer.length + " bytes\n");
        stringBuffer.append("               " + Utility.hex(this.buffer, 15) + "\n");
        stringBuffer.append("   encoding..: " + this.encoding + "\n");
        stringBuffer.append("   language..: " + this.language + "\n");
        stringBuffer.append("   decription: " + this.description + "\n");
        stringBuffer.append("   text......: " + this.text + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyUnsynchronizedLyrics(Encoding encoding, Language language, String str, String str2) {
        super(FrameType.UNSYCHRONIZED_LYRICS);
        setEncoding(encoding);
        setLanguage(language);
        setDescription(str);
        setText(str2);
        this.dirty = true;
    }

    public ID3v23FrameBodyUnsynchronizedLyrics(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.UNSYCHRONIZED_LYRICS, i);
    }
}
