public class studentmarks
{
  public static void main(String arg[])
  {
    //taking marks
    int sub1 = 65;
    int sub2 = 50;
    int sub3 = 45;
    
    //calculating total
    int total = sub1 + sub2 + sub3;
    //calculating average
    float average = total/3.0f;
    System.out.println("average=" +average);
    //distinction using if else
    if (average >= 60) {
    System.out.println("First class");
    }
    else if (average >= 40) {
    System.out.println("second class");
    }
    else if (average >= 30) {
    System.out.println("third class");
    }
    else {
    System.out.println("fail");
    }
  }
}
