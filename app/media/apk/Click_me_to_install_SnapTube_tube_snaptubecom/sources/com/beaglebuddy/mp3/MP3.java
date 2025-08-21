package com.beaglebuddy.mp3;

import com.beaglebuddy.id3.enums.Genre;
import com.beaglebuddy.id3.enums.ID3TagVersion;
import com.beaglebuddy.id3.enums.Language;
import com.beaglebuddy.id3.enums.PictureType;
import com.beaglebuddy.id3.pojo.AttachedPicture;
import com.beaglebuddy.id3.pojo.SynchronizedLyric;
import com.beaglebuddy.id3.v23.ID3v23Tag;
import com.beaglebuddy.mpeg.enums.BitrateType;
import com.beaglebuddy.mpeg.enums.ChannelMode;
import com.beaglebuddy.mpeg.enums.Layer;
import com.beaglebuddy.mpeg.enums.MPEGVersion;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class MP3 extends MP3Base {
    public MP3(String str) throws IOException {
        this(new File(str));
    }

    public void clear() throws IllegalStateException {
        if (this.mp3File != null) {
            ID3v23Tag iD3v23Tag = this.id3v23Tag;
            if (iD3v23Tag != null) {
                iD3v23Tag.removeFrames();
                return;
            } else {
                this.id3v24Tag.removeFrames();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public String getAlbum() {
        if (this.id3v23Tag != null) {
            return getV23Album();
        }
        return getV24Album();
    }

    public int getAudioDuration() {
        if (this.id3v23Tag != null) {
            return getV23AudioDuration();
        }
        return getV24AudioDuration();
    }

    public int getAudioSize() {
        if (this.id3v23Tag != null) {
            return getV23AudioSize();
        }
        return this.audioSize;
    }

    public String getBand() {
        if (this.id3v23Tag != null) {
            return getV23Band();
        }
        return getV24Band();
    }

    public int getBitrate() {
        if (this.bitrate == -1 && this.bitrateType == BitrateType.VBR) {
            try {
                validateMPEGFrames();
            } catch (IOException unused) {
            }
        }
        return this.bitrate;
    }

    public BitrateType getBitrateType() {
        return this.bitrateType;
    }

    public ChannelMode getChannelMode() {
        return this.mpegFrame.getMPEGFrameHeader().getChannelMode();
    }

    public String getCodec() {
        return this.mpegFrame.getMPEGFrameHeader().getMPEGVersion() + " " + this.mpegFrame.getMPEGFrameHeader().getLayer();
    }

    public String getComments() {
        if (this.id3v23Tag != null) {
            return getV23Comments(Language.ENG);
        }
        return getV24Comments(Language.ENG);
    }

    public int getDisc() {
        if (this.id3v23Tag != null) {
            return getV23Disc();
        }
        return getV24Disc();
    }

    public int getFrequency() {
        return this.mpegFrame.getMPEGFrameHeader().getFrequency();
    }

    public Layer getLayer() {
        return this.mpegFrame.getMPEGFrameHeader().getLayer();
    }

    public String getLeadPerformer() {
        if (this.id3v23Tag != null) {
            return getV23LeadPerformer();
        }
        return getV24LeadPerformer();
    }

    public String getLyrics() {
        return getLyrics(Language.ENG);
    }

    public String getLyricsBy() {
        if (this.id3v23Tag != null) {
            return getV23LyricsBy();
        }
        return getV24LyricsBy();
    }

    public MPEGVersion getMPEGVersion() {
        return this.mpegFrame.getMPEGFrameHeader().getMPEGVersion();
    }

    public String getMusicBy() {
        if (this.id3v23Tag != null) {
            return getV23MusicBy();
        }
        return getV24MusicBy();
    }

    public String getMusicType() {
        if (this.id3v23Tag != null) {
            return getV23MusicType();
        }
        return getV24MusicType();
    }

    public AttachedPicture getPicture(PictureType pictureType) {
        if (this.id3v23Tag != null) {
            return getV23AttachedPicture(pictureType);
        }
        return getV24AttachedPicture(pictureType);
    }

    public List<AttachedPicture> getPictures() {
        if (this.id3v23Tag != null) {
            return getV23AttachedPictures();
        }
        return getV24AttachedPictures();
    }

    public String getPublisher() {
        if (this.id3v23Tag != null) {
            return getV23Publisher();
        }
        return getV24Publisher();
    }

    public int getRating() {
        if (this.id3v23Tag != null) {
            return getV23Rating();
        }
        return getV24Rating();
    }

    public List<SynchronizedLyric> getSynchronizedLyrics() {
        return getSynchronizedLyrics(Language.ENG);
    }

    public String getTitle() {
        if (this.id3v23Tag != null) {
            return getV23Title();
        }
        return getV24Title();
    }

    public int getTrack() {
        if (this.id3v23Tag != null) {
            return getV23Track();
        }
        return getV24Track();
    }

    public ID3TagVersion getVersion() {
        ID3v23Tag iD3v23Tag = this.id3v23Tag;
        if (iD3v23Tag != null) {
            return iD3v23Tag.getVersion();
        }
        return this.id3v24Tag.getVersion();
    }

    public int getYear() {
        if (this.id3v23Tag != null) {
            return getV23Year();
        }
        return getV24Year();
    }

    public void removeAlbum() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Album();
                return;
            } else {
                removeV24Album();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeAudioDuration() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23AudioDuration();
                return;
            } else {
                removeV24AudioDuration();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeAudioSize() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23AudioDuration();
                return;
            } else {
                removeV24AudioDuration();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeBand() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Band();
                return;
            } else {
                removeV24Band();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeComments() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Comments();
                return;
            } else {
                removeV24Comments();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeDisc() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Disc();
                return;
            } else {
                removeV24Disc();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeLeadPerformer() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23LeadPerformer();
                return;
            } else {
                removeV24LeadPerformer();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeLyrics() throws IllegalStateException {
        removeLyrics(Language.ENG);
    }

    public void removeLyricsBy() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23LyricsBy();
                return;
            } else {
                removeV24LyricsBy();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeMusicBy() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23MusicBy();
                return;
            } else {
                removeV24MusicBy();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeMusicType() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23MusicType();
                return;
            } else {
                removeV24MusicType();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removePicture(PictureType pictureType) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23AttachedPicture(pictureType);
                return;
            } else {
                removeV24AttachedPicture(pictureType);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public List<AttachedPicture> removePictures() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                return removeV23AttachedPictures();
            }
            return removeV24AttachedPictures();
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removePublisher() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Publisher();
                return;
            } else {
                removeV24Publisher();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeRating() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Rating();
                return;
            } else {
                removeV24Rating();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeSynchronizedLyrics() throws IllegalStateException {
        removeSynchronizedLyrics(Language.ENG);
    }

    public void removeTitle() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Title();
                return;
            } else {
                removeV24Title();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeTrack() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Track();
                return;
            } else {
                removeV24Track();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeYear() throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23Year();
                return;
            } else {
                removeV24Year();
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void save() throws IOException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                saveID3v23();
            } else {
                saveID3v24();
            }
            readMP3File(this.mp3File);
            return;
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setAlbum(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Album(str);
                return;
            } else {
                setV24Album(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setAudioDuration() throws IllegalArgumentException, IllegalStateException {
        int calculateAudioDuration = calculateAudioDuration();
        if (calculateAudioDuration > 0) {
            setAudioDuration(calculateAudioDuration);
        }
    }

    public void setAudioSize(int i) throws IllegalArgumentException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23AudioSize(i);
                return;
            } else {
                this.audioSize = i;
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setBand(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Band(str);
                return;
            } else {
                setV24Band(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setComments(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Comments(Language.ENG, str);
                return;
            } else {
                setV24Comments(Language.ENG, str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setDisc(int i) throws IllegalArgumentException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Disc(i);
                return;
            } else {
                setV24Disc(i);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setLeadPerformer(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23LeadPerformer(str);
                return;
            } else {
                setV24LeadPerformer(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setLyrics(String str) throws IllegalStateException {
        setLyrics(Language.ENG, str);
    }

    public void setLyricsBy(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23LyricsBy(str);
                return;
            } else {
                setV24LyricsBy(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setMusicBy(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23MusicBy(str);
                return;
            } else {
                setV24MusicBy(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setMusicType(Genre genre) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23MusicType(genre);
                return;
            } else {
                setV24MusicType(genre);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setPicture(PictureType pictureType, String str) throws IOException, IllegalStateException {
        if (this.mp3File != null) {
            setPicture(pictureType, new File(str));
            return;
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setPublisher(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Publisher(str);
                return;
            } else {
                setV24Publisher(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setRating(int i) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Rating(i);
                return;
            } else {
                setV24Rating(i);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setSynchronizedLyrics(SynchronizedLyric[] synchronizedLyricArr) throws IllegalStateException {
        setSynchronizedLyrics(Language.ENG, synchronizedLyricArr);
    }

    public void setTitle(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Title(str);
                return;
            } else {
                setV24Title(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setTitleFromFilename() throws IllegalStateException {
        File file = this.mp3File;
        if (file != null) {
            String path = file.getPath();
            String substring = path.substring(0, path.length() - 4);
            char c = File.separatorChar;
            if (substring.lastIndexOf(c) == -1) {
                if (System.getProperty("os.name").equals("Windows") && substring.lastIndexOf(":") != -1) {
                    substring = substring.substring(substring.lastIndexOf(":") + 1, substring.length());
                }
            } else {
                substring = substring.substring(substring.lastIndexOf(c) + 1, substring.length());
            }
            if (this.id3v23Tag != null) {
                setV23Title(substring);
                return;
            } else {
                setV24Title(substring);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setTrack(int i) throws IllegalArgumentException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Track(i);
                return;
            } else {
                setV24Track(i);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setYear(int i) throws IllegalArgumentException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23Year(i);
                return;
            } else {
                setV24Year(i);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    @Override // com.beaglebuddy.mp3.MP3Base
    public String toString() {
        return super.toString();
    }

    public MP3(File file) throws IOException {
        super(file);
    }

    public String getLyrics(Language language) {
        return this.id3v23Tag != null ? getV23UnsynchronizedLyrics(language) : getV24UnsynchronizedLyrics(language);
    }

    public List<SynchronizedLyric> getSynchronizedLyrics(Language language) {
        return this.id3v23Tag != null ? getV23SynchronizedLyrics(language) : getV24SynchronizedLyrics(language);
    }

    public void removeLyrics(Language language) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23UnsynchronizedLyrics(language);
                return;
            } else {
                removeV24UnsynchronizedLyrics(language);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void removeSynchronizedLyrics(Language language) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                removeV23SynchronizedLyrics(language);
                return;
            } else {
                removeV24SynchronizedLyrics(language);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setLyrics(Language language, String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23UnsynchronizedLyrics(language, str);
                return;
            } else {
                setV24UnsynchronizedLyrics(language, str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setSynchronizedLyrics(Language language, SynchronizedLyric[] synchronizedLyricArr) throws IllegalStateException {
        if (this.mp3File != null) {
            Vector vector = new Vector();
            if (synchronizedLyricArr != null && synchronizedLyricArr.length != 0) {
                for (SynchronizedLyric synchronizedLyric : synchronizedLyricArr) {
                    vector.add(synchronizedLyric);
                }
            }
            setSynchronizedLyrics(language, vector);
            return;
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public MP3(URL url) throws IOException {
        super(url);
    }

    public void setAudioDuration(int i) throws IllegalArgumentException, IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23AudioDuration(i);
                return;
            } else {
                setV24AudioDuration(i);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public MP3(InputStream inputStream) throws IOException {
        super(inputStream);
    }

    public void setPicture(PictureType pictureType, File file) throws IOException, IllegalStateException {
        if (this.mp3File != null) {
            setPicture(new AttachedPicture(pictureType, file));
            return;
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setMusicType(String str) throws IllegalStateException {
        if (this.mp3File != null) {
            if (this.id3v23Tag != null) {
                setV23MusicType(str);
                return;
            } else {
                setV24MusicType(str);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setPicture(PictureType pictureType, URL url) throws IOException, IllegalStateException {
        if (this.mp3File != null) {
            setPicture(new AttachedPicture(pictureType, url));
            return;
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setSynchronizedLyrics(List<SynchronizedLyric> list) throws IllegalStateException {
        setSynchronizedLyrics(Language.ENG, list);
    }

    public void setPicture(AttachedPicture attachedPicture) throws IllegalStateException {
        File file = this.mp3File;
        if (file == null) {
            throw new IllegalStateException(getReadOnlyErrorMessage());
        }
        if (file != null) {
            if (this.id3v23Tag != null) {
                setV23AttachedPicture(attachedPicture);
                return;
            } else {
                setV24AttachedPicture(attachedPicture);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }

    public void setSynchronizedLyrics(Language language, List<SynchronizedLyric> list) throws IllegalStateException {
        if (this.mp3File != null) {
            if (list != null && list.size() != 0) {
                if (this.id3v23Tag != null) {
                    setV23SynchronizedLyrics(language, list);
                    return;
                } else {
                    setV24SynchronizedLyrics(language, list);
                    return;
                }
            } else if (this.id3v23Tag != null) {
                removeV23SynchronizedLyrics(language);
                return;
            } else {
                removeV24SynchronizedLyrics(language);
                return;
            }
        }
        throw new IllegalStateException(getReadOnlyErrorMessage());
    }
}
