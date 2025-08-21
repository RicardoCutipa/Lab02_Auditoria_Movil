package com.beaglebuddy.id3.pojo;

import com.beaglebuddy.id3.enums.PictureType;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;
/* loaded from: classes.dex */
public class AttachedPicture {
    private static Hashtable<String, String> mimeTypes;
    private String description;
    private byte[] image;
    private String mimeType;
    private PictureType pictureType;

    static {
        Hashtable<String, String> hashtable = new Hashtable<>();
        mimeTypes = hashtable;
        hashtable.put("jpg", "image/jpg");
        mimeTypes.put("gif", "image/gif");
        mimeTypes.put("png", "image/png");
        mimeTypes.put("bmp", "image/bmp");
    }

    public AttachedPicture(PictureType pictureType, String str) throws IOException {
        this(pictureType, new File(str));
    }

    private static String getMimeType(String str) {
        String substring = str.substring(str.lastIndexOf(46) + 1);
        return mimeTypes.get(substring) == null ? "image/" : mimeTypes.get(substring);
    }

    public String getDescription() {
        return this.description;
    }

    public byte[] getImage() {
        return this.image;
    }

    public PictureType getPictureType() {
        return this.pictureType;
    }

    public void setDescription(String str) {
        this.description = str.trim();
    }

    public void setImage(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            this.image = bArr;
            return;
        }
        throw new IllegalArgumentException("The raw bytes of the image may not be empty.");
    }

    public void setMimeType(String str) {
        if (str != null && str.trim().startsWith(AppearanceType.IMAGE)) {
            this.mimeType = str.trim();
            return;
        }
        throw new IllegalArgumentException("Invalid mime type, " + str + ".  It must be a valid image mime type such as \"image\", \"image/jpg\", \"image/gif\", etc.");
    }

    public void setPictureType(PictureType pictureType) {
        if (pictureType != null) {
            this.pictureType = pictureType;
            return;
        }
        throw new IllegalArgumentException("The picture type may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("picture type: " + this.pictureType + "\n");
        stringBuffer.append("mime type...: " + this.mimeType + "\n");
        stringBuffer.append("description.: " + this.description + "\n");
        stringBuffer.append("image.......: " + this.image.length + " bytes");
        return stringBuffer.toString();
    }

    public AttachedPicture(PictureType pictureType, File file) throws IOException {
        this(pictureType, getMimeType(file.getPath()), pictureType.getDescription(), file);
    }

    public AttachedPicture(PictureType pictureType, String str, String str2, String str3) throws IOException {
        this(pictureType, str, str2, new File(str3));
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public AttachedPicture(PictureType pictureType, String str, String str2, File file) throws IOException {
        if (file.exists() && file.isFile()) {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                if (fileInputStream.read(bArr) == length) {
                    setPictureType(pictureType);
                    setMimeType(str);
                    setDescription(str2);
                    setImage(bArr);
                    try {
                        fileInputStream.close();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                throw new IOException("unable to load the image file at " + file.getPath());
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
        throw new IllegalArgumentException(file.getPath() + " does not refer to a valid image file.");
    }

    public AttachedPicture(PictureType pictureType, URL url) throws IOException {
        this(pictureType, getMimeType(url.toExternalForm()), pictureType.getDescription(), url);
    }

    public AttachedPicture(PictureType pictureType, String str, String str2, URL url) throws IOException {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        uRLConnection.connect();
        InputStream openStream = FirebasePerfUrlConnection.openStream(url);
        int contentLength = uRLConnection.getContentLength();
        byte[] bArr = new byte[contentLength];
        try {
            if (openStream.read(bArr) == contentLength) {
                setPictureType(pictureType);
                setMimeType(str);
                setDescription(str2);
                setImage(bArr);
                try {
                    openStream.close();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            throw new IOException("unable to load the image file from " + url.toExternalForm());
        } catch (Throwable th) {
            if (openStream != null) {
                try {
                    openStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public AttachedPicture(PictureType pictureType, String str, String str2, byte[] bArr) {
        setPictureType(pictureType);
        setMimeType(str);
        setDescription(str2);
        setImage(bArr);
    }
}
