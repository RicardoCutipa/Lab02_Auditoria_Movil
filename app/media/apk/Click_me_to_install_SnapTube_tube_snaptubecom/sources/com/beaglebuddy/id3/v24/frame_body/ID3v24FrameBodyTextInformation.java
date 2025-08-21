package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.v24.Encoding;
import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v24FrameBodyTextInformation extends ID3v24FrameBody {
    private Encoding encoding;
    private String text;

    public ID3v24FrameBodyTextInformation(FrameType frameType) throws IllegalArgumentException {
        this(frameType, Encoding.ISO_8859_1, " ");
    }

    public Encoding getEncoding() {
        return this.encoding;
    }

    public String getText() {
        return this.text;
    }

    public List<String> getTextList() {
        Vector vector = new Vector();
        int i = 1;
        while (true) {
            byte[] bArr = this.buffer;
            if (i < bArr.length) {
                int nextNullTerminator = ID3v24FrameBodyUtility.getNextNullTerminator(bArr, i, this.encoding);
                byte[] bArr2 = this.buffer;
                if (nextNullTerminator > bArr2.length) {
                    nextNullTerminator = bArr2.length;
                }
                int i2 = nextNullTerminator - i;
                vector.add(new String(bArr2, i, i2, this.encoding.getCharacterSet()).trim());
                i += i2 + this.encoding.getNumBytesInNullTerminator();
            } else {
                return vector;
            }
        }
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        try {
            setEncoding(Encoding.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setEncoding(Encoding.ISO_8859_1);
        }
        byte[] bArr = this.buffer;
        setText(new String(bArr, 1, bArr.length - 1, this.encoding.getCharacterSet()).trim());
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v24FrameBodyUtility.stringToBytes(this.encoding, this.text);
            byte[] bArr = new byte[stringToBytes.length + 1];
            this.buffer = bArr;
            bArr[0] = (byte) this.encoding.ordinal();
            System.arraycopy(stringToBytes, 0, this.buffer, 1, stringToBytes.length);
            this.dirty = false;
        }
    }

    public void setEncoding(Encoding encoding) {
        if (encoding != null) {
            this.encoding = encoding;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The encoding field in the ID3v2.4 " + this.frameType.getId() + " frame may not be null.");
    }

    public void setText(String str) {
        if (str != null && str.length() != 0) {
            this.dirty = true;
            this.text = str;
            return;
        }
        throw new IllegalArgumentException("The text field in the ID3v2.4 " + this.frameType.getId() + " frame may not be empty.");
    }

    public void setTextList(List<String> list) {
        if (list != null && list.size() != 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : list) {
                stringBuffer.append(str);
                stringBuffer.append((char) 0);
                if (this.encoding.getNumBytesInNullTerminator() == 2) {
                    stringBuffer.append((char) 0);
                }
            }
            this.text = stringBuffer.toString();
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The text field in the ID3v2.4 " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: text information\n");
        stringBuffer.append("   bytes...: " + this.buffer.length + " bytes\n");
        stringBuffer.append("             " + Utility.hex(this.buffer, 13) + "\n");
        stringBuffer.append("   encoding: " + this.encoding + "\n");
        List<String> textList = getTextList();
        FrameType frameType = this.frameType;
        if (frameType == FrameType.INVOLVED_PEOPLE_LIST || frameType == FrameType.MUSICIANS_CREDIT_LIST) {
            if (textList.size() >= 2) {
                stringBuffer.append("   text....: ");
                String[] strArr = (String[]) textList.toArray(new String[textList.size()]);
                int i = 0;
                for (String str2 : textList) {
                    if (str2.length() > i) {
                        i = str2.length();
                    }
                }
                stringBuffer.append(strArr[0] + Utility.pad(i - strArr[0].length()) + "  -  " + strArr[1] + "\n");
                for (int i2 = 2; i2 < strArr.length; i2 += 2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utility.pad(13));
                    sb.append(strArr[i2]);
                    sb.append(Utility.pad(i - strArr[i2].length()));
                    sb.append("  -  ");
                    int i3 = i2 + 1;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    sb.append("\n");
                    stringBuffer.append(sb.toString());
                }
                return stringBuffer.toString();
            }
        }
        stringBuffer.append("   text....: " + this.text + "\n");
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyTextInformation(FrameType frameType, Encoding encoding, String str) throws IllegalArgumentException {
        super(frameType);
        if (frameType.getId().startsWith("T")) {
            setEncoding(encoding);
            setText(str);
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("Invalid ID3v2.4 text frame type, " + frameType + ".  All ID3v2.4 text frame id's start with the letter 'T'.");
    }

    public ID3v24FrameBodyTextInformation(InputStream inputStream, FrameType frameType, int i) throws IOException {
        super(inputStream, frameType, i);
    }
}
