/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.IntBuffer;
import manthe.cy_0;
import manthe.eO;
import manthe.i7;

public class e4
extends cy_0 {
    public e4(Object object) {
        super(object);
    }

    public void a(int n, eO eO2) {
        i7.a(e4.a.M().ak, this.b, n, eO2.a());
    }

    public e4 a(double d3, double d4, double d5) {
        i7.a(e4.a.M().ak, this.b, d3, d4, d5);
        return this;
    }

    public e4 a(float f10, float f11, float f12, float f13) {
        i7.a(e4.a.M().ak, this.b, f10, f11, f12, f13);
        return this;
    }

    public void f() {
        i7.b(e4.a.M().ak, this.b);
    }

    public int b(int n) {
        return i7.a(e4.a.M().ak, this.b, n);
    }

    public IntBuffer g() {
        return (IntBuffer)i7.a(e4.a.M().ak, this.b);
    }

    public void a(float f10, float f11, float f12, int n) {
        i7.a(e4.a.M().ak, this.b, f10, f11, f12, n);
    }

    public void a(int n) {
        i7.b(e4.a.M().ak, this.b, n);
    }
}

