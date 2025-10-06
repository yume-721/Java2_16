
public class BmiApp {

	public static void main(String[] args) {
		BmiCalc bmiCal = new BmiCalc();
		double bmi = bmiCal.calcBMI(1.70,60);
		String result = bmiCal.judgeBMI(bmi);
		System.out.println("BMI:" + bmi + "→判定:" + result);
		
	}

}
