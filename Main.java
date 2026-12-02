void main() throws Exception {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a number: ");
   try {
       int num = input.nextInt();
       System.out.println("Enter the second number: ");
       int num2 = input.nextInt();

       System.out.println(num + " + " + num2 + " = " + (num + num2));
       System.out.println(num + " - " + num2 + " = " + (num - num2));
       System.out.println(num + " x " + num2 + " = " + (num * num2));
       System.out.println(num + " / " + num2 + " = " + (num / num2));
       System.out.println(num + " mod " + num2 + " = " + (num % num2));
   }
   catch (InputMismatchException in1) {
       input.next();
System.out.println("Pleas Enter a number.");
   }
   catch (ArithmeticException in1){
       System.out.println("You can not division by zero.");
   }
//Q-2:
    System.out.println("Enter a number:");
    try {

        int number6 = input.nextInt();
        int i = 1;
        int result = 0;
        while (i <= 10) {
            result = number6 * i;
            System.out.println(number6 + " x " + i + " = " + result);
            i++;
        }
    }catch (InputMismatchException in2){
        input.next();
        System.out.print(in2.getMessage());
    }
//Q-3:
    System.out.println("Enter The Radius:");

    try {

        double r = input.nextDouble();
        System.out.println("Perimeter is= " + r * 2 * Math.PI);
        System.out.println("Area is= " + (r * r) * Math.PI);
    }catch (InputMismatchException in3){
        input.next();
        System.out.println("Pleas enter a number.");
    }
//Q-4:
        System.out.print("Enter the number of values: ");
      try{
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Enter a count greater than zero.");
        } else {
            int sum = 0;
            int i4 = 0;

            while (i4 < count) {
                System.out.print("Enter a number: ");
                sum += input.nextInt();
                i4++;
            }

            double average = (double) sum / count;
            System.out.println("The average is: " + average);
        }
    } catch (InputMismatchException in4) {
        input.next();
        System.out.println("Please enter a whole number.");
    }

//Q-5:try - catch throws
       System.out.println("Enter The first number:");
      try {
          int f1 = input.nextInt();
          System.out.println("Enter The second number:");
          int f2 = input.nextInt();
          System.out.println("Enter The third number:");
          int f3 = input.nextInt();

          if ((f1 += f2) == f3) {
              System.out.print("The result is " + true);

          } else {
              System.out.print("The result is " + false);

          }
      }
      catch (InputMismatchException in5){
          input.next();
          System.out.println(in5.getMessage());
      }
//Q-6 throw
     System.out.print("\nEnter a word: ");
     try {
         String word = input.next();
         String re = "";

         for (int i9 = word.length() - 1; i9 >= 0; i9--) {
             re += word.charAt(i9);
         }

         System.out.println("Reverse the word is : " + re);
     } catch (InputMismatchException in6){
         input.next();
         System.out.println("Wrong Enter , you should inter a word.");
     }
//Q-7 throws
       System.out.println("\nEnter a number: ");
      try {
          int number = input.nextInt();

          if (number % 2 == 0) {
              System.out.println("The number is Even");
          } else {
              System.out.println("The number ih odd");
          }
      }catch (InputMismatchException in7){
          input.next();
          System.out.println("You should inter e number.");
      }
//Q-8 try - catch
       System.out.println("Enter the temperature in Centigrade:");
      try {


          double C = input.nextDouble();
          System.out.println("Temperature in Fahrenheit is: " + (32 + C * 1.8));
      }catch (InputMismatchException in8){
          System.out.println("Wrong Enter .");
      }
//Q-9 throw
       System.out.println("Enter a text: ");
       input.nextLine();
       String text = input.nextLine();

       System.out.println("Enter a index: ");
    try {
        int index = input.nextInt();

        if (index < 0 || index >= text.length()) {
            throw new Exception("Wrong");
        } else {
            System.out.println(text.charAt(index));
        }
    } catch (InputMismatchException in4) {
        input.next();
        System.out.println("Enter a whole number for the index.");
    } catch (Exception in5) {
        System.out.println(in5.getMessage());
    }
//Q-10 try-catch
       System.out.println("Enter the width: ");
try {
    double width = input.nextDouble();
    System.out.println("Enter the Heigh: ");
    double height = input.nextDouble();
    System.out.println("Area is= " + width * height);
    System.out.println("Perimeter is= " + 2 * (width + height));
}
catch (InputMismatchException in10){
    input.next();
    System.out.println("Wrong Enter.");
}catch (Exception in5){
    input.next();
    System.out.println(in5.getMessage());
}
//Q-11 throws
       System.out.println("Enter the first number:");

      try {
          int number1 = input.nextInt();
          System.out.println("Enter the second number:");
          int number2 = input.nextInt();

          if (number1 > number2) {
              System.out.println(number1 + " > " + number2);
              System.out.println(number1 + " != " + number2);
              System.out.println(number1 + " >= " + number2);

          } else if (number2 > number1) {
              System.out.println(number2 + " > " + number1);
              System.out.println(number2 + " != " + number1);
              System.out.println(number2 + " >= " + number1);

          }
          else{
              throw new Exception("not in the rules.");
          }
      }
      catch (InputMismatchException in11){
          input.next();
          System.out.println("Wrong Enter.");
      }
//Q-12 try-catch
       System.out.println("Enter Seconds: ");
     try {
         int seconds = input.nextInt();

         int mins = (seconds % 3600) / 60;
         int hours = seconds / 3600;
         int secondsmin = seconds % 60;
         System.out.println((hours) + ":" + (mins) + ":" + secondsmin);
     }catch (InputMismatchException in12){
         input.next();
         System.out.println("Wrong Enter .");
     }

//Q-13 throw
       System.out.println("Enter The first number: ");
      try {
          int first = input.nextInt();
          System.out.println("Enter The second number: ");
          int second = input.nextInt();
          System.out.println("Enter The third number: ");
          int third = input.nextInt();
          System.out.println("Enter The fourth number: ");
          int fourth = input.nextInt();
          if (first == second && first == third && third == fourth) {
              System.out.println("Numbers are equal.");
          }
          else {
           throw new Exception("Numbers are not equal!");


          }
      }
      catch (InputMismatchException in13){
          input.next();
          System.out.println("You Enter the wrong input. ");;
      }
      catch (Exception in13){
          System.out.println(in13.getMessage());
      }
//Q-14 throws
    System.out.println("Enter a number: ");
    try {
        int n2 = input.nextInt();
        if (n2 > 0) {
            System.out.println("Number is positive.");
        } else if (n2 == 0) {
            System.out.println("Number is zero.");
        } else {
            throw new Exception("Number is negative.");
        }
    }
    catch (InputMismatchException in14){
        input.next();
        System.out.println("You did input the wrong input .");
    }catch (Exception in14){
        System.out.println(in14.getMessage());
    }
//Q-15 throw
    int count1 = 0, count2 = 0, count3 = 0;

    try {
        System.out.print("Enter a number (-1 to stop): ");
        int numbe = input.nextInt();

        while (numbe != -1) {
            if (numbe > 0) {
                count1++;
            } else if (numbe < 0) {
                count2++;
            } else {
                count3++;
            }

            System.out.print("Enter the next number (-1 to stop): ");
            numbe = input.nextInt();
        }

        System.out.println(count1 + " Positives");
        System.out.println(count2 + " Negatives");
        System.out.println(count3 + " Zeros");
    } catch (InputMismatchException in15) {
        input.next();
        System.out.println("Enter a whole number.");
    }
//Q-16
       System.out.println("Enter a number: ");
      try {
          int number12 = input.nextInt();
          int rev = 0;
          while (number12 != 0) {
              int d = number12 % 10;
              rev = rev * 10 + d;
              number12 = number12 / 10;

          }
          System.out.print(rev);
      }
      catch (InputMismatchException in16){
          input.next();
          System.out.println("Enter a number !!!!!!.");
      }
//Q-17 throws
       int max = 0;
       int min = 0;
       int count34 = 0;
try {
    while (true) {
        System.out.print("Enter the number: \t or \t'0 to get stop!'");

        int n12 = input.nextInt();

        if (n12 == 0) {
            break;
        }

        if (count34 == 0 || n12 > max) {
            max = n12;
        }

        if (count34 == 0 || n12 < min) {
            min = n12;
        }

        count34++;


        if (count34 == 0) {
            System.out.println("No numbers entered.");
        } else {
            throw new Exception("her from Q-17");
        }
        System.out.println("The large number: " + max);
        System.out.println("The small number: " + min);


    }
}
        catch(InputMismatchException in17){
    input.next();
        System.out.println("Pleas input a number.");
    }

       catch(Exception in17){
    input.next();
        System.out.println(in17.getMessage());
    }


//Q-18

       System.out.println("Enter String:");
       try {

           String text2 = input.next();
           int c = 0;
           for (int i9 = 0; i9 < text2.length(); i9++) {

               if (text2.charAt(i9) == 'a') {
                 //System.out.println("Number of a: " + c);
                   c++;
                   throw new Exception("Wrong!!!");
               }


           }
       }catch (InputMismatchException in18){
           System.out.println("Here is Q18.");
       }
       catch (Exception in18){
           System.out.println(in18.getMessage());
       }
}