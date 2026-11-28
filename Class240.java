/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class240 {
    private float field_0;
    private float field_1;
    private float field_2;

    public float a(float f10, float f11) {
        this.field_0 += f10;
        f10 = (this.field_0 - this.field_1) * f11;
        this.field_2 += (f10 - this.field_2) * 0.5f;
        if (f10 > 0.0f && f10 > this.field_2 || f10 < 0.0f && f10 < this.field_2) {
            f10 = this.field_2;
        }
        this.field_1 += f10;
        return f10;
    }
}

