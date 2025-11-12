			//5.31


public class Warming {
public static void main(String[]args){
Scanner input = new Scanner(System.in);

int score = 0;

String[] questions = {
    
};

int[] answers = {2, 2, /* … */};

for (int count = 0; count < questions.length; count++) {
    System.out.println(questions[count]);
    int userAnswer = input.nextInt();
    if (userAnswer == answers[count]) score++;
}

    if (score == 5) {
 	System.out.println("Excellent");
}else if (score == 4) System.out.println("Very good");{

}else{
	 System.out.println("Time to brush up on your knowledge of global warming.");
}
}
}