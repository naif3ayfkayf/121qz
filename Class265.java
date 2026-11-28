/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public enum Class265 {
    ALPHA(1, true),
    LUMINANCE(1, false),
    LUMINANCE_ALPHA(2, true),
    RGB(3, false),
    RGBA(4, true),
    BGRA(4, true),
    ABGR(4, true);

    final int field_0;
    final boolean field_1;

    private Class265(int n6, boolean bl) {
        this.field_0 = n6;
        this.field_1 = bl;
    }

    public int a() {
        return this.field_0;
    }

    public boolean b() {
        return this.field_1;
    }
}

