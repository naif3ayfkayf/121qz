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
import manthe.cx_0;

public class mP {
    private final byte[] i = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private final int p = 1229472850;
    private final int o = 1347179589;
    private final int e = 1951551059;
    private final int q = 1229209940;
    private final int l = 1229278788;
    private final byte t = 0;
    private final byte v = 2;
    private final byte h = 3;
    private final byte j = 4;
    private final byte f = 6;
    private final InputStream m;
    private final byte[] b;
    private int g;
    private int w;
    private int r;
    private int c;
    private int s;
    private int k;
    private int n;
    private int d;
    private byte[] u;
    private byte[] x;
    private byte[] a;

    public mP(InputStream inputStream) throws IOException {
        this.m = inputStream;
        this.b = new byte[4096];
        this.a(this.b, 0, this.i.length);
        if (!this.b(this.b)) {
            throw new IOException("Not a valid PNG file");
        }
        this.b(1229472850);
        this.c();
        this.b();
        block5: while (true) {
            this.j();
            switch (this.w) {
                case 1229209940: {
                    break block5;
                }
                case 1347179589: {
                    this.a();
                    break;
                }
                case 1951551059: {
                    this.f();
                }
            }
            this.b();
        }
        if (this.n == 3 && this.u == null) {
            throw new IOException("Missing PLTE chunk");
        }
    }

    public int h() {
        return this.s;
    }

    public int d() {
        return this.c;
    }

    public boolean i() {
        return this.n == 6 || this.n == 4;
    }

    public boolean g() {
        return this.i() || this.x != null || this.a != null;
    }

    public boolean e() {
        return this.n == 6 || this.n == 2 || this.n == 3;
    }

    public void a(byte by, byte by2, byte by3) {
        if (this.i()) {
            throw new UnsupportedOperationException("image has an alpha channel");
        }
        byte[] byArray = this.u;
        if (byArray == null) {
            this.a = new byte[]{0, by, 0, by2, 0, by3};
        } else {
            this.x = new byte[byArray.length / 3];
            int n = 0;
            int n6 = 0;
            while (n < byArray.length) {
                if (byArray[n] != by || byArray[n + 1] != by2 || byArray[n + 2] != by3) {
                    this.x[n6] = -1;
                }
                n += 3;
                ++n6;
            }
        }
    }

    public cx_0 a(cx_0 cx_02) {
        switch (this.n) {
            case 2: {
                switch (cx_02) {
                    case ABGR: 
                    case RGBA: 
                    case BGRA: 
                    case RGB: {
                        return cx_02;
                    }
                }
                return cx_0.RGB;
            }
            case 6: {
                switch (cx_02) {
                    case ABGR: 
                    case RGBA: 
                    case BGRA: 
                    case RGB: {
                        return cx_02;
                    }
                }
                return cx_0.RGBA;
            }
            case 0: {
                switch (cx_02) {
                    case LUMINANCE: 
                    case ALPHA: {
                        return cx_02;
                    }
                }
                return cx_0.LUMINANCE;
            }
            case 4: {
                return cx_0.LUMINANCE_ALPHA;
            }
            case 3: {
                switch (cx_02) {
                    case ABGR: 
                    case RGBA: 
                    case BGRA: {
                        return cx_02;
                    }
                }
                return cx_0.RGBA;
            }
        }
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(ByteBuffer byteBuffer, int n, cx_0 cx_02) throws IOException {
        int n6 = byteBuffer.position();
        int n10 = (this.c * this.k + 7) / 8 * this.d;
        byte[] byArray = new byte[n10 + 1];
        byte[] byArray2 = new byte[n10 + 1];
        byte[] byArray3 = this.k < 8 ? new byte[this.c + 1] : null;
        Inflater inflater = new Inflater();
        try {
            for (int i = 0; i < this.s; ++i) {
                this.a(inflater, byArray, 0, byArray.length);
                this.g(byArray, byArray2);
                byteBuffer.position(n6 + i * n);
                block1 : switch (this.n) {
                    case 2: {
                        switch (cx_02) {
                            case ABGR: {
                                this.j(byteBuffer, byArray);
                                break block1;
                            }
                            case RGBA: {
                                this.d(byteBuffer, byArray);
                                break block1;
                            }
                            case BGRA: {
                                this.g(byteBuffer, byArray);
                                break block1;
                            }
                            case RGB: {
                                this.b(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 6: {
                        switch (cx_02) {
                            case ABGR: {
                                this.e(byteBuffer, byArray);
                                break block1;
                            }
                            case RGBA: {
                                this.b(byteBuffer, byArray);
                                break block1;
                            }
                            case BGRA: {
                                this.i(byteBuffer, byArray);
                                break block1;
                            }
                            case RGB: {
                                this.f(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 0: {
                        switch (cx_02) {
                            case LUMINANCE: 
                            case ALPHA: {
                                this.b(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 4: {
                        switch (cx_02) {
                            case LUMINANCE_ALPHA: {
                                this.b(byteBuffer, byArray);
                                break block1;
                            }
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 3: {
                        switch (this.k) {
                            case 8: {
                                byArray3 = byArray;
                                break;
                            }
                            case 4: {
                                this.f(byArray, byArray3);
                                break;
                            }
                            case 2: {
                                this.a(byArray, byArray3);
                                break;
                            }
                            case 1: {
                                this.b(byArray, byArray3);
                                break;
                            }
                            default: {
                                throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                            }
                        }
                        switch (cx_02) {
                            case ABGR: {
                                this.a(byteBuffer, byArray3);
                                break block1;
                            }
                            case RGBA: {
                                this.h(byteBuffer, byArray3);
                                break block1;
                            }
                            case BGRA: {
                                this.c(byteBuffer, byArray3);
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

    public void b(ByteBuffer byteBuffer, int n, cx_0 cx_02) throws IOException {
        if (n <= 0) {
            throw new IllegalArgumentException("stride");
        }
        int n6 = byteBuffer.position();
        int n10 = (this.s - 1) * n;
        byteBuffer.position(n6 + n10);
        this.a(byteBuffer, -n, cx_02);
        byteBuffer.position(byteBuffer.position() + n10);
    }

    private void b(ByteBuffer byteBuffer, byte[] byArray) {
        byteBuffer.put(byArray, 1, byArray.length - 1);
    }

    private void j(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.a != null) {
            byte by = this.a[1];
            byte by2 = this.a[3];
            byte by3 = this.a[5];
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

    private void d(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.a != null) {
            byte by = this.a[1];
            byte by2 = this.a[3];
            byte by3 = this.a[5];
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

    private void g(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.a != null) {
            byte by = this.a[1];
            byte by2 = this.a[3];
            byte by3 = this.a[5];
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

    private void e(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n + 3]).put(byArray[n + 2]).put(byArray[n + 1]).put(byArray[n]);
            n += 4;
        }
        return;
    }

    private void i(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n + 2]).put(byArray[n + 1]).put(byArray[n]).put(byArray[n + 3]);
            n += 4;
        }
        return;
    }

    private void f(ByteBuffer byteBuffer, byte[] byArray) {
        int n = 1;
        int n6 = byArray.length;
        while (n < n6) {
            byteBuffer.put(byArray[n]).put(byArray[n + 1]).put(byArray[n + 2]);
            n += 4;
        }
        return;
    }

    private void a(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.x != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.u[n6 * 3 + 0];
                byte by2 = this.u[n6 * 3 + 1];
                byte by3 = this.u[n6 * 3 + 2];
                byte by4 = this.x[n6];
                byteBuffer.put(by4).put(by3).put(by2).put(by);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.u[n10 * 3 + 0];
                byte by5 = this.u[n10 * 3 + 1];
                byte by6 = this.u[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by7).put(by6).put(by5).put(by);
            }
        }
    }

    private void h(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.x != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.u[n6 * 3 + 0];
                byte by2 = this.u[n6 * 3 + 1];
                byte by3 = this.u[n6 * 3 + 2];
                byte by4 = this.x[n6];
                byteBuffer.put(by).put(by2).put(by3).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.u[n10 * 3 + 0];
                byte by5 = this.u[n10 * 3 + 1];
                byte by6 = this.u[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by).put(by5).put(by6).put(by7);
            }
        }
    }

    private void c(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.x != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n6 = byArray[i] & 0xFF;
                byte by = this.u[n6 * 3 + 0];
                byte by2 = this.u[n6 * 3 + 1];
                byte by3 = this.u[n6 * 3 + 2];
                byte by4 = this.x[n6];
                byteBuffer.put(by3).put(by2).put(by).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n10 = byArray[i] & 0xFF;
                byte by = this.u[n10 * 3 + 0];
                byte by5 = this.u[n10 * 3 + 1];
                byte by6 = this.u[n10 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by6).put(by5).put(by).put(by7);
            }
        }
    }

    private void f(byte[] byArray, byte[] byArray2) {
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

    private void a(byte[] byArray, byte[] byArray2) {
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

    private void b(byte[] byArray, byte[] byArray2) {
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

    private void g(byte[] byArray, byte[] byArray2) throws IOException {
        switch (byArray[0]) {
            case 0: {
                break;
            }
            case 1: {
                this.a(byArray);
                break;
            }
            case 2: {
                this.d(byArray, byArray2);
                break;
            }
            case 3: {
                this.e(byArray, byArray2);
                break;
            }
            case 4: {
                this.c(byArray, byArray2);
                break;
            }
            default: {
                throw new IOException("invalide filter type in scanline: " + byArray[0]);
            }
        }
    }

    private void a(byte[] byArray) {
        int n = this.d;
        int n6 = n + 1;
        int n10 = byArray.length;
        while (n6 < n10) {
            int n11 = n6;
            byArray[n11] = (byte)(byArray[n11] + byArray[n6 - n]);
            ++n6;
        }
        return;
    }

    private void d(byte[] byArray, byte[] byArray2) {
        int n = this.d;
        int n6 = 1;
        int n10 = byArray.length;
        while (n6 < n10) {
            int n11 = n6;
            byArray[n11] = (byte)(byArray[n11] + byArray2[n6]);
            ++n6;
        }
        return;
    }

    private void e(byte[] byArray, byte[] byArray2) {
        int n;
        int n6 = this.d;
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

    private void c(byte[] byArray, byte[] byArray2) {
        int n;
        int n6 = this.d;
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

    private void c() throws IOException {
        this.a(13);
        this.b(this.b, 0, 13);
        this.c = this.a(this.b, 0);
        this.s = this.a(this.b, 4);
        this.k = this.b[8] & 0xFF;
        this.n = this.b[9] & 0xFF;
        block0 : switch (this.n) {
            case 0: {
                if (this.k != 8) {
                    throw new IOException("Unsupported bit depth: " + this.k);
                }
                this.d = 1;
                break;
            }
            case 4: {
                if (this.k != 8) {
                    throw new IOException("Unsupported bit depth: " + this.k);
                }
                this.d = 2;
                break;
            }
            case 2: {
                if (this.k != 8) {
                    throw new IOException("Unsupported bit depth: " + this.k);
                }
                this.d = 3;
                break;
            }
            case 6: {
                if (this.k != 8) {
                    throw new IOException("Unsupported bit depth: " + this.k);
                }
                this.d = 4;
                break;
            }
            case 3: {
                switch (this.k) {
                    case 1: 
                    case 2: 
                    case 4: 
                    case 8: {
                        this.d = 1;
                        break block0;
                    }
                }
                throw new IOException("Unsupported bit depth: " + this.k);
            }
            default: {
                throw new IOException("unsupported color format: " + this.n);
            }
        }
        if (this.b[10] != 0) {
            throw new IOException("unsupported compression method");
        }
        if (this.b[11] != 0) {
            throw new IOException("unsupported filtering method");
        }
        if (this.b[12] != 0) {
            throw new IOException("unsupported interlace method");
        }
    }

    private void a() throws IOException {
        int n = this.g / 3;
        if (n >= 1 && n <= 256 && this.g % 3 == 0) {
            this.u = new byte[n * 3];
            this.b(this.u, 0, this.u.length);
            return;
        }
        throw new IOException("PLTE chunk has wrong length");
    }

    private void f() throws IOException {
        switch (this.n) {
            case 0: {
                this.a(2);
                this.a = new byte[2];
                this.b(this.a, 0, 2);
                break;
            }
            case 2: {
                this.a(6);
                this.a = new byte[6];
                this.b(this.a, 0, 6);
                break;
            }
            case 3: {
                if (this.u == null) {
                    throw new IOException("tRNS chunk without PLTE chunk");
                }
                this.x = new byte[this.u.length / 3];
                Arrays.fill(this.x, -1);
                this.b(this.x, 0, this.x.length);
                break;
            }
        }
    }

    private void b() throws IOException {
        if (this.r > 0) {
            this.a((long)(this.r + 4));
        } else {
            this.a(this.b, 0, 4);
        }
        this.r = 0;
        this.g = 0;
        this.w = 0;
    }

    private void j() throws IOException {
        this.a(this.b, 0, 8);
        this.g = this.a(this.b, 0);
        this.w = this.a(this.b, 4);
        this.r = this.g;
    }

    private void b(int n) throws IOException {
        this.j();
        if (this.w != n) {
            throw new IOException("Expected chunk: " + Integer.toHexString(n));
        }
    }

    private void a(int n) throws IOException {
        if (this.g != n) {
            throw new IOException("Chunk has wrong size");
        }
    }

    private int b(byte[] byArray, int n, int n6) throws IOException {
        if (n6 > this.r) {
            n6 = this.r;
        }
        this.a(byArray, n, n6);
        this.r -= n6;
        return n6;
    }

    private void a(Inflater inflater) throws IOException {
        while (true) {
            if (this.r != 0) {
                int n = this.b(this.b, 0, this.b.length);
                inflater.setInput(this.b, 0, n);
                return;
            }
            this.b();
            this.b(1229209940);
        }
    }

    private void a(Inflater inflater, byte[] byArray, int n, int n6) throws IOException {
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
                    this.a(inflater);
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

    private void a(byte[] byArray, int n, int n6) throws IOException {
        int n10;
        do {
            if ((n10 = this.m.read(byArray, n, n6)) < 0) {
                throw new EOFException();
            }
            n += n10;
        } while ((n6 -= n10) > 0);
    }

    private int a(byte[] byArray, int n) {
        return byArray[n] << 24 | (byArray[n + 1] & 0xFF) << 16 | (byArray[n + 2] & 0xFF) << 8 | byArray[n + 3] & 0xFF;
    }

    private void a(long l) throws IOException {
        while (l > 0L) {
            long l6 = this.m.skip(l);
            if (l6 < 0L) {
                throw new EOFException();
            }
            l -= l6;
        }
        return;
    }

    private boolean b(byte[] byArray) {
        int n = 0;
        while (n < this.i.length) {
            if (byArray[n] != this.i[n]) {
                return false;
            }
            ++n;
        }
        return true;
    }
}

