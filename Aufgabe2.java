public class Aufgabe2 {

    private static void printNumChars(char startChar, int numChars) {
        for (int i = 0; i < numChars; i++) {
            System.out.print((char)(startChar+i));
        }
    }
    private static void  printNumbersInInterval(int start, int end){
        for (int i = start; i <= end; i++) {
            System.out.print(i);
            if(i!=end) System.out.print(" ");
        }
    }
    private static int countDigitsInString(String text)
    {
        int counter=0;
        for (int i = 0; i < text.length(); i++) {
            if(text.charAt(i)>= '0' && text.charAt(i)<= '9') counter++;
        }
        return counter;
    }
    private static boolean isCharOnceInString(String text, char character)
    {
        int counter=0;
        for(int i=0;i<text.length();i++)
        {
            if(character==text.charAt(i)) counter++;
        }
        if(counter==1) return true;
        else return false;
    }
    private static String removeLettersInString(String text)
    {
        String new_text = "";
        for(int i=0;i<text.length();i++)
        {
            if((text.charAt(i)>='a' &&  text.charAt(i)<='z') || (text.charAt(i)>='A' &&  text.charAt(i)<='Z'));
            else new_text+=text.charAt(i);
        }
        return new_text;
    }
    public static void main(String[] args) {
        printNumChars('d', 4);
        System.out.println();
        printNumbersInInterval(0, 19);
        System.out.println();
        String text="the2rew23ego32";
        String text1="Ich bin immer da__7897";
        System.out.println(countDigitsInString(text));
        System.out.println(countDigitsInString(text1));
        System.out.println(isCharOnceInString(text, 'o'));
        System.out.println(isCharOnceInString(text1, ' '));
        System.out.println(removeLettersInString(text));
        System.out.println(removeLettersInString(text1));

        assert (countDigitsInString("123 wir sind 100 Prozent dabei.") == 6);
        assert (countDigitsInString("keine Ziffern vorhanden!") == 0);
        assert (countDigitsInString("123456789") == 9);

        assert (!isCharOnceInString("", 'a'));
        assert (isCharOnceInString("a", 'a'));
        assert (isCharOnceInString("abc", 'b'));
        assert (!isCharOnceInString("nennenswerte Worte", 'n'));
        assert (isCharOnceInString("nennenswerte Worte", 'o'));
        assert (!isCharOnceInString("nennenswerte Worte", 'z'));

        assert (removeLettersInString("123 wir sind 100 Prozent dabei.").equals("123   100  ."));
        assert (removeLettersInString("keine Ziffern vorhanden!").equals("  !"));
        assert (removeLettersInString("123456789").equals("123456789"));
    }
}


