package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Homework2 {
 public static void main(String[] args) {

  Scanner scanner = new Scanner(System.in);

  //Tapsiriq 1
  double[] prices = {25.5, 10.0, 40.0, 15.5};

  Arrays.sort(prices);

  double min = prices[0];
  double max = prices[prices.length - 1];

  double average = (prices[0] + prices[1]
          + prices[2] + prices[3]) / 4;

  System.out.println("Ən ucuz: " + min);
  System.out.println("Ən bahalı: " + max);
  System.out.println("Orta qiymət: " + average);


  //Tapsiriq 2
  int[] numbers = {10, 20, 30, 40};

  int temp = numbers[0];

  numbers[0] = numbers[numbers.length - 1];

  numbers[numbers.length - 1] = temp;

  System.out.println(Arrays.toString(numbers));


  //Tapsiriq 3
  String[] cities = new String[3];

  System.out.print("Birinci şəhər: ");
  cities[0] = scanner.nextLine();

  System.out.print("İkinci şəhər: ");
  cities[1] = scanner.nextLine();

  System.out.print("Üçüncü şəhər: ");
  cities[2] = scanner.nextLine();

  String joinedCities = String.join(", ", cities);

  System.out.println(joinedCities);


  //Tapsiriq 4
  int[] array1 = {10, 20, 30};
  int[] array2 = {30, 10, 20};

  System.out.println(Arrays.equals(array1, array2));

  Arrays.sort(array1);
  Arrays.sort(array2);

  System.out.println(Arrays.equals(array1, array2));

  // Sıralamadan əvvəl elementlərin sırası fərqli
  // olduğu üçün nəticə false olur.
  // Sıralamadan sonra elementlər və onların
  // sırası eyni olduğu üçün nəticə true olur.


  //Tapsiriq 5
  String[][] loginData = {
          {"user1@gmail.com", "Pass123"},
          {"user2@gmail.com", "Test456"},
          {"user3@gmail.com", "Admin789"}
  };

  System.out.printf("%s | %s%n",
          loginData[1][0], loginData[1][1]);


  //Tapsiriq 6
  String price = "€2.450,75";

  String cleanPrice = price.replace("€", "")
          .replace(".", "")
          .replace(",", ".");

  double priceResult = Double.parseDouble(cleanPrice);

  System.out.println(priceResult);


  //Tapsiriq 7
  String message = "Your code is: 839204. It expires in 5 min.";

  String otp = message.substring(14, 20);

  int code = Integer.parseInt(otp);

  System.out.println(code);


  //Tapsiriq 8
  System.out.print("Email daxil edin: ");
  String email = scanner.nextLine();

  boolean isValid = email.matches(
          "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
  );

  String emailResult = isValid
          ? "Düzgün format"
          : "Yanlış format";

  System.out.println(emailResult);


  //Tapsiriq 9
  String word = "Level";

  String lowerWord = word.toLowerCase();

  String reversed = new StringBuilder(lowerWord)
          .reverse()
          .toString();

  boolean isPalindrome = lowerWord.equals(reversed);

  System.out.println(isPalindrome);


  //Tapsiriq 10
  System.out.print("Məhsul adını daxil edin: ");
  String product = scanner.nextLine();

  String xpath = String.format(
          "//a[contains(text(),'%s')]", product
  );

  System.out.println(xpath);


  //Tapsiriq 11
  String sentence = "Java is amazing";

  int before = sentence.length();

  String newSentence = sentence.replace("a", "");

  int after = newSentence.length();

  int count = before - after;

  System.out.println("a hərfinin sayı: " + count);

  scanner.close();

 }
}