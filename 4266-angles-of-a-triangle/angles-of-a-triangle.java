class Solution {
    public double[] internalAngles(int[] sides) {
        Arrays.sort(sides);
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];
        double A = (b*b + c*c -a*a)/((2.0)*b*c);
        double B = (a*a + c*c -b*b)/((2.0)*a*c);
        double C = (b*b + a*a-c*c)/((2.0)*b*a);
    if(sides.length!=3) return new double[]{};
        if(a+b<=c) return new double[]{};
        else{
            double side1 = Math.toDegrees(Math.acos(A));
            double side2 = Math.toDegrees(Math.acos(B));
            double side3 = Math.toDegrees(Math.acos(C));
        return new double[]{side1,side2,side3};
        }
    }
}