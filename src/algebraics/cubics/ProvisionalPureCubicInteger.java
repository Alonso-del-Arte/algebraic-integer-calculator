/*
 * Copyright (C) 2026 Alonso del Arte
 *
 * This program is free software: you can redistribute it and/or modify it under 
 * the terms of the GNU General Public License as published by the Free Software 
 * Foundation, either version 3 of the License, or (at your option) any later 
 * version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT 
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS 
 * FOR A PARTICULAR PURPOSE. See the GNU General Public License for more 
 * details.
 *
 * You should have received a copy of the GNU General Public License along with 
 * this program. If not, see <http://www.gnu.org/licenses/>.
 */
package algebraics.cubics;

import fractions.Fraction;

import java.math.BigInteger;

/**
 * Draft class for PureCubicInteger. Normally I would do this sort of work in a 
 * file not checked into version control. But as I expect this work to take me a 
 * long time, I decided it would be better to have this checked into version 
 * control.
 * @author Alonso del Arte
 */
// TODO: Mark @Deprecated once all useful material is copied over to 
// PureCubicInteger
public class ProvisionalPureCubicInteger extends CubicInteger {
    
    private static final char CUBIC_ROOT_SYMBOL = '\u221B';
    
    private static final char EXPONENT_TWO_SYMBOL = '\u00B2';
    
    private final Fraction partA, partB, partC;
    
    private final PureCubicRing heldRing;
    
    // TODO: Refactor these out once both constructor paths are tested
    private final boolean approxRe, approxIm;
    
    // TODO: Write more tests for this, namely for degrees 0, 1, ? 2 ?
    @Override
    public int algebraicDegree() {
        return 3;
    }
    
    // TODO: Write tests for this
    @Override
    public long trace() {
        return 0;
    }
    
    // TODO: Write tests for this
    @Override
    public long norm() {
        long a = this.partA.getNumerator();
        return a * a * a;
    }
    
    // TODO: Write tests for this
    @Override
    public BigInteger fullNorm() {
        return BigInteger.ZERO;
    }
    
    // TODO: Write tests for this
    @Override
    public long[] minPolynomialCoeffs() {
        long[] array = {0, 0, 0};
        return array;
    }
    
    // TODO: Write tests for this
    @Override
    public String minPolynomialString() {
        return "SORRY, NOT IMPLEMENTED YET";
    }
    
    // TODO: Write tests for this
    @Override
    public String minPolynomialStringTeX() {
        return "SORRY, NOT IMPLEMENTED YET";
    }
    
    // TODO: Write tests for this
    @Override
    public String minPolynomialStringHTML() {
        return "SORRY, NOT IMPLEMENTED YET";
    }
    
    @Override
    public String toString() {
        String cubicRootSymbolWithD = Character.toString(CUBIC_ROOT_SYMBOL) 
                + this.heldRing.radicand;
        return this.partA.toString() + " + " + this.partB.toString() 
                + cubicRootSymbolWithD + " + " + this.partC.toString() + "(" 
                + cubicRootSymbolWithD + ")" + EXPONENT_TWO_SYMBOL;
    }
    
    // TODO: Write more tests for this
    @Override
    public String toASCIIString() {
        String cubicRootSymbolWithD = "cbrt(" + this.heldRing.radicand + ")";
        return this.partA.toString() + " + " + this.partB.toString() 
                + cubicRootSymbolWithD + " + " + this.partC.toString() 
                + cubicRootSymbolWithD + "^2";
    }
    
    // TODO: Write more tests for this
    @Override
    public String toTeXString() {
        String cubicRootSymbolWithD = "\\root 3 \\of {" + this.heldRing.radicand 
                + "}";
        return this.partA.toString() + " + " + this.partB.toString() 
                + cubicRootSymbolWithD + " + " + this.partC.toString() 
                + cubicRootSymbolWithD + "^2";
    }
    
    // TODO: Write tests for this
    @Override
    public String toHTMLString() {
        return "SORRY, NOT IMPLEMENTED YET";
    }
    
    @Override
    public double abs() {
        double cubeRootD = Math.cbrt(this.heldRing.radicand);
        double cubeRootDSquared = cubeRootD * cubeRootD;
        return Math.abs(this.partA.getNumerator()) 
                + Math.abs(this.partB.getNumerator()) * cubeRootD
                + Math.abs(this.partC.getNumerator()) * cubeRootDSquared;
    }
    
    @Override
    public double getRealPartNumeric() {
        double root = Math.cbrt(this.heldRing.radicand);
        return root * root * this.partC.getNumericApproximation()
                + root * this.partB.getNumericApproximation() 
                + this.partA.getNumericApproximation();
    }
    
    /**
     * Gives the imaginary part of this pure cubic integer as a floating point 
     * approximation.
     * @return Always exactly 0.0, since all pure cubic integers are purely real 
     * numbers.
     */
    @Override
    public double getImagPartNumeric() {
        return 0.0;
    }
    
    // TODO: Write tests for this
    @Override
    public boolean isReApprox() {
        return this.approxRe;
    }
    
    /**
     * Tells whether or not the imaginary part of this pure cubic integer, as 
     * given by {@link #getImagPartNumeric()}, is an approximation.
     * @return Always false, since {@code getImagPartNumeric()} always gives 
     * 0.0, and that is always exact, since all pure cubic integers are purely 
     * real numbers.
     */
    @Override
    public boolean isImApprox() {
        return false;
    }
    
    // TODO: Write tests for this
    @Override
    public double angle() {
        return 0.0;
    }
    
    // TODO: Write tests for this
    @Override
    public boolean equals(Object other) {
        return other == null;
    }
        
    // TODO: Write tests for this
    @Override
    public int hashCode() {
        return 0;
    }
    
    // TODO: Write tests for this
    public ProvisionalPureCubicInteger(int a, int b, int c, CubicRing ring) {
        super(ring);
        this.partA = new Fraction(a);
        this.partB = new Fraction(b);
        this.partC = new Fraction(c);
        if (!(ring instanceof PureCubicRing)) {
            String excMsg = "Instance of " + PureCubicRing.class.getName() 
                    + " required";
            throw new IllegalArgumentException(excMsg);
        }
        this.heldRing = (PureCubicRing) ring;
        this.approxRe = (b | c) != 0;
        this.approxIm = true;
    }
    
    // TODO: Write tests for this
    public ProvisionalPureCubicInteger(Fraction a, Fraction b, Fraction c, 
            CubicRing ring) {
        super(ring);
        if (a == null || b == null || c == null) {
            String excMsg = "Fractions, ring, should not be null";
            throw new NullPointerException(excMsg);
        }
        if (!(ring instanceof PureCubicRing)) {
            String excMsg = "Instance of " + PureCubicRing.class.getName() 
                    + " required";
            throw new IllegalArgumentException(excMsg);
        }
        long aDenom = a.getDenominator();
        if (!((aDenom == 1 || aDenom == 3)) && aDenom == b.getDenominator() 
                && aDenom == c.getDenominator()) {
            Fraction aCubed = a.times(a).times(a);
            Fraction bCubed = b.times(b).times(b);
            Fraction cCubed = c.times(c).times(c);
            int d = ((PureCubicRing) ring).getRadicand();
            Fraction norm = aCubed.plus(bCubed.times(d)).plus(cCubed
                    .times(d * d)).minus(a.times(b.times(c.times(3 * d))));
            String excMsg = "Given parameters a = " + a.toString() + ", b = " 
                    + b.toString() + ", c = " + c.toString() 
                    + ", number has norm " + norm.toString() 
                    + " and is therefore not an integer";
            throw new IllegalArgumentException(excMsg);
        }
        this.partA = a;
        this.partB = b;
        this.partC = c;
        this.heldRing = (PureCubicRing) ring;
        this.approxRe = false;
        this.approxIm = true;
    }
    
}
