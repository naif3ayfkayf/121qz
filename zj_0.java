/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.CQ;
import manthe.DB;
import manthe.E;
import manthe.ds_2;
import manthe.dx_2;
import manthe.e3;
import manthe.eJ;
import manthe.eh_0;
import manthe.gO;
import manthe.gS;
import manthe.gl_0;
import manthe.kx_0;
import manthe.n5;
import manthe.nk_0;
import manthe.on;
import manthe.pe_0;
import manthe.pf_0;
import manthe.to_0;
import manthe.y5;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.zj
 */
public class zj_0
extends y5 {
    private DB x = DB.a(this, "Show distance", true);
    private gS v;
    private List<n5> w = new CopyOnWriteArrayList<n5>();
    private HashMap<n5, nk_0> u = new HashMap();

    public zj_0() {
        super("BedPlates", new Color(245, 0, 37).getRGB(), CQ.h);
        this.a(10L, true);
        this.a(this.x);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void q() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 2[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         *     at com.hash1337.Deobfuscator.runCfr(Deobfuscator.java:90)
         *     at com.hash1337.Deobfuscator.process(Deobfuscator.java:76)
         *     at com.hash1337.Main.main(Main.java:28)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private void S() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[DOLOOP]], but top level block is 2[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         *     at com.hash1337.Deobfuscator.runCfr(Deobfuscator.java:90)
         *     at com.hash1337.Deobfuscator.process(Deobfuscator.java:76)
         *     at com.hash1337.Main.main(Main.java:28)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void a(nk_0 nk_02) {
        eJ eJ2 = ds_2.k();
        double d3 = ds_2.r().m();
        double d4 = ds_2.r().n();
        double d5 = ds_2.r().j();
        double d6 = (double)nk_02.a().d() - d3 + 0.5;
        double d7 = (double)nk_02.a().e() - d4;
        double d8 = (double)nk_02.a().c() - d5 + 0.5;
        gl_0 gl_02 = ds_2.O();
        double d10 = eJ2.T() + (eJ2.z() - eJ2.T()) * (double)gl_02.g() - d3;
        double d11 = eJ2.R() + (eJ2.l() - eJ2.R()) * (double)gl_02.g() - d4;
        double d12 = eJ2.X() + (eJ2.g() - eJ2.X()) * (double)gl_02.g() - d5;
        ds_2.M().a(1.0);
        for (int i = 1; i < 4; ++i) {
            List<to_0> list = nk_02.a(i);
            for (int j = 0; j < list.size(); ++j) {
                to_0 to_02 = list.get(j);
                E.a(to_02.b, to_02.a);
            }
        }
        Color color = new Color(0, 0, 0, 170);
        double d13 = pf_0.a(d6, d7, d8, d10, d11, d12);
        double d14 = d13 / 5.0;
        double d15 = 0.01666666753590107 * (d14 * 0.3 * 3.0);
        GL11.glPushMatrix();
        eh_0.f();
        GL11.glTranslated((double)(d6 + 0.0), (double)(d7 + 1.0), (double)d8);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        if (ds_2.s().i() == 2) {
            GL11.glRotatef((float)(-ds_2.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)ds_2.r().g(), -1.0f, 0.0f, 0.0f);
        } else {
            GL11.glRotatef((float)(-ds_2.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)ds_2.r().g(), 1.0f, 0.0f, 0.0f);
        }
        GL11.glScaled((double)(-d15), (double)(-d15), (double)d15);
        e3.l();
        e3.a(false);
        e3.u();
        e3.r();
        e3.a(770, 771, 1, 0);
        e3.l();
        ArrayList<to_0> arrayList = new ArrayList<to_0>();
        for (int i = 1; i < 4; ++i) {
            List<to_0> list = nk_02.a(i);
            int n = 0;
            for (int j = 0; j < list.size(); ++j) {
                to_0 to_03 = list.get(j);
                if (to_03.a()) continue;
                ++n;
                if (arrayList.contains(to_03)) continue;
                arrayList.add(to_03);
            }
            if (n == 0) break;
        }
        String string = (int)d13 + "m";
        int n = Math.max(arrayList.size(), 1);
        float f10 = 22.0f;
        float f11 = n * 18 + 6;
        if (this.x.u().booleanValue()) {
            f11 = Math.max((float)(ds_2.m().c(string) + 4), f11);
        }
        float f12 = -f11 / 2.0f;
        float f13 = -f10;
        if (this.x.u().booleanValue()) {
            f13 -= 8.0f;
            f10 += 8.0f;
        }
        pe_0.a((double)f12, (double)f13, (double)f11, (double)f10, color);
        float f14 = f12 + 4.0f;
        float f15 = f13 + f10 - 20.0f;
        for (to_0 to_04 : arrayList) {
            if (to_04.a()) continue;
            E.a(to_04.b, to_04.a, f14, f15, 16, 16);
            f14 += 18.0f;
        }
        if (arrayList.size() == 0) {
            pe_0.a(f12 + f11 / 2.0f - 5.0f, f15 + 3.0f, 10.0f, 1.5f, 1.0f, new Color(120, 120, 120, 255));
        }
        if (this.x.u().booleanValue()) {
            ds_2.m().a(string, (double)(f12 + f11 / 2.0f), (double)(f13 + 2.0f), -1);
        }
        e3.p();
        e3.n();
        e3.g();
        e3.a(true);
        e3.n();
        e3.f();
        e3.a(1.0f, 1.0f, 1.0f, 1.0f);
        eh_0.h();
        GL11.glPopMatrix();
        ds_2.M().b(1.0);
    }

    @Override
    public void a(kx_0 kx_02) {
        Object object;
        gO gO2 = ds_2.t();
        if (gO2.e()) {
            return;
        }
        if (!gO2.equals(this.v)) {
            this.w.clear();
            this.u.clear();
            return;
        }
        for (n5 n52 : this.w) {
            object = gO2.b(n52.d(), n52.e(), n52.c());
            int n = dx_2.a((dx_2)object);
            if (n == 26) continue;
            this.w.remove(n52);
            this.u.remove(n52);
        }
        try {
            this.S();
            for (n5 n52 : this.u.keySet()) {
                object = this.u.get(n52);
                this.a((nk_0)object);
            }
        }
        catch (Exception exception) {
            on.a(exception);
        }
    }

    private nk_0 lambda$updateExisting$0(n5 n52, n5 n53) {
        return this.u.put(n53, new nk_0(n52));
    }
}

