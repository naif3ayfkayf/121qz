/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.Inflater;
import manthe.Class1222;
import manthe.Class265;

public class Class849 {
    private final byte[] field_0 = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private final int field_1 = 1229472850;
    private final int field_2 = 1347179589;
    private final int field_3 = 1951551059;
    private final int field_4 = 1229209940;
    private final int field_5 = 1229278788;
    private final byte field_6 = 0;
    private final byte field_7 = 2;
    private final byte field_8 = 3;
    private final byte field_9 = 4;
    private final byte field_10 = 6;
    private final InputStream field_11;
    private final byte[] field_12;
    private int field_13;
    private int field_14;
    private int field_15;
    private int field_16;
    private int field_17;
    private int field_18;
    private int field_19;
    private int field_20;
    private byte[] field_21;
    private byte[] field_22;
    private byte[] field_23;

    public Class849(InputStream inputStream) throws IOException {
        this.field_11 = inputStream;
        this.field_12 = new byte[4096];
        this.method_28(this.field_12, 0, this.field_0.length);
        if (!this.method_31(this.field_12)) {
            throw new IOException("Not a valid PNG file");
        }
        this.method_23(1229472850);
        this.method_18();
        this.method_21();
        block5: while (true) {
            this.method_22();
            switch (this.field_14) {
                case 1229209940: {
                    break block5;
                }
                case 1347179589: {
                    this.method_19();
                    break;
                }
                case 1951551059: {
                    this.method_20();
                }
            }
            this.method_21();
        }
        if (this.field_19 == 3 && this.field_21 == null) {
            throw new IOException("Missing PLTE chunk");
        }
    }

    public int h() {
        return this.field_17;
    }

    public int d() {
        return this.field_16;
    }

    public boolean i() {
        return this.field_19 == 6 || this.field_19 == 4;
    }

    public boolean g() {
        return this.i() || this.field_22 != null || this.field_23 != null;
    }

    public boolean e() {
        return this.field_19 == 6 || this.field_19 == 2 || this.field_19 == 3;
    }

    public void a(byte by, byte by2, byte by3) {
        if (this.i()) {
            throw new UnsupportedOperationException("image has an alpha channel");
        }
        byte[] byArray = this.field_21;
        if (byArray == null) {
            this.field_23 = new byte[]{0, by, 0, by2, 0, by3};
        } else {
            this.field_22 = new byte[byArray.length / 3];
            int n = 0;
            int n6 = 0;
            while (n < byArray.length) {
                if (byArray[n] != by || byArray[n + 1] != by2 || byArray[n + 2] != by3) {
                    this.field_22[n6] = -1;
                }
                n += 3;
                ++n6;
            }
        }
    }

    public Class265 a(Class265 class265) {
        switch (this.field_19) {
            case 2: {
                switch (Class1222.field_0[class265.ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: {
                        return class265;
                    }
                }
                return Class265.RGB;
            }
            case 6: {
                switch (Class1222.field_0[class265.ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: {
                        return class265;
                    }
                }
                return Class265.RGBA;
            }
            case 0: {
                switch (Class1222.field_0[class265.ordinal()]) {
                    case 5: 
                    case 6: {
                        return class265;
                    }
                }
                return Class265.LUMINANCE;
            }
            case 4: {
                return Class265.LUMINANCE_ALPHA;
            }
            case 3: {
                switch (Class1222.field_0[class265.ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return class265;
                    }
                }
                return Class265.RGBA;
            }
        }
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(ByteBuffer byteBuffer, int n, Class265 class265) throws IOException {
        int n6 = byteBuffer.position();
        int n10 = (this.field_16 * this.field_18 + 7) / 8 * this.field_20;
        byte[] byArray = new byte[n10 + 1];
        byte[] byArray2 = new byte[n10 + 1];
        byte[] byArray3 = this.field_18 < 8 ? new byte[this.field_16 + 1] : null;
        Inflater inflater = new Inflater();
        try {
            for (int i = 0; i < this.field_17; ++i) {
                this.method_27(inflater, byArray, 0, byArray.length);
                this.method_13(byArray, byArray2);
                byteBuffer.position(n6 + i * n);
                block1 : switch (this.field_19) {
                    case 2: {
                        switch (Class1222.field_0[class265.ordinal()]) {
                            case 1: {
                                this.method_1(byteBuffer, byArray);
                                break block1;
                            }
                            case 2: {
                                this.method_2(byteBuffer, byArray);
                                break block1;
                            }
                            case 3: {
                                this.method_3(byteBuffer, byArray);
                                break block1;
                            }
                            case 4: {
                                this.method_0(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 6: {
                        switch (Class1222.field_0[class265.ordinal()]) {
                            case 1: {
                                this.method_4(byteBuffer, byArray);
                                break block1;
                            }
                            case 2: {
                                this.method_0(byteBuffer, byArray);
                                break block1;
                            }
                            case 3: {
                                this.method_5(byteBuffer, byArray);
                                break block1;
                            }
                            case 4: {
                                this.method_6(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 0: {
                        switch (Class1222.field_0[class265.ordinal()]) {
                            case 5: 
                            case 6: {
                                this.method_0(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 4: {
                        switch (Class1222.field_0[class265.ordinal()]) {
                            case 7: {
                                this.method_0(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 3: {
                        switch (this.field_18) {
                            case 8: {
                                byArray3 = byArray;
                                break;
                            }
                            case 4: {
                                this.method_10(byArray, byArray3);
                                break;
                            }
                            case 2: {
                                this.method_11(byArray, byArray3);
                                break;
                            }
                            case 1: {
                                this.method_12(byArray, byArray3);
                                break;
                            }
                            default: {
                                throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                            }
                        }
                        switch (Class1222.field_0[class265.ordinal()]) {
                            case 1: {
                                this.method_7(byteBuffer, byArray3);
                                break block1;
                            }
                            case 2: {
                                this.method_8(byteBuffer, byArray3);
                                break block1;
                            }
                            case 3: {
                                this.method_9(byteBuffer, byArray3);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    default: {
                        throw new UnsupportedOperationException("Not yet implemented");
                    }
                }
                byte[] byArray4 = byArray;
                byArray = byArray2;
                byArray2 = byArray4;
            }
        }
        finally {
            inflater.end();
        }
    }

    public void b(ByteBuffer byteBuffer, int n, Class265 class265) throws IOException {
        if (n <= 0) {
            throw new IllegalArgumentException("stride");
        }
        int n6 = byteBuffer.position();
        int n10 = (this.field_17 - 1) * n;
        byteBuffer.position(n6 + n10);
        this.a(byteBuffer, -n, class265);
        byteBuffer.position(byteBuffer.position() + n10);
    }

    private void method_0(ByteBuffer byteBuffer, byte[] byArray) {
        byteBuffer.put(byArray, 1, byArray.length - 1);
    }

    private void method_1(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_23 != null) {
            byte by = this.field_23[1];
            byte by2 = this.field_23[3];
            byte by3 = this.field_23[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by7).put(by6).put(by5).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put(-1).put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i]);
            }
        }
    }

    private void method_2(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_23 != null) {
            byte by = this.field_23[1];
            byte by2 = this.field_23[3];
            byte by3 = this.field_23[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by4).put(by5).put(by6).put(by7);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put(byArray[i]).put(byArray[i + 1]).put(byArray[i + 2]).put(-1);
            }
        }
    }

    private void method_3(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_23 != null) {
            byte by = this.field_23[1];
            byte by2 = this.field_23[3];
            byte by3 = this.field_23[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by6).put(by5).put(by4).put(by7);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i]).put(-1);
            }
        }
    }

    private void method_4(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n + 3]).put(byArray[n + 2]).put(byArray[n + 1]).put(byArray[n]);
            n += 4;
        }
        return;
    }

    private void method_5(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n + 2]).put(byArray[n + 1]).put(byArray[n]).put(byArray[n + 3]);
            n += 4;
        }
        return;
    }

    private void method_6(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n]).put(byArray[n + 1]).put(byArray[n + 2]);
            n += 4;
        }
        return;
    }

    private void method_7(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_22 != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.field_21[n6 * 3 + 0];
                byte by2 = this.field_21[n6 * 3 + 1];
                byte by3 = this.field_21[n6 * 3 + 2];
                byte by4 = this.field_22[n6];
                byteBuffer.put(by4).put(by3).put(by2).put(by);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.field_21[n10 * 3 + 0];
                byte by5 = this.field_21[n10 * 3 + 1];
                byte by6 = this.field_21[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by7).put(by6).put(by5).put(by);
            }
        }
    }

    private void method_8(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_22 != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.field_21[n6 * 3 + 0];
                byte by2 = this.field_21[n6 * 3 + 1];
                byte by3 = this.field_21[n6 * 3 + 2];
                byte by4 = this.field_22[n6];
                byteBuffer.put(by).put(by2).put(by3).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.field_21[n10 * 3 + 0];
                byte by5 = this.field_21[n10 * 3 + 1];
                byte by6 = this.field_21[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by).put(by5).put(by6).put(by7);
            }
        }
    }

    private void method_9(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.field_22 != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.field_21[n6 * 3 + 0];
                byte by2 = this.field_21[n6 * 3 + 1];
                byte by3 = this.field_21[n6 * 3 + 2];
                byte by4 = this.field_22[n6];
                byteBuffer.put(by3).put(by2).put(by).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.field_21[n10 * 3 + 0];
                byte by5 = this.field_21[n10 * 3 + 1];
                byte by6 = this.field_21[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by6).put(by5).put(by).put(by7);
            }
        }
    }

    private void method_10(byte[] byArray, byte[] byArray2) {
        int n = 1;
        int n6 = byArray2.length;
        while (n < n6) {
            int n10 = byArray[1 + (n >> 1)] & 0xFF;
            switch (n6 - n) {
                default: {
                    byArray2[n + 1] = (byte)(n10 & 0xF);
                    break;
                }
                case 1: 
            }
            byArray2[n] = (byte)(n10 >> 4);
            n += 2;
        }
        return;
    }

    private void method_11(byte[] byArray, byte[] byArray2) {
        int n = 1;
        int n6 = byArray2.length;
        while (n < n6) {
            int n10 = byArray[1 + (n >> 2)] & 0xFF;
            switch (n6 - n) {
                default: {
                    byArray2[n + 3] = (byte)(n10 & 3);
                }
                case 3: {
                    byArray2[n + 2] = (byte)(n10 >> 2 & 3);
                }
                case 2: {
                    byArray2[n + 1] = (byte)(n10 >> 4 & 3);
                    break;
                }
                case 1: 
            }
            byArray2[n] = (byte)(n10 >> 6);
            n += 4;
        }
        return;
    }

    private void method_12(byte[] byArray, byte[] byArray2) {
        int n = 1;
        int n6 = byArray2.length;
        while (n < n6) {
            int n10 = byArray[1 + (n >> 3)] & 0xFF;
            switch (n6 - n) {
                default: {
                    byArray2[n + 7] = (byte)(n10 & 1);
                }
                case 7: {
                    byArray2[n + 6] = (byte)(n10 >> 1 & 1);
                }
                case 6: {
                    byArray2[n + 5] = (byte)(n10 >> 2 & 1);
                }
                case 5: {
                    byArray2[n + 4] = (byte)(n10 >> 3 & 1);
                }
                case 4: {
                    byArray2[n + 3] = (byte)(n10 >> 4 & 1);
                }
                case 3: {
                    byArray2[n + 2] = (byte)(n10 >> 5 & 1);
                }
                case 2: {
                    byArray2[n + 1] = (byte)(n10 >> 6 & 1);
                    break;
                }
                case 1: 
            }
            byArray2[n] = (byte)(n10 >> 7);
            n += 8;
        }
        return;
    }

    private void method_13(byte[] byArray, byte[] byArray2) throws IOException {
        switch (byArray[0]) {
            case 0: {
                break;
            }
            case 1: {
                this.method_14(byArray);
                break;
            }
            case 2: {
                this.method_15(byArray, byArray2);
                break;
            }
            case 3: {
                this.method_16(byArray, byArray2);
                break;
            }
            case 4: {
                this.method_17(byArray, byArray2);
                break;
            }
            default: {
                throw new IOException("invalide filter type in scanline: " + byArray[0]);
            }
        }
    }

    private void method_14(byte[] byArray) {
        int n = this.field_20;
        int n6 = n + 1;
        int n10 = byArray.length;
        while (n6 < n10) {
            int n11 = n6;
            byArray[n11] = (byte)(byArray[n11] + byArray[n6 - n]);
            ++n6;
        }
        return;
    }

    private void method_15(byte[] byArray, byte[] byArray2) {
        int n = this.field_20;
        int n6 = 1;
        int n10 = byArray.length;
        while (n6 < n10) {
            int n11 = n6;
            byArray[n11] = (byte)(byArray[n11] + byArray2[n6]);
            ++n6;
        }
        return;
    }

    private void method_16(byte[] byArray, byte[] byArray2) {
        int n;
        int n6 = this.field_20;
        for (n = 1; n <= n6; ++n) {
            int n10 = n;
            byArray[n10] = (byte)(byArray[n10] + (byte)((byArray2[n] & 0xFF) >>> 1));
        }
        int n11 = byArray.length;
        while (n < n11) {
            int n12 = n;
            byArray[n12] = (byte)(byArray[n12] + (byte)((byArray2[n] & 0xFF) + (byArray[n - n6] & 0xFF) >>> 1));
            ++n;
        }
        return;
    }

    private void method_17(byte[] byArray, byte[] byArray2) {
        int n;
        int n6 = this.field_20;
        for (n = 1; n <= n6; ++n) {
            int n10 = n;
            byArray[n10] = (byte)(byArray[n10] + byArray2[n]);
        }
        int n11 = byArray.length;
        while (n < n11) {
            int n12;
            int n13;
            int n14 = byArray[n - n6] & 0xFF;
            int n15 = byArray2[n] & 0xFF;
            int n16 = byArray2[n - n6] & 0xFF;
            int n17 = n14 + n15 - n16;
            int n18 = n17 - n14;
            if (n18 < 0) {
                n18 = -n18;
            }
            if ((n13 = n17 - n15) < 0) {
                n13 = -n13;
            }
            if ((n12 = n17 - n16) < 0) {
                n12 = -n12;
            }
            if (n18 <= n13 && n18 <= n12) {
                n16 = n14;
            } else if (n13 <= n12) {
                n16 = n15;
            }
            int n19 = n++;
            byArray[n19] = (byte)(byArray[n19] + (byte)n16);
        }
        return;
    }

    private void method_18() throws IOException {
        this.method_24(13);
        this.method_25(this.field_12, 0, 13);
        this.field_16 = this.method_29(this.field_12, 0);
        this.field_17 = this.method_29(this.field_12, 4);
        this.field_18 = this.field_12[8] & 0xFF;
        this.field_19 = this.field_12[9] & 0xFF;
        block0 : switch (this.field_19) {
            case 0: {
                if (this.field_18 != 8) {
                    throw new IOException("Unsupported bit depth: " + this.field_18);
                }
                this.field_20 = 1;
                break;
            }
            case 4: {
                if (this.field_18 != 8) {
                    throw new IOException("Unsupported bit depth: " + this.field_18);
                }
                this.field_20 = 2;
                break;
            }
            case 2: {
                if (this.field_18 != 8) {
                    throw new IOException("Unsupported bit depth: " + this.field_18);
                }
                this.field_20 = 3;
                break;
            }
            case 6: {
                if (this.field_18 != 8) {
                    throw new IOException("Unsupported bit depth: " + this.field_18);
                }
                this.field_20 = 4;
                break;
            }
            case 3: {
                switch (this.field_18) {
                    case 1: 
                    case 2: 
                    case 4: 
                    case 8: {
                        this.field_20 = 1;
                        break block0;
                    }
                }
                throw new IOException("Unsupported bit depth: " + this.field_18);
            }
            default: {
                throw new IOException("unsupported color format: " + this.field_19);
            }
        }
        if (this.field_12[10] != 0) {
            throw new IOException("unsupported compression method");
        }
        if (this.field_12[11] != 0) {
            throw new IOException("unsupported filtering method");
        }
        if (this.field_12[12] != 0) {
            throw new IOException("unsupported interlace method");
        }
    }

    private void method_19() throws IOException {
        int n = this.field_13 / 3;
        if (n >= 1 && n <= 256 && this.field_13 % 3 == 0) {
            this.field_21 = new byte[n * 3];
            this.method_25(this.field_21, 0, this.field_21.length);
            return;
        }
        throw new IOException("PLTE chunk has wrong length");
    }

    private void method_20() throws IOException {
        switch (this.field_19) {
            case 0: {
                this.method_24(2);
                this.field_23 = new byte[2];
                this.method_25(this.field_23, 0, 2);
                break;
            }
            case 2: {
                this.method_24(6);
                this.field_23 = new byte[6];
                this.method_25(this.field_23, 0, 6);
                break;
            }
            case 3: {
                if (this.field_21 == null) {
                    throw new IOException("tRNS chunk without PLTE chunk");
                }
                this.field_22 = new byte[this.field_21.length / 3];
                Arrays.fill(this.field_22, -1);
                this.method_25(this.field_22, 0, this.field_22.length);
                break;
            }
        }
    }

    private void method_21() throws IOException {
        if (this.field_15 > 0) {
            this.method_30(this.field_15 + 4);
        } else {
            this.method_28(this.field_12, 0, 4);
        }
        this.field_15 = 0;
        this.field_13 = 0;
        this.field_14 = 0;
    }

    private void method_22() throws IOException {
        this.method_28(this.field_12, 0, 8);
        this.field_13 = this.method_29(this.field_12, 0);
        this.field_14 = this.method_29(this.field_12, 4);
        this.field_15 = this.field_13;
    }

    private void method_23(int n) throws IOException {
        this.method_22();
        if (this.field_14 != n) {
            throw new IOException("Expected chunk: " + Integer.toHexString(n));
        }
    }

    private void method_24(int n) throws IOException {
        if (this.field_13 != n) {
            throw new IOException("Chunk has wrong size");
        }
    }

    private int method_25(byte[] byArray, int n, int n6) throws IOException {
        if (n6 > this.field_15) {
            n6 = this.field_15;
        }
        this.method_28(byArray, n, n6);
        this.field_15 -= n6;
        return n6;
    }

    private void method_26(Inflater inflater) throws IOException {
        while (true) {
            if (this.field_15 != 0) {
                int n = this.method_25(this.field_12, 0, this.field_12.length);
                inflater.setInput(this.field_12, 0, n);
                return;
            }
            this.method_21();
            this.method_23(1229209940);
        }
    }

    private void method_27(Inflater inflater, byte[] byArray, int n, int n6) throws IOException {
        try {
            do {
                int n10;
                if ((n10 = inflater.inflate(byArray, n, n6)) <= 0) {
                    if (inflater.finished()) {
                        throw new EOFException();
                    }
                    if (!inflater.needsInput()) {
                        throw new IOException("Can't inflate " + n6 + " bytes");
                    }
                    this.method_26(inflater);
                    continue;
                }
                n += n10;
                n6 -= n10;
            } while (n6 > 0);
        }
        catch (Exception exception) {
            throw new IOException("inflate error", exception);
        }
    }

    private void method_28(byte[] byArray, int n, int n6) throws IOException {
        int n10;
        do {
            if ((n10 = this.field_11.read(byArray, n, n6)) < 0) {
                throw new EOFException();
            }
            n += n10;
        } while ((n6 -= n10) > 0);
    }

    private int method_29(byte[] byArray, int n) {
        return byArray[n] << 24 | (byArray[n + 1] & 0xFF) << 16 | (byArray[n + 2] & 0xFF) << 8 | byArray[n + 3] & 0xFF;
    }

    private void method_30(long l) throws IOException {
        while (l > 0L) {
            long l6 = this.field_11.skip(l);
            if (l6 < 0L) {
                throw new EOFException();
            }
            l -= l6;
        }
        return;
    }

    private boolean method_31(byte[] byArray) {
        int n = 0;
        while (n < this.field_0.length) {
            if (byArray[n] != this.field_0[n]) {
                return false;
            }
            ++n;
        }
        return true;
    }
}

