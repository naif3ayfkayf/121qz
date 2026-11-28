/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.IntBuffer;
import manthe.Class281;
import manthe.Class368;
import manthe.Class598;

public class Class348
extends Class281 {
    public Class348(Object object) {
        super(object);
    }

    public void a(int n, Class368 class368) {
        Class598.method_8(Class348.a.M().field_99, this.b, n, class368.a());
    }

    public Class348 a(double d3, double d4, double d5) {
        Class598.method_9(Class348.a.M().field_99, this.b, d3, d4, d5);
        return this;
    }

    public Class348 a(float f10, float f11, float f12, float f13) {
        Class598.method_10(Class348.a.M().field_99, this.b, f10, f11, f12, f13);
        return this;
    }

    public void f() {
        Class598.method_11(Class348.a.M().field_99, this.b);
    }

    public int b(int n) {
        return Class598.method_12(Class348.a.M().field_99, this.b, n);
    }

    public IntBuffer g() {
        return (IntBuffer)Class598.method_13(Class348.a.M().field_99, this.b);
    }

    public void a(float f10, float f11, float f12, int n) {
        Class598.method_14(Class348.a.M().field_99, this.b, f10, f11, f12, n);
    }

    public void a(int n) {
        Class598.method_15(Class348.a.M().field_99, this.b, n);
    }
}

