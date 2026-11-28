/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1014;
import manthe.Class1066;
import manthe.Class130;
import manthe.Class133;
import manthe.Class151;
import manthe.Class209;
import manthe.Class945;
import manthe.Class969;

public class Class1053
extends Class1066 {
    public Class1053(Class151 class151) {
        super(true);
        Class133[] class133Array;
        Class209 class209 = class151.r();
        this.j(false);
        this.b(Class1014.c);
        this.a(new Class130(0.0, 1.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.c(120.0);
        this.a(true);
        Class133[] class133Array2 = class133Array = new Class133[]{class209.e(), class209.i(), class209.b(), class209.h(), class209.g(), class209.d(), class209.a()};
        int n = class133Array2.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.a(this.m(), null);
                return;
            }
            Class133 class133 = class133Array2[n6];
            this.b((Class945)class133.c());
            ++n6;
        }
    }
}

