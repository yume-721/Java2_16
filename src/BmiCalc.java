
public class BmiCalc {
	double calcBMI(double height,double weight) {
		return weight / (height * height);
	}
	
	String judgeBMI(double bmi) {
		if(bmi < 18.5) 
			return"瘦せ型";
		else if(bmi < 25.0) 
			return"普通";
		else 
			return"肥満";
	}

}
