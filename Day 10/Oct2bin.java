class Oct2bin {
    public static void main(String[] args) {

        int n = 026;
        int r;

        String sub[] = {"000", "001", "010", "011",
                        "100", "101", "110", "111"};

        String bin = "";

        while (n > 0) {
            r = n % 10;
            bin = sub[r] + bin;
            n = n / 10;
        }

        
        bin = bin.replaceFirst("^0+(?!$)", "");

        System.out.println("Binary = " + bin);
    }
}