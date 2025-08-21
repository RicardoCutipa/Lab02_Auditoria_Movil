package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public abstract class ns4 {
    public static final String[] a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static Format a(int i, Format format, Metadata metadata, Metadata metadata2, rw2 rw2Var) {
        if (i == 1) {
            if (rw2Var.a()) {
                format = format.h(rw2Var.a, rw2Var.b);
            }
            if (metadata != null) {
                return format.p(metadata);
            }
            return format;
        } else if (i == 2 && metadata2 != null) {
            for (int i2 = 0; i2 < metadata2.d(); i2++) {
                Metadata.Entry c = metadata2.c(i2);
                if (c instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) c;
                    if ("com.android.capture.fps".equals(mdtaMetadataEntry.a)) {
                        format = format.p(new Metadata(mdtaMetadataEntry));
                    }
                }
            }
            return format;
        } else {
            return format;
        }
    }

    public static CommentFrame b(int i, em5 em5Var) {
        int k = em5Var.k();
        if (em5Var.k() == 1684108385) {
            em5Var.N(8);
            String u = em5Var.u(k - 16);
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, u, u);
        }
        ga4.i("MetadataUtil", "Failed to parse comment attribute: " + com.google.android.exoplayer2.extractor.mp4.a.a(i));
        return null;
    }

    public static ApicFrame c(em5 em5Var) {
        String str;
        int k = em5Var.k();
        if (em5Var.k() == 1684108385) {
            int b = com.google.android.exoplayer2.extractor.mp4.a.b(em5Var.k());
            if (b == 13) {
                str = "image/jpeg";
            } else if (b == 14) {
                str = "image/png";
            } else {
                str = null;
            }
            if (str == null) {
                ga4.i("MetadataUtil", "Unrecognized cover art flags: " + b);
                return null;
            }
            em5Var.N(4);
            int i = k - 16;
            byte[] bArr = new byte[i];
            em5Var.h(bArr, 0, i);
            return new ApicFrame(str, null, 3, bArr);
        }
        ga4.i("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static Metadata.Entry d(em5 em5Var) {
        int c = em5Var.c() + em5Var.k();
        int k = em5Var.k();
        int i = (k >> 24) & 255;
        try {
            if (i != 169 && i != 253) {
                if (k == 1735291493) {
                    return h(em5Var);
                }
                if (k == 1684632427) {
                    return e(k, "TPOS", em5Var);
                }
                if (k == 1953655662) {
                    return e(k, "TRCK", em5Var);
                }
                if (k == 1953329263) {
                    return j(k, "TBPM", em5Var, true, false);
                }
                if (k == 1668311404) {
                    return j(k, "TCMP", em5Var, true, true);
                }
                if (k == 1668249202) {
                    return c(em5Var);
                }
                if (k == 1631670868) {
                    return i(k, "TPE2", em5Var);
                }
                if (k == 1936682605) {
                    return i(k, "TSOT", em5Var);
                }
                if (k == 1936679276) {
                    return i(k, "TSO2", em5Var);
                }
                if (k == 1936679282) {
                    return i(k, "TSOA", em5Var);
                }
                if (k == 1936679265) {
                    return i(k, "TSOP", em5Var);
                }
                if (k == 1936679791) {
                    return i(k, "TSOC", em5Var);
                }
                if (k == 1920233063) {
                    return j(k, "ITUNESADVISORY", em5Var, false, false);
                }
                if (k == 1885823344) {
                    return j(k, "ITUNESGAPLESS", em5Var, false, true);
                }
                if (k == 1936683886) {
                    return i(k, "TVSHOWSORT", em5Var);
                }
                if (k == 1953919848) {
                    return i(k, "TVSHOW", em5Var);
                }
                if (k == 757935405) {
                    return f(em5Var, c);
                }
            } else {
                int i2 = 16777215 & k;
                if (i2 == 6516084) {
                    return b(k, em5Var);
                }
                if (i2 != 7233901 && i2 != 7631467) {
                    if (i2 != 6516589 && i2 != 7828084) {
                        if (i2 == 6578553) {
                            return i(k, "TDRC", em5Var);
                        }
                        if (i2 == 4280916) {
                            return i(k, "TPE1", em5Var);
                        }
                        if (i2 == 7630703) {
                            return i(k, "TSSE", em5Var);
                        }
                        if (i2 == 6384738) {
                            return i(k, "TALB", em5Var);
                        }
                        if (i2 == 7108978) {
                            return i(k, "USLT", em5Var);
                        }
                        if (i2 == 6776174) {
                            return i(k, "TCON", em5Var);
                        }
                        if (i2 == 6779504) {
                            return i(k, "TIT1", em5Var);
                        }
                    } else {
                        return i(k, "TCOM", em5Var);
                    }
                } else {
                    return i(k, "TIT2", em5Var);
                }
            }
            ga4.b("MetadataUtil", "Skipped unknown metadata entry: " + com.google.android.exoplayer2.extractor.mp4.a.a(k));
            em5Var.M(c);
            return null;
        } finally {
            em5Var.M(c);
        }
    }

    public static TextInformationFrame e(int i, String str, em5 em5Var) {
        int k = em5Var.k();
        if (em5Var.k() == 1684108385 && k >= 22) {
            em5Var.N(10);
            int F = em5Var.F();
            if (F > 0) {
                String str2 = "" + F;
                int F2 = em5Var.F();
                if (F2 > 0) {
                    str2 = str2 + "/" + F2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        ga4.i("MetadataUtil", "Failed to parse index/count attribute: " + com.google.android.exoplayer2.extractor.mp4.a.a(i));
        return null;
    }

    public static Id3Frame f(em5 em5Var, int i) {
        String str = null;
        String str2 = null;
        int i2 = -1;
        int i3 = -1;
        while (em5Var.c() < i) {
            int c = em5Var.c();
            int k = em5Var.k();
            int k2 = em5Var.k();
            em5Var.N(4);
            if (k2 == 1835360622) {
                str = em5Var.u(k - 12);
            } else if (k2 == 1851878757) {
                str2 = em5Var.u(k - 12);
            } else {
                if (k2 == 1684108385) {
                    i2 = c;
                    i3 = k;
                }
                em5Var.N(k - 12);
            }
        }
        if (str == null || str2 == null || i2 == -1) {
            return null;
        }
        em5Var.M(i2);
        em5Var.N(16);
        return new InternalFrame(str, str2, em5Var.u(i3 - 16));
    }

    public static MdtaMetadataEntry g(em5 em5Var, int i, String str) {
        while (true) {
            int c = em5Var.c();
            if (c < i) {
                int k = em5Var.k();
                if (em5Var.k() == 1684108385) {
                    int k2 = em5Var.k();
                    int k3 = em5Var.k();
                    int i2 = k - 16;
                    byte[] bArr = new byte[i2];
                    em5Var.h(bArr, 0, i2);
                    return new MdtaMetadataEntry(str, bArr, k3, k2);
                }
                em5Var.M(c + k);
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame h(o.em5 r3) {
        /*
            int r3 = k(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = o.ns4.a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            o.ga4.i(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ns4.h(o.em5):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    public static TextInformationFrame i(int i, String str, em5 em5Var) {
        int k = em5Var.k();
        if (em5Var.k() == 1684108385) {
            em5Var.N(8);
            return new TextInformationFrame(str, null, em5Var.u(k - 16));
        }
        ga4.i("MetadataUtil", "Failed to parse text attribute: " + com.google.android.exoplayer2.extractor.mp4.a.a(i));
        return null;
    }

    public static Id3Frame j(int i, String str, em5 em5Var, boolean z, boolean z2) {
        int k = k(em5Var);
        if (z2) {
            k = Math.min(1, k);
        }
        if (k >= 0) {
            if (z) {
                return new TextInformationFrame(str, null, Integer.toString(k));
            }
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(k));
        }
        ga4.i("MetadataUtil", "Failed to parse uint8 attribute: " + com.google.android.exoplayer2.extractor.mp4.a.a(i));
        return null;
    }

    public static int k(em5 em5Var) {
        em5Var.N(4);
        if (em5Var.k() == 1684108385) {
            em5Var.N(8);
            return em5Var.z();
        }
        ga4.i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
