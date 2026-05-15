public class extractNumbers {
    public static void main(String[] args){
        String str = " abc123def456ghi789";
        String num = "";

        for(int i =0;i<str.length();i++){
            char ch = str.charAt(i);
            if(Character.isDigit(ch)){
                num += ch;
            }
        }
        System.out.println(num);
    }
    
}
