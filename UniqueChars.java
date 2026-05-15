class UniqueChars {
    public static void main(String[] args) {

        String str = "abcd";
        boolean unique = true;

        for(int i=0; i<str.length(); i++) {

            for(int j=i+1; j<str.length(); j++) {

                if(str.charAt(i) == str.charAt(j)) {
                    unique = false;
                }
            }
        }

        if(unique) {
            System.out.println("Unique");
        }
        else {
            System.out.println("Not Unique");
        }
    }
}