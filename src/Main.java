import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

///        Q1 Write a Java program that accept three numbers from the user
///        and print the largest number .
        ArrayList<Integer> array_Q1 = new ArrayList<>();

        System.out.println("please enter the first number : ");
        array_Q1.add(sc.nextInt());
        System.out.println("please enter the second number : ");
        array_Q1.add(sc.nextInt());
        System.out.println("please enter the third number : ");
        array_Q1.add(sc.nextInt());
        int max = array_Q1.getFirst();
        for(int i : array_Q1){
            if(max<=i){
                max = i;
            }
        }
        System.out.println("the largest number is : "+max);


///        Q2 Write a Java program that accept a String and a number from the user,
///        then print the character in the given index .

        sc.nextLine(); //clear the buffer
        System.out.println("please enter the text :");
        String txt_Q2 = sc.nextLine();
        System.out.println("please enter a number of character :");
        int character_Q2 = sc.nextInt();
        System.out.println("the character is :"+txt_Q2.charAt(character_Q2-1));


///        Q3 Write a program to enter the numbers till the user wants
///        and at the end it should display the sum entered .

        int sum = 0;
        while (true){
            System.out.println("please enter a number :");
            sum += sc.nextInt();
            System.out.println("Do you want to quit?\nEnter 'Q' to quit or any litter to resume :");
            String choice = sc.next();
            if(choice.equalsIgnoreCase("q")){
                break;
            }
        }
        System.out.println("the sum is :"+sum);


///        Q4 Write a Java program to find positive and negative numbers of a given array:

        int[] arr_Q4 = {10, -21 , 30, 31, -25,0};
        for(int i : arr_Q4){
            if(i>0){
                System.out.println(i+" is a positive integer ");
            }else if (i<0){
                System.out.println(i+" is a negative integer ");

            }else
                System.out.println(i+" it's a Zero ");
        }


///        Q5 Write a Java program to find a shortest word of a given array:

        String[] words_Q5 = {"Tuwaiq", "Bootcamp" , "Student","JAVA"};
        String shortest = words_Q5[0];
        for(String sh : words_Q5){
            if(shortest.length()>=sh.length()){
                shortest = sh;
            }
        }
        System.out.println("the shortest word is :"+shortest);


    }
}