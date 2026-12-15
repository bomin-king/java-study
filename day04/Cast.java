void main() {
   int whole = 7;
   double wide = whole;
   IO.println(wide);

   double precise = 36.6;
   int cut = (int) precise;
   IO.println(cut);

   int max = Integer.MAX_VALUE;
   IO.println(max);
   IO.println(max + 1 );

   long big = max + 1L;
   IO.println(big);

   IO.println(Math.addExact (max, 1));
}