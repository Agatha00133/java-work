import java.util.Scanner;
public class CountVowels {
    public static void main(String...args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter any String");
    String name = input.nextLine();
     int Vowelcount = 0;
     int Consonantcount = 0;   

        for (int index = 0; index < name.length();index ++) {
            char value = name.charAt(index);

     if (value == 'a' || value == 'e' || value == 'i' || value == 'o' || value == 'u'){
           Vowelcount +=1;
        }

          else{
                Consonantcount +=1;
                    }
        }
    System.out.println("Numbers of the vowel:" + Vowelcount );
    System.out.println("Numbers of the consonant:" + Consonantcount );

}
}
