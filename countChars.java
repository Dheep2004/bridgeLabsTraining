public class countChars {
    public static void main(String[] args) {
        String str = "ab7d6#23*";
        int alphabets =0;
        int digits =0;
        int specialChars =0;
        for(int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
                alphabets++;
            }
            else if(ch >= '0' && ch <= '9'){
                digits++;
            }
            else{
                specialChars++;
            }
        }
        System.out.println("Alphabets: " + alphabets);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + specialChars);
    }
    
}
