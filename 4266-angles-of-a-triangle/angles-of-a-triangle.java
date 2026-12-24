class Solution {
    public double[] internalAngles(int[] sides) {
        Arrays.sort(sides);
        if(sides.length!=3) return new double[]{};
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];

        double sA = (b*b+c*c-a*a)/((2.0)*b*c);
        double sB = (a*a+c*c-b*b)/((2.0)*a*c);
        double sC = (a*a+b*b-c*c)/((2.0)*b*a);

        if(a+b<=c){
            return new double[]{};
        }
        // else{
        //     double A = Math.toDegrees(Math.acos((b*b + c*c - a*a))/2*b*c);
        //     double B = Math.toDegrees(Math.acos((a*a + c*c - b*b))/2*a*c);
        //     double C = 180-(A+B);
        //     return new double[]{A,B,C};
        // }
        else{
            double A = Math.toDegrees(Math.acos(sA));
            double B = Math.toDegrees(Math.acos(sB));
            // double C = Math.toDegrees(Math.acos(sC));
            double C = 180-(A+B);
            return new double[]{A,B,C};
        }
    }
}